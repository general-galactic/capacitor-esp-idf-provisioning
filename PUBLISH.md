# Publishing

- `npm version patch`
- `npm publish --@general-galactic:registry=https://registry.npmjs.org --access=public`

## if you're logged out of npmjs

```
npm login --registry=https://registry.npmjs.org
npm whoami --registry=https://registry.npmjs.org   # should print your username
npm publish --@general-galactic:registry=https://registry.npmjs.org --access=public
```
