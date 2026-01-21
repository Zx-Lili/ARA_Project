# Fichiers de Configuration PeerSim pour l'Algorithme Naimi-Tréhel avec Checkpointing

## Vue d'ensemble

Ce répertoire contient 5 fichiers de configuration PeerSim pour simuler l'algorithme de mutual exclusion distribué **Naimi-Tréhel** avec support de **tolérance aux fautes** et **points de reprise (checkpointing)**.

---

## 📋 Description des Configurations

### 1. **config_naimitrethel_basic.txt** - Configuration de Base
**Objectif**: Tester l'algorithme Naimi-Tréhel sans aucun mécanisme de tolérance aux fautes.

**Paramètres clés**:
- Réseau: 5 nœuds
- Durée: 100 000 unités de temps
- Transport: UniformRandomTransport (latence 10-50 ms)
- Protocole: NaimiTrehelAlgo (algorithme standard)
  - Temps en section critique: 1 000 ms
  - Temps entre deux demandes: 5 000 ms
- **Pas de pannes ni de checkpointing**

**Cas d'usage**:
- Vérifier que l'algorithme fonctionne correctement en conditions normales
- Étudier les performances du protocole sans surcharge

---

### 2. **config_naimitrethel_checkpoint.txt** - Configuration avec Checkpointing
**Objectif**: Tester l'algorithme avec points de reprise périodiques mais SANS simulation de pannes.

**Paramètres clés**:
- Réseau: 5 nœuds
- Durée: 100 000 unités de temps
- Protocole: **NaimiTrehelAlgoCheckpointable** (version avec checkpointing)
- Checkpointing: 
  - Algorithme: Juang-Venkatesan
  - Période: tous les 15 000 ms
  - Commençant à: 10 000 ms
- **Pas de pannes**

**Contrôleurs**:
- `CheckpointControler`: Crée périodiquement des points de reprise cohérents

**Cas d'usage**:
- Valider que le checkpointing fonctionne correctement
- Mesurer l'overhead du checkpointing sur les performances
- Préparer le système pour les scénarios avec pannes

---

### 3. **config_naimitrethel_faults.txt** - Configuration avec Pannes et Recovery
**Objectif**: Tester la tolérance aux fautes de base avec pannes contrôlées et recovery automatique.

**Paramètres clés**:
- Réseau: 5 nœuds
- Durée: 100 000 unités de temps
- Nœuds vulnérables: 1 et 2
- Probabilité de panne: 5% à chaque vérification
- Vérification des pannes: tous les 5 000 ms (de 20 000 à 80 000 ms)

**Contrôleurs**:
- `CheckpointControler`: Checkpoints tous les 15 000 ms
- `CrashControler`: Simule des pannes aléatoires
- `FinalControler`: Affiche les statistiques finales

**Cas d'usage**:
- Tester les mécanismes de recovery
- Valider que le système se rétablit après une panne
- Observer le comportement avec pannes intermittentes

---

### 4. **config_naimitrethel_advanced.txt** - Configuration Avancée
**Objectif**: Test intensif avec plusieurs nœuds vulnérables et pannes plus fréquentes.

**Paramètres clés**:
- Réseau: 10 nœuds
- Durée: 150 000 unités de temps
- Nœuds vulnérables: 1, 3, 5, 7, 9 (6 nœuds sur 10)
- Probabilité de panne: 8% (plus agressif)
- Vérification des pannes: tous les 3 000 ms (de 25 000 à 120 000 ms)

**Contrôleurs**:
- `CheckpointControler`: Checkpoints tous les 20 000 ms
- `CrashControler`: Pannes fréquentes et aléatoires
- `MonitoringControler`: Monitoring continu tous les 10 000 ms
- `FinalControler`: Statistiques finales

**Cas d'usage**:
- Test de robustesse sous charge
- Vérifier la scalabilité avec plus de nœuds
- Évaluer le comportement avec pannes multiples simultanées

---

### 5. **config_naimitrethel_stress.txt** - Stress Test
**Objectif**: Test de performance et de fiabilité sous charge maximale.

**Paramètres clés**:
- Réseau: 20 nœuds (réseau large)
- Durée: 200 000 unités de temps
- Nœuds vulnérables: 12 nœuds sur 20 (60%)
- Probabilité de panne: 10% (très agressif)
- Vérification des pannes: tous les 2 000 ms (très fréquent)
- Niveau de log: WARNING (pour performance)

**Contrôleurs**:
- `CheckpointControler`: Checkpoints tous les 12 000 ms
- `CrashControler`: Pannes très fréquentes
- `FinalControler`: Statistiques finales

