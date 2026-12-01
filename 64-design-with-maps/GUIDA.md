# Esercizio 64 – Design with maps (SocialNetworkUser)

## 1. Obiettivo

Costruire un piccolo modello di "social network": un utente può **seguire altri utenti** e organizzarli in
**gruppi (cerchie)** con nome, per esempio `"writers"` o `"colleagues"`. Per memorizzare i gruppi si usa una
**mappa** con tipi generici.

## 2. Struttura dell'esercizio

```
64-design-with-maps/
├── README.md                  # consegna originale (4 punti)
├── build.gradle.kts           # progetto Gradle, toolchain Java 25
└── src/main/java/it/unibo/collections/social/
    ├── api/
    │   ├── User.java                  # interfaccia di un utente generico         (solo da leggere)
    │   └── SocialNetworkUser.java     # interfaccia di un utente del social       (solo da leggere)
    ├── impl/
    │   ├── UserImpl.java              # implementazione completa di User          (solo da leggere)
    │   └── SocialNetworkUserImpl.java # implementazione PARZIALE                  (da completare)
    └── TestSocialNetworkUser.java     # "test" con main() e asserzioni manuali    (da completare)
```

### Come si relazionano i pezzi

- `User` definisce: `getFirstName`, `getLastName`, `getUsername`, `getAge`, `isAgeDefined`.
- `UserImpl implements User`: è già completa. Se l'età non è specificata vale `-1`, e `isAgeDefined()`
  restituisce `true` solo se `age > 0`. `equals`/`hashCode` sono `final` e confrontano nome, cognome,
  username ed età (e anche la classe esatta).
- `SocialNetworkUser<U extends User> extends User`: aggiunge i metodi legati ai gruppi:

  | Metodo | Contratto |
  |---|---|
  | `boolean addFollowedUser(String group, U user)` | Aggiunge `user` al gruppo `group`. Restituisce `true` se l'utente non era ancora presente, `false` altrimenti. |
  | `List<U> getFollowedUsers()` | Tutte le persone seguite, **a prescindere dal gruppo**. |
  | `Collection<U> getFollowedUsersInGroup(String groupName)` | Le persone seguite in quel gruppo. Se il gruppo non esiste restituisce una collezione **vuota**. |

- `SocialNetworkUserImpl<U extends User> extends UserImpl implements SocialNetworkUser<U>`: è la classe
  da completare. Eredita i dati anagrafici da `UserImpl` e ci aggiunge la mappa dei gruppi.
- `TestSocialNetworkUser`: crea gli utenti, li fa seguire tra loro e controlla i risultati.
  Va eseguito come programma (`main()` senza `String[] args`, stile Java 25) e **non** con JUnit.

## 3. Cosa devi fare (passi)

### Passo 1 – Leggere e capire `User` e `UserImpl`
Leggi i commenti dei metodi (corrisponde al punto 1 della consegna). Capisci in particolare come
funziona `isAgeDefined()` e il costruttore a 3 parametri di `UserImpl`.

### Passo 2 – Leggere e capire `SocialNetworkUser`
Leggi i commenti di ogni metodo (punto 2). Soffermati sul contratto del valore di ritorno di
`addFollowedUser` e su cosa restituire quando un gruppo non esiste.

### Passo 3 – Completare `SocialNetworkUserImpl` (punto 3)
Segui i commenti nella classe, in ordine:

1. **Campo**: serve una mappa che associ il **nome del gruppo** all'**insieme degli utenti** in quel gruppo
   (cioè una `Map` con chiave `String` e valore una collezione di `U`).
   Chiediti quale collezione sia più adatta come valore (si vuole evitare lo stesso utente due volte nello
   stesso gruppo?). Valuta anche di renderla `private final`.
2. **Costruttore a 4 parametri**: passa i dati a `super(...)` (oggi è `super(null, null, null, 0)`)
   e inizializza la mappa.
