# Readable Signs

Short text on signs grows to fill the sign, so you can read it from further away.

A sign with one word on it shows that word small in the middle of the board. With Readable Signs the text you wrote
grows, evenly in both directions, until it is as wide or as tall as the board allows. A sign that is already full
looks the same as before. It works on signs, wall signs and hanging signs, with dyed and glowing text.

It is client side only and works on any server: nothing about the sign changes, only how your game draws it. It has
no settings and needs no other mods.

Built from one source tree for Fabric, NeoForge and Forge across Minecraft versions with
[Stonecutter](https://stonecutter.kikugie.dev/). See
`dev/playtest/README.md` for the automated playtests.

| Minecraft | Loaders |
|---|---|
| 26.4.1 | Fabric, NeoForge |
| 26.1.2 | Fabric, NeoForge |
| 1.21.1 | Fabric, NeoForge |
| 1.20.1 | Fabric, Forge |

## Building

Needs JDK 25 for Gradle (other JDKs are downloaded as needed).

```
./gradlew dist          # all jars into dist/
./gradlew :26.4.1-fabric:runClient
```
