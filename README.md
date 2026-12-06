# Sdílený nákupní seznam

Mobilní aplikace pro Android, ve které si přihlášení uživatelé společně upravují jeden sdílený nákupní seznam. Změny se mezi zařízeními synchronizují.

## Funkce

- registrace a přihlášení e-mailem a heslem (Firebase Authentication)
- potvrzení hesla při registraci, možnost zobrazit/skrýt heslo
- jeden sdílený seznam pro všechny přihlášené uživatele
- přidání položky s názvem a počtem (počet lze zadat pouze jako číslo)
- zaškrtnutí položky jako koupené
- smazání položky přejetím prstem doleva
- u každé položky se po rozkliknutí zobrazí, kdo ji přidal
- počítadlo splněných položek v horní liště (např. 3 / 8)
- menu profilu s e-mailem přihlášeného uživatele a odhlášením
- synchronizace mezi více zařízeními

## Použité technologie

| Oblast | Technologie |
|---|---|
| Jazyk | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Navigace | Navigation Compose |
| Architektura | Obrazovky (UI), ViewModel (stav a logika), Repository (přístup k datům) |
| Autentizace | Firebase Authentication (e-mail a heslo) |
| Databáze | Cloud Firestore  |

Minimální verze Androidu: 8.0 (API 26).

## Struktura projektu

```
app/src/main/java/com/example/shoppinglist/
├── MainActivity.kt          vstupní bod aplikace
├── AppNavigation.kt         navigace mezi obrazovkami
├── data/
│   ├── model/               datový model (ShoppingItem)
│   └── repository/          ShoppingRepository, komunikace s Firestore a ShoppingViewModel
└── ui/
    ├── auth/                AuthManager, přihlášení a registrace přes Firebase
    ├── components/          opakovaně použitelné komponenty (ShoppingItemRow, PasswordField, AuthLogo)
    ├── screens/             Obrazovky pro Login, Sign Up a nákupní seznam
    └── theme/               barvy, písmo a téma aplikace
```

Data tečou vrstvami takto: **obrazovka (UI) → ViewModel → repository → Firestore**. Repository jako jediná třída zná Firestore, ViewModel drží stav obrazovky a obrazovky pouze zobrazují data a předávají akce uživatele.

## Sestavení a spuštění

### Požadavky

- Android Studio (aktuální stabilní verze)
- Android SDK Platform odpovídající hodnotě `compileSdk` v `app/build.gradle.kts` (instalace přes **Tools → SDK Manager**)
- zařízení nebo emulátor s Androidem 8.0 nebo novějším
- připojení k internetu (Firebase)

### 1. Získání kódu

```bash
git clone https://github.com/Scopysek/SharedShoppingList.git
```

Poté projekt otevři v Android Studiu (**File → Open**) a počkej na dokončení synchronizace Gradle.

### 2. Nastavení Firebase

Aplikace potřebuje Firebase projekt. Pokud soubor `app/google-services.json` v repozitáři není, vytvoř si vlastní:

1. V [Firebase konzoli](https://console.firebase.google.com) vytvoř nový projekt.
2. Přidej Android aplikaci s názvem balíčku `com.example.shoppinglist`.
3. Stáhni soubor `google-services.json` a vlož ho do složky `app/`.
4. V sekci **Authentication → Sign-in method** zapni poskytovatele **Email/Password**.
5. V sekci **Firestore Database** vytvoř databázi.


### 3. Spuštění

- **V Android Studiu:** vyber zařízení nebo emulátor a klikni na **Run** (zelená šipka).


