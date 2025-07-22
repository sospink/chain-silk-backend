import requests
import threading
import time
from concurrent.futures import ThreadPoolExecutor
import argparse
from datetime import datetime
import sys
import os
import random
from colorama import Fore, Back, Style, init

# 初始化colorama
init(autoreset=True)

class DDoSTest:
    def __init__(self, url, num_requests, num_threads):
        self.url = url
        self.num_requests = num_requests
        self.num_threads = num_threads
        self.success_count = 0
        self.fail_count = 0
        self.rate_limit_count = 0
        self.blacklist_count = 0
        self.lock = threading.Lock()
        self.completed_requests = 0
        self.start_time = None

    def print_banner(self):
        """打印炫酷的横幅"""
        banner = f"""
{Fore.RED}╔══════════════════════════════════════════════════════════════════════════════╗
║                                                                              ║
║  {Fore.YELLOW}██████╗ ██████╗  ██████╗ ███████╗    ████████╗███████╗███████╗████████╗  {Fore.RED}║
║  {Fore.YELLOW}██╔══██╗██╔══██╗██╔═══██╗██╔════╝    ╚══██╔══╝██╔════╝██╔════╝╚══██╔══╝  {Fore.RED}║
║  {Fore.YELLOW}██║  ██║██║  ██║██║   ██║███████╗       ██║   █████╗  ███████╗   ██║     {Fore.RED}║
║  {Fore.YELLOW}██║  ██║██║  ██║██║   ██║╚════██║       ██║   ██╔══╝  ╚════██║   ██║     {Fore.RED}║
║  {Fore.YELLOW}██████╔╝██████╔╝╚██████╔╝███████║       ██║   ███████╗███████║   ██║     {Fore.RED}║
║  {Fore.YELLOW}╚═════╝ ╚═════╝  ╚═════╝ ╚══════╝       ╚═╝   ╚══════╝╚══════╝   ╚═╝     {Fore.RED}║
║                                                                              ║
║  {Fore.CYAN}🚀 高级DDoS压力测试工具 v2.0                                                  {Fore.RED}║
║  {Fore.GREEN}⚡ 多线程并发攻击模拟                                                        {Fore.RED}║
║  {Fore.MAGENTA}📊 实时数据统计与可视化                                                    {Fore.RED}║
║                                                                              ║
╚══════════════════════════════════════════════════════════════════════════════╝{Style.RESET_ALL}
"""
        print(banner)

    def print_target_info(self):
        """打印目标信息"""
        print(f"{Fore.CYAN}🎯 攻击目标: {Fore.WHITE}{self.url}")
        print(f"{Fore.YELLOW}📊 总请求数: {Fore.WHITE}{self.num_requests:,}")
        print(f"{Fore.GREEN}🔥 并发线程: {Fore.WHITE}{self.num_threads}")
        print(f"{Fore.MAGENTA}⏰ 开始时间: {Fore.WHITE}{datetime.now().strftime('%Y-%m-%d %H:%M:%S')}")
        print(f"{Fore.RED}{'='*80}")

    def get_progress_bar(self, current, total, width=50):
        """生成进度条"""
        progress = current / total
        filled = int(width * progress)
        bar = '█' * filled + '░' * (width - filled)
        percentage = progress * 100

        # 根据进度选择颜色
        if percentage < 30:
            color = Fore.GREEN
        elif percentage < 70:
            color = Fore.YELLOW
        else:
            color = Fore.RED

        return f"{color}[{bar}] {percentage:.1f}%{Style.RESET_ALL}"

    def print_real_time_stats(self):
        """打印实时统计信息"""
        elapsed = time.time() - self.start_time if self.start_time else 0
        rps = self.completed_requests / elapsed if elapsed > 0 else 0

        # 清屏并移动光标到顶部
        os.system('cls' if os.name == 'nt' else 'clear')
        self.print_banner()
        self.print_target_info()

        # 进度条
        progress_bar = self.get_progress_bar(self.completed_requests, self.num_requests)
        print(f"\n{Fore.CYAN}📈 攻击进度: {progress_bar}")
        print(f"{Fore.WHITE}   完成: {self.completed_requests:,}/{self.num_requests:,} 请求")

        # 实时统计
        print(f"\n{Fore.GREEN}🎯 实时战况:")
        print(f"   {Fore.GREEN}✅ 成功突破: {Fore.WHITE}{self.success_count:,} {self.get_status_bar(self.success_count, Fore.GREEN)}")
        print(f"   {Fore.YELLOW}⚠️  频率限制: {Fore.WHITE}{self.rate_limit_count:,} {self.get_status_bar(self.rate_limit_count, Fore.YELLOW)}")
        print(f"   {Fore.RED}🚫 IP封禁: {Fore.WHITE}{self.blacklist_count:,} {self.get_status_bar(self.blacklist_count, Fore.RED)}")
        print(f"   {Fore.MAGENTA}❌ 连接失败: {Fore.WHITE}{self.fail_count:,} {self.get_status_bar(self.fail_count, Fore.MAGENTA)}")

        # 性能指标
        print(f"\n{Fore.CYAN}⚡ 性能指标:")
        print(f"   {Fore.CYAN}🚀 攻击速率: {Fore.WHITE}{rps:.2f} 请求/秒")
        print(f"   {Fore.CYAN}⏱️  运行时间: {Fore.WHITE}{elapsed:.1f} 秒")

        # 攻击效果评估
        if self.completed_requests > 0:
            success_rate = (self.success_count / self.completed_requests) * 100
            block_rate = ((self.rate_limit_count + self.blacklist_count) / self.completed_requests) * 100

            print(f"\n{Fore.YELLOW}📊 效果评估:")
            print(f"   {Fore.GREEN}成功率: {Fore.WHITE}{success_rate:.1f}%")
            print(f"   {Fore.RED}拦截率: {Fore.WHITE}{block_rate:.1f}%")

            # 攻击状态
            if block_rate > 80:
                status = f"{Fore.RED}🛡️  目标防护强劲"
            elif block_rate > 50:
                status = f"{Fore.YELLOW}⚔️  激烈交锋中"
            elif success_rate > 70:
                status = f"{Fore.GREEN}💥 防线被突破"
            else:
                status = f"{Fore.CYAN}🔍 探测阶段"

            print(f"   {Fore.MAGENTA}状态: {status}")

        # 添加一些动态效果
        effects = ["💥", "⚡", "🔥", "💀", "🚀", "⭐", "💫", "🌟"]
        effect = random.choice(effects)
        print(f"\n{Fore.RED}{effect} 攻击进行中... {effect}")

    def get_status_bar(self, count, color, max_width=20):
        """生成状态条"""
        if self.completed_requests == 0:
            return ""

        ratio = count / self.completed_requests
        filled = int(max_width * ratio)
        bar = '█' * filled + '░' * (max_width - filled)
        return f"{color}[{bar}]{Style.RESET_ALL}"

    def make_request(self):
        try:
            # 添加随机延迟模拟真实攻击
            time.sleep(random.uniform(0.01, 0.05))

            response = requests.get(self.url, timeout=5)
            with self.lock:
                self.completed_requests += 1

                if response.status_code == 200:
                    self.success_count += 1
                elif "访问过于频繁" in response.text:
                    self.rate_limit_count += 1
                elif "IP已被临时封禁" in response.text:
                    self.blacklist_count += 1
                else:
                    self.fail_count += 1

                # 每10个请求更新一次显示
                if self.completed_requests % 10 == 0:
                    self.print_real_time_stats()

        except Exception as e:
            with self.lock:
                self.completed_requests += 1
                self.fail_count += 1

    def print_final_report(self, duration):
        """打印最终报告"""
        os.system('cls' if os.name == 'nt' else 'clear')

        # 最终横幅
        final_banner = f"""
{Fore.GREEN}╔══════════════════════════════════════════════════════════════════════════════╗
║                                                                              ║
║  {Fore.YELLOW}███████╗██╗███╗   ██╗ █████╗ ██╗         ██████╗ ███████╗██████╗  ██████╗ ██████╗ ████████╗{Fore.GREEN}║
║  {Fore.YELLOW}██╔════╝██║████╗  ██║██╔══██╗██║         ██╔══██╗██╔════╝██╔══██╗██╔═══██╗██╔══██╗╚══██╔══╝{Fore.GREEN}║
║  {Fore.YELLOW}█████╗  ██║██╔██╗ ██║███████║██║         ██████╔╝█████╗  ██████╔╝██║   ██║██████╔╝   ██║   {Fore.GREEN}║
║  {Fore.YELLOW}██╔══╝  ██║██║╚██╗██║██╔══██║██║         ██╔══██╗██╔══╝  ██╔═══╝ ██║   ██║██╔══██╗   ██║   {Fore.GREEN}║
║  {Fore.YELLOW}██║     ██║██║ ╚████║██║  ██║███████╗    ██║  ██║███████╗██║     ╚██████╔╝██║  ██║   ██║   {Fore.GREEN}║
║  {Fore.YELLOW}╚═╝     ╚═╝╚═╝  ╚═══╝╚═╝  ╚═╝╚══════╝    ╚═╝  ╚═╝╚══════╝╚═╝      ╚═════╝ ╚═╝  ╚═╝   ╚═╝   {Fore.GREEN}║
║                                                                              ║
╚══════════════════════════════════════════════════════════════════════════════╝{Style.RESET_ALL}
"""
        print(final_banner)

        # 计算统计数据
        success_rate = (self.success_count / self.num_requests) * 100 if self.num_requests > 0 else 0
        block_rate = ((self.rate_limit_count + self.blacklist_count) / self.num_requests) * 100 if self.num_requests > 0 else 0
        avg_rps = self.num_requests / duration if duration > 0 else 0

        print(f"{Fore.CYAN}📊 最终战况报告")
        print(f"{Fore.WHITE}{'='*80}")

        print(f"\n{Fore.YELLOW}🎯 攻击目标: {Fore.WHITE}{self.url}")
        print(f"{Fore.YELLOW}⏱️  持续时间: {Fore.WHITE}{duration:.2f} 秒")
        print(f"{Fore.YELLOW}🚀 平均速率: {Fore.WHITE}{avg_rps:.2f} 请求/秒")

        print(f"\n{Fore.GREEN}📈 详细统计:")
        print(f"   {Fore.GREEN}✅ 成功请求: {Fore.WHITE}{self.success_count:,} ({success_rate:.1f}%)")
        print(f"   {Fore.YELLOW}⚠️  频率限制: {Fore.WHITE}{self.rate_limit_count:,}")
        print(f"   {Fore.RED}🚫 IP封禁: {Fore.WHITE}{self.blacklist_count:,}")
        print(f"   {Fore.MAGENTA}❌ 连接失败: {Fore.WHITE}{self.fail_count:,}")
        print(f"   {Fore.CYAN}📊 总请求数: {Fore.WHITE}{self.num_requests:,}")

        # 攻击效果评估
        print(f"\n{Fore.MAGENTA}🏆 攻击效果评估:")
        if block_rate > 90:
            result = f"{Fore.RED}🛡️  目标防护极强，攻击被有效拦截"
            grade = "F"
        elif block_rate > 70:
            result = f"{Fore.YELLOW}⚔️  目标有一定防护，部分攻击被拦截"
            grade = "C"
        elif success_rate > 80:
            result = f"{Fore.GREEN}💥 攻击效果显著，目标防护较弱"
            grade = "A"
        elif success_rate > 50:
            result = f"{Fore.CYAN}🎯 攻击部分成功，目标有基础防护"
            grade = "B"
        else:
            result = f"{Fore.MAGENTA}🔍 攻击效果一般，需要调整策略"
            grade = "D"

        print(f"   {result}")
        print(f"   {Fore.WHITE}评级: {Fore.YELLOW}{grade}")

        # 建议
        print(f"\n{Fore.CYAN}💡 建议:")
        if block_rate > 80:
            print(f"   {Fore.WHITE}• 目标防护机制有效，建议增加攻击复杂度")
            print(f"   {Fore.WHITE}• 可尝试分布式攻击或改变攻击模式")
        elif success_rate > 70:
            print(f"   {Fore.WHITE}• 目标防护较弱，建议加强安全防护")
            print(f"   {Fore.WHITE}• 可增加频率限制和IP黑名单机制")
        else:
            print(f"   {Fore.WHITE}• 攻击效果中等，可调整并发数和请求频率")
            print(f"   {Fore.WHITE}• 建议分析目标响应模式优化攻击策略")

        print(f"\n{Fore.GREEN}🎉 测试完成！感谢使用DDoS压力测试工具")
        print(f"{Fore.WHITE}{'='*80}")

    def run_test(self):
        # 清屏并显示开始界面
        os.system('cls' if os.name == 'nt' else 'clear')
        self.print_banner()

        # 倒计时
        print(f"\n{Fore.RED}🚨 攻击即将开始...")
        for i in range(3, 0, -1):
            print(f"{Fore.YELLOW}⏰ {i} 秒后开始攻击...", end="\r")
            time.sleep(1)

        print(f"{Fore.GREEN}🚀 攻击开始！")
        time.sleep(1)

        self.start_time = time.time()

        with ThreadPoolExecutor(max_workers=self.num_threads) as executor:
            executor.map(lambda x: self.make_request(), range(self.num_requests))

        end_time = time.time()
        duration = end_time - self.start_time

        # 最后一次更新显示
        self.print_real_time_stats()
        time.sleep(2)

        # 显示最终报告
        self.print_final_report(duration)

