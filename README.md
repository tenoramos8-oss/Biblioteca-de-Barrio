# Biblioteca-de-Barrio
Proyecto integrador : sistema para biblioteca de barrio 
 Biblioteca de Barrio

*Integrante:* (Ramos,Lucas)

## Descripción del negocio
La biblioteca de barrio presta libros a los vecinos. Actualmente llevan todo anotado en un cuaderno, lo que hace lento buscar libros, saber si están disponibles y registrar préstamos.

##  Problema que resuelve
- Buscar un libro rápido por código
- Registrar préstamos y devoluciones
- No repetir códigos al cargar libros
- Ver el catálogo en distinto orden

##  Tema elegido
*Clase 7 — Mapas*
Usamos:
- *HashMap* → búsqueda rápida por código
- *LinkedHashMap* → mantiene orden de ingreso
- *TreeMap* → ordena alfabéticamente por título

##  Análisis del sistema

### Actor principal
- *Bibliotecario:* usa el sistema para gestionar el catálogo y los préstamos

### Casos de uso
1. *Agregar libro:* ingresa código, título, autor y género. El sistema verifica que el código no exista.
2. *Buscar libro:* ingresa un código y el sistema devuelve los datos del libro.
3. *Prestar libro:* cambia el estado del libro a "no disponible".
4. *Devolver libro:* cambia el estado del libro a "disponible".
5. *Listar por ingreso:* muestra todos los libros en el orden en que fueron cargados.
6. *Listar ordenado por título:* muestra el catálogo ordenado alfabéticamente.
7.
