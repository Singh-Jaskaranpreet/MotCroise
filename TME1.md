Il faut créer de nouvelles instances de Case, sinon la copie et la grille originale pointeraient vers les mêmes objets. Les deux grilles partageraient alors les mêmes cases, ce qui ferait que toute modification dans l’une se répercuterait dans l’autre.

Résultat de l’exécution de pobj.motx.tme1.test.TME1Tests:
. Runs: 13/13
. Errors: 0
. Failures: 0
Tous les tests unitaires passent avec succès.

Copie de l'execution de TME1test.java:
Sep 19, 2025 11:12:12 PM org.junit.platform.launcher.core.DiscoveryIssueNotifier logIssues
INFO: TestEngine with ID 'junit-platform-suite' encountered a non-critical issue during test discovery:

(1) [INFO] The suite configuration of [pobj.motx.tme1.test.TME1Tests] resulted in a cycle [[engine:junit-platform-suite]/[suite:pobj.motx.tme1.test.TME1Tests]/[engine:junit-platform-suite]/[suite:pobj.motx.tme1.test.TME1Tests]] and will not be discovered a second time.
    Source: ClassSource [className = 'pobj.motx.tme1.test.TME1Tests', filePosition = null]
            at pobj.motx.tme1.test.TME1Tests.<no-method>(SourceFile:0)
Succès tests sur Case : getChar
Succès tests sur Case : isPleine
Succès tests sur Case : getCol
Succès tests sur Case : getLig
Succès tests sur Case : isVide
Succès tests sur Case : setChar
Chargement grille 20 lignes x 20 colonnes 

Succès test sur copy de Grille.
Chargement grille 20 lignes x 20 colonnes 

Chargement grille 20 lignes x 20 colonnes 

Succès test sur contenu des cases de Grille.
Chargement grille 5 lignes x 5 colonnes 

Chargement grille 12 lignes x 16 colonnes 

Chargement grille 20 lignes x 20 colonnes 

============================================================
                   *                 *  R  A  M  D  A  M  * 
                *              *        *  M  O  I  S  A  * 
                            *  T  R  E  F  I  L  A  *  F  A 
                *  *  N  O  U  R  R  A  I  N  *  S  O  I  R 
    *  *        *  *  *  I  L  I  E  N  *  C  A  P  *  O  S 
                   *        T  *  *  T  R  I  S  O  C  S  * 
 *     *  *        *        R           E  *  T  R  A  I    
          *              *  A        *  *  O  R  A  L  *    
                   *     E  P        *  *  N  O  *  A  M  E 
          *  *  A  V  I  S  E  E  *  R  E  C  L  A  M  A  * 
          *  *  M  A  E  S  T  R  O  *  N  I  A  *  A  N  E 
 *  D  I  R  H  E  M  *  A  I  *  *  *  S  A  B  O  R  D  * 
 P  E  S  E  E  S  P  R  I  T  *  O  P  A  L  E  *  *  O  R 
 U  S  *  S  *  *  A  I  M  A  N  T  A  I  *  *  *  O  L  E 
 T  *  B  O  E  S  S  E  *  *  *  A  R  S  *  E  *  P  I  C 
 E  X  A  L  T  E  *  L  U  B  R  I  F  I  A  S  S  E  N  T 
 *  *  T  U  *  *  I  S  S  U  *  *  U  N  *  T  E  N  I  A 
 E  P  I  *  *  *  F  *  E  S  T  I  M  E  Z  *  U  *  S  * 
 O  R  *  *  A  S  *  T  *  H  *  L  *  E  U  D  I  S  T  E 
 N  O  L  I  S  E  R  A  S  *  A  S  Y  S  T  O  L  I  E  * 
============================================================

Sep 19, 2025 11:12:12 PM org.junit.platform.launcher.core.DiscoveryIssueNotifier logIssues
INFO: TestEngine with ID 'junit-platform-suite' encountered a non-critical issue during test discovery:

(1) [INFO] The suite configuration of [pobj.motx.tme1.test.TME1Tests] resulted in a cycle [[engine:junit-platform-suite]/[suite:pobj.motx.tme1.test.TME1Tests]/[engine:junit-platform-suite]/[suite:pobj.motx.tme1.test.TME1Tests]] and will not be discovered a second time.
    Source: ClassSource [className = 'pobj.motx.tme1.test.TME1Tests', filePosition = null]
            at pobj.motx.tme1.test.TME1Tests.<no-method>(SourceFile:0)
