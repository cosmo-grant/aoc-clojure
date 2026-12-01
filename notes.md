# Notes

## TODO

Fix editor bracketing plugin
- Doesn't double ( when cursor before a word character
- Does double ' but shouldn't (at least not in clj)
- Ignore ) when cursor at a ) which leads to losing brackets
Trying paredit -- need to read docs, seems magic

Lots of cast vec - list issues

## How to run with flowstorm

`lein with-profile +flowstorm repl`
`:dbg`

## Beware bb repl

Seems to start silently in background.
Conjure connects to it, which causes issues because bb doesn't understand project structure.
Stop it doing this!

## When in doubt, evaluate buffer, not just root expression

## I think I have to run `lein repl` in src dir
