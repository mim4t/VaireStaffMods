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
