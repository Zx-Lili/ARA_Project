package ara.projet.mutex;

import static ara.util.Constantes.log;

import peersim.config.Configuration;
import peersim.core.Control;
import peersim.core.Network;
import peersim.core.Node;

/**
 * Module de contrôle d'initialisation pour l'algorithme Naimi-Tréhel
 * Initialise chaque nœud du système avec le protocole Naimi-Tréhel
 */
public class InitNaimiTrehelAlgo implements Control {

	private static final String PAR_NT_PID = "nt_pid";
	private final int nt_pid;

	public InitNaimiTrehelAlgo(String prefix) {
		nt_pid = Configuration.getPid(prefix + "." + PAR_NT_PID);
	}

	@Override
	public boolean execute() {
		log.info("========================================");
		log.info("Initialisation du système");
		log.info("Nombre de nœuds: " + Network.size());
		log.info("========================================");

		for (int i = 0; i < Network.size(); i++) {
			Node node = Network.get(i);
			NaimiTrehelAlgo nt = (NaimiTrehelAlgo) node.getProtocol(nt_pid);
			log.info("Initialisation du nœud " + node.getID());
		}

		return false;
	}

}
