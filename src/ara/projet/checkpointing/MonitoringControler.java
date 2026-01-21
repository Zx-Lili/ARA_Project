package ara.projet.checkpointing;

import static ara.util.Constantes.log;

import peersim.core.Control;
import peersim.core.CommonState;
import peersim.core.Network;
import peersim.core.Node;

/**
 * Module de contrôle de monitoring - Affiche périodiquement l'état du système
 * et des statistiques de santé des nœuds
 */
public class MonitoringControler implements Control {

	public MonitoringControler(String prefix) {
		// Pas de paramètres spécifiques
	}

	@Override
	public boolean execute() {
		long current_time = CommonState.getTime();
		int nb_ok = 0;
		int nb_down = 0;
		int nb_dead = 0;

		for (int i = 0; i < Network.size(); i++) {
			Node node = Network.get(i);
			switch (node.getFailState()) {
			case peersim.core.Fallible.OK:
				nb_ok++;
				break;
			case peersim.core.Fallible.DOWN:
				nb_down++;
				break;
			case peersim.core.Fallible.DEAD:
				nb_dead++;
				break;
			}
		}

		log.info("[MONITOR t=" + current_time + "] OK: " + nb_ok + " | DOWN: " + nb_down + " | DEAD: "
				+ nb_dead);

		return false;
	}

}