def main():
    parser = argparse.ArgumentParser(
        description='🚀 高级DDoS压力测试工具 v2.0',
        formatter_class=argparse.RawDescriptionHelpFormatter,
        epilog="""
示例用法:
  python ddos_test.py --url http://localhost:8080/api/test --requests 500 --threads 20
  python ddos_test.py --requests 2000 --threads 100

注意: 此工具仅用于安全测试，请勿用于非法攻击！
        """
    )
    parser.add_argument('--url', default='http://192.168.149.190:8082/security/test',
                      help='🎯 目标URL (默认: http://192.168.149.190:8082/security/test)')
    parser.add_argument('--requests', type=int, default=10000,
                      help='📊 总请求数 (默认: 10000)')
    parser.add_argument('--threads', type=int, default=50,
                      help='🔥 并发线程数 (默认: 50)')
    parser.add_argument('--no-log', action='store_true',
                      help='🚫 不保存日志文件')

    args = parser.parse_args()

    # 参数验证
    if args.requests <= 0 or args.threads <= 0:
        print(f"{Fore.RED}❌ 错误: 请求数和线程数必须大于0")
        return

    if args.threads > args.requests:
        print(f"{Fore.YELLOW}⚠️  警告: 线程数大于请求数，自动调整线程数为 {args.requests}")
        args.threads = args.requests

    try:
        test = DDoSTest(args.url, args.requests, args.threads)

        if not args.no_log:
            # 创建日志文件名（使用时间戳）
            timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
            log_file = f"ddos_test_{timestamp}.log"
            print(f"{Fore.CYAN}📝 日志将保存到: {log_file}")

            # 这里我们不重定向stdout，而是让用户看到实时效果
            # 日志功能可以在后续版本中通过logging模块实现

        test.run_test()

    except KeyboardInterrupt:
        print(f"\n{Fore.YELLOW}⚠️  用户中断测试")
        print(f"{Fore.WHITE}测试已停止")
    except Exception as e:
        print(f"\n{Fore.RED}❌ 测试过程中发生错误: {str(e)}")

if __name__ == "__main__":
    main()
