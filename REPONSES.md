# Réponses aux questions de cours – TP N° 3

## 1. Quelle est la différence entre un job et une étape (step) ?
Un **job** est une unité d'exécution isolée qui tourne sur sa propre machine virtuelle (runner) avec son propre système de fichiers. Une **étape (step)** est une action individuelle ou une commande shell exécutée séquentiellement à l'intérieur d'un job.

## 2. Pourquoi les jobs `python`, `node`, `java` et `php` s'exécutent-ils en même temps ? Comment imposer un ordre ?
Par défaut, GitHub Actions exécute tous les jobs en parallèle sur des runners distincts afin de réduire la durée totale du pipeline. Pour imposer un ordre d'exécution séquentiel, on utilise la directive `needs: [nom_du_job]`.

## 3. Pourquoi ne faut-il jamais écrire un mot de passe de production dans le fichier YAML ? Où faut-il le mettre ?
Le fichier YAML est versionné dans le dépôt Git et visible dans l'historique par toute personne ayant accès au code. Les mots de passe et clés sensibles doivent être enregistrés dans les secrets chiffrés du dépôt GitHub (**Settings → Secrets and variables → Actions**) et appelés via `${{ secrets.NOM_DU_SECRET }}`.

## 4. Pourquoi la base de données est-elle recréée à chaque exécution ? Quel est l'avantage pour les tests ?
Chaque job démarre sur un runner neuf et recrée la base afin de partir d'un environnement propre et connu. L'avantage est de garantir l'isolation et la reproductibilité des tests, sans aucun effet de bord lié aux données d'une exécution précédente.

## 5. Quelle est la différence entre un test unitaire et un test d'intégration ? De quel type sont les tests de ce TP ?
Un **test unitaire** vérifie le comportement d'une fonction isolée sans dépendance externe (en simulant la base de données). Un **test d'intégration** vérifie l'interaction réelle entre plusieurs composants (ici, les fonctions applicatives connectées à un vrai serveur PostgreSQL). Les tests de ce TP sont des **tests d'intégration**.
