
# Activitat 06: Espera wait

## Preguntes teòriques

### 1. Per què s’atura l’execució al cap d’un temps?

L'execució s'atura perquè totes les places estan ocupades
i els fils es queden esperant amb wait().

Si tots els assistents estan esperant, ningú pot cancel·lar
una reserva ni executar notifyAll(). Per tant, el programa
es queda bloquejat.

### 2. Què passaria si canviem les probabilitats?

#### Cas 1: 70% reserves i 30% cancel·lacions

Codi modificat:

```java
if (Math.random() < 0.7) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

Fragment de la sortida obtinguda:

```text
Assistent-0 ha fet una reserva. Places disponibles: 4
Assistent-6 ha fet una reserva. Places disponibles: 3
Assistent-5 ha fet una reserva. Places disponibles: 2
Assistent-2 ha fet una reserva. Places disponibles: 1
Assistent-3 ha fet una reserva. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
```

Amb una probabilitat del 70% de fer reserves, les places
disponibles s'esgoten més ràpidament i el programa es pot
bloquejar abans.

#### Cas 2: 30% reserves i 70% cancel·lacions

Codi modificat:

```java
if (Math.random() < 0.3) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

Fragment de la sortida obtinguda:

```text
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-1 ha fet una reserva. Places disponibles: 4
Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-9 ha fet una reserva. Places disponibles: 3
Assistent-7 ha fet una reserva. Places disponibles: 2
Assistent-8 ha fet una reserva. Places disponibles: 1
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-8 ha cancel·lat una reserva. Places disponibles: 2
Assistent-1 ha cancel·lat una reserva. Places disponibles: 3
Assistent-8 ha fet una reserva. Places disponibles: 2
Assistent-7 ha cancel·lat una reserva. Places disponibles: 3
Assistent-3 ha fet una reserva. Places disponibles: 2
Assistent-9 ha fet una reserva. Places disponibles: 1
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-7 ha fet una reserva. Places disponibles: 0
Assistent-3 ha cancel·lat una reserva. Places disponibles: 1
Assistent-5 ha fet una reserva. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 ha cancel·lat una reserva. Places disponibles: 1
Assistent-4 ha fet una reserva. Places disponibles: 0
Assistent-9 ha cancel·lat una reserva. Places disponibles: 1
Assistent-7 ha fet una reserva. Places disponibles: 0
Assistent-5 ha cancel·lat una reserva. Places disponibles: 1
Assistent-2 ha fet una reserva. Places disponibles: 0
Assistent-4 ha cancel·lat una reserva. Places disponibles: 1
Assistent-0 ha fet una reserva. Places disponibles: 0
Assistent-2 ha cancel·lat una reserva. Places disponibles: 1
Assistent-3 ha fet una reserva. Places disponibles: 0
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-3 ha cancel·lat una reserva. Places disponibles: 1
Assistent-6 ha fet una reserva. Places disponibles: 0
Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 ha cancel·lat una reserva. Places disponibles: 1
Assistent-9 ha fet una reserva. Places disponibles: 0
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 ha cancel·lat una reserva. Places disponibles: 1
Assistent-8 ha fet una reserva. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-9 ha cancel·lat una reserva. Places disponibles: 1
Assistent-7 ha fet una reserva. Places disponibles: 0
Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-7 ha cancel·lat una reserva. Places disponibles: 1
Assistent-1 ha fet una reserva. Places disponibles: 0
Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-7 ha cancel·lat una reserva. Places disponibles: 1
Assistent-0 ha fet una reserva. Places disponibles: 0
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 ha cancel·lat una reserva. Places disponibles: 1
Assistent-8 ha fet una reserva. Places disponibles: 0
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
```

Amb una probabilitat del 70% de cancel·lar reserves,
s'alliberen places més freqüentment. El programa funciona
durant més temps, però també es pot bloquejar.

### 3. Per què creus que fa falta la llista i no valdria només amb una variable sencera de reserves?

La llista és necessària per saber quins assistents tenen
una reserva.

Amb una variable sencera només podem saber el nombre de
reserves, però no podem saber quin assistent té una reserva
ni comprovar si pot cancel·lar-la.
