package com.example.linuxkaliapp.data

import com.example.linuxkaliapp.model.LinuxCommand

object LinuxCommandsData {

    fun getAllCommands(): List<LinuxCommand> {
        return listOf(
            // 文件操作命令
            LinuxCommand(
                name = "ls",
                description = "列出目录内容",
                syntax = "ls [选项] [文件...]",
                example = "ls -la /home",
                category = "文件操作",
                usage = "ls [OPTIONS] [FILE...]",
                examples = listOf(
                    "ls - 列出当前目录内容",
                    "ls -l - 使用长列表格式",
                    "ls -a - 显示隐藏文件",
                    "ls -la - 所有文件的详细信息",
                    "ls -lh - 人性化大小显示",
                    "ls -R - 递归列出子目录"
                ),
                tutorial = """【ls - 列出目录内容】

【基本介绍】
ls 是 Linux 系统最常用的命令之一，用于列出目录中的文件和子目录。

【常用选项】
-a: 显示所有文件，包括隐藏文件
-l: 使用长列表格式，显示详细信息
-h: 以人类可读的方式显示文件大小
-t: 按修改时间排序
-S: 按文件大小排序
-r: 反向排序
-R: 递归显示子目录

【常用示例】
1. 列出当前目录：ls
2. 列出详细列表：ls -l
3. 列出所有文件：ls -a
4. 按时间排序：ls -lt
5. 按大小排序：ls -lS
6. 显示目录内容：ls /etc"""
            ),
            LinuxCommand(
                name = "cd",
                description = "切换当前工作目录",
                syntax = "cd [目录]",
                example = "cd /var/log",
                category = "文件操作",
                usage = "cd [DIRECTORY]",
                examples = listOf(
                    "cd / - 切换到根目录",
                    "cd ~ - 切换到用户主目录",
                    "cd .. - 切换到上级目录",
                    "cd - - 切换到上一个目录"
                ),
                tutorial = """【cd - 切换目录】

【基本介绍】
cd（Change Directory）用于改变当前工作目录。

【路径类型】
1. 绝对路径：从根目录开始的完整路径
2. 相对路径：相对于当前目录的路径

【常用技巧】
1. 回到家目录：cd ~ 或 cd
2. 返回上级：cd ..
3. 返回上一次的目录：cd -"""
            ),
            LinuxCommand(
                name = "pwd",
                description = "显示当前工作目录",
                syntax = "pwd",
                example = "pwd",
                category = "文件操作",
                usage = "pwd [OPTIONS]",
                examples = listOf(
                    "pwd - 显示当前目录",
                    "pwd -L - 显示逻辑路径",
                    "pwd -P - 显示物理路径"
                ),
                tutorial = """【pwd - 显示当前工作目录】

【基本介绍】
pwd（Print Working Directory）用于显示当前所在的目录路径。

【选项】
-L: 显示逻辑路径（默认，跟随符号链接）
-P: 显示物理路径（解析符号链接）

【用途】
1. 确认当前所在位置
2. 在脚本中获取当前目录路径"""
            ),
            LinuxCommand(
                name = "mkdir",
                description = "创建新目录",
                syntax = "mkdir [选项] 目录名",
                example = "mkdir -p /tmp/test/subdir",
                category = "文件操作",
                usage = "mkdir [OPTIONS] DIRECTORY...",
                examples = listOf(
                    "mkdir mydir - 创建单个目录",
                    "mkdir -p dir1/dir2/dir3 - 递归创建",
                    "mkdir -m 755 mydir - 指定权限创建"
                ),
                tutorial = """【mkdir - 创建目录】

【基本介绍】
mkdir（Make Directory）用于创建新的目录。

【选项】
-p, --parents: 递归创建目录
-m, --mode=权限: 设置目录权限
-v, --verbose: 显示详细信息

【常用示例】
# 1. 创建单个目录
mkdir myfolder

# 2. 创建多级目录
mkdir -p /home/user/project/src/components

# 3. 创建目录并设置权限
mkdir -m 755 private_folder

# 4. 同时创建多个目录
mkdir dir1 dir2 dir3"""
            ),
            LinuxCommand(
                name = "rm",
                description = "删除文件或目录",
                syntax = "rm [选项] 文件...",
                example = "rm -rf folder",
                category = "文件操作",
                usage = "rm [OPTIONS] FILE...",
                examples = listOf(
                    "rm file.txt - 删除单个文件",
                    "rm -r folder - 递归删除目录",
                    "rm -rf folder - 强制删除目录",
                    "rm -i file - 删除前确认"
                ),
                tutorial = """【rm - 删除文件或目录】

【基本介绍】
rm（Remove）用于删除文件或目录，是危险命令之一，需谨慎使用。

【危险警告】
永远不要运行：rm -rf / 或 rm -rf /*

【常用选项】
-f, --force: 强制删除，不提示
-i, --interactive: 删除前询问确认
-r, -R, --recursive: 递归删除目录及其内容

【常用示例】
# 1. 删除单个文件
rm filename.txt

# 2. 删除多个文件
rm file1.txt file2.txt file3.txt

# 3. 删除前确认
rm -i *.txt

# 4. 递归删除目录
rm -r myfolder/"""
            ),
            LinuxCommand(
                name = "cp",
                description = "复制文件或目录",
                syntax = "cp [选项] 源 目标",
                example = "cp file.txt backup.txt",
                category = "文件操作",
                usage = "cp [OPTIONS] SOURCE... DEST",
                examples = listOf(
                    "cp file1 file2 - 复制文件",
                    "cp -r folder backup - 复制目录",
                    "cp -p file backup - 保留属性"
                ),
                tutorial = """【cp - 复制文件和目录】

【基本介绍】
cp（Copy）用于复制文件或目录。

【常用选项】
-a, --archive: 保留所有属性
-r, -R, --recursive: 递归复制目录
-p, --preserve: 保留文件属性
-i, --interactive: 覆盖前询问
-f, --force: 强制覆盖

【常用示例】
# 1. 复制单个文件
cp source.txt destination.txt

# 2. 复制到目录
cp file.txt /home/user/documents/

# 3. 复制目录
cp -r myfolder/ /backup/

# 4. 保留属性复制
cp -p file.txt backup/"""
            ),
            LinuxCommand(
                name = "mv",
                description = "移动或重命名文件",
                syntax = "mv [选项] 源 目标",
                example = "mv old.txt new.txt",
                category = "文件操作",
                usage = "mv [OPTIONS] SOURCE... DEST",
                examples = listOf(
                    "mv file1 file2 - 重命名文件",
                    "mv file /path/ - 移动文件",
                    "mv -i file dest - 覆盖前确认"
                ),
                tutorial = """【mv - 移动和重命名文件】

【基本介绍】
mv（Move）用于移动文件或目录，也可用于重命名。

【常用选项】
-i, --interactive: 覆盖前询问
-f, --force: 强制覆盖
-n, --no-clobber: 不覆盖已有文件

【常用示例】
# 1. 重命名文件
mv oldname.txt newname.txt

# 2. 移动文件到目录
mv file.txt /home/user/documents/

# 3. 移动多个文件
mv file1 file2 file3 /destination/"""
            ),
            LinuxCommand(
                name = "touch",
                description = "创建空文件或更新时间戳",
                syntax = "touch [选项] 文件...",
                example = "touch newfile.txt",
                category = "文件操作",
                usage = "touch [OPTIONS] FILE...",
                examples = listOf(
                    "touch file.txt - 创建空文件",
                    "touch -t 202401011200 file - 指定时间",
                    "touch -a file - 只改访问时间"
                ),
                tutorial = """【touch - 创建文件/修改时间戳】

【基本介绍】
touch 用于创建空文件或修改文件的时间戳。

【常用选项】
-a: 修改访问时间
-m: 修改修改时间
-t: 指定时间戳

【常用示例】
# 1. 创建空文件
touch newfile.txt

# 2. 创建多个文件
touch file1.txt file2.txt file3.txt

# 3. 修改时间戳
touch -t 202401011200 file.txt"""
            ),
            LinuxCommand(
                name = "cat",
                description = "查看文件内容",
                syntax = "cat [选项] 文件...",
                example = "cat file.txt",
                category = "文件操作",
                usage = "cat [OPTIONS] FILE...",
                examples = listOf(
                    "cat file.txt - 显示文件内容",
                    "cat -n file - 显示行号",
                    "cat -b file - 只对非空行编号"
                ),
                tutorial = """【cat - 查看文件内容】

【基本介绍】
cat（Concatenate）用于查看文件内容、合并文件、创建文件等。

【常用选项】
-n, --number: 给所有行编号
-b, --number-nonblank: 只给非空行编号
-s, --squeeze-blank: 压缩连续空行

【常用示例】
# 1. 查看文件
cat filename.txt

# 2. 查看多个文件
cat file1.txt file2.txt

# 3. 合并文件
cat file1.txt file2.txt > combined.txt

# 4. 追加到文件
cat file2.txt >> file1.txt

# 5. 显示行号
cat -n script.sh"""
            ),
            LinuxCommand(
                name = "less",
                description = "分页查看文件内容",
                syntax = "less 文件",
                example = "less log.txt",
                category = "文件操作",
                usage = "less [OPTIONS] FILE",
                examples = listOf(
                    "less file.txt - 分页查看",
                    "less -N file - 显示行号",
                    "less -p pattern file - 搜索并定位"
                ),
                tutorial = """【less - 分页查看文件】

【基本介绍】
less 是分页查看文件内容的工具，支持前后翻页。

【常用命令】
空格/PgDown: 下一页
b/PgUp: 上一页
g: 跳到第一行
G: 跳到最后一行
q: 退出

/pattern: 向下搜索
?pattern: 向上搜索
n: 下一个匹配"""
            ),
            LinuxCommand(
                name = "head",
                description = "查看文件开头",
                syntax = "head [选项] 文件",
                example = "head -n 20 file.txt",
                category = "文件操作",
                usage = "head [OPTIONS] FILE",
                examples = listOf(
                    "head file - 默认前10行",
                    "head -n 20 file - 前20行",
                    "head -c 100 file - 前100字节"
                ),
                tutorial = """【head - 查看文件开头】

【基本介绍】
head 用于查看文件开头部分的内容。

【常用选项】
-n: 指定行数
-c: 指定字节数

【常用示例】
# 1. 默认前10行
head file.txt

# 2. 指定行数
head -n 20 file.txt

# 3. 指定字节数
head -c 100 file.txt"""
            ),
            LinuxCommand(
                name = "tail",
                description = "查看文件结尾",
                syntax = "tail [选项] 文件",
                example = "tail -f /var/log/syslog",
                category = "文件操作",
                usage = "tail [OPTIONS] FILE",
                examples = listOf(
                    "tail file - 默认后10行",
                    "tail -n 20 file - 后20行",
                    "tail -f file - 实时跟踪"
                ),
                tutorial = """【tail - 查看文件结尾】

【基本介绍】
tail 用于查看文件结尾部分的内容，支持实时监控。

【常用选项】
-n: 指定行数
-f: 实时跟踪文件变化
-F: 跟踪并重试（跟踪日志轮转）

【常用示例】
# 1. 默认后10行
tail file.txt

# 2. 指定行数
tail -n 20 file.txt

# 3. 实时跟踪日志
tail -f /var/log/syslog

# 4. 跟踪并重试
tail -F /var/log/nginx/access.log"""
            ),
            LinuxCommand(
                name = "grep",
                description = "文本搜索工具",
                syntax = "grep [选项] 模式 文件",
                example = "grep 'error' log.txt",
                category = "文本处理",
                usage = "grep [OPTIONS] PATTERN FILE...",
                examples = listOf(
                    "grep 'word' file - 基本搜索",
                    "grep -i 'word' file - 忽略大小写",
                    "grep -r 'word' dir - 递归搜索",
                    "grep -n 'word' file - 显示行号"
                ),
                tutorial = """【grep - 文本搜索工具】

【基本介绍】
grep（Global Regular Expression Print）是最常用的文本搜索工具，支持正则表达式。

【常用选项】
-i, --ignore-case: 忽略大小写
-r, --recursive: 递归搜索目录
-n, --line-number: 显示行号
-v, --invert-match: 反向匹配
-c, --count: 显示匹配行数
-w, --word-regexp: 整词匹配

【正则表达式元字符】
^  行首
$  行尾
.  任意单个字符
*  零个或多个前导字符

【常用示例】
# 1. 基本搜索
grep "error" /var/log/syslog

# 2. 忽略大小写
grep -i "error" logfile

# 3. 递归搜索
grep -r "function" /project/src/

# 4. 显示行号
grep -n "pattern" file.txt"""
            ),
            LinuxCommand(
                name = "find",
                description = "查找文件工具",
                syntax = "find [路径] [表达式]",
                example = "find /home -name '*.txt'",
                category = "文件操作",
                usage = "find [PATH] [EXPRESSION]",
                examples = listOf(
                    "find . -name '*.txt' - 按名称查找",
                    "find / -type f - 查找所有文件",
                    "find . -size +100M - 查找大文件"
                ),
                tutorial = """【find - 文件查找工具】

【基本介绍】
find 用于在目录树中查找文件，支持多种搜索条件。

【按名称查找】
-name "pattern": 区分大小写
-iname "pattern": 忽略大小写

【按类型查找】
-type f: 普通文件
-type d: 目录
-type l: 符号链接

【按大小查找】
-size +100M: 大于100MB
-size -10k: 小于10KB

【按时间查找】
-mtime +7: 7天前修改
-mtime -7: 7天内修改

【常用示例】
# 1. 按名称查找
find /home -name "*.txt"

# 2. 查找目录
find / -type d -name "python"

# 3. 查找大文件
find /var -size +100M

# 4. 查找最近修改的文件
find . -mtime -1

# 5. 查找空文件
find . -empty"""
            ),
            LinuxCommand(
                name = "chmod",
                description = "修改文件权限",
                syntax = "chmod [选项] 权限 文件",
                example = "chmod 755 script.sh",
                category = "文件操作",
                usage = "chmod [OPTIONS] MODE FILE...",
                examples = listOf(
                    "chmod 755 file - 常用权限设置",
                    "chmod +x script - 添加执行权限",
                    "chmod -R 755 dir - 递归设置"
                ),
                tutorial = """【chmod - 修改文件权限】

【基本介绍】
chmod（Change Mode）用于修改文件或目录的访问权限。

【数字表示法】
r = 4（读）
w = 2（写）
x = 1（执行）

常见权限组合：
777: rwxrwxrwx（所有人全部权限）
755: rwxr-xr-x（所有者全部，组和其他读执行）
644: rw-r--r--（所有者读写，组和其他只读）

【常用示例】
# 1. 添加执行权限
chmod +x script.sh

# 2. 移除写权限
chmod -w file.txt

# 3. 设置精确权限
chmod 755 directory/

# 4. 递归设置
chmod -R 755 /webapp/"""
            ),
            LinuxCommand(
                name = "chown",
                description = "修改文件所有者",
                syntax = "chown [选项] 用户:组 文件",
                example = "chown user:group file",
                category = "文件操作",
                usage = "chown [OPTIONS] OWNER[:GROUP] FILE...",
                examples = listOf(
                    "chown user file - 改变所有者",
                    "chown user:group file - 改变所有者和组",
                    "chown -R user dir - 递归改变"
                ),
                tutorial = """【chown - 修改文件所有者】

【基本介绍】
chown（Change Owner）用于修改文件或目录的所有者和所属组。

【常用选项】
-R, --recursive: 递归修改
-h: 修改符号链接本身

【常用示例】
# 1. 改变所有者
chown username file.txt

# 2. 改变所有者和组
chown username:groupname file.txt

# 3. 只改变组
chown :groupname file.txt

# 4. 递归修改目录
chown -R username:groupname /directory/"""
            ),
            LinuxCommand(
                name = "ln",
                description = "创建链接",
                syntax = "ln [选项] 源 目标",
                example = "ln -s file link",
                category = "文件操作",
                usage = "ln [OPTIONS] TARGET LINK_NAME",
                examples = listOf(
                    "ln file link - 创建硬链接",
                    "ln -s file link - 创建符号链接"
                ),
                tutorial = """【ln - 创建链接】

【基本介绍】
ln 用于创建文件之间的链接，分为硬链接和符号链接。

【链接类型】
1. 硬链接：同一个文件的多个名称
2. 符号链接：指向另一个文件的快捷方式

【常用选项】
-s, --symbolic: 创建符号链接
-f, --force: 强制覆盖

【常用示例】
# 1. 创建硬链接
ln file hardlink

# 2. 创建符号链接
ln -s file symlink

# 3. 目录符号链接
ln -s /var/www/html weblinks"""
            ),
            LinuxCommand(
                name = "tar",
                description = "归档文件工具",
                syntax = "tar [选项] [文件...]",
                example = "tar -cvf archive.tar folder/",
                category = "压缩归档",
                usage = "tar [OPTIONS] [ARCHIVE] [FILE...]",
                examples = listOf(
                    "tar -cvf file.tar dir/ - 创建归档",
                    "tar -xvf file.tar - 解压归档",
                    "tar -czvf file.tar.gz dir/ - gzip压缩"
                ),
                tutorial = """【tar - 归档管理工具】

【基本介绍】
tar（Tape Archive）用于创建归档文件、提取归档文件。

【操作符】
-c: 创建归档
-x: 提取归档
-t: 列出归档内容

【常用选项】
-v, --verbose: 显示详细信息
-f, --file=ARCHIVE: 指定归档文件名
-z, --gzip: 使用 gzip 压缩/解压
-j, --bzip2: 使用 bzip2 压缩/解压

【常用示例】
# 1. 创建 tar 归档
tar -cvf archive.tar directory/

# 2. 解压 tar 归档
tar -xvf archive.tar

# 3. 解压到指定目录
tar -xvf archive.tar -C /destination/

# 4. 创建并压缩（gzip）
tar -czvf file.tar.gz directory/"""
            ),
            LinuxCommand(
                name = "zip",
                description = "压缩为zip格式",
                syntax = "zip [选项] 归档 文件",
                example = "zip archive.zip file.txt",
                category = "压缩归档",
                usage = "zip [OPTIONS] ARCHIVE FILE...",
                examples = listOf(
                    "zip archive file - 压缩文件",
                    "zip -r archive dir - 递归压缩"
                ),
                tutorial = """【zip - Zip压缩工具】

【基本介绍】
zip 用于创建zip格式的压缩文件。

【常用选项】
-r, --recurse-paths: 递归压缩目录
-m, --move: 压缩后删除原文件
-P, --password: 设置密码
-e, --encrypt: 交互式加密

【常用示例】
# 1. 压缩文件
zip archive.zip file.txt

# 2. 压缩目录
zip -r archive.zip folder/

# 3. 加密压缩
zip -e archive.zip file.txt"""
            ),
            LinuxCommand(
                name = "unzip",
                description = "解压zip文件",
                syntax = "unzip [选项] 文件.zip",
                example = "unzip archive.zip",
                category = "压缩归档",
                usage = "unzip [OPTIONS] FILE",
                examples = listOf(
                    "unzip file.zip - 解压到当前目录",
                    "unzip file.zip -d /path - 解压到指定目录"
                ),
                tutorial = """【unzip - Zip解压工具】

【基本介绍】
unzip 用于解压zip格式的压缩文件。

【常用选项】
-d: 指定解压目录
-l: 列出文件不解压
-v: 查看文件列表
-o: 覆盖已存在文件

【常用示例】
# 1. 解压到当前目录
unzip archive.zip

# 2. 解压到指定目录
unzip archive.zip -d /destination/

# 3. 列出文件
unzip -l archive.zip"""
            ),
            LinuxCommand(
                name = "ps",
                description = "查看进程状态",
                syntax = "ps [选项]",
                example = "ps aux",
                category = "系统信息",
                usage = "ps [OPTIONS]",
                examples = listOf(
                    "ps - 简单进程列表",
                    "ps aux - 详细进程信息",
                    "ps -ef - 标准格式列表"
                ),
                tutorial = """【ps - 进程查看工具】

【基本介绍】
ps（Process Status）用于查看当前运行的进程信息。

【常用选项】
-A, -e: 所有进程
-a: 终端相关进程
-u: 以用户为中心的视图
-x: 无终端进程
-ef: 标准格式完整列表

【常用示例】
# 1. 基本进程列表
ps

# 2. 详细进程信息
ps aux

# 3. 标准格式完整列表
ps -ef

# 4. 查看特定进程
ps aux | grep nginx

# 5. 查看进程树
ps -ef --forest"""
            ),
            LinuxCommand(
                name = "top",
                description = "查看系统资源和进程",
                syntax = "top",
                example = "top",
                category = "系统信息",
                usage = "top [OPTIONS]",
                examples = listOf(
                    "top - 查看系统状态",
                    "top -u user - 查看用户进程",
                    "top -p 1234 - 监控特定进程"
                ),
                tutorial = """【top - 交互式系统监控工具】

【首行信息】
当前时间 | 运行时间 | 用户数 | 1/5/15分钟平均负载

【CPU信息】
us: 用户空间
sy: 内核空间
id: 空闲
wa: I/O等待

【内存信息】
total: 总内存
free: 空闲内存
used: 已用内存

【交互命令】
h: 帮助
q: 退出
k: 终止进程
P: 按CPU排序
M: 按内存排序"""
            ),
            LinuxCommand(
                name = "htop",
                description = "交互式进程查看器",
                syntax = "htop",
                example = "htop",
                category = "系统信息",
                usage = "htop [OPTIONS]",
                examples = listOf(
                    "htop - 启动交互式界面",
                    "htop -u user - 指定用户"
                ),
                tutorial = """【htop - 交互式进程监控】

【基本介绍】
htop 是 top 的增强版，提供更友好的交互界面。

【功能键】
F1: 帮助
F2: 设置
F3: 搜索
F4: 过滤
F5: 树形视图
F9: 终止进程
F10: 退出

【常用示例】
# 1. 基本使用
htop

# 2. 指定用户
htop -u username

# 3. 指定进程
htop -p 1234,5678"""
            ),
            LinuxCommand(
                name = "df",
                description = "查看磁盘空间",
                syntax = "df [选项]",
                example = "df -h",
                category = "系统信息",
                usage = "df [OPTIONS] [FILE...]",
                examples = listOf(
                    "df - 查看磁盘使用",
                    "df -h - 人性化显示"
                ),
                tutorial = """【df - 磁盘空间查看】

【基本介绍】
df（Disk Filesystem）用于查看磁盘空间使用情况。

【常用选项】
-h, --human-readable: 人性化显示
-T, --print-type: 显示文件系统类型
-i, --inodes: 显示inode信息

【常用示例】
# 1. 查看磁盘使用
df

# 2. 人性化显示
df -h

# 3. 显示文件系统类型
df -Th"""
            ),
            LinuxCommand(
                name = "du",
                description = "查看目录大小",
                syntax = "du [选项] [文件...]",
                example = "du -sh folder",
                category = "系统信息",
                usage = "du [OPTIONS] [FILE...]",
                examples = listOf(
                    "du - 查看目录大小",
                    "du -sh folder - 总大小"
                ),
                tutorial = """【du - 目录大小查看】

【基本介绍】
du（Disk Usage）用于查看目录和文件的磁盘使用情况。

【常用选项】
-h, --human-readable: 人性化显示
-s, --summarize: 只显示总计
-d, --max-depth=N: 指定深度

【常用示例】
# 1. 查看当前目录
du

# 2. 只显示总计
du -sh .

# 3. 人性化显示
du -h

# 4. 指定深度
du -h --max-depth=1"""
            ),
            LinuxCommand(
                name = "free",
                description = "查看内存使用情况",
                syntax = "free [选项]",
                example = "free -h",
                category = "系统信息",
                usage = "free [OPTIONS]",
                examples = listOf(
                    "free - 查看内存",
                    "free -h - 人性化显示"
                ),
                tutorial = """【free - 内存使用查看】

【基本介绍】
free 用于查看系统内存使用情况。

【常用选项】
-h, --human: 人性化显示
-m: 以MB为单位
-g: 以GB为单位
-s, --seconds: 持续显示

【输出说明】
total: 总内存
used: 已使用
free: 空闲
available: 可用内存"""
            ),
            LinuxCommand(
                name = "kill",
                description = "终止进程",
                syntax = "kill [信号] PID",
                example = "kill -9 1234",
                category = "进程管理",
                usage = "kill [SIGNAL] PID...",
                examples = listOf(
                    "kill 1234 - 正常终止",
                    "kill -9 1234 - 强制终止",
                    "killall nginx - 终止所有nginx"
                ),
                tutorial = """【kill - 进程终止工具】

【常用信号】
-1 (SIGHUP): 重新加载配置
-2 (SIGINT): Ctrl+C 中断
-9 (SIGKILL): 强制终止（不可阻塞）
-15 (SIGTERM): 优雅终止（默认）

【常用示例】
# 1. 正常终止进程
kill 12345

# 2. 强制终止
kill -9 12345

# 3. 查找并终止
pkill -9 nginx

# 4. 终止所有某名称进程
killall nginx"""
            ),
            LinuxCommand(
                name = "killall",
                description = "终止所有同名进程",
                syntax = "killall [选项] 进程名",
                example = "killall nginx",
                category = "进程管理",
                usage = "killall [OPTIONS] NAME",
                examples = listOf(
                    "killall nginx - 终止所有nginx进程",
                    "killall -9 chrome - 强制终止"
                ),
                tutorial = """【killall - 按名称终止进程】

【常用选项】
-i, --interactive: 交互式确认
-v, --verbose: 显示信息
-w, --wait: 等待进程退出

【常用示例】
# 1. 终止所有nginx进程
killall nginx

# 2. 强制终止
killall -9 nginx"""
            ),
            LinuxCommand(
                name = "ssh",
                description = "安全远程登录",
                syntax = "ssh [选项] 用户@主机",
                example = "ssh user@server",
                category = "网络",
                usage = "ssh [OPTIONS] USER@HOST",
                examples = listOf(
                    "ssh user@192.168.1.100 - 登录服务器",
                    "ssh -p 2222 user@host - 指定端口",
                    "ssh -i key.pem user@host - 密钥登录"
                ),
                tutorial = """【ssh - 安全远程登录】

【常用选项】
-p: 指定端口
-i: 指定私钥文件
-X: 启用X11转发
-L: 本地端口转发
-N: 不执行远程命令

【常用示例】
# 1. 基本连接
ssh user@192.168.1.100

# 2. 指定端口
ssh -p 2222 user@host

# 3. 使用密钥登录
ssh -i ~/.ssh/my_key.pem user@host"""
            ),
            LinuxCommand(
                name = "scp",
                description = "安全复制文件",
                syntax = "scp [选项] 源 目标",
                example = "scp file.txt user@host:/path",
                category = "网络",
                usage = "scp [OPTIONS] SOURCE... DEST",
                examples = listOf(
                    "scp file host:/path - 复制到远程",
                    "scp -r dir host:/path - 复制目录"
                ),
                tutorial = """【scp - 安全文件复制】

【常用选项】
-P: 指定SSH端口
-r: 递归复制目录
-p: 保留文件属性
-C: 压缩传输

【常用示例】
# 1. 复制文件到远程
scp file.txt user@192.168.1.100:/home/user/

# 2. 复制目录到远程
scp -r /local/folder user@192.168.1.100:/remote/folder"""
            ),
            LinuxCommand(
                name = "rsync",
                description = "同步文件",
                syntax = "rsync [选项] 源 目标",
                example = "rsync -av folder/ dest/",
                category = "网络",
                usage = "rsync [OPTIONS] SOURCE... DEST",
                examples = listOf(
                    "rsync -av src/ dest/ - 同步目录",
                    "rsync -avz src/ dest/ - 压缩传输"
                ),
                tutorial = """【rsync - 文件同步工具】

【常用选项】
-a, --archive: 归档模式（保留属性）
-v, --verbose: 详细输出
-z, --compress: 压缩传输
-n, --dry-run: 模拟运行
--delete: 删除目标中多余的文件

【常用示例】
# 1. 基本同步
rsync -av source/ destination/

# 2. 压缩传输
rsync -avz source/ destination/

# 3. 模拟运行
rsync -avn source/ destination/"""
            ),
            LinuxCommand(
                name = "wget",
                description = "下载文件",
                syntax = "wget [选项] URL",
                example = "wget https://example.com/file",
                category = "网络",
                usage = "wget [OPTIONS] URL",
                examples = listOf(
                    "wget url - 下载文件",
                    "wget -c url - 断点续传"
                ),
                tutorial = """【wget - 文件下载工具】

【常用选项】
-O: 指定输出文件名
-c: 断点续传
-b: 后台下载
-q: 静默模式

【常用示例】
# 1. 基本下载
wget https://example.com/file.zip

# 2. 指定文件名
wget -O custom.zip https://example.com/file.zip

# 3. 断点续传
wget -c https://example.com/large.zip"""
            ),
            LinuxCommand(
                name = "curl",
                description = "数据传输工具",
                syntax = "curl [选项] URL",
                example = "curl https://example.com",
                category = "网络",
                usage = "curl [OPTIONS] URL",
                examples = listOf(
                    "curl https://example.com - 获取页面",
                    "curl -O file.zip - 下载文件"
                ),
                tutorial = """【curl - 数据传输工具】

【常用选项】
-O: 保存为文件名
-X: 请求方法
-d: POST 数据
-H: 自定义头部
-I: 只获取头部
-s: 静默模式
-k: 忽略证书

【常用示例】
# 1. GET 请求
curl https://api.example.com/data

# 2. POST 请求
curl -X POST -d "name=test" https://api.example.com"""
            ),
            LinuxCommand(
                name = "ping",
                description = "测试网络连接",
                syntax = "ping [选项] 主机",
                example = "ping google.com",
                category = "网络",
                usage = "ping [OPTIONS] DESTINATION",
                examples = listOf(
                    "ping 192.168.1.1 - 测试连接",
                    "ping -c 4 google.com - 发送4次"
                ),
                tutorial = """【ping - 网络连通性测试】

【常用选项】
-c: 发送次数
-i: 间隔秒数
-s: 数据包大小

【常用示例】
# 1. 持续测试
ping google.com

# 2. 发送4次
ping -c 4 google.com

# 3. 指定间隔
ping -i 0.5 192.168.1.1"""
            ),
            LinuxCommand(
                name = "ip",
                description = "显示/操作网络设备",
                syntax = "ip [选项] 对象",
                example = "ip addr show",
                category = "网络",
                usage = "ip [OPTIONS] OBJECT",
                examples = listOf(
                    "ip addr show - 显示IP地址",
                    "ip link set eth0 up - 启用网卡"
                ),
                tutorial = """【ip - 网络管理工具】

【对象类型】
link: 网络设备
addr: IP地址
route: 路由表

【常用示例】
# 1. 显示所有IP
ip addr show

# 2. 启用网卡
ip link set eth0 up

# 3. 禁用网卡
ip link set eth0 down

# 4. 添加IP地址
ip addr add 192.168.1.100/24 dev eth0"""
            ),
            LinuxCommand(
                name = "netstat",
                description = "显示网络状态",
                syntax = "netstat [选项]",
                example = "netstat -tuln",
                category = "网络",
                usage = "netstat [OPTIONS]",
                examples = listOf(
                    "netstat -tuln - 显示监听端口",
                    "netstat -an - 显示所有连接"
                ),
                tutorial = """【netstat - 网络状态查看】

【常用选项】
-t: TCP连接
-u: UDP连接
-l: 监听中的套接字
-a: 所有套接字
-n: 数字格式显示
-p: 显示进程

【常用示例】
# 1. 显示监听端口
netstat -tuln

# 2. 显示所有连接
netstat -an"""
            ),
            LinuxCommand(
                name = "ss",
                description = "显示网络统计信息",
                syntax = "ss [选项]",
                example = "ss -tuln",
                category = "网络",
                usage = "ss [OPTIONS]",
                examples = listOf(
                    "ss -tuln - 显示监听端口",
                    "ss -tnp - 显示TCP连接"
                ),
                tutorial = """【ss - 网络连接查看】

【常用选项】
-t: TCP连接
-u: UDP连接
-l: 监听中的套接字
-n: 数字格式显示
-p: 显示进程

【常用示例】
# 1. 显示监听端口
ss -tuln

# 2. 显示TCP连接
ss -tn

# 3. 显示进程信息
ss -tnp"""
            ),
            LinuxCommand(
                name = "systemctl",
                description = "系统服务管理",
                syntax = "systemctl [命令] 服务",
                example = "systemctl status nginx",
                category = "系统管理",
                usage = "systemctl COMMAND SERVICE...",
                examples = listOf(
                    "systemctl start nginx - 启动服务",
                    "systemctl restart nginx - 重启服务"
                ),
                tutorial = """【systemctl - 服务管理工具】

【核心命令】
start: 启动服务
stop: 停止服务
restart: 重启服务
enable: 开机自启
disable: 禁用自启
status: 查看状态

【常用示例】
# 1. 启动服务
sudo systemctl start nginx

# 2. 停止服务
sudo systemctl stop nginx

# 3. 重启服务
sudo systemctl restart nginx

# 4. 查看状态
systemctl status nginx"""
            ),
            LinuxCommand(
                name = "journalctl",
                description = "Systemd日志查看",
                syntax = "journalctl [选项]",
                example = "journalctl -u nginx",
                category = "系统管理",
                usage = "journalctl [OPTIONS]",
                examples = listOf(
                    "journalctl - 查看所有日志",
                    "journalctl -u nginx - 服务日志"
                ),
                tutorial = """【journalctl - Systemd日志】

【常用选项】
-u: 指定服务
-f: 实时跟踪
-n: 最近N行
--since: 指定开始时间
-p: 指定优先级

【常用示例】
# 1. 查看所有日志
journalctl

# 2. 查看服务日志
journalctl -u nginx

# 3. 实时跟踪
journalctl -f"""
            ),
            LinuxCommand(
                name = "apt",
                description = "软件包管理器",
                syntax = "apt [命令] [包]",
                example = "apt install nginx",
                category = "软件包管理",
                usage = "apt COMMAND [PACKAGE]",
                examples = listOf(
                    "apt update - 更新软件源",
                    "apt install nginx - 安装软件"
                ),
                tutorial = """【apt - Debian/Ubuntu 包管理器】

【核心命令】
update: 更新软件包列表
upgrade: 升级所有软件包
install: 安装软件包
remove: 卸载软件包
search: 搜索软件包
show: 显示包信息

【常用示例】
# 1. 更新软件源
sudo apt update

# 2. 安装软件
sudo apt install nginx

# 3. 卸载软件
sudo apt remove nginx

# 4. 搜索包
apt search nginx"""
            ),
            LinuxCommand(
                name = "useradd",
                description = "创建用户",
                syntax = "useradd [选项] 用户名",
                example = "useradd -m username",
                category = "用户权限",
                usage = "useradd [OPTIONS] LOGIN",
                examples = listOf(
                    "useradd -m user - 创建用户",
                    "useradd -m -s /bin/bash user - 指定shell"
                ),
                tutorial = """【useradd - 创建用户】

【常用选项】
-m: 创建主目录
-s: 指定登录shell
-G: 添加到附加组

【常用示例】
# 1. 创建用户
sudo useradd -m username

# 2. 指定shell
sudo useradd -m -s /bin/bash username

# 3. 添加到组
sudo useradd -m -G sudo username"""
            ),
            LinuxCommand(
                name = "usermod",
                description = "修改用户",
                syntax = "usermod [选项] 用户名",
                example = "usermod -aG group user",
                category = "用户权限",
                usage = "usermod [OPTIONS] LOGIN",
                examples = listOf(
                    "usermod -aG group user - 添加到组",
                    "usermod -s /bin/zsh user - 修改shell"
                ),
                tutorial = """【usermod - 修改用户】

【常用选项】
-aG: 添加到附加组
-s: 修改登录shell
-L: 锁定账户
-U: 解锁账户

【常用示例】
# 1. 添加到组
sudo usermod -aG sudo username

# 2. 修改shell
sudo usermod -s /bin/zsh username"""
            ),
            LinuxCommand(
                name = "passwd",
                description = "修改密码",
                syntax = "passwd [用户]",
                example = "passwd username",
                category = "用户权限",
                usage = "passwd [OPTIONS] [LOGIN]",
                examples = listOf(
                    "passwd - 修改当前用户密码",
                    "passwd -l user - 锁定账户"
                ),
                tutorial = """【passwd - 密码管理】

【常用选项】
-l: 锁定账户
-u: 解锁账户
-d: 删除密码

【常用示例】
# 1. 修改密码
passwd

# 2. 修改其他用户密码
sudo passwd username

# 3. 锁定账户
sudo passwd -l username"""
            ),
            LinuxCommand(
                name = "su",
                description = "切换用户",
                syntax = "su [选项] [用户]",
                example = "su - username",
                category = "用户权限",
                usage = "su [OPTIONS] [LOGIN]",
                examples = listOf(
                    "su - - 切换到root",
                    "su - username - 切换到用户"
                ),
                tutorial = """【su - 切换用户】

【基本介绍】
su（Switch User）用于切换当前用户。

【常用选项】
-: 加载完整环境
-c: 执行命令后返回

【常用示例】
# 1. 切换到root
su -

# 2. 切换到指定用户
su - username

# 3. 执行单个命令
su - -c "ls -la""""
            ),
            LinuxCommand(
                name = "sudo",
                description = "以超级用户执行命令",
                syntax = "sudo 命令",
                example = "sudo apt update",
                category = "用户权限",
                usage = "sudo [OPTIONS] COMMAND",
                examples = listOf(
                    "sudo apt update - 以root执行",
                    "sudo -i - 进入root shell"
                ),
                tutorial = """【sudo - 权限提升】

【常用选项】
-i: 启动交互式root shell
-u: 以指定用户运行

【常用示例】
# 1. 以root执行命令
sudo apt update

# 2. 进入root shell
sudo -i"""
            ),
            LinuxCommand(
                name = "vim",
                description = "强大的文本编辑器",
                syntax = "vim [选项] [文件]",
                example = "vim file.txt",
                category = "编辑器",
                usage = "vim [OPTIONS] [FILE]",
                examples = listOf(
                    "vim file.txt - 打开文件"
                ),
                tutorial = """【vim - 强大的文本编辑器】

【三种模式】
1. 正常模式：默认模式，用于导航和命令
2. 插入模式：输入文本
3. 命令模式：执行命令

【进入模式】
i: 进入插入模式
a: 进入插入模式（光标后）
:: 进入命令模式
Esc: 返回正常模式

【光标移动】
h j k l: 左下上右
w: 下一个单词开头
b: 上一个单词开头
gg: 文件开头
G: 文件末尾

【编辑命令】
x: 删除字符
dd: 删除行
yy: 复制行
p: 粘贴
u: 撤销

【保存退出】
:w: 保存
:q: 退出
:wq: 保存并退出"""
            ),
            LinuxCommand(
                name = "nano",
                description = "简单文本编辑器",
                syntax = "nano [选项] [文件]",
                example = "nano file.txt",
                category = "编辑器",
                usage = "nano [OPTIONS] [FILE]",
                examples = listOf(
                    "nano file.txt - 打开文件"
                ),
                tutorial = """【nano - 简单文本编辑器】

【常用快捷键】
Ctrl+O: 保存
Ctrl+X: 退出
Ctrl+W: 搜索
Ctrl+K: 剪切行
Ctrl+U: 粘贴"""
            ),
            LinuxCommand(
                name = "git",
                description = "版本控制系统",
                syntax = "git [命令]",
                example = "git clone repo",
                category = "开发工具",
                usage = "git COMMAND [OPTIONS]",
                examples = listOf(
                    "git init - 初始化仓库",
                    "git clone url - 克隆仓库"
                ),
                tutorial = """【git - 版本控制系统】

【基本操作】
git init                          # 初始化仓库
git clone url                     # 克隆仓库
git status                        # 查看状态
git add .                         # 暂存所有
git commit -m "message"           # 提交

【分支操作】
git branch                        # 列出分支
git checkout name                 # 切换分支

【远程操作】
git push origin branch            # 推送
git pull origin branch            # 拉取"""
            ),
            LinuxCommand(
                name = "docker",
                description = "容器管理工具",
                syntax = "docker [命令]",
                example = "docker ps",
                category = "开发运维",
                usage = "docker COMMAND [OPTIONS]",
                examples = listOf(
                    "docker ps - 列出容器",
                    "docker run -it ubuntu - 运行容器"
                ),
                tutorial = """【docker - 容器管理工具】

【镜像操作】
docker images                  # 列出镜像
docker pull image              # 拉取镜像
docker build -t name .         # 构建镜像

【容器操作】
docker ps                      # 运行中的容器
docker ps -a                   # 所有容器
docker run -it image           # 交互式运行
docker run -d image            # 后台运行
docker exec -it container sh   # 进入容器"""
            ),
            LinuxCommand(
                name = "nginx",
                description = "高性能Web服务器",
                syntax = "nginx [选项]",
                example = "nginx -t",
                category = "服务器",
                usage = "nginx [OPTIONS]",
                examples = listOf(
                    "nginx - 启动服务",
                    "nginx -s reload - 重载配置"
                ),
                tutorial = """【nginx - 高性能Web服务器】

【基本命令】
nginx                  # 启动
nginx -s stop         # 快速停止
nginx -s reload       # 重载配置
nginx -t             # 测试配置

【常用示例】
# 1. 测试配置
nginx -t

# 2. 重新加载配置
nginx -s reload

# 3. 停止服务
nginx -s stop"""
            ),
            LinuxCommand(
                name = "crontab",
                description = "计划任务",
                syntax = "crontab [选项]",
                example = "crontab -e",
                category = "系统管理",
                usage = "crontab [OPTIONS]",
                examples = listOf(
                    "crontab -e - 编辑计划任务",
                    "crontab -l - 列出计划任务"
                ),
                tutorial = """【crontab - 计划任务】

【时间格式】
* * * * * command
│ │ │ │ │
│ │ │ │ └── 星期 (0-7)
│ │ │ └──── 月份 (1-12)
│ │ └────── 日期 (1-31)
│ └──────── 小时 (0-23)
└────────── 分钟 (0-59)

【常用示例】
# 1. 每分钟执行
* * * * * /path/to/command

# 2. 每天凌晨3点
0 3 * * * /path/to/script.sh"""
            ),
            LinuxCommand(
                name = "alias",
                description = "创建命令别名",
                syntax = "alias [名称='命令']",
                example = "alias ll='ls -la'",
                category = "其他",
                usage = "alias [NAME='COMMAND']",
                examples = listOf(
                    "alias ll='ls -la' - 创建别名"
                ),
                tutorial = """【alias - 命令别名】

【常用示例】
# 1. 创建别名
alias ll='ls -la'
alias la='ls -A'

# 2. 列出所有别名
alias

# 3. 删除别名
unalias ll

# 永久保存：在 ~/.bashrc 中添加"""
            ),
            LinuxCommand(
                name = "history",
                description = "查看命令历史",
                syntax = "history [选项]",
                example = "history",
                category = "其他",
                usage = "history [OPTIONS]",
                examples = listOf(
                    "history - 显示历史",
                    "!123 - 执行第123条"
                ),
                tutorial = """【history - 命令历史】

【常用示例】
# 1. 查看历史
history

# 2. 执行上一条命令
!!

# 3. 执行第N条
!123

# 4. 搜索历史
Ctrl+R 然后输入关键词"""
            ),
            LinuxCommand(
                name = "man",
                description = "查看命令手册",
                syntax = "man 命令",
                example = "man ls",
                category = "其他",
                usage = "man [OPTIONS] COMMAND",
                examples = listOf(
                    "man ls - 查看ls手册"
                ),
                tutorial = """【man - 命令手册】

【章节说明】
1: 用户命令
2: 系统调用
5: 文件格式

【常用示例】
# 1. 查看手册
man ls

# 2. 搜索关键字
man -k "copy file""""
            ),
            LinuxCommand(
                name = "echo",
                description = "输出文本",
                syntax = "echo [选项] 文本",
                example = "echo 'Hello World'",
                category = "其他",
                usage = "echo [OPTIONS] STRING",
                examples = listOf(
                    "echo 'Hello' - 输出文本"
                ),
                tutorial = """【echo - 输出文本】

【常用选项】
-n: 不换行
-e: 解释转义字符

【常用示例】
# 1. 基本输出
echo "Hello World"

# 2. 不换行
echo -n "Loading: "

# 3. 输出变量
echo ${'$'}PATH"""
            ),
            LinuxCommand(
                name = "export",
                description = "设置环境变量",
                syntax = "export [变量名=值]",
                example = "export PATH=/opt/bin:${'$'}PATH",
                category = "其他",
                usage = "export [NAME=VALUE]",
                examples = listOf(
                    "export VAR=value - 设置变量"
                ),
                tutorial = """【export - 环境变量】

【常用示例】
# 1. 设置变量
export PATH=/opt/bin:${'$'}PATH

# 2. 列出所有变量
export -p

# 永久保存：在 ~/.bashrc 中添加"""
            ),
            LinuxCommand(
                name = "source",
                description = "执行脚本文件",
                syntax = "source 文件",
                example = "source .bashrc",
                category = "其他",
                usage = "source [FILE]",
                examples = listOf(
                    "source .bashrc - 重新加载配置"
                ),
                tutorial = """【source - 执行脚本】

【常用示例】
# 1. 重新加载配置
source ~/.bashrc

# 2. 执行脚本
source script.sh

# 等价写法
. ~/.bashrc"""
            ),
            LinuxCommand(
                name = "file",
                description = "查看文件类型",
                syntax = "file 文件",
                example = "file image.jpg",
                category = "其他",
                usage = "file [OPTIONS] FILE",
                examples = listOf(
                    "file image.jpg - 查看文件类型"
                ),
                tutorial = """【file - 文件类型查看】

【基本介绍】
file 用于查看文件的类型和编码信息。

【常用示例】
# 1. 查看文件类型
file image.jpg

# 2. 查看符号链接指向
file -L symlink"""
            ),
            LinuxCommand(
                name = "which",
                description = "查找命令路径",
                syntax = "which 命令",
                example = "which python",
                category = "其他",
                usage = "which [OPTIONS] COMMAND",
                examples = listOf(
                    "which python - 查找python路径"
                ),
                tutorial = """【which - 命令路径查找】

【常用示例】
# 1. 查找命令路径
which ls

# 2. 查找所有
which -a python"""
            ),
            LinuxCommand(
                name = "diff",
                description = "比较文件差异",
                syntax = "diff [选项] 文件1 文件2",
                example = "diff f1 f2",
                category = "文本处理",
                usage = "diff [OPTIONS] FILE1 FILE2",
                examples = listOf(
                    "diff file1 file2 - 比较差异"
                ),
                tutorial = """【diff - 文件差异比较】

【常用选项】
-u: 统一格式输出
-r: 递归比较目录

【常用示例】
# 1. 基本比较
diff file1.txt file2.txt

# 2. 统一格式
diff -u file1.txt file2.txt"""
            ),
            LinuxCommand(
                name = "awk",
                description = "文本处理工具",
                syntax = "awk 'pattern {action}' 文件",
                example = "awk '{print $1}' file",
                category = "文本处理",
                usage = "awk [OPTIONS] 'pattern {action}' FILE",
                examples = listOf(
                    "awk '{print $1}' file - 打印第一列"
                ),
                tutorial = """【awk - 文本处理工具】

【内置变量】
NF: 当前行字段数
NR: 当前记录号
$1, $2...: 第N个字段

【常用示例】
# 1. 打印第一列
awk '{print $1}' file.txt

# 2. 指定分隔符
awk -F',' '{print $1}' file.csv"""
            ),
            LinuxCommand(
                name = "sed",
                description = "流编辑器",
                syntax = "sed [选项] '命令' 文件",
                example = "sed 's/old/new/g' file.txt",
                category = "文本处理",
                usage = "sed [OPTIONS] 'SCRIPT' FILE",
                examples = listOf(
                    "sed 's/old/new/' file - 替换"
                ),
                tutorial = """【sed - 流编辑器】

【常用命令】
s: 替换
d: 删除
p: 打印

【常用示例】
# 1. 替换第一个匹配
sed 's/old/new/' file.txt

# 2. 替换所有匹配
sed 's/old/new/g' file.txt

# 3. 原地替换
sed -i 's/old/new/g' file.txt"""
            ),
            LinuxCommand(
                name = "wc",
                description = "统计行数、单词数、字符数",
                syntax = "wc [选项] 文件",
                example = "wc -l file.txt",
                category = "文本处理",
                usage = "wc [OPTIONS] FILE...",
                examples = listOf(
                    "wc -l file.txt - 行数",
                    "wc -w file.txt - 单词数"
                ),
                tutorial = """【wc - 文本统计】

【常用选项】
-l: 行数
-w: 单词数
-c: 字符数

【常用示例】
# 1. 完整统计
wc file.txt

# 2. 统计行数
wc -l file.txt"""
            )
        )
    }

    fun getCategories(): List<String> {
        return listOf("全部", "文件操作", "文本处理", "系统信息", "网络", "压缩归档", "用户权限", "包管理", "编辑器", "进程管理", "其他")
    }
}
