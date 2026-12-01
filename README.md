<div align="center">

[![Cat Miner typing banner](https://readme-svg-typing-generator.vercel.app/api?lines=CAT+MINER;Animated+2D+Mining+Avatars&animation=typing&color=D93D37&background=00000000&size=30&duration=3000&pause=800&center=true&vCenter=true&width=720&height=90&repeat=true)](https://github.com/)

[![Minecraft](https://img.shields.io/badge/Minecraft-26.3-62A83A?style=for-the-badge&logo=minecraft&logoColor=white)](https://www.minecraft.net/)
[![Fabric](https://img.shields.io/badge/Fabric-Loader-DBD0B4?style=for-the-badge&logo=fabric&logoColor=2A2A2A)](https://fabricmc.net/)
[![Java](https://img.shields.io/badge/Java-25-E76F00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/25/)
[![License](https://img.shields.io/badge/License-CC0--1.0-5C6AC4?style=for-the-badge)](LICENSE)

**Turn your Minecraft avatar into a looping 2D cat whenever you mine.**

</div>

![Wave divider](https://readme-svg-wave-divider-generator.vercel.app/wave?type=smooth&width=1200&height=70&amplitude=20&frequency=2&layers=3&color_top=000000&color_bottom=D93D37&opacity=1&gradient=true&flip=true)

Cat Miner is a Minecraft: Java Edition Fabric mod that replaces a mining player's third-person avatar with an animated cat. It selects a front-facing or back-facing sprite based on the viewer's position and restores the normal avatar when mining stops.

## Preview

<table>
  <tr>
    <td align="center">
      <img src="cat_front.gif" alt="Front-facing cat mining animation" width="299">
      <br>
      <strong>Front View</strong>
    </td>
    <td align="center">
      <img src="cat_back.gif" alt="Back-facing cat mining animation" width="299">
      <br>
      <strong>Back View</strong>
    </td>
  </tr>
</table>

## Features

- **Animated 2D disguise** while the player mines
- **Front and back cat sprites** selected for each viewer
- **Continuous looping** during a mining session
- **Instant restoration** of the normal avatar when mining stops
- **Multiplayer synchronization** for every participating player
- **Independent mining states** for separate players

## How It Works

1. Aim at a block.
2. Hold the mine button.
3. Your avatar becomes the matching cat animation.
4. Release the mine button or stop targeting the block.
5. Your normal avatar is restored.

## Requirements

| Dependency | Minimum Version |
| --- | --- |
| Minecraft | 26.3 |
| Fabric Loader | 0.20.1 |
| Fabric API | 0.168.0+26.3 |
| Java | 25 |

## Installation

### Singleplayer

1. Install [Fabric Loader](https://fabricmc.net/use/installer/) for Minecraft 26.3.
2. Download the Cat Miner JAR.
3. Place the JAR in your `.minecraft/mods` folder.
4. Launch Minecraft with Fabric.

### Multiplayer

> [!IMPORTANT]
> Install the mod on the server and on every client that should display or participate in the disguise. Clients without Cat Miner cannot receive or display the synchronized mining state.

For the complete multiplayer experience:

- Install Cat Miner on the server.
- Install Cat Miner on every participating client.
- Keep all installations on the matching Minecraft and Fabric API versions.

## Compatibility

Cat Miner targets Minecraft 26.3 with Java 25 and Fabric Loader 0.20.1 or newer. The mod is server-synchronized and client-rendered, so mismatched or missing installations may prevent the disguise from appearing.

## License

This project is licensed under **CC0-1.0**. You may use, modify, and distribute the project subject to the terms in [LICENSE](LICENSE).

<div align="center">

![Footer wave](https://readme-svg-wave-divider-generator.vercel.app/wave?type=sine&width=1200&height=60&amplitude=18&frequency=2&layers=2&color_top=D93D37&color_bottom=1A1A1A&opacity=1&gradient=true&flip=true)

<sub>README visuals powered by <a href="https://github.com/readme-SVG">Readme SVG Toolkit</a></sub>

</div>
