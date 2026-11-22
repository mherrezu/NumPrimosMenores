# 🔢 NumPrimosMenores

- App Android en Kotlin que muestra todos los números primos menores que un número introducido por el usuario.
- Ejercicio 2 de la **Unidad 1 (Introducción a Android)** del módulo *Programación Multimedia y Dispositivos Móviles* (PMDM), 2.º DAM.

<img width="367" height="745" alt="Prueba-100" src="https://github.com/user-attachments/assets/9c58667a-6d01-43ec-873a-0963108caee3" />


---

## 📖 Descripción

El usuario escribe un número entero positivo, pulsa un botón y la app le muestra cuántos números primos hay por debajo de ese número y cuáles son.

Antes de calcular, la app comprueba que el dato es correcto. Si no lo es, muestra un mensaje explicando el problema. En ningún caso la app se cierra.

## 🌟 Características

- Pantalla sencilla con la mascota de Android como imagen
- Validación del dato antes de hacer ningún cálculo
- Mensajes de error claros y distintos para cada caso
- Resultado desplazable, para listas con cientos de primos
- Algoritmo que solo prueba divisores impares hasta la raíz cuadrada

## 🧰 Tecnologías utilizadas
| | |
| --- | --- |
| Lenguaje | Kotlin |
| IDE | Android Studio Quail 4 \| 2026.1.4 Patch 1 |
| Diseño | XML con `LinearLayoutCompat` vertical y `ScrollView` |
| SDK de compilación | API 37 (Android 17) |
| SDK mínimo | API 24 (Android 7.0) |

## 🧩 Componentes de la interfaz

De arriba abajo, la pantalla contiene:

| # | Componente | id | Para qué sirve |
| --- | --- | --- | --- |
| 1 | `TextView` | — | Título de la app |
| 2 | `ImageView` | `imgAndroid` | Imagen de la mascota de Android pensando |
| 3 | `EditText` | `txtNumero` | Cuadro donde el usuario escribe el número |
| 4 | `Button` | `btnGenerar` | Lanza el cálculo |
| 5 | `TextView` dentro de un `ScrollView` | `lblResultado` | Muestra el resultado o el mensaje de error |

## ⚙️ Funcionalidades

### Cálculo de los primos menores

Al pulsar **Calcular primos**, la app:

1. Lee el texto del cuadro y le quita los espacios sobrantes.
2. Comprueba que es un entero positivo dentro del límite.
3. Busca todos los primos desde 2 hasta el número anterior al introducido.
4. Muestra cuántos hay y la lista separada por comas.

### 🚨 Control de errores

| Situación | Qué hace la app |
| --- | --- |
| Cuadro vacío | Pide que se introduzca un número |
| Texto o decimales (`hola`, `7.5`) | Avisa de que no es un número entero válido |
| Cero o negativo | Avisa de que debe ser positivo |

## 🧠 Cómo se calculan los primos

El trabajo se reparte en dos funciones:

- **`extraerPrimos(limite)`** recorre los números desde 2 hasta `limite - 1` y guarda los primos en una lista.
- **`esPrimo(numero)`** decide si un número es primo con dos atajos:
  - **Descarta los pares** (excepto el 2) y después prueba solo divisores impares: 3, 5, 7…
  - **Se detiene en la raíz cuadrada.** Los divisores van por parejas (en 36: 2 × 18, 3 × 12, 4 × 9, 6 × 6). Si un número tuviera un divisor mayor que su raíz, también tendría su pareja menor, y ya se habría encontrado.

Con estos dos atajos, para comprobar el 9 973 basta con 49 divisiones en lugar de casi 10 000.

## 🗂️ Estructura del proyecto

Solo se muestran los archivos modificados respecto a la plantilla *Empty Views Activity*:

```
NumPrimosMenores/
├── README.md
├── capturas/                         → imágenes de este README
└── app/src/main/
    ├── AndroidManifest.xml
    ├── java/com/example/numprimosmenores/
    │   └── MainActivity.kt           → validación y cálculo
    └── res/
        ├── drawable/
        │   └── android_pensando.png
        ├── layout/
        │   └── activity_main.xml     → diseño de la pantalla
        └── values/
            └── strings.xml           → textos de la interfaz
```

## 🎮 Uso de la aplicación

1. Abre la app.
2. Escribe un número entero positivo, como máximo 100 000.
3. Pulsa **Calcular primos**.
4. Lee el resultado y desliza hacia abajo si la lista es larga.

### 💡 Ejemplo

```
Entrada:  30
Salida:   Los 10 números primos menores que 30 son: 2, 3, 5, 7, 11, 13, 17, 19, 23, 29
```
<img width="368" height="740" alt="Prueba-30" src="https://github.com/user-attachments/assets/34ed2de7-f164-41ac-a6a9-fd3b723b3425" />


## 🛠️ Instalación y ejecución

### 📋 Requisitos previos

- Android Studio Quail 4 o posterior (incluye su propio JDK)
- Android SDK Platform API 37
- Un emulador o un móvil con Android 7.0 o superior y la depuración USB activada

### 🪜 Pasos

1. Clona el repositorio:
   ```bash
   git clone https://github.com/mherrezu/NumPrimosMenores.git
   ```
2. Ábrelo en Android Studio con *File → Open*.
3. Espera a que termine la sincronización de Gradle.
4. Elige un emulador o el móvil conectado y pulsa **Run**.

Se ha probado en un emulador **Pixel 6 (API 35)** y en un móvil **LG Q60 (Android 10)**.



## 📄 Licencia

Proyecto con fines educativos, realizado como tarea del módulo PMDM. Sin licencia de uso comercial.

## 🙋‍♀️ Autora

**Maria Herrezuelo ** · 2.º DAM · PMDM, Unidad 1, Ejercicio 2
