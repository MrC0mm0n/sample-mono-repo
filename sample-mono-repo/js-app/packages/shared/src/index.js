export function formatGreeting(name = "World") {
  const recipient = typeof name === "string" && name.trim().length > 0 ? name.trim() : "World";
  return `Hello, ${recipient}!`;
}
