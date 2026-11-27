package designbook.ex87;

public class ConcreteObserver3 implements ProgramAdditionObserver, ProgramRemovalObserver {

	@Override
	public void showAdded(Iterable<Show> pShows) {
		System.out.println("[3] added");
	}

	@Override
	public void showRemoved(Iterable<Show> pShows) {
		System.out.println("[3] removed");
	}

	@Override
	public void programCleared() {
		System.out.println("[3] cleared");
	}
}
