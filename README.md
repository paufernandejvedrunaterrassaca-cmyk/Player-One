## VIDEO ACTIVITAT 5 I 6: https://youtu.be/t3jjr4glgDs
## VIDEO ACTIVITAT 7.1 I 7.2: https://drive.google.com/file/d/1tI9YrTAknuLEikuoQJ82i8yVSDl0CpoB/view?usp=sharing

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

# Documentació de la gestió de missions, usabilitat i accessibilitat – Pràctica 07.2

En aquesta pràctica hem treballat amb la gestió de les missions de Player-One mitjançant RecyclerView i ViewModel. També hem revisat la interfície per millorar-ne la usabilitat i l'accessibilitat.

L'objectiu ha estat permetre crear, modificar i eliminar missions, aplicar filtres per mostrar diferents tipus de missions i facilitar la interacció amb els elements de l'aplicació.

## 1. Gestió de les missions

Hem treballat amb la classe `Mision`, que representa les dades de cada missió, i amb els seus estats per diferenciar si està pendent, en progrés o completada.

Hem utilitzat `MissionsViewModel` per gestionar les dades i les operacions de les missions. També hem treballat amb `LiveData` i `MutableLiveData` perquè els fragments puguin observar els canvis i actualitzar la interfície.

Hem implementat les operacions necessàries per:
- Afegir missions noves.
- Modificar missions existents.
- Eliminar missions creades per l'usuari.
- Actualitzar la informació de les missions.

## 2. RecyclerView i Adapter

Hem utilitzat `RecyclerView` per mostrar les missions en forma de llista.

Per gestionar-ne la visualització hem creat `MisionAdapter` i `MisionViewHolder`. L'Adapter s'encarrega de proporcionar les dades de cada missió i el ViewHolder relaciona aquesta informació amb els elements de la targeta.

Cada targeta mostra el nom, la descripció, l'estat, el progrés i les recompenses de la missió.

També hem incorporat un menú d'opcions per permetre modificar o eliminar les missions creades per l'usuari.

## 3. Filtres de les missions

Hem incorporat filtres per canviar les missions que es mostren al RecyclerView.

La pantalla diferencia dos tipus de missions:
- **Temporals:** permeten filtrar entre totes, diàries, setmanals i mensuals.
- **Permanents:** mostren les missions permanents i amaguen els filtres de freqüència, ja que no són necessaris.

D'aquesta manera, l'usuari pot trobar més fàcilment les missions que vol consultar.

## 4. Formulari de creació i modificació

Hem treballat amb el formulari per crear missions noves i modificar-ne d'existents.

El formulari permet introduir el nom, la descripció, el tipus, la freqüència i la recompensa.

També hem incorporat validacions per evitar guardar missions amb el nom buit o una recompensa no vàlida. Quan es produeix un error, es mostra el missatge corresponent al camp que s'ha de corregir.

Això facilita que l'usuari identifiqui els errors i pugui corregir les dades abans de guardar la missió.

## 5. Usabilitat i accessibilitat

Hem revisat diferents aspectes de la interfície per facilitar-ne l'ús i millorar-ne l'accessibilitat.

Pel que fa a la usabilitat, hem ampliat la superfície dels elements interactius següents:
- Les icones del rellotge i de l'escut, que ara tenen una mida de 48dp × 48dp.
- El botó d'opcions de les targetes, que hem ampliat de 40dp × 40dp a 48dp × 48dp.

També hem revisat la distribució dels filtres, amagant els de freqüència quan se seleccionen les missions permanents. Així només es mostren les opcions necessàries en cada moment.

Pel que fa a l'accessibilitat, hem revisat els atributs que ja estaven implementats:
- `labelFor`, per relacionar les etiquetes amb els camps del formulari.
- `contentDescription`, per descriure les icones i els botons.
- `importantForAccessibility="no"`, per evitar que els emojis decoratius interfereixin en la lectura.
- La descripció de la barra de progrés, que informa del progrés actual i de l'objectiu.
- Els estats de les missions, que es mostren amb text i color i no depenen únicament del color.

Finalment, hem comprovat amb TalkBack que es poden identificar els elements de les diferents pantalles, que els errors del formulari s'anuncien correctament i que la navegació inferior indica els cinc apartats i quin està seleccionat.

## 6. Proves realitzades

Hem provat les diferents funcionalitats per comprovar que funcionen correctament.

Algunes de les comprovacions realitzades són:
- Crear, modificar i eliminar missions.
- Seleccionar els diferents tipus de missió.
- Aplicar els filtres de freqüència.
- Comprovar que el RecyclerView mostra les missions corresponents.
- Obrir el menú d'opcions de les targetes.
- Comprovar els missatges d'error del formulari.
- Verificar amb TalkBack la lectura dels elements i dels errors de validació.
- Comprovar que els selectors i els botons continuen funcionant després d'ampliar-ne la mida.

## 7. Conclusions

Amb aquesta pràctica hem après a gestionar una llista de dades amb RecyclerView, Adapter, ViewHolder i ViewModel, i a utilitzar filtres per modificar els elements que es mostren.

També hem treballat la usabilitat i l'accessibilitat, ampliant alguns elements interactius, revisant les descripcions accessibles i comprovant el funcionament de TalkBack.

Finalment, hem comprovat les funcionalitats implementades i hem vist la importància de crear una interfície que sigui fàcil d'utilitzar i que permeti accedir a la informació de diferents maneres.
