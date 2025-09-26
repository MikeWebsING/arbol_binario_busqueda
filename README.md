# 🌳 Implementación de Árbol Binario de Búsqueda (BST)

## Objetivo del Proyecto
El objetivo principal de este proyecto es demostrar la implementación de un **Árbol Binario de Búsqueda (Binary Search Tree - BST)**. Se busca ilustrar cómo esta estructura de datos jerárquica permite el almacenamiento ordenado de elementos, facilitando operaciones eficientes de búsqueda, inserción y eliminación.

## Descripción General
Este programa de consola simula un sistema de gestión de herramientas donde los datos se organizan en un árbol binario de búsqueda. Cada nodo del árbol representa una herramienta y se inserta de manera que el árbol se mantiene ordenado (los nodos a la izquierda de un nodo padre tienen un código menor, y los de la derecha tienen un código mayor). Las operaciones disponibles incluyen:
- **Agregar Herramienta (Insertar Nodo):** Inserta una nueva herramienta en la posición correcta del árbol para mantener el orden.
- **Buscar Herramienta (Buscar Nodo):** Localiza una herramienta específica en el árbol basándose en su código, aprovechando la propiedad de ordenación del BST para una búsqueda eficiente.
- **Eliminar Herramienta (Eliminar Nodo):** Remueve una herramienta del árbol, manejando los diferentes casos de eliminación (nodo hoja, nodo con un hijo, nodo con dos hijos) para preservar la estructura del BST.
- **Recorridos del Árbol:**
    - **InOrden:** Recorre el árbol de forma que los elementos se visitan en orden ascendente de sus códigos.
    - **PreOrden:** Recorre el árbol visitando primero la raíz, luego el subárbol izquierdo y finalmente el subárbol derecho.
    - **PostOrden:** Recorre el árbol visitando primero los subárboles izquierdo y derecho, y finalmente la raíz.

Este proyecto es un ejemplo fundamental de cómo los árboles binarios de búsqueda son utilizados para organizar y gestionar datos de manera eficiente, especialmente en escenarios donde la búsqueda rápida es crucial.

## Estructura de Datos Principal
- **Árbol Binario de Búsqueda (BST):** Una estructura de datos jerárquica donde cada nodo tiene como máximo dos hijos (izquierdo y derecho). Los valores en el subárbol izquierdo de un nodo son menores que el valor del nodo, y los valores en el subárbol derecho son mayores. Esto permite búsquedas, inserciones y eliminaciones con una complejidad logarítmica en el caso promedio.

## Tecnologías Utilizadas
- **Lenguaje de Programación:** Java
- **Entorno de Desarrollo:** NetBeans

## Instrucciones Básicas para Ejecutar el Proyecto
1.  Abre el proyecto en NetBeans.
2.  Compila el proyecto.
3.  Ejecuta la clase `Main.java` (que contiene el método `main`).
4.  Sigue las opciones del menú en la consola para interactuar con la implementación del árbol binario de búsqueda.