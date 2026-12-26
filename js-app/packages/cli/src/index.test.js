import test from "node:test";
import assert from "node:assert/strict";
import { runCli } from "./index.js";

test("runs CLI with name argument", () => {
  assert.equal(runCli(["CLI"]), "Hello, CLI!");
});

test("runs CLI with default name", () => {
  assert.equal(runCli([]), "Hello, World!");
});
