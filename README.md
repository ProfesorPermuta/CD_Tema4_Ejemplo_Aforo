# Tema 4 · Aforo de una sala

## Enunciado

```mermaid
classDiagram
    class Sala {
        -capacidad: int
        -ocupacion: int
        +Sala(capacidad: int, ocupacion: int)
        +getOcupacion(): int
        +entrar(personas: int): boolean
        +salir(personas: int): void
    }
```

- `entrar`: si el grupo cabe, suma las personas y devuelve `true`. Si no cabe, devuelve `false` y no cambia nada.
- `salir`: resta las personas. Si salen más de las que hay, lanza `IllegalStateException`.
- En ambos, un número de personas menor o igual que 0 lanza `IllegalArgumentException`.

## Qué se pide:

1. **Diseña** las pruebas por escrito con la plantilla: casos normales, valores límite y casos de error.
2. **Programa** la clase y sus tests con JUnit 5, siguiendo el formato AAA.
3. Pon `@DisplayName` en cada test y una **descripción** en cada assert.
4. **Ejecuta con cobertura** y revisa qué líneas y ramas quedan sin probar.

## Solución

- `diseno.md`: diseño escrito de las pruebas.
- `src/`: código y tests.

Intenta resolverlo antes de mirarla. Para ejecutar las pruebas (JDK 17 o superior):

```bash
mvn test
```
