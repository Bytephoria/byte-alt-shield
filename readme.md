> **Important:** ByteAltShield must be used **either on the proxy (Velocity)** *or* **on the backend server (Paper)** — **never both at the same time**.  
> Running it on both layers will cause duplicated checks and unexpected behavior.

# ByteAltShield

<p align="center">
  <a href="https://www.java.com/">
    <img src="https://img.shields.io/badge/Java-21+-blue" alt="Java"/>
  </a>
  <a href="https://velocitypowered.com/">
    <img src="https://img.shields.io/badge/Velocity-3.4.0+-orange" alt="Velocity"/>
  </a>
  <a href="https://papermc.io/">
    <img src="https://img.shields.io/badge/PaperMC-1.20%2B-green" alt="PaperMC"/>
  </a>
  <a href="license">
    <img src="https://img.shields.io/badge/License-MIT-yellow.svg" alt="License"/>
  </a>
  <a href="https://discord.com/invite/3K9yrZQRmS">
    <img src="https://img.shields.io/discord/1350369915521204276?label=Discord&color=7289DA&logo=discord&logoColor=white" alt="Discord"/>
  </a>
</p>

**ByteAltShield** is a lightweight, fast, and modular **alt-account prevention plugin** for **Velocity** and **PaperMC 1.20+**.  
Its purpose is to stop players from joining the same server or gamemode with multiple accounts simultaneously — effectively blocking boosting, stat manipulation, and multi-account abuse.

---

## Overview

ByteAltShield enforces a **connection limit per server**, not globally across the network.  
Players may join different servers with multiple accounts, but cannot join **the same protected server** with more than the allowed number of concurrent accounts.

This makes it ideal for:

- Competitive gamemodes
- Survival servers
- Practice / PvP
- Ranked or seasonal modes
- Any server where alt-account abuse is harmful

---

<p align="center">
  <a href="https://discord.com/invite/3K9yrZQRmS">
    <img src="https://imgur.com/DvyC4jL.png" width="600" alt="ByteAltShield preview">
  </a>
  <br/>
  <i>If you need help, join the Discord community.</i>
</p>

---

## Features

- Per-server alt-account limit (not global).
- Blocks simultaneous multi-account connections.
- Perfect for preventing boosting and unfair advantages.
- Fully compatible with **Velocity 3.4.0** and **PaperMC 1.20+**.
- Supports **MiniMessage** and **LegacyAmpersand** serializers.
- Bypass permission for trusted staff or special players.
- Simple and clean configuration.

---



## Permissions

| Permission                     | Description                                          |
|--------------------------------|------------------------------------------------------|
| `bytealtshield.feature.ignore` | Allows bypassing the alt-account connection limiter. |

---
# Installation
## Velocity
1. Download the ByteAltShield Velocity JAR.
2. Place it in your proxy’s plugins/ folder.
3. Start Velocity to generate the configuration.
4. Adjust the limit and allowed servers as needed.

## PaperMC
1. Download the ByteAltShield Paper JAR.
2. Move it into your plugins/ directory.
3. Start the server to create the config file.
4. Modify the limit and server list to match your setup.

---
## License
This project is released under the [MIT License](LICENSE), allowing free use, modification, and distribution.