# My Learn Support

Ce dépôt rassemble mes supports de cours en développement. Je les partage pour aider ceux qui apprennent, comme moi.

## Les supports

| Dossier | Contenu |
|---|---|
| [Python](Python) | Python, de zéro au back-end (cours complet en 12 parties) |
| [Langage_C](Langage_C) | Le langage C, en 10 parties et une annexe |
| [Java](Java) | Association, agrégation et composition, Maven, JDBC, JavaFX, génériques, collections, streams, tests et TDD |
| [Genie_Logiciel](Genie_Logiciel) | Génie logiciel et qualité du code à l'ère de l'IA : le cours et les exercices corrigés |
| [UML](UML) | Le cours sur les 14 diagrammes UML et l'exposé sur les 13 opérateurs d'interaction |
| [Postgree_SQL](Postgree_SQL) | Le cours complet sur PostgreSQL |
| [Le_Markdown_Partie1.pdf](Le_Markdown_Partie1.pdf) | Écrire un fichier `.md`, comme celui-ci |

Les parties sont numérotées : suis-les dans l'ordre.

### Dans quel ordre suivre les supports Java ?

Apprends d'abord les bases de Java : variables, méthodes, classes, interfaces, exceptions. Ensuite :

1. [Association, agrégation et composition](Java/Composition_Agregation) : un PDF par partie, ou le livre complet
2. [Maven](Java/Maven_1)
3. [JDBC](Java/JDBC_2)
4. [Génériques, collections et lambdas](Java/Collections_Streams)
5. [Tests et TDD](Java/Tests_TDD_4), avec tout le [code](Java/Tests_TDD_4/code)

JavaFX et les streams peuvent attendre : le livre sur les tests n'en a pas besoin.

## Comment j'apprends à coder

Voici ma méthode. Mon professeur me l'a conseillée, et je la trouve très efficace.

**L'idée : la théorie et la pratique avancent ensemble.** On retient mieux ce qu'on a vu fonctionner que ce qu'on a seulement lu.

### 1. Ouvrir deux fenêtres

- D'un côté, le support de cours.
- De l'autre, l'éditeur de code : VS Code ou un autre.

Quand tu ouvres le document, ouvre aussi ton éditeur.

### 2. Lire et comprendre

Lis une seule notion à la fois. Ne passe pas au code tant que l'idée n'est pas claire.

### 3. Tester tout de suite

Dès que tu rencontres du code, teste-le. N'attends pas la fin du chapitre.

- Le cours présente une classe `Produit` ? Écris-la.
- Le cours présente la méthode `add` d'une liste ? Essaie-la.

### 4. Réécrire, sans copier-coller

Regarde le code du support, comprends-le, puis écris-le toi-même. Tu dois savoir ce que fait chaque ligne que tu tapes.

### 5. Saboter le code

Une fois que le code marche, casse-le exprès :

- modifie une valeur ;
- supprime une ligne ;
- change un type ;
- ajoute quelque chose.

Avant de lancer, essaie de deviner le résultat. Ensuite, regarde ce qui s'affiche, ce que la méthode renvoie, ou le message d'erreur. Puis efface tout et réécris.

### 6. Expliquer à voix haute

Pendant que tu écris, explique ton code comme si un ami était en face de toi. À voix haute ou à voix basse, peu importe.

Par exemple, avec ce code Python :

```python
prix = 500
quantite = int(input("Quantité : "))
total = prix * quantite
print(total)
```

Voici ce que je me dis en l'écrivant :

> « Je crée la variable `prix` et je lui donne la valeur 500. En Python, je n'ai pas besoin d'écrire son type.
>
> Ensuite, `input` affiche "Quantité : " à l'écran et attend la réponse de l'utilisateur. Cette réponse est toujours un texte. `int` la transforme en nombre entier, puis elle est rangée dans la variable `quantite`.
>
> Enfin, je multiplie les deux et j'affiche le total. »

Si tu bloques en expliquant une ligne, c'est que tu ne l'as pas encore comprise. Reviens au support. En plus, tu apprends à présenter ton travail à l'oral.

## Utiliser l'intelligence artificielle intelligemment

> « La connaissance est devenue tellement démocratisée que l'ignorance devient un choix. »
>
> Une phrase que j'ai entendue chez le Berger High-Tech.

Aujourd'hui, tu peux poser tes questions à une IA à tout moment. Mais c'est à toi de dompter l'IA : ne la laisse pas te dompter.

**Ce que je fais.** Je réalise ces supports avec l'aide de l'intelligence artificielle. Ensuite, je lis le cours, j'écris le code moi-même dans mon éditeur, et je le sabote pour comprendre. L'IA m'aide à apprendre, elle n'apprend pas à ma place.

### Quand tu ne comprends pas un passage

1. Ouvre Claude ou une autre IA à côté du support.
2. Précise la partie que tu n'as pas comprise.
3. Demande-lui de l'expliquer autrement, avec un exemple simple.
4. Teste cet exemple dans ton éditeur : une IA peut se tromper.

Par exemple :

> « Je débute en Python. Je n'ai pas compris pourquoi `input` donne un texte. Explique-moi avec un exemple simple. »

### N'oublie jamais les exercices

Après chaque lecture, demande à l'IA de te proposer de petits exercices. Fais-les **seul**, avant de regarder la correction.

> « Donne-moi trois petits exercices sur les variables en Python. Ne me montre pas la correction tout de suite. »

## Rester bien organisé

Un ordinateur bien rangé aide à apprendre. Range ta machine comme ce dépôt : un dossier par langage, et des noms clairs et numérotés.

```text
Cours/
├── Java/
│   ├── supports/
│   └── code/
├── Python/
│   ├── supports/
│   └── code/
└── Langage_C/
    ├── supports/
    └── code/
```

## En résumé

1. J'ouvre le support et l'éditeur côte à côte.
2. Je lis une notion et je la comprends.
3. Je la teste tout de suite.
4. Je réécris le code moi-même.
5. Je le sabote pour voir ce qui se passe.
6. J'explique chaque ligne, comme à un ami.
7. Si je bloque, je demande à une IA de m'expliquer le passage.
8. Je fais des exercices seul, avant de voir la correction.

Bon apprentissage !

**Baba Niang**, étudiant en développement back-end à l'ISEP Diamniadio
