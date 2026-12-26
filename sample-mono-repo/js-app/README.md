# js-app (NPM Workspace)

Contains three workspace packages:

- `packages/shared` (`@sample/shared`): shared greeting utility.
- `packages/web` (`@sample/web`): lightweight HTTP server using Node's built-in `node:http` module and `@sample/shared`.
- `packages/cli` (`@sample/cli`): CLI entrypoint using `@sample/shared`.

## Commands

```powershell
npm install
npm test
npm run start:cli -- World
npm run start:web
```
