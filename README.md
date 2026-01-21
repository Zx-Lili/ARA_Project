# ARA Project - Distributed Systems with Fault Tolerance

> **Naimi-Tréhel Algorithm with Checkpointing and Recovery using PeerSim Simulator**

[![License](https://img.shields.io/badge/License-Academic-blue.svg)](#license)
![Java](https://img.shields.io/badge/Java-8+-orange.svg)
![PeerSim](https://img.shields.io/badge/PeerSim-1.0.5-green.svg)

## 🎯 Project Overview

This project implements a **distributed mutual exclusion algorithm** with **fault tolerance** and **automatic recovery** using the **PeerSim simulator**. The system demonstrates key concepts in distributed systems including:

- 🔒 **Mutual Exclusion** - Naimi-Tréhel algorithm
- 💾 **Checkpointing** - Juang-Venkatesan recovery line algorithm
- ⚡ **Fault Tolerance** - Automatic crash detection and recovery
- 📊 **Event-Driven Simulation** - PeerSim framework

## ✨ Features

- ✅ Distributed mutual exclusion protocol implementation
- ✅ Periodic checkpointing with coherent recovery lines
- ✅ Automatic fault detection and node recovery
- ✅ Scalable from 5 to 20+ nodes
- ✅ 5 pre-configured simulation scenarios
- ✅ Comprehensive logging and monitoring
- ✅ Complete documentation

## 📁 Project Structure

```
ARA_Project/
├── src/ara/
│   ├── util/                      # Utility classes
│   │   ├── Constantes.java        # Logging configuration
│   │   ├── FIFOTransport.java     # FIFO transport layer
│   │   ├── Message.java           # Base message class
│   │   └── MyRandom.java          # Random utilities
│   └── projet/
│       ├── mutex/                 # Mutual exclusion algorithm
│       │   ├── NaimiTrehelAlgo.java                    # Main algorithm
│       │   ├── NaimiTrehelAlgoCheckpointable.java      # Checkpointable version
│       │   ├── InitNaimiTrehelAlgo.java                # Initialization controller
│       │   └── InternalEvent.java                      # Internal events
│       └── checkpointing/         # Checkpointing framework
│           ├── Checkpointable.java                # Interface for checkpointable protocols
│           ├── Checkpointer.java                  # Interface for checkpoint managers
│           ├── NodeState.java                     # State storage
│           ├── CrashControler.java                # Fault injection controller
│           ├── CheckpointControler.java           # Checkpoint creation controller
│           ├── FinalControler.java                # Final statistics controller
│           ├── MonitoringControler.java           # System monitoring controller
│           └── algorithm/
│               └── JuangVenkatesanAlgo.java       # Recovery line algorithm
├── bin/                          # Compiled classes
├── config_*.txt                  # 5 simulation configurations
├── README.md                     # This file
├── SUMMARY.md                    # Summary of configurations
├── README_CONFIGURATIONS.md      # Detailed config documentation
└── EXECUTION_GUIDE.md            # Execution and troubleshooting guide
```

## 🚀 Quick Start

### Prerequisites

```bash
# Java 8 or higher
java -version

# PeerSim 1.0.5
wget http://downloads.sourceforge.net/project/peersim/peersim-1.0.5.zip
unzip peersim-1.0.5.zip
```

### Installation

```bash
# Clone repository
git clone https://github.com/yourusername/ARA-Project.git
cd ARA_Project

# Compile
javac -d bin -cp ".:~/peersim/lib/*" \
    src/ara/util/*.java \
    src/ara/projet/checkpointing/*.java \
    src/ara/projet/checkpointing/algorithm/*.java \
    src/ara/projet/mutex/*.java
```

### Run Simulations

```bash
# Basic simulation (no faults)
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_basic.txt

# With checkpointing
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_checkpoint.txt

# With faults and recovery ⭐ RECOMMENDED
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_faults.txt

# Advanced robustness testing
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_advanced.txt

# Stress test (20 nodes)
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_stress.txt
```

## 📊 Available Configurations

| Config | Nodes | Faults | Checkpointing | Recovery | Use Case |
|--------|-------|--------|---------------|----------|----------|
| **basic** | 5 | ❌ | ❌ | ❌ | Baseline algorithm testing |
| **checkpoint** | 5 | ❌ | ✅ | ❌ | Checkpointing validation |
| **faults** | 5 | ✅ | ✅ | ✅ | Fault tolerance demo |
| **advanced** | 10 | ✅ | ✅ | ✅ | Robustness testing |
| **stress** | 20 | ✅ | ✅ | ✅ | Performance benchmark |

## 🔑 Key Concepts

### Naimi-Tréhel Algorithm
A distributed mutual exclusion algorithm that:
- Uses a token-based approach
- Maintains a request queue
- Ensures fairness and deadlock-free execution
- Minimizes message overhead

### Juang-Venkatesan Recovery Algorithm
Ensures a **consistent recovery line** by:
- Finding the latest consistent checkpoint for each node
- Avoiding orphan messages (messages received but sender not in same round)
- Enabling safe restart from checkpoints

### Checkpointing
Periodic snapshots capture:
- Current algorithm state (tranquil, requesting, inCS)
- Request queues
- Token holder information
- Message counters

## 📈 Monitoring

The system provides comprehensive logging:

```
INFO: Initialisation du système                    # Startup
INFO: Node 0 executing its CS num 0               # CS execution
INFO: Checkpoint créé pour le nœud 1              # Checkpoint creation
INFO: 2 EST EN PANNE !!!!!                        # Fault detection
INFO: Beginning recovery process                   # Recovery start
INFO: FIN DE LA SIMULATION                        # Completion
```

## 🔧 Configuration Parameters

### Global
- `network.size` - Number of nodes
- `simulation.endtime` - Total simulation time (ms)
- `random.seed` - RNG seed (for reproducibility)
- `loglevel` - Log verbosity (FINE, INFO, WARNING)

### Transport
- `protocol.transport.mindelay` - Minimum message latency
- `protocol.transport.maxdelay` - Maximum message latency

### Checkpointing
- `protocol.juang.timecheckpointing` - Checkpoint interval parameter

### Faults
- `control.crash.faulty_nodes` - Vulnerable node IDs
- `control.crash.probacrash` - Fault probability (0.0-1.0)
- `control.crash.step` - Fault check interval

See `README_CONFIGURATIONS.md` for complete parameter documentation.

## 📚 Documentation

- **SUMMARY.md** - Quick overview of all created files
- **README_CONFIGURATIONS.md** - Detailed configuration guide
- **EXECUTION_GUIDE.md** - Installation, compilation, execution, and troubleshooting

## 🧪 Testing Scenarios

### Scenario 1: Validate Algorithm
```bash
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_basic.txt
```
✅ All nodes should enter their critical sections correctly

### Scenario 2: Test Checkpointing
```bash
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_checkpoint.txt
```
✅ Should see periodic "Checkpoint créé" messages

### Scenario 3: Fault Tolerance Demo
```bash
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_faults.txt
```
✅ Observe faults and automatic recovery

### Scenario 4: Robustness
```bash
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_advanced.txt
```
✅ Handle multiple simultaneous faults

### Scenario 5: Performance
```bash
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_stress.txt
```
✅ Stable with 20 nodes and 60% fault rate

## 💡 Tips & Tricks

### Increase verbosity
```
loglevel FINE  # in config file
```

### Redirect logs to file
```bash
java -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_faults.txt > output.log 2>&1
```

### Increase heap for stress test
```bash
java -Xmx2G -cp bin:~/peersim/lib/*:. peersim.Simulator config_naimitrethel_stress.txt
```

### Make simulations reproducible
```
random.seed 42  # Same seed = same faults
```

## 🤝 Contributing

This is an academic project for M2 ARA (Systèmes Répartis et Tolérance aux Fautes).
Contributions and improvements are welcome!

## 📖 References

- **Naimi-Tréhel** - "On Some Distributed Algorithms for Mutual Exclusion in Shared Memory"
- **Juang-Venkatesan** - "Crash Recovery with Little Overhead"
- **PeerSim** - http://peersim.sourceforge.net/
- **Courseware** - Expérimentation des systèmes distribués (LIP6)

## 📝 License

Academic Project - M2 ARA - Université Pierre et Marie Curie

## 👤 Author

**Zheng** - M2 Student  
Distributed Systems & Fault Tolerance Course

---

**Last Updated:** January 2026

**Status:** ✅ Complete with 5 configuration files and full documentation