3. **Costruttore a 3 parametri** (età di default `-1`): può delegare all'altro costruttore con `this(...)`.
4. **`addFollowedUser`**:
   - se il gruppo non esiste ancora, va creato (nuova entry nella mappa con una collezione vuota);
   - aggiungi l'utente al gruppo;
   - restituisci il booleano come richiesto dal contratto dell'interfaccia
     (attenzione: oggi il metodo non ha nessun `return`, quindi **non compila**).
5. **`getFollowedUsersInGroup`**:
   - se il gruppo non esiste restituisci una collezione vuota (mai `null`);
   - **importante**: l'ultimo controllo del test aggiunge un utente alla collezione restituita e pretende
     che il profilo di Denzel **non cambi**. Quindi devi restituire una **copia** (copia difensiva)
     e non la collezione interna.
6. **`getFollowedUsers`**: costruisci una nuova `List<U>` che contenga gli utenti di **tutti** i gruppi.
   Decidi cosa fare se lo stesso utente compare in più gruppi (il test non lo verifica: scegli e sii coerente).

### Passo 4 – Completare `TestSocialNetworkUser` (punto 4)
Sostituisci i `null //TODO` creando gli oggetti indicati nei commenti:

| Variabile | Tipo | Dati |
|---|---|---|
| `kbacon` | `SocialNetworkUser<User>` | Kevin Bacon, `kbacon`, 56 |
| `dwashington` | `SocialNetworkUser<User>` | Denzel Washington, `dwashington`, 59 |
| `mgladwell` | `SocialNetworkUser<User>` | Malcom Gladwell, `mgladwell`, 51 |
| `ntaleb` | `SocialNetworkUser<User>` | Nicholas Taleb, `ntaleb`, 54 |
| `asmith` | `User` | Adam Smith, `asmith`, **senza età** (un normale `UserImpl`) |

Suggerimenti: gli utenti social si creano con `SocialNetworkUserImpl` specificando il tipo generico
(`User`); `asmith` si crea con `UserImpl` usando il costruttore **senza età**.

### Passo 5 – Eseguire e correggere
1. Esegui `TestSocialNetworkUser.main()` (da IntelliJ: il progetto Gradle non ha il plugin `application`).
2. Risultato atteso: quattro righe `OK: ...` e nessun `AssertionError`.
3. Se un controllo fallisce, il messaggio dice quale; correggi `SocialNetworkUserImpl` finché passano tutti.

## 4. Cosa verifica il test (per sapere cosa aspettarti)

1. `asmith.isAgeDefined()` è `false`.
2. `kbacon.getFollowedUsersInGroup("Malcom")` è vuota (nessun gruppo con quel nome).
3. `mgladwell.getFollowedUsersInGroup("Close friends")` è vuota (gruppo inesistente).
4. `dwashington` ha **2** utenti nel gruppo `"writers"` (`ntaleb` e `mgladwell`).
5. Dopo `dwashFriends.add(asmith)` sulla collezione restituita, nel gruppo `"writers"` ci sono **ancora 2** utenti.

## 5. Stato attuale del tuo codice (osservazioni)

- `addFollowedUser` non ha il `return`: **errore di compilazione**.
- `getFollowedUsersInGroup` e `getFollowedUsers` restituiscono ancora `null`.
- Il campo `group` è package-private e non `final`: conviene `private final`.
- In `TestSocialNetworkUser` le cinque variabili sono ancora `null`, quindi il primo
  `addFollowedUser` lancerebbe una `NullPointerException`.

## 6. Checklist finale

- [ ] Campo `Map<String, Set<U>>` (o equivalente) inizializzato nel costruttore
- [ ] Entrambi i costruttori funzionanti
- [ ] `addFollowedUser` crea il gruppo se manca e restituisce il booleano giusto
- [ ] `getFollowedUsersInGroup` restituisce una copia, vuota se il gruppo non esiste
- [ ] `getFollowedUsers` unisce gli utenti di tutti i gruppi in una `List`
- [ ] Le 5 variabili in `TestSocialNetworkUser` sono create
- [ ] Esecuzione con tutti `OK`
