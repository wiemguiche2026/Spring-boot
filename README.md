# AutoLoc : TP DTO, Validator, Keywords et JPQL

## Lancer
1. IntelliJ : File > Open > dossier AutoLoc, puis « Load Maven Project ». JDK 17 ou plus.
2. Démarrer MySQL et adapter `src/main/resources/application.properties` (utilisateur, mot de passe).
   La base `autoloc_tp` est créée automatiquement et remplie au premier lancement.
3. Maven : `clean package`, puis lancer `AutoLocApplication`.
4. Swagger UI : http://localhost:8080/api/swagger-ui.html

## Tests à capturer (Swagger UI)
| Étape | Appel | Attendu |
|---|---|---|
| 4 | GET /vehicules/1 | 200, agenceNom et equipements |
| 4 | GET /vehicules | 200, liste résumée |
| 4 | POST /vehicules (corps ci-dessous) | 201, statut DISPONIBLE |
| 4 | POST avec agenceId 999 et immatriculation 126TU1000 | 404 |
| 5 | immatriculation "" | 400 |
| 5 | immatriculation "ABC" | 400 |
| 5 | tarifJournalier -5 et sans categorie | 400, deux erreurs |
| 5 | sans agenceId | 400 |
| 6 | Reposter le même véhicule | 409 |

Corps valide :
```json
{"immatriculation":"125TU5005","marque":"Kia","modele":"Rio","categorie":"CITADINE","tarifJournalier":95,"agenceId":1}
```

Keywords : marque `Renault` ; categorie/statut `SUV` / `DISPONIBLE` ; tarif `80` / `160` ; modele `cli` ;
categories `SUV,BERLINE` ; existe `120TU1001` ; nombre `DISPONIBLE` ; moins-chers ; agence `1` ; sans-agence.

Jointures : ville `Tunis` ; equipement `GPS` ; equipements/min `2` ; client `1` ; jamais-reserves ;
maintenance `2026-12-05` ; details `1` ; agences/nombre.

Les identifiants 1 supposent une base neuve. Capturer aussi les logs SQL de GET /vehicules/1 (J7).

## Réponses aux questions
1. L'id est généré par la base et le statut est fixé par le serveur (DISPONIBLE à la création) :
   le client ne doit pas pouvoir les imposer. Ils sont utiles en lecture, donc présents dans la réponse.
2. L'agence et les équipements sont chargés à la demande (LAZY). Ils ne sont accessibles que tant que la
   session Hibernate est ouverte, donc dans la transaction. Dans le contrôleur (open-in-view désactivé),
   on obtiendrait une LazyInitializationException.
3. Les règles du DTO concernent les données reçues par l'API et peuvent varier selon l'opération. Les erreurs
   sont détectées avant le service, et l'entité reste indépendante de la couche web.

## J7 : comparaison SQL
Avec findById, l'agence puis les équipements sont chargés par des requêtes supplémentaires.
Avec J7 (JOIN FETCH), une seule requête charge le tout. À vérifier dans vos logs.

## Git
    git add .
    git commit -m "Atelier Vehicule_DTO_Validator_Keywords"
    git push
