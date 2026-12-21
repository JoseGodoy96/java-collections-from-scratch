# colecciones

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Maven](https://img.shields.io/badge/build-Maven-blue?logo=apachemaven)
![JUnit 5](https://img.shields.io/badge/tests-JUnit%205-green?logo=junit5)

Una biblioteca de colecciones genéricas escrita desde cero en Java, sin usar
`java.util` por dentro. Es mi versión en Java de la *libft* de 42: en lugar de
reimplementar `strlen` o `memmove`, reimplemento las estructuras de datos de la
biblioteca estándar para entender cómo funcionan por dentro.

El enunciado completo está en [`docs/es.subject.pdf`](docs/es.subject.pdf).

## Qué incluye

### `MyArrayList<E>`: lista dinámica genérica

Una lista respaldada por un array que crece automáticamente, equivalente a
`java.util.ArrayList`. 35 métodos en dos partes:

| Parte | Métodos |
|-------|---------|
| **Básico** | constructores, `size`, `isEmpty`, `get`, `set`, `add`, `add(index)`, `remove(index)`, `remove(Object)`, `indexOf`, `contains`, `clear`, `iterator`, `toString`, `equals`, `hashCode` |
| **Avanzado** | constructor de copia, `of`, `capacity`, `ensureCapacity`, `trimToSize`, `addAll`, `addAll(index)`, `lastIndexOf`, `toArray`, `subList`, `reverse`, `swap`, `sort`, `removeIf`, `replaceAll`, `map`, `filter`, `reduce` |

### Bonus

- Iterador *fail-fast* que lanza `ConcurrentModificationException`, e `Iterator.remove()`.
- `MyStack<E>`: pila LIFO construida por composición sobre `MyArrayList`.

## Ejemplo

```java
MyArrayList<String> palabras = MyArrayList.of("java", "c", "rust", "go");

palabras.sort(Comparator.comparing(String::length));
// [c, go, java, rust]

int letras = palabras
        .filter(p -> p.length() > 1)
        .map(String::length)
        .reduce(0, Integer::sum);
// 10

for (String p : palabras) {
    System.out.println(p);
}
```

## Cómo ejecutarlo

Requisitos: **Java 21+** y **Maven**.

```bash
git clone https://github.com/JoseGodoy96/colecciones.git
cd colecciones

mvn test                                           # partes obligatorias (90 tests)
mvn test -Dgroups=bonus -DexcludedGroups=ninguno   # bonus (14 tests)
```

## Decisiones de diseño

- **Array de `Object` y cast a `E`.** Java no permite `new E[n]` por el
  *type erasure* de los genéricos, así que el array interno es `Object[]` y el
  cast se hace al leer, con un `@SuppressWarnings("unchecked")` lo más
  localizado posible.
- **Crecimiento geométrico.** El array duplica su capacidad al llenarse, lo que
  da un coste amortizado O(1) por `add`.
- **Sin fugas de memoria.** Las casillas liberadas se ponen a `null` para que
  el *garbage collector* pueda recoger esos objetos.
- **Comodines `? extends` / `? super` (PECS)** en `addAll`, `sort`, `map`,
  `removeIf`..., para que las firmas acepten subtipos y supertipos igual que
  la API estándar.
- **Ordenación estable** implementada a mano, sin `Arrays.sort`.
- **`removeIf` en O(n)** con dos índices (lectura y escritura) en vez de borrar
  uno a uno.
- **`MyStack` usa composición, no herencia**, para no exponer operaciones que
  romperían la pila (el error de diseño de `java.util.Stack`).

## Tests

104 tests con JUnit 5, agrupados por funcionalidad. Incluyen pruebas
aleatorias que ejecutan miles de operaciones y comparan el resultado con
`java.util.ArrayList`.

| Clase | Tests | Cubre |
|-------|-------|-------|
| `Parte1Test` | 37 | Operaciones básicas, límites, iterador, `equals`/`hashCode` |
| `Parte2Test` | 53 | Copia, capacidad, `addAll`, ordenación, programación funcional |
| `BonusTest` | 14 | Iterador *fail-fast*, `Iterator.remove`, `MyStack` |

## Lo que he aprendido

- Genéricos, *type erasure* y comodines (PECS)
- Interfaces `Iterable`, `Iterator`, `Comparator` e interfaces funcionales
- Lambdas y referencias a métodos
- El contrato entre `equals` y `hashCode`
- Excepciones *unchecked* y cuándo lanzar cada una
- Clases internas frente a clases anidadas estáticas
- Coste amortizado y complejidad de las operaciones
- Composición frente a herencia
- Maven y testing con JUnit 5

## Próximos pasos

- [ ] `MyLinkedList<E>`
- [ ] `MyHashMap<K, V>`
- [ ] `MyTreeMap<K, V>`
- [ ] Implementar las interfaces `java.util.List` y `java.util.Map`
