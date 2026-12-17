# Bottlerider

Mod NeoForge 1.21.1 (Java 21). Primeiro marco: duas garrafas colecionaveis, `rabbit_fullbottle` e `tank_fullbottle`.

## Como usar as garrafas
- **Botao direito (segurar):** chacoalha (som + animacao na mao). Apos ~1 s a garrafa fica `shaken`.
- **Botao esquerdo:** abre a tampa (so se ja chacoalhada). Nao cancela o ataque, entao quebrar blocos continua normal.
- **Shift + botao esquerdo** (ou clicar com a tampa aberta): fecha e reseta o estado (`shaken=false, open=false`).
- **Dual wield:** com uma garrafa em cada mao, as duas chacoalham e abrem juntas.

## Estrutura
- `registry/` itens, DataComponents, sons, aba criativa
- `item/` `FullBottleItem`, `FullBottleType` (adicione novos tipos aqui)
- `component/BottleState` estado `(shaken, open)` guardado no ItemStack
- `logic/FullBottleLogic` regras das duas maos (servidor e cliente)
- `network/` payload cliente->servidor do clique esquerdo
- `client/` propriedade de modelo `bottlerider:open`, animacao da mao, entrada

## Assets (placeholders originais)
- Modelos: `models/item/<tipo>_fullbottle{,_open,_2d,_2d_open,_3d,_3d_open}.json`
  (`separate_transforms`: 2D no inventario/chao, 3D nas maos; `overrides` trocam para a versao aberta).
- Sons: `sounds.json` aponta para eventos de som do vanilla. Para sons proprios, coloque `.ogg` em
  `assets/bottlerider/sounds/` e troque as entradas (`"name": "bottlerider:meu_som"`, sem `"type": "event"`).

## Rodar
```
./gradlew runClient
```
Requer JDK 21.
