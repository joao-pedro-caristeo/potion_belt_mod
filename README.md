# 🧪 Potion Belt

Um mod NeoForge para Minecraft 1.21.1 que adiciona **três cinturões alquímicos de progressão**, uma bancada alquímica avançada e um sistema sofisticado de armazenamento e consumo de poções. Compatível com **Curios API**.

---

## 📋 Requisitos

- **Minecraft**: Java Edition 1.21.1
- **NeoForge**: 21.1.235 ou mais recente (linha 21.1)
- **Java**: 21 ou superior
- **Curios API**: 9.5.1+1.21.1

⚠️ **Apenas 1.21.1 é suportado.** Licença: All Rights Reserved

---

## ✨ Características Principais

### 🎒 **Três Cinturões de Progressão**

O mod oferece uma progressão de cinturões, cada um com mais espaço para armazenar poções:

| Cinturão | Slots | Capacidade por Slot | Encontrado/Craftado |
|----------|-------|-------------------|------------------|
| **Alchemist's Belt** | 3 | 4 poções | Craftado |
| **Master Alchemist's Belt** | 4 | 8 poções | Craftado (requer Alchemist's Belt) |
| **Grandmaster Alchemist's Belt** | 5 | 16 poções | Craftado (requer Master Alchemist's Belt) |

### 🏗️ **Advanced Alchemy Bench**

Uma bancada especial para gerenciar as poções nos cinturões. Coloque um cinturão nela para editar e adicionar poções aos slots.

### ✨ **Encantamento Magic Gulp**

Aplicável em **armaduras de peito** (chest armor), aumenta a velocidade de consumo das poções:
- **Nível I**: -20% de tempo
- **Nível II**: -40% de tempo
- **Nível III**: -60% de tempo

Encontrado em estruturas como Strongholds, Bibliotecas de Aldeias, e Câmaras de Julgamento.

### ⌨️ **Teclas de Atalho Configuráveis**

Use as teclas padrão **Z, X, C, V, B** para beber poções rapidamente sem abrir inventário. Todas podem ser customizadas nas configurações de controle.

### 🎨 **HUD Configurável**

Mostra em tempo real:
- Cada slot do cinturão equipado
- Quantidade de poções em cada slot
- Tecla de atalho correspondente
- Status visual e animações

---

## 📖 Como Usar

### 1️⃣ **Craftando o Alchemist's Belt**

**Receita (Crafting Table):**
```
L S L
L G L
  L
```

**Materiais:**
- **L** = Couro (Leather) x5
- **S** = Barbante (String) x1
- **G** = Frasco de Vidro (Glass Bottle) x1

**Resultado:** 1x Alchemist's Belt (3 slots)

---

### 2️⃣ **Craftando o Master Alchemist's Belt**

**Receita (Crafting Table):**
```
I B I
P A P
I G I
```

**Materiais:**
- **I** = Lingote de Ferro (Iron Ingot) x4
- **B** = Pó de Blaze (Blaze Powder) x1
- **P** = Lingote de Cobre (Copper Ingot) x2
- **A** = Alchemist's Belt x1 ⭐ (do passo anterior)
- **G** = Frasco de Vidro (Glass Bottle) x1

**Resultado:** 1x Master Alchemist's Belt (4 slots)

---

### 3️⃣ **Craftando o Grandmaster Alchemist's Belt**

**Receita (Crafting Table):**
```
G S G
R M R
G B G
```

**Materiais:**
- **G** = Lingote de Ouro (Gold Ingot) x4
- **S** = Sucata de Netherite (Netherite Scrap) x1
- **R** = Vara de Blaze (Blaze Rod) x2
- **M** = Master Alchemist's Belt x1 ⭐ (do passo anterior)
- **B** = Frasco de Vidro (Glass Bottle) x1

**Resultado:** 1x Grandmaster Alchemist's Belt (5 slots)

---

### 4️⃣ **Craftando a Advanced Alchemy Bench**

**Receita (Crafting Table):**
```
C B C
S T S
S S S
```

**Materiais:**
- **C** = Lingote de Cobre (Copper Ingot) x2
- **B** = Suporte de Fermentação (Brewing Stand) x1
- **S** = Pedra (Stone) x6
- **T** = Mesa de Trabalho (Crafting Table) x1

**Resultado:** 1x Advanced Alchemy Bench (bloco)

---

### 🔧 **Como Usar os Cinturões**

1. **Equipar o Cinturão:**
   - Abra o inventário
   - Equipe o cinturão no slot de "belt" (do mod Curios)
   - O HUD aparecerá ao lado da hotbar

2. **Adicionar Poções:**
   - Coloque o cinturão na **Advanced Alchemy Bench**
   - Clique com botão direito
   - Adicione poções aos slots disponíveis
   - Feche e o cinturão será atualizado automaticamente

3. **Beber Poções:**
   - Pressione **Z, X, C, V ou B** (correspondente ao slot)
   - A poção será consumida imediatamente
   - Uma garrafa vazia será retornada (se houver espaço)
   - Cooldown padrão: configurable

---

### ⚡ **Usando o Magic Gulp**

1. **Encontrar o Livro de Encantamento:**
   - Procure em estruturas: Strongholds, Aldeias (Templos), Câmaras de Julgamento
   - Ou use criativo para adicionar `Magic Gulp` manualmente

