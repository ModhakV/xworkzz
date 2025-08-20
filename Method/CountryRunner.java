class CountryRunner{

	public static void main(String[] country){
		String countryName = "India";
		int code = Country.getCountryCode(countryName);
		
		System.out.println(countryName + " Code is " + code);
	}

}