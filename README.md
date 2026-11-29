## VIDEO ACTIVITAT 5 I 6: https://youtu.be/t3jjr4glgDs

# DOCUMENTACIÓ DEL CODI ACTIVITAT 6

1. SplashScreen i animació del logotip

En iniciar l'aplicació hem implementat una SplashScreen, que és la primera pantalla que es mostra abans d'entrar a l'aplicació.

Per personalitzar-la hem utilitzat el logotip de Player1 i li hem afegit una animació. Per fer-ho, hem utilitzat un logotip vectorial i un objectAnimator que permet controlar el moviment.

L'animació fa que el logotip giri 360 graus cap a l'esquerra durant un segon. També hem configurat el tema de la SplashScreen perquè, quan acaba, es carregui el tema principal de l'aplicació.

2. Adapter i ViewHolder

Per mostrar les missions de l'aplicació hem utilitzat un RecyclerView, que ens permet tenir una llista de missions i actualitzar-la quan afegim, modifiquem o eliminem elements.

Per fer funcionar aquesta llista hem creat dues classes: MisionAdapter i MisionViewHolder.

La classe MisionAdapter connecta les dades amb la llista. Per fer-ho, utilitza diferents mètodes:

- onCreateViewHolder(): crea els elements de la llista utilitzant el disseny item_mision.xml.
- onBindViewHolder(): passa les dades de cada missió al seu element corresponent.
- getItemCount(): indica quantes missions hi ha per mostrar.

També hem afegit el paràmetre mostrarNomésCreades per poder mostrar totes les missions o només les que ha creat l'usuari.

La classe MisionViewHolder s'encarrega de mostrar la informació de cada missió. Amb View Binding accedim als diferents elements del disseny, com el títol, la descripció, l'emoji, el progrés, l'estat i les recompenses.

Dins del mètode bind() assignem les dades i calculem el percentatge de progrés de cada missió. També controlem el seu estat per mostrar el text i el color corresponents.

A més, hem programat les accions de cada missió. Quan se selecciona una, es registra l'acció amb Log.d(). Si és una missió creada per l'usuari, també es pot obrir un menú amb les opcions d'editar i eliminar.

Per gestionar els canvis de la llista hem creat tres mètodes a l'Adapter:

- add(), per afegir una missió.
- update(), per modificar una missió.
- removeAt(), per eliminar una missió.

Després de fer aquests canvis utilitzem notifyDataSetChanged() perquè la llista s'actualitzi i mostri les dades noves. També utilitzem Log.d() per deixar constància de les operacions realitzades.

3. Programació dels menús

Per poder moure'ns per les diferents pantalles de l'aplicació hem utilitzat una Toolbar a la part superior i un BottomNavigationView a la part inferior.

La Toolbar es troba definida a activity_main.xml i la configurem des de MainActivity.kt amb setSupportActionBar(). Les opcions del menú superior estan definides al fitxer top_menu.xml, que es troba dins de res/menu.

A MainActivity.kt utilitzem onCreateOptionsMenu() per mostrar el menú i onOptionsItemSelected() per detectar quina opció ha seleccionat l'usuari i executar l'acció corresponent.

Per a la navegació inferior hem utilitzat BottomNavigationView. Cada opció permet accedir a una secció diferent de l'aplicació. Per mostrar les pantalles utilitzem Fragments, de manera que podem canviar de secció sense haver de crear una Activity nova per a cada pantalla.

També hem incorporat un PopupMenu a les missions creades per l'usuari. Aquest menú s'obre quan es prem el botó dels tres punts que apareix a cada missió.

Per crear-lo utilitzem PopupMenu, afegim les opcions amb menu.add() i controlem quina s'ha seleccionat amb setOnMenuItemClickListener(). Si l'usuari selecciona editar, obrim la pantalla de modificació de la missió; si selecciona eliminar, es crida el mètode corresponent per treure-la de la llista.

D'aquesta manera, hem pogut organitzar la navegació i les diferents opcions de l'aplicació perquè siguin fàcils d'utilitzar.

# Documentació del ViewModel i l'observabilitat – Pràctica 07.1

