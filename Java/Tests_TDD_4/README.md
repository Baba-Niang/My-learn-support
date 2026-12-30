# Tests et TDD, pas à pas en Java

- **Le livre** : [Cours_Tests_et_TDD_Livre_complet.pdf](Cours_Tests_et_TDD_Livre_complet.pdf). Commence par la page 4, « Avant de commencer ».
- **Le code** : dans le dossier [code](code).

| Dossier | Contenu | Tests |
|---|---|---|
| [billetterie](code/billetterie) | Le projet complet (partie 11) | 34 |
| [partie_9_carte_bus](code/partie_9_carte_bus) | La carte de bus construite en TDD | 13 |
| [partie_10_exercices](code/partie_10_exercices) | Les exercices 1 à 3 et leurs corrigés | 22 |
| [partie_12_aller_plus_loin](code/partie_12_aller_plus_loin) | Les exemples et les exercices 4 à 6 | 20 |

## Lancer les tests

Il faut Java 17 ou plus, et Maven. Dans le dossier d'un projet :

```bash
mvn test
```

## Conseil

Écris le code toi-même, puis compare. Pour les exercices, n'ouvre pas `src/test` avant d'avoir cherché : le corrigé s'y trouve.
