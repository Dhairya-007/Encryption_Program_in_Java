# Encryption_Program_in_Java

A command-line substitution cipher in Java. It builds a random key, then encrypts and decrypts messages with it.

## How it works

1. The program lists every printable ASCII character (codes 32–126).
2. It shuffles a copy of that list. The pair of lists is the **key**.
3. **Encrypt** swaps each character for the one at the same position in the shuffled list.
4. **Decrypt** does the reverse.

## Run it

```bash
javac -d out src/*.java
java -cp out Main
```

```
What do you want to do?
(N)ewkey,(G)etKey,(E)ncrypt,(D)ecrypt,(Q)uit
E
Enter a message to be encrypted :-
hello world
Encrypted :
z2VV'Cd'?V{
```

| Command | What it does |
| --- | --- |
| `N` | Generate a new random key |
| `G` | Print the current key (both lists) |
| `E` | Encrypt a message |
| `D` | Decrypt a message |
| `Q` | Quit |

The key lives in memory only, so decrypt in the same session you encrypted in.

> This is a learning project. A substitution cipher is easy to break with frequency analysis, so don't use it to protect real data.
