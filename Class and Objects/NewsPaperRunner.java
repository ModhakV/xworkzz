class NewsPaperRunner{

	public static void main(String[] args){
		
		System.out.println("Main Started");
		
		NewsPaper newsPaper = new NewsPaper();
		
		System.out.println("The NewsPaper ID is " + newsPaper.newsPaperId);
		System.out.println("The NewsPaper Page number  is " + newsPaper.pageNumber);
		System.out.println("The date of the paper is " + newsPaper.date);
		System.out.println("The day on the paper is " + newsPaper.day);
		System.out.println("Language: " + newsPaper.language);
		System.out.println("Name: " + newsPaper.companyName);
		newsPaper.newsPaperId = 1;
		System.out.println("The NewsPaper ID is " + newsPaper.newsPaperId);
		
		newsPaper.pageNumber = 5;
		System.out.println("The NewsPaper Page number is: " + newsPaper.pageNumber);
		
		newsPaper.date = "28-11-2045";
		System.out.println("The date of the paper is " + newsPaper.date);
		
		newsPaper.day = "Wednesday";
		System.out.println("The day on the paper is: " + newsPaper.day);
		
		newsPaper.language = "English";
		System.out.println("Language: " + newsPaper.language);
		
		newsPaper.companyName = "The Hindu";
		System.out.println("Name: " + newsPaper.companyName);
		
		
		System.out.println("Main Ended");
	}
}