**Cas d'usage**:
- Tester la limite de performance du système
- Valider la stabilité sous charge maximale
- Mesurer les temps de recovery dans les pires cas
- Benchmark du système

---

## 🔧 Paramètres Expliqués

### Paramètres Globaux
```
network.size N              # Nombre de nœuds du système
simulation.endtime T        # Durée totale de la simulation (en unités de temps)
random.seed S               # Graine du générateur aléatoire (pour reproductibilité)
simulation.experiments E    # Nombre de fois où la simulation est exécutée
loglevel L                  # Niveau de log (FINE, INFO, WARNING)
```

### Transport
```
protocol.transport.mindelay D_min    # Latence minimale des messages
protocol.transport.maxdelay D_max    # Latence maximale des messages
```

### Algorithme Naimi-Tréhel
```
protocol.naimitrethel.timeCS T_cs        # Durée de la section critique
protocol.naimitrethel.timeBetweenCS T_between  # Temps entre deux demandes
```

### Checkpointing (Juang-Venkatesan)
```
protocol.juang.timecheckpointing T_ckpt  # Paramètre de timing du checkpointing
```

### Pannes (CrashControler)
```
control.crash.faulty_nodes N1_N2_...     # Nœuds pouvant avoir des pannes (séparés par _)
control.crash.probacrash P                # Probabilité de panne (0.0 à 1.0)
control.crash.from T_start                # Date de début des vérifications
control.crash.until T_end                 # Date de fin des vérifications
control.crash.step T_step                 # Intervalle entre les vérifications
```

---

## 🚀 Comment Utiliser

### Avec Eclipse:
1. Clic droit sur le projet → Run As → Run Configurations
2. Arguments → Program Arguments:
   ```
   config_naimitrethel_basic.txt
   ```
   (ou remplacer par le nom du fichier de config choisi)

### Ligne de commande:
```bash
cd /home/zheng/M2/ARA/prise_en_main_peersim/ARA_Project
java -cp bin:peersim-1.0.5.jar peersim.Simulator config_naimitrethel_basic.txt
```

---

## 📊 Résultats Attendus

### Configuration de Base
- Tous les nœuds exécutent leurs sections critiques dans l'ordre correct
- Pas de deadlock
- Affichage des transitions d'état

### Avec Checkpointing
- Création de points de reprise à intervalle régulier
- État sauvegardé et vérifiable
- Overhead observable en logs

### Avec Pannes et Recovery
- Détection des pannes
- Exécution automatique du recovery
- Restauration à partir des points de reprise
- Reprise normale après le recovery

### Stress Test
- Système reste stable même avec 20 nœuds et 60% vulnérables
- Tous les recoveries se terminent correctement
- Performance mesurable en logs

---

## 🔍 Monitoring et Logs

Les contrôleurs affichent des messages de log pour suivre:
- Initialisation du système
- Création de checkpoints
- Occurrence de pannes
- Début et fin des recoveries
- État final des nœuds (OK, DOWN, DEAD)

### Interpréter les logs:

```
INFO: Initialisation du système                    # Démarrage
INFO: Checkpoint créé pour le nœud X               # Point de reprise créé
INFO: X EST EN PANNE !!!!!                         # Panne détectée
INFO: Beginning recovery process                    # Début du recovery
INFO: Fin de la simulation                         # Fin
```

---

## 📝 Notes Importantes

1. **Reproductibilité**: Utiliser le même `random.seed` garantit les mêmes pannes et événements
2. **Scalabilité**: Les configs avancées et stress test testent des systèmes plus grands
3. **Recovery**: Le temps de recovery dépend de l'algorithme Juang-Venkatesan implémenté
4. **Tolérance aux fautes**: Seuls les nœuds listés dans `faulty_nodes` peuvent avoir des pannes

---

## 🎯 Recommandations

| Objectif | Configuration |
|----------|----------------|
| Test initial | `config_naimitrethel_basic.txt` |
| Validation du checkpointing | `config_naimitrethel_checkpoint.txt` |
| Test de fiabilité | `config_naimitrethel_faults.txt` |
| Test robustesse | `config_naimitrethel_advanced.txt` |
| Benchmark performance | `config_naimitrethel_stress.txt` |

---

## 📚 Références

- **Algorithme Naimi-Tréhel**: Algorithme distribué pour la mutual exclusion
- **Juang-Venkatesan**: Algorithme pour trouver une ligne de recouvrement cohérente
- **PeerSim**: Simulateur à événements discrets pour systèmes répartis

---

**Créé pour**: Projet ARA - Systèmes Répartis et Tolérance aux Fautes
**Date**: Janvier 2026
