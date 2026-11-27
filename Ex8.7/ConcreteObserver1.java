package designbook.ex87;

public class ConcreteObserver1 implements ProgramAdditionObserver {

	@Override
	public void showAdded(Iterable<Show> pShows) {
		System.out.println("Show added. Program now:");
		print(pShows);
	}

	static void print(Iterable<Show> pShows) {
		for (Show show : pShows) {
			if (!Program.isNull(show)) {
				System.out.println("  " + show.description());
			}
		}
	}
}
