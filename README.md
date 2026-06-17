# NoVillagerSpawn

Plugin Minecraft Paper/Spigot que bloqueia o spawn de aldeões (villagers) e remove os existentes do servidor.

## Funcionalidades

- Bloqueia completamente o spawn de novos aldeões
- Remove aldeões existentes ao carregar o plugin
- Remove aldeões ao carregar chunks
- Comando `/removevillagers` para remoção manual

## Comandos

| Comando | Descrição | Permissão |
|---------|-----------|-----------|
| `/removevillagers` | Remove todos os aldeões do servidor | `novillagerspawn.remove` |

## Permissões

| Permissão | Descrição | Padrão |
|-----------|-----------|--------|
| `novillagerspawn.remove` | Permite usar /removevillagers | op |

## Instalação

1. Baixe o jar mais recente na [seção de releases](https://github.com/ZHendersonZ/NoVillagerSpawnPlugin/releases)
2. Coloque o arquivo `.jar` na pasta `plugins/` do seu servidor
3. Reinicie o servidor

## Compilação

```bash
mvn clean package
```

O jar será gerado em `target/NoVillagerSpawn-1.0.0.jar`.

## Requisitos

- Java 21+
- Servidor Paper 1.21.x

Criado por ZHendersonZ
