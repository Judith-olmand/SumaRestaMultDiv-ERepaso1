# 📝 EJERCICIOS DE REPASO Y FUNDAMENTOS

## 1. Calculadora Aritmética Básica (Repaso 1)
Programa interactivo en Java que realiza las cuatro operaciones matemáticas fundamentales con control de excepciones y validación de datos.

### 🚀 Funcionalidades
* **Operaciones Básicas:** Calcula la suma, resta y multiplicación de dos números enteros.
* **División Segura:** Comprueba que el divisor no sea cero antes de realizar la operación para evitar errores en tiempo de ejecución.
* **Precisión Decimal:** Realiza un casting a `double` en la división para ofrecer un resultado con decimales exactos.
* **Control de Errores:** Captura entradas de texto inválidas asegurando que el usuario introduzca únicamente números enteros.

### 🛠️ Estructura técnica
* **`Scanner`**: Lectura de datos por consola de manera interactiva.
* **Estructura `try-catch`**: Captura la excepción `InputMismatchException` ante datos no enteros.
* **Estructura condicional `if-else`**: Salvaguarda matemática para impedir la división por cero.