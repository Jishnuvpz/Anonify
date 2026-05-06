# Anonify

A lightweight, modern Paper plugin for Minecraft 1.21+ that brings true stealth to your server by sanitizing death messages. When a player or their pet is killed by someone with an Invisibility effect, **Anonify** ensures the killer's identity is completely redacted in the public chat.

## Features

- **Stealth Kills**: If a killer is invisible, their name is obfuscated in the public death message, preventing players from easily identifying who killed them.
- **Victim Obfuscation**: Optionally, you can also hide the name of the victim if they are invisible when they die.
- **Pet Support**: Fully supports `TameableDeathMessageEvent`, ensuring that when a player's pet (wolf, cat, parrot, etc.) is killed by an invisible player, the killer's identity remains hidden.
- **Anti-Metadata Leak**: Completely strips vanilla hover and click events from the death message, guaranteeing that players cannot bypass the obfuscation by hovering over the name to see their UUID.
- **Modern API**: Built with Paper 1.21 API and the Adventure text component library for maximum performance and compatibility.

## Requirements

- **Server**: PaperMC 1.21+ (or forks like Purpur)
- **Java**: Java 21 or newer

## Installation

1. Download the latest `Anonify.jar` from your build directory.
2. Place the jar file into your server's `plugins/` folder.
3. Restart your server.
4. (Optional) Configure the plugin in `plugins/Anonify/config.yml`.

## Configuration

When you first run the plugin, it will generate a `config.yml` file.

```yaml
# ----------------------------------------------------
# Anonify Configuration
# ----------------------------------------------------

# Should the plugin hide the name of the victim if the VICTIM is invisible when they die?
# If false, only the invisible killer's name is hidden.
# If true, both invisible killers AND invisible victims will have their names obfuscated.
hide-invisible-victims: false
```

## How It Works

**Anonify** listens to both `PlayerDeathEvent` and `TameableDeathMessageEvent` at the `HIGHEST` priority. 
It analyzes the vanilla death message to identify if an invisible player was involved. 
If an obfuscation condition is met (an invisible killer, or optionally an invisible victim), Anonify rebuilds the death message.

The specific names are replaced with a white, heavily obfuscated text component (the "Magic" format `&k`), maintaining the narrative of the original death message (e.g., "Player was blown up by ???") while stripping away all interactable components (like UUID hover text).

## Compiling from Source

To build this project yourself, you will need [Maven](https://maven.apache.org/).

1. Clone the repository.
2. Open a terminal in the project root.
3. Run the following command:
   ```bash
   mvn clean package
   ```
4. The compiled jar will be located in the `target/` directory as `Anonify.jar`.

## Credits

- **Developed By**: Exenos Studio
- **Developer**: Jishnu

## License

This project is open source and available for modification. Feel free to fork and adapt it to your server's needs!
