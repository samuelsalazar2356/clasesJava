# Implementación de Clases Java

Proyecto de ejemplo para practicar en Java:
- Constructores (por defecto y parametrizado)
- Getters y setters
- `toString()`

## Estructura
- `src/Product.java`: Clase principal `Product`.
- `src/App.java`: Clase con `main` para demostrar el uso.

## Cómo compilar
Desde la carpeta raíz del proyecto:

```bash
javac -d out src\*.java
```

## Cómo ejecutar

```bash
java -cp out App
```

## Ejemplo de salida esperada

```text
Producto [ID: P1, Nombre: Laptop, Precio: 1200.0, Stock: 50]
Producto [ID: DEFAULT, Nombre: Sin nombre, Precio: 0.0, Stock: 0]
```

