import requests
import threading
import time
from concurrent.futures import ThreadPoolExecutor
import argparse
from datetime import datetime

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

    def make_request(self):
        try:
            response = requests.get(self.url)
            with self.lock:
                if response.status_code == 200:
                    self.success_count += 1
                elif "访问过于频繁" in response.text:
                    self.rate_limit_count += 1
                elif "IP已被临时封禁" in response.text:
                    self.blacklist_count += 1
                else:
                    self.fail_count += 1
                
                # 打印实时状态
                print(f"\r成功: {self.success_count}, 频率限制: {self.rate_limit_count}, "
                      f"IP封禁: {self.blacklist_count}, 失败: {self.fail_count}", end="")
        except Exception as e:
            with self.lock:
                self.fail_count += 1
                print(f"\n请求异常: {str(e)}")

    def run_test(self):
        print(f"开始DDoS测试 - 目标URL: {self.url}")
        print(f"总请求数: {self.num_requests}, 并发线程数: {self.num_threads}")
        print("测试进行中...\n")

        start_time = time.time()

        with ThreadPoolExecutor(max_workers=self.num_threads) as executor:
            executor.map(lambda x: self.make_request(), range(self.num_requests))

        end_time = time.time()
        duration = end_time - start_time

        print("\n\n测试完成!")
        print(f"测试持续时间: {duration:.2f} 秒")
        print(f"请求成功: {self.success_count}")
        print(f"频率限制: {self.rate_limit_count}")
        print(f"IP被封禁: {self.blacklist_count}")
        print(f"请求失败: {self.fail_count}")
        print(f"平均请求速率: {self.num_requests/duration:.2f} 请求/秒")

def main():
    parser = argparse.ArgumentParser(description='DDoS测试工具')
    parser.add_argument('--url', default='http://localhost:8080/security/test',
                      help='目标URL')
    parser.add_argument('--requests', type=int, default=1000,
                      help='总请求数')
    parser.add_argument('--threads', type=int, default=50,
                      help='并发线程数')
    
    args = parser.parse_args()
    
    # 创建日志文件名（使用时间戳）
    timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
    log_file = f"ddos_test_{timestamp}.log"
    
    # 将控制台输出也保存到日志文件
    import sys
    original_stdout = sys.stdout
    with open(log_file, 'w', encoding='utf-8') as f:
        sys.stdout = f
        
        test = DDoSTest(args.url, args.requests, args.threads)
        test.run_test()
        
        sys.stdout = original_stdout

if __name__ == "__main__":
    main() 