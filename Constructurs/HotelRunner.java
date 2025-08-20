class HotelRunner{


	public static void main(String[] args){
		
		Floor floor = new Floor();
		
		Hotel hotel = new Hotel();
		String hotelName = "XYZZZ";
		hotel.hotelName = hotelName;
		String ownerName = "Mallaya";
		hotel.ownerName = ownerName;
		int noOfWorkers = 20;
		hotel.noOfWorkers = noOfWorkers;
		
		hotel.floor = floor;
		
		Room room = new Room();
		String roomSize = "30 X 35";
		room.roomSize = roomSize;
		int roomNo = 609;
		room.roomNo = roomNo;
		String roomType = "Italian";
		room.roomType = roomType;
		
		floor.room = room;
		
		hotel.getHotelInfo();
		
	}
}