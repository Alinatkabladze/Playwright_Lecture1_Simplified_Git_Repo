# GitHub-ზე ატვირთვა

ეს პროექტი უკვე Git repository-ა commit/tag ისტორიით. GitHub-ზე ატვირთვისთვის შექმენი **ცარიელი** repository (README-ის, .gitignore-ის ან license-ის წინასწარი შექმნის გარეშე).

ZIP ამოარქივე და ტერმინალში შედი პროექტის საქაღალდეში. შემდეგ:

```bash
git log --oneline --decorate
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
git push origin --tags
```

გამოიყენე შენი GitHub repo-ს რეალური HTTPS მისამართი. საჭირო იქნება შენი ავტორიზაცია/ნებართვა.

**ეტაპის ნახვა:**

```bash
git switch --detach lesson1-step01
# ნახე პირველი ეტაპის კოდი
git switch main
```

როდესაც GitHub ინტეგრაციას ChatGPT-ში დააკავშირებ და ამ რეპოზიტორიაზე შესაბამის უფლებას მისცემ, შემდეგი ვერსიების იქ მომზადებისა/გამოქვეყნების შესაძლებლობას ერთად შევამოწმებთ. დაკავშირებამდე აქედან პირდაპირ push ვერ სრულდება.
