package designbook.ex87;

public class ConcreteObserver2 implements ProgramRemovalObserver {

	@Override
	public void showRemoved(Iterable<Show> pShows) {
		System.out.println("Show removed. Program now:");
		ConcreteObserver1.print(pShows);
	}

	@Override
	public void programCleared() {
		System.out.println("Program cleared");
	}
}
