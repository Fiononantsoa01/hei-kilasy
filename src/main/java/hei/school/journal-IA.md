# Journal IA — Gestion des notes et pénalités de retard

**Outil utilisé : ChatGPT, dans IntelliJ IDEA**

## Changement : application d'une pénalité sur les soumissions tardives

### Échange 1 — 17:48

**Demande :** « Ajoute une pénalité de retard sur les notes des étudiants en fonction du nombre de jours de retard. »

**Proposition :** L'IA a proposé d'appliquer une pénalité de 10 % par jour de retard commencé, avec un maximum de 50 %. Elle a également proposé de prendre en compte la date et l'heure exactes de soumission.

**Décision : gardé, avec des corrections.**

**Pourquoi :** Cette proposition correspondait aux règles demandées. J'ai conservé le principe de la pénalité, mais j'ai corrigé le calcul pour qu'une soumission effectuée avec quelques heures de retard compte comme un jour entier. J'ai également limité la pénalité à 50 % et empêché la note de devenir négative.

**Vérification :** Tests avec différentes durées de retard pour vérifier l'application progressive de la pénalité et son plafond de 50 %.

### Échange 1 — 17:48

**Demande :** «proposition des partie à corriger  dans le fichier CsvExport.java pour que l'export CSV prenne également en compte les pénalités de retard. »

**Proposition :** L'IA a proposé de modifier la requête SQL et le calcul de la note dans `CsvExport.java`, en utilisant `LocalDateTime` et `Duration` pour calculer précisément le retard.

**Décision : gardé, avec des corrections.**

**Pourquoi :** L'ancien code vérifiait uniquement la date de soumission et ne tenait pas compte des pénalités. J'ai conservé la nouvelle logique pour que l'export CSV applique le même calcul que la correction des exercices et le relevé de notes. J'ai aussi adapté la colonne `en_retard` pour afficher correctement « oui » ou « non ».

**Vérification :** Vérification du type de la colonne `deadline` dans PostgreSQL afin de garantir la prise en compte de l'heure exacte de l'échéance.

## Bilan

- **Fichiers concernés :** `SubmissionController.java`, `GradeReport.java` et `CsvExport.java`.
- **Modifications :** ajout du calcul des pénalités de retard, prise en compte des jours commencés, limitation de la pénalité à 50 % et arrondi des notes à une décimale.
- **Proposition conservée :** utilisation d'une même règle de calcul dans les trois fonctionnalités.
- **Propositions corrigées :** calcul des jours de retard et gestion de l'heure exacte de soumission.
- **Propositions refusées :** aucune modification inutile de la structure générale du projet.

**Conclusion :** L'IA m'a aidé à identifier les modifications nécessaires et à proposer une solution. J'ai conservé et adapté ses suggestions pour garantir la cohérence des notes dans la correction, le relevé de notes et l'export CSV.