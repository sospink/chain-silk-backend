#!/bin/bash

# 默认参数
URL="http://localhost:8080/security/test"
TOTAL_REQUESTS=1000
CONCURRENT=50
TIMEOUT=5

# 帮助信息
show_help() {
    echo "DDoS测试脚本"
    echo "用法: $0 [-u URL] [-n 总请求数] [-c 并发数] [-t 超时时间]"
    echo "选项:"
    echo "  -u    目标URL (默认: $URL)"
    echo "  -n    总请求数 (默认: $TOTAL_REQUESTS)"
    echo "  -c    并发数 (默认: $CONCURRENT)"
    echo "  -t    超时时间(秒) (默认: $TIMEOUT)"
    echo "  -h    显示帮助信息"
}

# 解析命令行参数
while getopts "u:n:c:t:h" opt; do
    case $opt in
        u) URL="$OPTARG" ;;
        n) TOTAL_REQUESTS="$OPTARG" ;;
        c) CONCURRENT="$OPTARG" ;;
        t) TIMEOUT="$OPTARG" ;;
        h) show_help; exit 0 ;;
        ?) show_help; exit 1 ;;
    esac
done

# 创建临时文件存储结果
TEMP_FILE=$(mktemp)
LOG_FILE="ddos_test_$(date +%Y%m%d_%H%M%S).log"

echo "开始DDoS测试..."
echo "目标URL: $URL"
echo "总请求数: $TOTAL_REQUESTS"
echo "并发数: $CONCURRENT"
echo "超时时间: ${TIMEOUT}秒"
echo "----------------------------------------"

# 使用ab进行测试
if command -v ab > /dev/null; then
    echo "使用Apache Bench进行测试..."
    ab -n $TOTAL_REQUESTS -c $CONCURRENT -T 'application/json' "$URL" > "$TEMP_FILE" 2>&1
elif command -v curl > /dev/null; then
    echo "使用curl进行测试..."
    
    # 定义计数器
    success=0
    rate_limit=0
    blacklist=0
    failed=0
    
    # 开始时间
    start_time=$(date +%s)
    
    # 使用curl进行并发请求
    for ((i=1; i<=$TOTAL_REQUESTS; i++)); do
        {
            response=$(curl -s -w "\n%{http_code}" "$URL" -m $TIMEOUT)
            status_code=$(echo "$response" | tail -n1)
            content=$(echo "$response" | head -n1)
            
            if [ "$status_code" = "200" ]; then
                ((success++))
            elif echo "$content" | grep -q "访问过于频繁"; then
                ((rate_limit++))
            elif echo "$content" | grep -q "IP已被临时封禁"; then
                ((blacklist++))
            else
                ((failed++))
            fi
            
            # 打印进度
            echo -ne "\r已完成: $i/$TOTAL_REQUESTS"
        } &
        
        # 控制并发数
        if [ $(jobs -r | wc -l) -ge $CONCURRENT ]; then
            wait -n
        fi
    done
    
    # 等待所有请求完成
    wait
    
    # 结束时间
    end_time=$(date +%s)
    duration=$((end_time - start_time))
    
    # 输出结果
    echo -e "\n\n测试结果:"
    echo "----------------------------------------"
    echo "总请求数: $TOTAL_REQUESTS"
    echo "成功请求: $success"
    echo "频率限制: $rate_limit"
    echo "IP被封禁: $blacklist"
    echo "失败请求: $failed"
    echo "测试时间: ${duration}秒"
    echo "平均速率: $((TOTAL_REQUESTS/duration))请求/秒"
    
else
    echo "错误: 需要安装 ab (Apache Bench) 或 curl"
    exit 1
fi

# 保存日志
cat "$TEMP_FILE" > "$LOG_FILE"
echo "测试日志已保存到: $LOG_FILE"

# 清理临时文件
rm -f "$TEMP_FILE" 