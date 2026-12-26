import test from "node:test";
import assert from "node:assert/strict";
import { formatGreeting } from "./index.js";

test("formats greeting for a provided name", () => {
  assert.equal(formatGreeting("Alice"), "Hello, Alice!");
});

test("defaults to World when blank", () => {
  assert.equal(formatGreeting("   "), "Hello, World!");
});
