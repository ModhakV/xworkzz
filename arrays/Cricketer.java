class Cricketer{
	
		static String top1 = "Azmatullah Omarzai(AFG)" ;
		static String top2 = "Mohammad Nabi (AFG)";
		static String top3 = "Sikandar Raza(ZIM)";
		static String top4 = "Mehidy Hasan Miraz(BAN)";
		static String top5 = "Michael Bracewell(NZ)";
		static String top6 = "Brandon McMullen(SCO)";
		static String top7 = "Mitchell Santner(NZ)";
		static String top8 = "Rashid Khan(AFG)";
		static String top9 = "Glenn Maxwell(AUS)";
		static String top10 = "Ravindra Jadeja(IND)";
		
		static String topAllRounders[] = {top1, top2, top3, top4, top5, top6, top7, top8, top9, top10};

		public static void main(String[] args){
			System.out.println("The top All Rounder in the world are:");
			
			for(String players: topAllRounders){
				System.out.println(players);
			}
		}
}