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

## Qué se pide

1. **Diseña** las pruebas por escrito con la plantilla: casos normales, valores límite y casos de error.
2. **Programa los tests** con JUnit 5, siguiendo el formato AAA. El código de las clases ya está dado: no lo modifiques.
3. Pon `@DisplayName` en cada test y una **descripción** en cada assert.
4. **Ejecuta con cobertura** y revisa qué líneas y ramas quedan sin probar.

## Código dado

Las clases que hay que probar están en `src/main/java`.

## Solución

- `diseno.md`: diseño escrito de las pruebas.
- `src/test/java`: tests.

Intenta escribir tus pruebas antes de mirarla. Para ejecutar las pruebas (JDK 17 o superior):

```bash
mvn test
```
