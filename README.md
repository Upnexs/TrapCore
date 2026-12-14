# TrapCore

A modular starting point for Minecraft plugin development.

## Technology
- Java 21
- Paper API 1.20.1
- Maven
- Intended for Paper and compatible Purpur servers

## Included
- Plugin lifecycle setup
- Basic `/trap` status command
- Permission declaration
- Maven project structure

## Build
```bash
mvn clean package
```
Copy the JAR from `target/` into your test server's `plugins/` folder and restart.

## Roadmap
- [ ] Configuration management
- [ ] Persistent trap data
- [ ] Economy integration
- [ ] PlaceholderAPI integration
- [ ] Automated tests

This is a starter project, not a finished production plugin. Test changes on a private server first.
