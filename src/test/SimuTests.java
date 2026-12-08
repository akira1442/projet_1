package test;

import java.util.ArrayList;
import java.util.List;

import agent.*;
import concu.AgentBlockingQueue;
import phys.Position;
import phys.World;

public class SimuTests {
    public static void main(String[] args) {
        
        List<Agent> listAgent = new ArrayList<>();
        AgentBlockingQueue queue = new AgentBlockingQueue(listAgent);
        int nbProie = 0, nbPredateur = 4;

        /*Taille de la grille */
        int TAILLE = World.TAILLE;

        try {
            /*Init Proie */
        	Thread tprey = new Thread(() -> {
        		for (int i = 0; i < nbProie; i++){
                	queue.add(new Proie("Poule", new Position(), 0, 100));
                }
            });

        	/*Init Prédateur */
        	Thread tpred = new Thread(() -> {
                for (int i = 0; i < nbPredateur; i++){
                    queue.add(new Predateur("Loup", new Position(), 0, 100));
                }
        	});
            
            tpred.start();
            tprey.start();

            tpred.join();
            tprey.join();
        }catch (InterruptedException e) {
        	e.printStackTrace();
        }
        
        int[] direction = {-1,0,1};
        
        /*Init Neighbors */
        for (Agent agent : listAgent){
            agent.updateNeighbors(listAgent);
        }

        int indice = 0;

        World world = new World();

        while (true && (indice != 10)){
            
            // Boucle de traitement des actions des agents
            // TODO executer la boucle en parrallel
            for (Agent tmp : listAgent){
                // #1 Deplacement
                Agent a = new AgentDeplacement(tmp);
                a.move();
                a.updateNeighbors(listAgent);
                System.out.println(a.toString());

                // #2 Reproduction
                Agent[] partners = tmp.getNeighbors(); 
                Agent partner = null;
                
                do{
                	partner = partners[(int)(Math.random() * 8)];
                }while(partner != null);
                tmp.reproduce(partner);	
                
            }
            world.updateWorld(listAgent);
            world.printWorld(listAgent, TAILLE);
            System.out.println();
            
            indice++;
        }
    }
}
