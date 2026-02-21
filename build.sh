#!/bin/bash
# 快速编译脚本

echo "开始编译 FirstJoinBeforeExpansion..."

# 检查 Maven 是否安装
if ! command -v mvn &> /dev/null
then
    echo "错误: Maven 未安装"
    echo "请先安装 Maven: https://maven.apache.org/install.html"
    exit 1
fi

# 执行编译
mvn clean package

if [ $? -eq 0 ]; then
    echo ""
    echo "✓ 编译成功！"
    echo "生成的 jar 文件位于: target/FirstJoinBeforeExpansion-1.0.0.jar"
    echo ""
    echo "安装方法："
    echo "1. 将 jar 文件复制到服务器的 plugins/PlaceholderAPI/expansions/ 目录"
    echo "2. 执行 /papi reload 命令重载"
    echo "3. 使用 /papi list 检查扩展是否加载成功"
else
    echo ""
    echo "✗ 编译失败，请检查错误信息"
    exit 1
fi
