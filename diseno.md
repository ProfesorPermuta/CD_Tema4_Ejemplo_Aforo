# Diseño de las pruebas: 02-aforo

**P01**: entrar - Caso normal - Dejar entrar habiendo sitio

**Valores Entrada:**
- Parametros entrada: `personas = 5`
- Estado inicial: `ocupacion = 10` (capacidad 50)

**Valores salida**
- Retorno esperado: `true`
- Estado final: `ocupacion = 15`
- Excepción lanzada: ninguna

---

**P02**: entrar - Valor límite - Permitir llenar la sala justo

**Valores Entrada:**
- Parametros entrada: `personas = 10`
- Estado inicial: `ocupacion = 40` (capacidad 50)

**Valores salida**
- Retorno esperado: `true`
- Estado final: `ocupacion = 50`
- Excepción lanzada: ninguna

---

**P03**: entrar - Valor límite - Rechazar una persona más que el aforo

**Valores Entrada:**
- Parametros entrada: `personas = 11`
- Estado inicial: `ocupacion = 40` (capacidad 50)

**Valores salida**
- Retorno esperado: `false`
- Estado final: `ocupacion = 40`
- Excepción lanzada: ninguna

---

**P04**: entrar - Valor límite - Rechazar un grupo de cero personas

**Valores Entrada:**
- Parametros entrada: `personas = 0`
- Estado inicial: `ocupacion = 10` (capacidad 50)

**Valores salida**
- Retorno esperado: ninguno (se lanza una excepción)
- Estado final: `ocupacion = 10`
- Excepción lanzada: `IllegalArgumentException`

---

**P05**: salir - Caso normal - Descontar las personas que salen

**Valores Entrada:**
- Parametros entrada: `personas = 5`
- Estado inicial: `ocupacion = 20` (capacidad 50)

**Valores salida**
- Retorno esperado: ninguno (el método es `void`)
- Estado final: `ocupacion = 15`
- Excepción lanzada: ninguna

---

**P06**: salir - Valor límite - Permitir que salgan todas

**Valores Entrada:**
- Parametros entrada: `personas = 20`
- Estado inicial: `ocupacion = 20` (capacidad 50)

**Valores salida**
- Retorno esperado: ninguno (el método es `void`)
- Estado final: `ocupacion = 0`
- Excepción lanzada: ninguna

---

**P07**: salir - Valor límite - Rechazar que salga una persona más de las que hay

**Valores Entrada:**
- Parametros entrada: `personas = 21`
- Estado inicial: `ocupacion = 20` (capacidad 50)

**Valores salida**
- Retorno esperado: ninguno (se lanza una excepción)
- Estado final: `ocupacion = 20`
- Excepción lanzada: `IllegalStateException`

---

**P08**: salir - Caso de error - Rechazar un número negativo de personas

**Valores Entrada:**
- Parametros entrada: `personas = -3`
- Estado inicial: `ocupacion = 20` (capacidad 50)

**Valores salida**
- Retorno esperado: ninguno (se lanza una excepción)
- Estado final: `ocupacion = 20`
- Excepción lanzada: `IllegalArgumentException`
