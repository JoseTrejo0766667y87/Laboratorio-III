# Laboratorio III – Excepciones y Programación Orientada a Objetos en Java

**Estudiante:** José Carlos Trejo Cartagena
**Carné:** 0900-25-19324

## Descripción

Este repositorio contiene la resolución de los ejercicios del Laboratorio III,
organizados en tres niveles:

- **Nivel1_Fundamentos_Excepciones** — 25 ejercicios sobre manejo de excepciones
  (`try-catch-finally`, `throw`, excepciones personalizadas, validaciones).
- **Nivel2_POO_Basica** — 25 ejercicios de programación orientada a objetos básica
  (clases `Persona`, `Cuenta`, `Producto`, `Estudiante`, `Empleado`: encapsulamiento,
  constructores, getters/setters, validaciones).
- **Nivel3_POO** — 20 ejercicios de POO avanzada, divididos en:
  - `Herencia` (5 ejercicios)
  - `Polimorfismo` (5 ejercicios)
  - `Abstraccion` (5 ejercicios)
  - `Integracion` (5 ejercicios)

## Estructura

```
LaboratorioIII/
├── Nivel1_Fundamentos_Excepciones/
│   ├── Ejercicio01/Ejercicio01.java
│   ├── Ejercicio02/Ejercicio02.java
│   └── ... (25 carpetas)
├── Nivel2_POO_Basica/
│   ├── Ejercicio01/Ejercicio01.java
│   └── ... (25 carpetas)
└── Nivel3_POO/
    ├── Herencia/Ejercicio01..05/
    ├── Polimorfismo/Ejercicio01..05/
    ├── Abstraccion/Ejercicio01..05/
    └── Integracion/Ejercicio01..05/
```

Cada carpeta contiene un único archivo `.java` con un método `main` ejecutable
de forma independiente.

## Cómo compilar y ejecutar un ejercicio

Desde Git Bash, ubicado dentro de la carpeta del ejercicio:

```bash
javac Ejercicio01.java
java Ejercicio01
```

## Buenas prácticas aplicadas

- Nombres claros y descriptivos en variables, métodos y clases.
- Manejo adecuado de excepciones con mensajes explicativos.
- Encapsulamiento (atributos privados con getters/setters).
- Organización del proyecto por nivel y por ejercicio.
- Historial de commits descriptivo en Git.
