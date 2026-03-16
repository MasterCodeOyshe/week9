package main;

public class Main {
    public static void main(String[] args) {
        ChampionshipManager bigBoss = ChampionshipManager.grabTheBoss();

        RallyCar muddySubaru = new GravelCar("Subaru", "Impreza", 300);
        RallyCar streetToyota = new AsphaltCar("Toyota", "Yaris", 380);
        RallyCar fastFord = new GravelCar("Ford", "Puma", 350);
        RallyCar smoothHyundai = new AsphaltCar("Hyundai", "i20 N", 380);

        Driver seb = new Driver("Sébastien Ogier", "France", streetToyota);
        Driver kalle = new Driver("Kalle Rovanperä", "Finland", muddySubaru);
        Driver ott = new Driver("Ott Tänak", "Estonia", fastFord);
        Driver thierry = new Driver("Thierry Neuville", "Belgium", smoothHyundai);

        bigBoss.registerSpeedDemon(seb);
        bigBoss.registerSpeedDemon(kalle);
        bigBoss.registerSpeedDemon(ott);
        bigBoss.registerSpeedDemon(thierry);

        System.out.println("===== RACE RESULTS =====");
        
        RaceResult mudFest = new RallyRaceResult("Rally Finland (Muddy Mess)");
        mudFest.recordTheCarnage(seb, 25);
        mudFest.recordTheCarnage(ott, 18);
        mudFest.recordTheCarnage(kalle, 15);
        mudFest.recordTheCarnage(thierry, 12);
        bigBoss.addChaoticEvent(mudFest);
        mudFest.spillTheBeans();
        System.out.println();

        RaceResult streetFight = new RallyRaceResult("Monte Carlo Rally (Smooth Streets)");
        streetFight.recordTheCarnage(kalle, 25);
        streetFight.recordTheCarnage(thierry, 18);
        streetFight.recordTheCarnage(seb, 15);
        streetFight.recordTheCarnage(ott, 12);
        bigBoss.addChaoticEvent(streetFight);
        streetFight.spillTheBeans();
        
        System.out.println();

        ChampionshipManager.shoutStandings();
        System.out.println();

        System.out.println("Breaking News: Kalle switched cars!");
        kalle.stealNewCar(streetToyota);
        System.out.println("Kalle is now driving: " + kalle.getMySweetRide().getCarDetails());
        System.out.println();

        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Muddy Subaru (Gravel) Performance: " + muddySubaru.howFastCanGoVroom());
        System.out.println("Street Toyota (Asphalt) Performance: " + streetToyota.howFastCanGoVroom());
        System.out.println();

        System.out.println("===== CHAMPIONSHIP LEADER =====");
        Driver winner = ChampionshipManager.findTheTopDog();
        System.out.println(winner.getName() + " with " + winner.getTotalpoints() + " points!");
        
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.totalDriversEver); 
        System.out.println("Total Races: " + ChampionshipStatistics.countTheRaces()); 
        System.out.println("Average Points Per Driver: " + ChampionshipStatistics.guessAveragePoints());
        System.out.println("Most Successful Country: " + ChampionshipStatistics.findBestCountry());
        System.out.println("Total Championship Points: " + ChampionshipManager.countAllThePoints());
    }
}