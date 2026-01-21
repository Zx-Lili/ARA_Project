#!/bin/bash
# Script to push ARA Project to GitHub
# Usage: ./push_to_github.sh <username> <repo_name>

if [ $# -lt 2 ]; then
    echo "Usage: $0 <github_username> <repo_name>"
    echo "Example: $0 myusername ARA-Project"
    exit 1
fi

USERNAME=$1
REPO_NAME=$2

echo "📤 Pushing ARA Project to GitHub..."
echo "Username: $USERNAME"
echo "Repository: $REPO_NAME"
echo ""

cd /home/zheng/M2/ARA/prise_en_main_peersim/ARA_Project

# Add remote
echo "Adding remote origin..."
git remote add origin https://github.com/$USERNAME/$REPO_NAME.git

# Rename branch to main (GitHub standard)
echo "Renaming branch to main..."
git branch -M master main

# Push to GitHub
echo "Pushing to GitHub..."
git push -u origin main

echo ""
echo "✅ Done! Your repository is now available at:"
echo "https://github.com/$USERNAME/$REPO_NAME"
echo ""
echo "Clone command:"
echo "git clone https://github.com/$USERNAME/$REPO_NAME.git"