2. **Encantar a Armadura:**
   - Leve o livro e a armadura de peito a uma **Bancada de Encantamentos**
   - Aplique o encantamento Magic Gulp (níveis I, II ou III)

3. **Efeito:**
   - Reduz o tempo de consumo das poções do cinturão equipado
   - Quanto maior o nível, mais rápido

---

## ⚙️ Configurações

### Common Config (`potionbelt-common.toml`)

- `duration_multiplier`: Multiplicador de duração das poções
- `activation_cooldown`: Tempo de espera entre consumos (em ticks)
- `enable_sprinting`: Permitir beber enquanto corre
- `combat_policy`: Política de combate (restrições)
- `magic_gulp_loot_chance`: Chance de encontrar Magic Gulp em estruturas

### Client Config (`potionbelt-client.toml`)

- `hud_visible`: Mostrar/ocultar HUD
- `hud_side`: Lado da tela (left/right)
- `hud_scale`: Tamanho do HUD
- `show_empty_slots`: Mostrar slots vazios
- `particle_count`: Quantidade de partículas

---

## 🎮 Controles Padrão

| Tecla | Slot | Função |
|-------|------|---------|
| **Z** | 1 | Beber poção do slot 1 |
| **X** | 2 | Beber poção do slot 2 |
| **C** | 3 | Beber poção do slot 3 |
| **V** | 4 | Beber poção do slot 4 |
| **B** | 5 | Beber poção do slot 5 |

Todas as teclas podem ser customizadas em **Configurações → Controles**.

---

## 🔌 Compatibilidade

### Mods Suportados

- **Curios API**: Obrigatório (slot de cinturão)
- **Poções Modded**: Qualquer poção com a tag `potionbelt:belt_potions`

### Poções Excluídas por Padrão

- Poções Splash
- Poções Lingering
- Leite
- Mel
- Comida
- Garrafas vazias

---

## 📋 Checklist de Progressão

- [ ] Coletar couro, barbante e frascos de vidro
- [ ] Craftar o **Alchemist's Belt** (3 slots)
- [ ] Coletar ferro, pó de blaze e cobre
- [ ] Craftar o **Master Alchemist's Belt** (4 slots)
- [ ] Coletar ouro, nether scrap e varas de blaze
- [ ] Craftar o **Grandmaster Alchemist's Belt** (5 slots)
- [ ] Craftar a **Advanced Alchemy Bench**
- [ ] Encontrar livros de **Magic Gulp** em estruturas
- [ ] Encantar armadura de peito com Magic Gulp
- [ ] Equipar cinturão no slot de Curios
- [ ] Adicionar poções à bancada
- [ ] Usar as teclas Z, X, C, V, B para beber rapidamente

---

## 🧪 Testes e Validação de Loot

### Validação Manual de Loot

Com cheats ativados, execute estes comandos para testar as tabelas de loot modificadas pelo Potion Belt. Os drops vanilla permanecem em todos os resultados.

```mcfunction
/loot give @s loot minecraft:chests/village/village_temple
/loot give @s loot minecraft:chests/stronghold_library
/loot give @s loot minecraft:chests/trial_chambers/reward
/loot give @s loot minecraft:chests/trial_chambers/reward_ominous
/loot give @s loot minecraft:chests/woodland_mansion
/loot give @s loot minecraft:chests/ancient_city
```

### Teste de Encantamento Magic Gulp

Para verificar a velocidade de consumo:

1. Equipe uma armadura de peito com **Magic Gulp**
2. Beba uma poção normal (32 ticks) do cinturão
3. Tempos esperados com multiplicador padrão:
   - Sem Magic Gulp: **32 ticks**
   - Magic Gulp I: **26 ticks** (-20%)
   - Magic Gulp II: **20 ticks** (-40%)
   - Magic Gulp III: **13 ticks** (-60%)

## Development

Set `JAVA_HOME` to JDK 21, then run:

```bash
./gradlew runClient
./gradlew runServer
./gradlew runData
./gradlew test
./gradlew build
```

The pixel-art GUI, belt icons, and alchemy-bench material textures are reproducible without third-party Python packages:

```bash
python3 tools/generate_visual_assets.py
```

The immutable `BeltContents` custom data component uses disk and network codecs and defensively copies every `ItemStack`. Capacity comes from `BeltTier`, never serialized data. `UseBeltPotionPayload` contains one byte (the requested index), while `BeltUseManager` owns server state and completion checks. `BeltFinder` is the only Curios inventory lookup boundary. Add a tier by extending `BeltTier`, registering an `AbstractPotionBeltItem`, adding Curios/mod tags, models, recipes, and translations.

Code is separated into `belt`, `block`, `menu`, `network`, `client`, `config`, and `registry` packages. Enchantments in 1.21.1 are data-driven and should not be registered as Java objects.

## Known limitations

This development snapshot does not yet include the belt body renderer, component-preserving upgrade serializer, or full GameTest suite. The current server timer preserves belt contents on cancellation/removal but does not render a temporary potion in the player's hand. These items must be completed before a production release.

## Credits

Developed for the Potion Belt project using NeoForge and Curios. Temporary pixel-art assets are original AI-assisted project assets.
