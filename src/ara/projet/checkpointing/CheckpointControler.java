package ara.projet.checkpointing;

import static ara.util.Constantes.log;

import peersim.config.Configuration;
import peersim.core.Control;
import peersim.core.Network;
import peersim.core.Node;

/**
 * Module de contrôle pour créer des points de reprise périodiques
 * dans l'algorithme de checkpointing
 */
public class CheckpointControler implements Control {

	private static final String PAR_JUANG_PID = "juang_pid";
	private final int juang_pid;

	public CheckpointControler(String prefix) {
		juang_pid = Configuration.getPid(prefix + "." + PAR_JUANG_PID);
	}

	@Override
	public boolean execute() {
		log.info("========================================");
		log.info("Création d'un point de reprise global");
		log.info("Temps: " + peersim.core.CommonState.getTime());
		log.info("========================================");

		for (int i = 0; i < Network.size(); i++) {
			Node node = Network.get(i);
			Checkpointer checkpointer = (Checkpointer) node.getProtocol(juang_pid);
			if (node.getFailState() == peersim.core.Fallible.OK) {
				checkpointer.createCheckpoint(node);
				log.fine("Checkpoint créé pour le nœud " + node.getID());
			}
		}

		return false;
	}

}
