# Journal IA — Notification des étudiants par SMS

**Outil utilisé : ChatGPT, dans IntelliJ IDEA**

## Changement : ajout d'une notification SMS lors de la publication des notes

### Échange 1 — 20:06

**Demande :** « Le client souhaite que l'étudiant reçoive aussi un SMS lorsque l'enseignant publie une note. Le fournisseur SMS n'étant pas encore choisi, il faut simuler son envoi dans les logs. »

**Proposition :** L'IA a proposé de créer une interface `SmsService` et une classe `ConsoleSmsService` pour simuler l'envoi du SMS. Elle a également proposé de gérer les erreurs afin qu'une panne SMS n'empêche pas l'enregistrement de la note.

**Décision : proposition adaptée.**

**Pourquoi :** La solution proposée était intéressante, mais la contrainte du projet ne permettait pas de créer de nouveaux fichiers Java. J'ai donc cherché une solution directement intégrable dans `SubmissionController.java`.

### Échange 2 — 20:10

**Demande :** « Existe-t-il d'autres moyens sans créer de nouveaux fichiers ? »

**Proposition :** L'IA a proposé plusieurs possibilités : utiliser une méthode privée, une expression lambda avec `Consumer` ou un bean Spring.

**Décision : proposition de méthode privée étudiée, mais non retenue.**

**Pourquoi :** Je souhaitais également examiner une solution utilisant `static`, qui permettrait de simuler l'envoi sans créer d'objet supplémentaire.

### Échange 3 — 20:15

**Demande :** « Est-ce qu'il existe une solution avec `static` ? »

**Proposition :** L'IA a proposé une méthode `static` pour afficher le SMS dans les logs avec `System.out.println()`, ainsi qu'un mécanisme permettant de simuler une panne avec une exception.

**Décision : solution adaptée et retenue.**

**Pourquoi :** J'ai choisi d'utiliser une interface `SmsSender` et une classe interne `ConsoleSmsSender` déclarée `static` dans `SubmissionController.java`. Cette solution respecte la contrainte de ne pas créer de nouveaux fichiers Java et permet de séparer la simulation SMS du traitement de la notation.

### Échange 4 — 20:20

**Demande :** « Pourquoi l'envoi de SMS est-il toujours en erreur ? »

**Proposition :** L'IA a proposé de vérifier l'injection du service SMS, le numéro de téléphone enregistré dans PostgreSQL et la requête SQL qui récupère les informations de l'étudiant. Elle a également proposé d'ajouter des messages de diagnostic dans les logs.

**Décision : vérifications conservées.**

**Pourquoi :** Ces vérifications permettent de déterminer si le problème vient d'un numéro absent, d'une erreur d'injection ou d'une exception pendant l'envoi. J'ai également vérifié que le numéro récupéré correspond bien à l'étudiant associé à la soumission notée.

### Échange 5 — 20:25

**Demande :** « Je veux aussi afficher un message dans les logs lorsqu'il n'y a aucune erreur. »

**Proposition :** L'IA a proposé d'afficher un message supplémentaire confirmant la réussite de l'envoi simulé.

**Décision : proposition non retenue.**

**Pourquoi :** L'implémentation `ConsoleSmsSender` affiche déjà le contenu du SMS dans les logs lorsque l'envoi simulé réussit. Ajouter un deuxième message de confirmation serait redondant. J'ai donc conservé uniquement l'affichage du SMS et le message d'erreur en cas d'échec.

## Bilan

- **Fichier concerné :** `SubmissionController.java`.
- **Modifications :** ajout de l'interface `SmsSender`, de la classe interne `ConsoleSmsSender` déclarée `static`, récupération du numéro de téléphone de l'étudiant et appel du service SMS après la publication de la note.
- **Propositions conservées :** simulation de l'envoi SMS dans les logs et utilisation de `try/catch` pour intercepter les erreurs.
- **Propositions adaptées :** intégration de l'interface et de son implémentation dans le même fichier Java, sans créer de nouveaux fichiers.
- **Propositions refusées :** création de nouveaux fichiers et ajout d'un deuxième message de confirmation en cas de succès, car le SMS lui-même apparaît déjà dans les logs.

**Conclusion :** ChatGPT m'a aidé à comparer plusieurs approches pour intégrer une notification SMS sans modifier la structure générale du projet. J'ai retenu une solution avec une interface et une implémentation interne `static`, tout en conservant l'envoi de l'email existant. La gestion des exceptions permet à l'échec du SMS de ne pas empêcher la publication de la note.