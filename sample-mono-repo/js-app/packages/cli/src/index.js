#!/usr/bin/env node
import { fileURLToPath } from "node:url";
import { formatGreeting } from "@sample/shared";

export function runCli(args = []) {
  return formatGreeting(args[0]);
}

if (process.argv[1] === fileURLToPath(import.meta.url)) {
  console.log(runCli(process.argv.slice(2)));
}
