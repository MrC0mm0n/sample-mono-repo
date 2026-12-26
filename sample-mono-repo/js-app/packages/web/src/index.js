import http from "node:http";
import { fileURLToPath } from "node:url";
import { formatGreeting } from "@sample/shared";

export function renderResponse(name) {
  return {
    message: formatGreeting(name),
    source: "@sample/web"
  };
}

export function createServer() {
  return http.createServer((req, res) => {
    const url = new URL(req.url ?? "/", "http://localhost");
    const payload = renderResponse(url.searchParams.get("name") ?? undefined);
    res.writeHead(200, { "Content-Type": "application/json" });
    res.end(JSON.stringify(payload));
  });
}

if (process.argv[1] === fileURLToPath(import.meta.url)) {
  const port = Number(process.env.PORT ?? 3000);
  createServer().listen(port, () => {
    console.log(`@sample/web listening on http://localhost:${port}`);
  });
}
