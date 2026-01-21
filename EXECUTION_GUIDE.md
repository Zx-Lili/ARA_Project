# Guide d'Exécution - Simulations PeerSim

## ✅ Prérequis

1. **Java JDK** (version 8+)
2. **PeerSim 1.0.5** - Téléchargeable depuis [SourceForge](http://downloads.sourceforge.net/project/peersim/peersim-1.0.5.zip)
3. **Eclipse IDE** (optionnel mais recommandé)
4. Le projet ARA_Project configuré avec PeerSim en BuildPath

---

## 📦 Installation de PeerSim

### Étape 1: Télécharger et extraire
```bash
cd ~
wget http://downloads.sourceforge.net/project/peersim/peersim-1.0.5.zip
unzip peersim-1.0.5.zip
```

### Étape 2: Configurer dans Eclipse
1. Clic droit sur le projet ARA_Project → Build Path → Configure Build Path
2. Onglet "Libraries" → Add External JARs
3. Sélectionner tous les JAR de `~/peersim/lib/`
4. Vérifier que les JARs apparaissent dans "Referenced Libraries"

---

## 🔨 Compilation

### Depuis la ligne de commande:
```bash
cd /home/zheng/M2/ARA/prise_en_main_peersim/ARA_Project

# Compiler tous les fichiers
javac -d bin -cp ".:bin:~/peersim/lib/*" \
    src/ara/util/*.java \
    src/ara/projet/checkpointing/*.java \
    src/ara/projet/checkpointing/algorithm/*.java \
    src/ara/projet/mutex/*.java
```

### Depuis Eclipse:
- Menu Project → Build Project (ou Ctrl+B)
- La compilation doit se faire automatiquement

---

## 🚀 Exécution des Simulations

### Via Eclipse (Recommandé):

1. **Configuration du lanceur**:
   - Run → Run Configurations
   - Main class: `peersim.Simulator`
   - Program arguments: `config_naimitrethel_basic.txt`
   - Working directory: `${project_loc}`

2. **Lancer la simulation**:
   - Run → Run (Ctrl+F11)

### Via ligne de commande:

```bash
cd /home/zheng/M2/ARA/prise_en_main_peersim/ARA_Project

# Configuration de base (pas de pannes)
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_basic.txt

# Avec checkpointing
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_checkpoint.txt

# Avec pannes et recovery
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_faults.txt

# Configuration avancée
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_advanced.txt

# Stress test
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_stress.txt
```

---

## 📊 Interpréter les Résultats

### Logs Importants

**Initialisation**:
```
INFO: Initialisation du système
INFO: Nombre de nœuds: 5
```

**Exécution**:
```
INFO: Node 0 executing its CS num 0 : next= ...
INFO: Node 0 global counter = 1
```

**Checkpointing**:
```
INFO: Création d'un point de reprise global
INFO: Checkpoint créé pour le nœud 0
```

**Pannes**:
```
INFO: 1 EST EN PANNE !!!!!
INFO: Beginning recovery process
INFO: Recovery completed
```

**Finalisation**:
```
INFO: FIN DE LA SIMULATION
INFO: Nœuds opérationnels: 5
INFO: Nœuds en panne temporaire: 0
INFO: Nœuds en panne définitive: 0
```

---

## 🎯 Exemples de Scénarios à Tester

### Scénario 1: Fonctionnement Normal
```bash
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_basic.txt
```
**Attendus**: Tous les nœuds entrent en section critique correctement

### Scénario 2: Vérifier le Checkpointing
```bash
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_checkpoint.txt
```
**Attendus**: Messages "Checkpoint créé" périodiquement

### Scénario 3: Tester la Tolérance aux Fautes
```bash
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_faults.txt
```
**Attendus**: 
- Pannes détectées (après 20 000 ms)
- Processus de recovery lancé
- Reprendre l'exécution après recovery

### Scénario 4: Test de Robustesse
```bash
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_advanced.txt
```
**Attendus**: 
- Multiple nœuds en panne simultanées
- Tous les recoveries réussissent
- Pas de deadlock

### Scénario 5: Stress Test
```bash
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_stress.txt
```
**Attendus**:
- Système résiste à 20 nœuds
- 60% des nœuds peuvent tomber en panne
- Performance mesurable
- Aucune anomalie

---

## 🔍 Modification des Configurations

Pour adapter les configurations à vos besoins:

### Augmenter la durée:
```
simulation.endtime 200000  # Au lieu de 100000
```

### Changer le nombre de nœuds:
```
network.size 10  # Au lieu de 5
```

### Augmenter la fréquence des pannes:
```
control.crash.probacrash 0.15  # Au lieu de 0.05 (15% au lieu de 5%)
```

### Changer les nœuds vulnérables:
```
control.crash.faulty_nodes 0_1_2_3  # Nœuds 0,1,2,3 peuvent avoir des pannes
```

### Augmenter la fréquence de checkpointing:
```
control.checkpoint.step 8000  # Au lieu de 15000 (plus fréquent)
```

---

## ⚠️ Troubleshooting

### Erreur: "ClassNotFoundException: peersim.Simulator"
**Solution**: Ajouter les JARs PeerSim au classpath:
```bash
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_basic.txt
```

### Erreur: "File not found: config_naimitrethel_basic.txt"
**Solution**: Vérifier que vous êtes dans le bon répertoire:
```bash
cd /home/zheng/M2/ARA/prise_en_main_peersim/ARA_Project
ls config_*.txt  # Vérifier que les fichiers existent
```

### Logs vides ou incomplets
**Solution**: Changer le niveau de log à INFO:
```
loglevel INFO  # Dans le fichier de config
```

### Pannes ne se produisent jamais
**Solution**: Vérifier que:
1. `control.crash.faulty_nodes` est défini
2. `control.crash.from` et `control.crash.until` englobent la période désirée
3. `control.crash.step` est assez petit pour avoir des vérifications

---

## 📈 Mesurer les Performances

### Temps d'exécution:
```bash
time java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_basic.txt
```

### Avec profiling (si disponible):
```bash
java -cp bin:~/peersim/lib/*:. -Xprof peersim.Simulator config_naimitrethel_advanced.txt
```

---

## 📝 Notes Supplémentaires

1. **Reproductibilité**: Utiliser le même `random.seed` donne les mêmes résultats
2. **Logs**: Les logs sont affichés sur stdout, peuvent être redirigés:
   ```bash
   java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_faults.txt > output.log 2>&1
   ```
3. **Performance**: Les configs stress test peuvent prendre du temps, être patient
4. **Memory**: Pour les stress tests avec 20 nœuds, augmenter la mémoire JVM:
   ```bash
   java -Xmx2G -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_stress.txt
   ```

---

## 🎓 Concept Clé: Points de Reprise Cohérents

L'algorithme Juang-Venkatesan garantit une **ligne de recouvrement cohérente**:
- Tous les nœuds reviennent à un état antérieur
- Les dépendances causales entre les événements sont préservées
- Aucun message fantôme (orphelin)
- Exécution peut reprendre de manière sûre

---

**Problèmes ou questions?** Consultez le README_CONFIGURATIONS.md
