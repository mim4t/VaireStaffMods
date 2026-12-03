# VaireStaffMods

A simple Bukkit/Spigot plugin made to allow using staff mods for Vaire Client

## Requirements

- Spigot 1.7.x–1.8.x
- Vaire Client 

## Installation

1. Build with `mvn clean package`
2. Put the generated JAR from `target/` into the server's `plugins/` directory
3. Restart the server and configure `plugins/VaireStaffMods/config.yml`

## Commands

#### Command Aliases: vaire, vairemods, staffmods

NOTE: You have to enable the staff mods first as they are not enabled automatically the first time.

> SubCommands

> check &lt;player&gt; - See a list of mods that a player currently has enabled

> enable &lt;mod&gt; - Enable a staff mod, sending the packet to yourself

> disable &lt;mod&gt; - Enable a staff mod, sending the packet to yourself

> forceenable &lt;player&gt; &lt;mod&gt; - Enable a staff mod for someone else, sending the packet to them

> forcedisable &lt;player&gt; &lt;mod&gt; - Enable a staff mod for someone else, sending the packet to them

## Permissions

#### The default permissions are:
- vaire.auto - If a player has this permission, they will enable all mods they have permission for, on login.
- vaire.check - Permission to use the **check** command
- vaire.toggle - Permission to use the **enable** and **disable** commands
- vaire.force - Permission to use the **forceenable** and **forcedisable** commands
- vaire.notify - Users with this permission will be sent a message whenever a player enables / disables a mod
- vaire.command - Required to use any plugin commands
- vaire.mod.&lt;mod&gt; -  Permission to enable each specific mod or force another player to

## Screenshots

#### Mod Menu
<img width="895" height="705" alt="image" src="https://github.com/user-attachments/assets/99c60540-00b7-4fc7-b6fc-f1feb0121d49" />

#### Xray
<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/dc367e3c-3de1-402e-8df5-de3ac1e17ba7" />

#### Nametags (allows you to see names through blocks)
<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/239fc3cd-9269-4b71-b7b7-c17ec08a024c" />

#### Noclip (I don't really have a good screenshot of this)
<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/aedd26a7-0674-4468-865d-90e7c04bab94" />

#### Bunnyhop 
<img width="1920" height="1080" alt="2026-12-03_23 43 08" src="https://github.com/user-attachments/assets/0abcdf46-92c7-4a30-8692-5d00c2f3a8a2" />


