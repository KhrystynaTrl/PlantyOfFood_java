# PlantyOfFood
## Descrizione
PlantyOfFood è un'applicazione Java per la gestione di prodotti, utenti e vendite, progettata con finalità didattiche e per esercitarsi su concetti fondamentali come incapsulamento, gestione delle eccezioni e utilizzo di file CSV.

## Struttura del progetto
```
src/
└─ main/
    ├─ java/
    │   └─ it.start2impact/
    │       ├─ exception/
    │       │     └─ EmptyException.java
    │       ├─ model/
    │       │     ├─ Product.java
    │       │     ├─ User.java
    │       │     ├─ Sale.java
    │       │     └─ HandleMethods.java
    │       ├─ services/
    │       │     └─ ReadFileCsv.java
    │       └─ Application.java
    └─ resources/
        └─ csv/
            ├─ utenti.csv
            ├─ prodotti.csv
            └─ vendite.csv
```
* **exception**: gestione delle eccezioni tramite classi dedicate.

* **model**: definizione delle entità prodotto, utente, vendita e logiche principali.

* **services**: servizio di accesso ai file CSV.

* **resources/csv**: dati statici dell'applicazione.

## Funzionalità principali
* Visualizza i prodotti disponibili.

* Permette l’acquisto e la restituzione dei prodotti.

* Aggiunge nuovi utenti con anagrafica completa.

* Esporta un file CSV dei prodotti disponibili.

* Gestione degli errori tramite eccezioni personalizzate.

## Istruzioni per compilare ed eseguire
### Requisiti
* Java Development Kit (JDK) 21 o superiore.

* Apache Maven installato.

* Un ambiente IDE (es. IntelliJ IDEA).


### Compilazione con Maven
``` bash
mvn clean install
```
È stato utilizzato il plugin di Maven 
``` xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-shade-plugin</artifactId>
    <version>3.4.1</version>
    <executions>
        <execution>
            <phase>package</phase>
            <goals>
                <goal>shade</goal>
            </goals>
            <configuration>
                <shadedArtifactAttached>true</shadedArtifactAttached>
                <transformers>
                    <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                        <mainClass>it.start2impact.Application</mainClass>
                    </transformer>
                </transformers>
            </configuration>
        </execution>
    </executions>
</plugin>
```
Verrà generato un file .jar direttamente nella cartella TARGET contente tutte le dipendenze.
Il file da considerare è `PlantyOfFood-1.0-SNAPSHOT-shaded.jar` in quanto contiene tutte le dipendenze.
L'applicazione può essere eseguita digitando il comando `java -jar nomeprogetto.jar` direttamente nella directory contente quest'ultimo.
### Dipendenze
All'interno dell'applicazione è stata utilizzata la seguente dipendenza 
```xml
        <dependency>
            <groupId>org.apache.commons</groupId>
            <artifactId>commons-lang3</artifactId>
            <version>3.19.0</version>
        </dependency>
```

### Menu e utilizzo
Al lancio, l’app mostra un menu testuale:
```
1. View all products
2. Buy a product
3. Return a product
4. Add new user
5. Export available product file
0. exit
```

  ## Struttura delle classi principali
| Classe          | 	Funzione                                                             |
|:----------------|:----------------------------------------------------------------------|
| Product         | 	Gestisce proprietà dei prodotti (id, nome, data, prezzo, marca ecc.) |
| User	           | Attributi dell’utente (id, nome, cognome, ecc.)                       |
| Sale            | 	Gestione delle vendite (collega utenti e prodotti)                   |
| HandleMethods	  | Azioni applicative: acquisti, resi, aggiunta utenti, export           |
| ReadFileCsv	    | Lettura/interpretazione file CSV                                      |
| EmptyException	 | Errori per campi vuoti o dati mancanti                                |
| Application     | 	Entry point dell'app con menu e ciclo principale                     |
 

## Esempio di dati CSV
### prodotti.csv
```csv
ID;Nome;Data di inserimento;Prezzo;Marca;Disponibile
1;Insalata;01/03/2023;2.99;FreshCoop;SI
```

### utenti.csv
```csv
ID;Nome;Cognome;Data di nascita;Indirizzo;Documento
1;Marco;Bianchi;14/02/1999;Via Roma 10;AB12345
```

### vendite.csv
```csv
ID;ID Prodotto;ID Utente
1;1;1
```


### Autore
Khrystyna Terletska