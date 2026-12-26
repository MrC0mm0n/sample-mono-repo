import test from "node:test";
import assert from "node:assert/strict";
import { renderResponse } from "./index.js";

test("renders greeting payload using @sample/shared", () => {
  assert.deepEqual(renderResponse("Web"), {
    message: "Hello, Web!",
    source: "@sample/web"
  });
});
