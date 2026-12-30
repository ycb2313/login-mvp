# login-mvp GitHub 提交说明

本地提交身份已设置为：

- user.name：段诗雅
- user.email：2113340070@qq.com

将本地仓库推送到你新建的 GitHub 仓库时执行：

```bash
git remote add origin https://github.com/<你的GitHub用户名>/login-mvp.git
git push -u origin main
git push origin feature/login-auth-LOGIN-12 feature/captcha fix/simulate-ac2-bug
```

建议在 GitHub 仓库设置中开启 main 分支保护，禁止直接 push，要求 Pull Request 和至少 1 名 Review。当前仓库已保留完整本地提交历史和分支。
PR test for LOGIN-12
