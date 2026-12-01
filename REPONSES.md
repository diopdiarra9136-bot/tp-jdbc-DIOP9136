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



## Partie 2

**5.** Message obtenu avec un mauvais mot de passe :
(`java.sql.SQLException: Access denied for user 'isep'@'localhost' (using password: YES)`
MySQL refuse la connexion, donc getConnection lève une SQLException.")

**6.** Sans la dépendance mysql-connector-j, j'obtiens :
`java.sql.SQLException: No suitable driver found for jdbc:mysql://localhost:3306/isepcash?allowPublicKeyRetrieval=true&useSSL=false`
Le code compile car il utilise seulement java.sql, mais à l'exécution
DriverManager ne trouve aucun pilote pour une URL jdbc:mysql.


**7.** Tout ce qui est poussé sur GitHub peut être lu, surtout dans un dépôt
public. Le mot de passe reste aussi dans l'historique, même si on le supprime
ensuite. Quelqu'un pourrait l'utiliser pour accéder à la base.
## Partie 3

**8.** DROP TABLE IF EXISTS supprime l'ancienne table avant de la recréer.
Sans cette ligne, au deuxième lancement, CREATE TABLE échoue avec l'erreur
"Table 'compte' already exists".

**9.** colonnes() utilise executeQuery car SHOW COLUMNS renvoie des lignes,
qu'on lit dans un ResultSet. executeUpdate renvoie seulement un nombre de
lignes touchées.

## Partie 4

**10.** Le doublon provoque une java.sql.SQLIntegrityConstraintViolationException :
`Duplicate entry '771234567' for key 'compte.PRIMARY'`.
numero est la clé primaire : MySQL refuse deux comptes avec le même numéro.

**11.** L'ajout de Ndeye N'Diaye échoue avec une erreur de syntaxe SQL
(SQLSyntaxErrorException) :
`You have an error in your SQL syntax; ... near 'Diaye', 'STD', 0)' at line 1`.
L'apostrophe de N'Diaye ferme la chaîne SQL trop tôt : MySQL lit la suite
comme du code SQL.

## Partie 5

**12.** Sans rs.next(), le curseur est placé avant la première ligne :
rs.getString("numero") lève une SQLException ("Before start of result set").

**13.** numero est la clé primaire : la requête renvoie au maximum une ligne.
Un if (rs.next()) suffit donc : vrai si le compte existe, sinon on renvoie null.

**14.** Avec SUM, c'est MySQL qui calcule et il ne renvoie que le résultat.
On évite de transférer tous les comptes et de les charger en mémoire,
ce qui est plus rapide quand la table est grande.

## Partie 6

**15.** Avec solde = solde + 50000, MySQL lit et modifie le solde en une seule
requête. Si on lit le solde en Java puis qu'on l'écrit, un autre programme peut
le modifier entre les deux, et sa modification serait perdue.

**16.** Sans WHERE, tous les comptes recevraient le bonus, pas seulement les PRM.
La méthode aurait renvoyé 5 au lieu de 2.


## Partie 7

**17.** DELETE FROM compte supprime les lignes (toutes si aucun WHERE) mais
garde la table et sa structure ; on peut le filtrer avec WHERE. TRUNCATE TABLE
vide la table d'un coup, plus vite, sans WHERE. DROP TABLE supprime la table
elle-même, structure comprise.

**18.** J'exécute d'abord un SELECT avec le même WHERE, pour voir quelles lignes
seraient supprimées avant de lancer le DELETE.


## Partie 7

**17.** DELETE FROM compte supprime les lignes (toutes si aucun WHERE) mais
garde la table et sa structure ; on peut le filtrer avec WHERE. TRUNCATE TABLE
vide la table d'un coup, plus vite, sans WHERE. DROP TABLE supprime la table
elle-même, structure comprise.

**18.** J'exécute d'abord un SELECT avec le même WHERE, pour voir quelles lignes
seraient supprimées avant de lancer le DELETE.


## Partie 8

**19.** Les comptes existaient avant l'ajout de ville : MySQL remplit les lignes
existantes avec la valeur par défaut 'Dakar'. La colonne courriel n'a ni NOT NULL
ni valeur par défaut, donc elle vaut NULL.

**20.** MySQL refuse la modification avec une erreur du type "Data too long for
column 'titulaire'", car des titulaires ont plus de 5 caractères. C'est une
protection : on ne perd pas de données par erreur.

**21.** lister() fonctionne encore car la requête SELECT étoile ne dépend pas de
courriel, et la classe Compte lit seulement numero, titulaire, type et solde.
Si on supprimait la colonne solde, rs.getLong("solde") échouerait, ainsi que
l'INSERT, les UPDATE de solde et les statistiques.

## Partie 8

**19.** Les comptes existaient avant l'ajout de ville : MySQL remplit les lignes
existantes avec la valeur par défaut 'Dakar'. La colonne courriel n'a ni NOT NULL
ni valeur par défaut, donc elle vaut NULL.

**20.** MySQL refuse la modification avec une erreur du type "Data too long for
column 'titulaire'", car des titulaires ont plus de 5 caractères. C'est une
protection : on ne perd pas de données par erreur.

**21.** lister() fonctionne encore car la requête SELECT étoile ne dépend pas de
courriel, et la classe Compte lit seulement numero, titulaire, type et solde.
Si on supprimait la colonne solde, rs.getLong("solde") échouerait, ainsi que
l'INSERT, les UPDATE de solde et les statistiques.
