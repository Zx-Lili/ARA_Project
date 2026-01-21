# 🚀 Quick Commands for GitHub Setup

## Copy-Paste Commands for Pushing to GitHub

### Step 1: Create Repository on GitHub
1. Go to: https://github.com/new
2. Repository name: `ARA-Project`
3. Description: `Distributed Mutual Exclusion with Checkpointing and Fault Tolerance`
4. Visibility: Choose Public or Private
5. Do NOT initialize with README
6. Click "Create repository"

### Step 2: Copy ONE of These Commands

---

## 🔹 Method 1: Using the Automatic Script (EASIEST)

```bash
cd /home/zheng/M2/ARA/prise_en_main_peersim/ARA_Project
./push_to_github.sh YOUR_USERNAME ARA-Project
```

Replace `YOUR_USERNAME` with your GitHub username

---

## 🔹 Method 2: Using HTTPS (if you don't have SSH)

```bash
cd /home/zheng/M2/ARA/prise_en_main_peersim/ARA_Project
git remote add origin https://github.com/YOUR_USERNAME/ARA-Project.git
git branch -M master main
git push -u origin main
```

GitHub will ask for your username and password (or personal access token)

---

## 🔹 Method 3: Using SSH (if you have SSH keys set up)

```bash
cd /home/zheng/M2/ARA/prise_en_main_peersim/ARA_Project
git remote add origin git@github.com:YOUR_USERNAME/ARA-Project.git
git branch -M master main
git push -u origin main
```

---

## ✅ After Pushing

Your repository will be available at:
```
https://github.com/YOUR_USERNAME/ARA-Project
```

Clone command for others:
```bash
git clone https://github.com/YOUR_USERNAME/ARA-Project.git
```

---

## 🛠️ Useful Commands After Push

```bash
# Check remote
git remote -v

# View branches
git branch -a

# Pull latest changes
git pull origin main

# Create feature branch
git checkout -b feature/new-feature

# Push feature branch
git push origin feature/new-feature

# Create pull request from feature branch on GitHub.com
```

---

## 📋 What Gets Pushed

✅ 5 Configuration files
✅ 4 Controller classes
✅ 6 Documentation files
✅ Utilities (.gitignore, scripts)
✅ Course PDFs
✅ 34 Total files
✅ 4 Commits with history

---

## 🔐 Authentication Troubleshooting

### If HTTPS asks for password:
Use a **Personal Access Token** instead:
1. GitHub Settings → Developer settings → Personal access tokens
2. Generate new token (select `repo` scope)
3. Use token as password

### If SSH doesn't work:
1. Generate SSH key: `ssh-keygen -t ed25519 -C "your_email@example.com"`
2. Add to GitHub: Settings → SSH and GPG keys → New SSH key
3. Paste `cat ~/.ssh/id_ed25519.pub` output

---

## ✨ Done!

Your code is now on GitHub! 🎉

**Next steps:**
- Share the link: `https://github.com/YOUR_USERNAME/ARA-Project`
- Invite collaborators
- Create issues and pull requests
- Set up GitHub Pages for documentation
- Configure GitHub Actions for CI/CD
