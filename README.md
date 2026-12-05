

\# TP DevOps — Jenkins Multibranch Pipeline



\## Informations générales



\- Étudiante : Douae Zouizine

\- Établissement : EMSI

\- Classe : 5DDSIT

\- Module : DevOps

\- Professeur : M. Kouissi Mohamed

\- Année universitaire : 2026/2027



\## 1. Objectif du TP



Mettre en place un Multibranch Pipeline avec Jenkins afin

d'automatiser la détection, la compilation, les tests et

le packaging de plusieurs branches d'un dépôt GitHub.



\## 2. Technologies utilisées



\- Java 21

\- Maven

\- JUnit 5

\- Git et GitHub

\- Jenkins 2.528.2

\- Docker

\- WSL 2 / Ubuntu

\- Blue Ocean

\- Windows



\## 3. Architecture des branches



| Branche | Fonctionnalités | Nombre de tests prévus |

|---|---|---:|

| main | Addition | 2 |

| develop | Addition et soustraction | 3 |

| feature/calcul | Addition et multiplication | 4 |



Chaque branche possède son propre code source,

ses tests unitaires et son Jenkinsfile.



\## 4. Étapes du Pipeline



1\. Checkout : récupération du code source.

2\. Build : compilation avec Maven.

3\. Test : exécution des tests unitaires JUnit.

4\. Package : génération du fichier JAR.

5\. Validation Main : étape réservée à la branche main.



Le Pipeline utilise la variable BRANCH\_NAME pour

identifier automatiquement la branche exécutée.



La directive when permet de conditionner l'exécution

de l'étape Validation Main à la branche principale.



\## 5. Résultats des exécutions



| Branche | Build | Durée | Statut |

|---|---|---|---|

| main | #1 | 37 s | SUCCESS |

| develop | #1 | 37 s | SUCCESS |

| feature/calcul | #1 | 56 s | SUCCESS |



\- Branches détectées : 3/3

\- Durée de l'indexation : 3,5 secondes

\- Builds réussis : 3/3

\- Taux de réussite des builds : 100 %

\- Builds échoués : 0



\## 6. Captures d'écran



\### 6.1. Dépôt GitHub



!\[GitHub](screenshots/Capture%20d%27%C3%A9cran%202026-12-05%20132029.png)



\### 6.2. Tableau de bord Jenkins



!\[Jenkins](screenshots/Capture%20d%27%C3%A9cran%202026-12-05%20132733.png)



\### 6.3. Visualisation des branches avec Blue Ocean



!\[Blue Ocean](screenshots/Capture%20d%27%C3%A9cran%202026-12-05%20132855.png)



\### 6.4. Pipeline de la branche main



!\[Pipeline main](screenshots/Capture%20d%27%C3%A9cran%202026-12-05%20133824.png)



\### 6.5. Tests unitaires de la branche main



!\[Tests main](screenshots/Capture%20d%27%C3%A9cran%202026-12-05%20133932.png)



\### 6.6. Pipeline de la branche develop



!\[Pipeline develop](screenshots/Capture%20d%27%C3%A9cran%202026-12-05%20133956.png)



\### 6.7. Tests unitaires de la branche develop



!\[Tests develop](screenshots/Capture%20d%27%C3%A9cran%202026-12-05%20134020.png)



\### 6.8. Exécution de la branche feature/calcul



!\[Feature calcul](screenshots/Capture%20d%27%C3%A9cran%202026-12-05%20134935.png)



\### 6.9. Résultats de la branche feature/calcul



!\[Resultats feature](screenshots/Capture%20d%27%C3%A9cran%202026-12-05%20135017.png)



\## 7. Conclusion



Ce TP a permis de mettre en place une solution

d'intégration continue basée sur Jenkins Multibranch

Pipeline.



Jenkins détecte automatiquement les trois branches

du dépôt GitHub et exécute un Pipeline indépendant

pour chacune d'elles.



Les trois builds ont été exécutés avec succès.

L'utilisation de Maven, JUnit et Blue Ocean permet

d'automatiser et de visualiser les différentes étapes

du processus d'intégration continue.



\## Auteur



Douae Zouizine — EMSI — 5DDSIT



