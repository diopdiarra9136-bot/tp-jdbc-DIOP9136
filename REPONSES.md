# Réponses - TP JDBC IsepCash

## Partie 1

**1.** groupId identifie l'organisation qui produit le projet (sn.isep.dbe),
artifactId est le nom du projet (isepcash-jdbc) et version indique sa version
(1.0-SNAPSHOT : en cours de développement). Les trois identifient le projet
de façon unique.

**2.** Maven a rangé le fichier dans son dépôt local :
`C:\Users\TBM\.m2\repository\com\mysql\mysql-connector-j\9.1.0\mysql-connector-j-9.1.0.jar`

**3.** La dépendance com.google.protobuf:protobuf-java apparaît sans que je
l'aie écrite. C'est une dépendance transitive : mysql-connector-j en a besoin
(pour le protocole X de MySQL), donc Maven la télécharge automatiquement.

**4.** Le dossier target contient les fichiers générés par Maven, notamment
les classes compilées (target/classes). On ne le pousse pas sur GitHub car
il peut être reconstruit à partir du code source.
