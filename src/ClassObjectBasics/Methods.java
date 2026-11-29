package ClassObjectBasics;

class Computer{
	public void playMusic() {
		System.out.println("Playing Music");
	}
	public String playGame(String game) {
		String result = "Playing "+game+"......";
		return result;
	}
	public void playMovie(String movie) {
		System.out.println("Playing Movie "+movie+"......");
	}
	public int giveNumber() {
		return 25;
	}
}

public class Methods {

	public static void main(String[] args) {
		
		String game = "GTA VI";
		String movie = "Salaar";
		
		Computer c = new Computer();
		c.playMusic();
		String gameout = c.playGame(game);
		System.out.println(gameout);
		c.playMovie(movie);
		int numout = c.giveNumber();
		System.out.println(numout);
	}

}
