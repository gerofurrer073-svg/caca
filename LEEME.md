# El Pibe - mod para Minecraft Java 1.12.2 (Forge)

**Estado:** este codigo todavia no se compilo ni se probo dentro del juego.

## Compilar en tu PC
1. Instalar JDK 8 (no sirven versiones mas nuevas).
2. Descargar el MDK de Forge 1.12.2 (14.23.5.2860) desde files.minecraftforge.net y descomprimirlo en una carpeta vacia.
3. Borrar su carpeta `src` y copiar encima `src`, `build.gradle`, `settings.gradle` y `gradle.properties` de este proyecto.
4. En esa carpeta: `gradlew build` (Windows) o `./gradlew build` (Linux/Mac).
5. El mod queda en `build/libs/elpibe-1.12.2-1.0.0.jar`. Copiarlo a `.minecraft/mods`.


## Compilar en GitHub (sin instalar nada)
Subir todo el contenido a un repositorio (incluida la carpeta oculta `.github`). En la pestana Actions,
al terminar "Compilar mod", descargar `elpibe-mod`.

## Uso
| Accion | Resultado |
|---|---|
| Huevo de El Pibe (pestana Miscelanea) sobre un bloque | Aparece |
| Clic derecho | Te sigue / vuelve a pasear |
| Agacharse + clic derecho | Se queda quieto |
| Clic derecho con comida (si esta herido) | Se cura |
| Etiqueta (name tag) | Cambia el nombre |

Comandos: `/give @p elpibe:spawn_pibe` y `/summon elpibe:pibe`.

Aparece solo, pocas veces, sobre pasto en llanuras, bosques y sabanas (como maximo uno cada 128 bloques).
Se ajusta en `config/elpibe.cfg` (`naturalSpawnWeight`, 0 lo desactiva).

## Personalizar
- Textura: `src/main/resources/assets/elpibe/textures/entity/pibe.png` (512x512).
- Sonidos: son voces sinteticas. Se pueden reemplazar los `.ogg` (mono) por grabaciones con el mismo nombre.
