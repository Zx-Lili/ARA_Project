package ara.projet.checkpointing;

import static ara.util.Constantes.log;

import peersim.core.Control;
import peersim.core.Network;
import peersim.core.Node;

/**
 * Module de contrôle de finalisation - Affiche les statistiques finales
 * de la simulation
 */
public class FinalControler implements Control {

	public FinalControler(String prefix) {
		// Pas de paramètres à récupérer
	}

	@Override
	public boolean execute() {
		log.info("========================================");
		log.info("FIN DE LA SIMULATION");
		log.info("========================================");
		log.info("Temps final: " + peersim.core.CommonState.getTime());
		log.info("Nombre total de nœuds: " + Network.size());

		int nb_dead_nodes = 0;
		int nb_down_nodes = 0;

		for (int i = 0; i < Network.size(); i++) {
			Node node = Network.get(i);
			if (node.getFailState() == peersim.core.Fallible.DEAD) {
				nb_dead_nodes++;
			} else if (node.getFailState() == peersim.core.Fallible.DOWN) {
				nb_down_nodes++;
			}
		}

		log.info("Nœuds opérationnels: " + (Network.size() - nb_dead_nodes - nb_down_nodes));
		log.info("Nœuds en panne temporaire: " + nb_down_nodes);
		log.info("Nœuds en panne définitive: " + nb_dead_nodes);
		log.info("========================================");

		return false;
	}

}
