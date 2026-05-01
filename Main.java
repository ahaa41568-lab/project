public class Main {
    
    public static void register(Player p) { 
        System.out.println("Registering: " + p.name); 
    }
    public static void register(Player p, String team) { 
        System.out.println("Registering: " + p.name + " to " + team); 
    }

    public static void main(String[] args) {
        Forward f = new Forward("Lamine", 17, 90);
        Goalkeeper g = new Goalkeeper("Ter Stegen", 32, 88);

        
        register(f);
        register(g, "First Team");

        
        Player[] squad = {f, g};
        Match campNou = new Match();
        campNou.simulate(squad);
    }
}