En aquesta pràctica hem modificat les pantalles de Login i Register de Player-One per aplicar el patró MVVM i treballar amb ViewModel i LiveData.

L'objectiu és separar la lògica de les pantalles de la part visual, de manera que les validacions i la gestió de les dades es trobin als ViewModel.

## 1. LoginViewModel

Hem creat la classe `LoginViewModel`, que s'encarrega de gestionar les dades introduïdes a la pantalla de Login i de validar el correu electrònic i la contrasenya.

Hem utilitzat `MutableLiveData` per modificar les dades des del ViewModel i `LiveData` perquè el Fragment pugui observar els canvis sense modificar-les directament.

També hem creat les funcions `setEmail()`, `setPassword()`, `validateEmail()`, `validatePassword()` i `validateLogin()` per guardar i comprovar les dades introduïdes.

## 2. RegisterViewModel

Hem creat la classe `RegisterViewModel` per gestionar les dades de la pantalla de registre.

En aquest cas, tenim quatre camps: nom d'usuari, correu electrònic, contrasenya i confirmació de la contrasenya.

Igual que al LoginViewModel, hem utilitzat `MutableLiveData` i `LiveData` per gestionar i observar les dades.

També hem creat les funcions corresponents per guardar els valors i validar cada camp. Per exemple, comprovem que els camps no estiguin buits, que la contrasenya tingui almenys 6 caràcters i que les dues contrasenyes coincideixin.

Finalment, la funció `validateRegister()` agrupa totes les comprovacions i retorna si el formulari és correcte o no.

## 3. LoginFragment i RegisterFragment

Hem modificat els dos Fragment per connectar-los amb els seus respectius ViewModel mitjançant `by viewModels()`.

Hem utilitzat `observe(viewLifecycleOwner)` per detectar els canvis dels LiveData i mostrar els missatges d'error als camps corresponents.

Quan l'usuari prem el botó de Login o Register, el Fragment recull les dades dels camps, les envia al ViewModel i executa les validacions.

També hem afegit la navegació entre les dues pantalles. Des de Login podem accedir a Register mitjançant el botó de crear compte, i des de Register podem tornar a Login.

## 4. Proves i resultat

Hem provat les dues pantalles amb diferents situacions per comprovar que les validacions funcionen correctament.

Algunes de les proves realitzades són:

- Deixar els camps buits.
- Introduir un correu electrònic buit.
- Introduir una contrasenya buida.
- Introduir una contrasenya amb menys de 6 caràcters.
- Introduir dues contrasenyes diferents.
- Introduir totes les dades correctament.
- Girar la pantalla per comprovar que es conserven les dades gestionades pel ViewModel.
- Comprovar que la navegació entre Login i Register funciona correctament.

Les proves han funcionat correctament i els missatges d'error apareixen als camps corresponents quan les dades no són vàlides.

## 5. Accessibilitat

Aquesta pràctica se centra principalment en la lògica interna de l'aplicació i en la implementació de MVVM, ViewModel i LiveData, no en la modificació del disseny de les pantalles.

Per aquest motiu, no hem aplicat correccions específiques d'accessibilitat relacionades amb els canvis d'aquesta activitat.

Això no significa que tota l'aplicació estigui lliure de possibles problemes d'accessibilitat, sinó que aquesta activitat s'ha centrat en la part de l'arquitectura i la lògica.

## 6. Usabilitat

Pel que fa a la usabilitat, hem millorat la gestió dels formularis perquè l'usuari pugui identificar fàcilment els errors quan introdueix les dades.

Els missatges d'error apareixen al camp corresponent i indiquen què s'ha de corregir. També hem afegit la possibilitat de passar de Login a Register i tornar a Login de manera senzilla.

D'aquesta manera, l'usuari rep informació quan les dades introduïdes no són correctes i pot corregir-les abans de continuar.

## 7. Conclusions

Amb aquesta pràctica hem après a utilitzar el patró MVVM per separar la lògica de la interfície i a treballar amb ViewModel i LiveData.

També hem après com observar els canvis de les dades des dels Fragment i com gestionar les validacions dels formularis des dels ViewModel.

Finalment, hem aplicat aquests conceptes tant a Login com a Register i hem comprovat que les dues pantalles funcionen correctament.
