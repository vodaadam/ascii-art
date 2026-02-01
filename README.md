# ASCII Art (Scala)

Konzolová aplikace ve Scale, která:
1) načte (nebo vygeneruje) obrázek,
2) převede jej na ASCII art (RGB → grayscale → ASCII),
3) volitelně aplikuje filtry (v pořadí, v jakém jsou zadané),
4) vypíše výsledek do konzole a/nebo uloží do souboru.

Autor: **Adam Voda** (`vodaadam`)

---

## Požadavky

- **JDK 17+** (doporučeno)
- **sbt**

Ověření:
```bash
java -version
sbt --version
```

---

## Build & test

### Kompilace
```bash
sbt compile
```

### Testy
```bash
sbt test
```

---

## Spuštění aplikace

Spuštění přes `sbt` (důležité je `--`, které oddělí sbt argumenty od argumentů programu):

```bash
sbt "run -- <ARGUMENTY>"
```

Nebo interaktivně:
```bash
sbt
> run -- <ARGUMENTY>
```

---

## Implementované funkce

### Načtení obrázku
- `--image "<path>"` – načte obrázek ze souboru
- `--image-random` – náhodně vygeneruje obrázek *(pokud je v projektu přítomné)*

> Musí být zadán právě jeden zdroj obrázku (`--image` **nebo** `--image-random`).

### ASCII konverze
- RGB → grayscale
- grayscale → ASCII pomocí tabulky:
  - `--table <name>` – předdefinovaná tabulka
  - `--custom-table "<chars>"` – vlastní lineární tabulka
- pokud není tabulka zadaná, použije se výchozí tabulka.

### Filtry (implementované)
Filtry, které jsou implementované a funkční:

- `--scale <value>`  
  Škáluje ASCII obraz (např. `0.25`, `1`, `4`).

- `--brightness <delta>`  
  Změna jasu na grayscale hodnotách (např. `+10`, `-5`, `1` = `+1`). Hodnoty jsou ořezány do rozsahu `0..255`.

- `--invert`  
  Inverze grayscale (`255 - value`).

> Filtry se aplikují **v pořadí, v jakém jsou zadané v CLI**.

### Výstupy
- `--output-console` – vypíše ASCII do konzole
- `--output-file "<path>"` – uloží ASCII do textového souboru

Lze použít oba výstupy zároveň.

## CLI argumenty (přehled)

### Zdroj obrázku (povinné – vyber právě jeden)
- `--image "<path>"`
- `--image-random`

### ASCII tabulka (volitelné – vyber max jednu)
- `--table <name>`
- `--custom-table "<chars>"`

### Filtry (volitelné – můžeš kombinovat)
- `--scale <value>`
- `--brightness <delta>`
- `--invert`

### Výstupy (doporučeno aspoň jeden)
- `--output-console`
- `--output-file "<path>"`

---

## Příklady použití

1) Převod a výpis do konzole:
```bash
sbt "run -- --image ../images/test.jpg --output-console"
```

2) Uložení do souboru:
```bash
sbt "run -- --image ../images/test.jpg --output-file ../outputs/output.txt"
```

3) Inverze + jas + škálování (v tomto pořadí):
```bash
sbt "run -- --image ../images/test.jpg --invert --brightness +15 --scale 0.25 --output-console"
```

4) Vlastní ASCII tabulka + soubor i konzole:
```bash
sbt "run -- --image ../images/test.jpg --custom-table .:-=+*#%@ --scale 1 --output-file ../outputs/out.txt --output-console"
```

---

## Poznámky

- Cesty mohou být relativní i absolutní.
- V uvozovkách používej stejné escapování jako v příkladech výše (hlavně při `sbt "run -- ..."`).
