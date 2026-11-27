package designbook.ex86;

public class ConcreteProgramObserver implements ProgramObserver {

	@Override
	public void showAdded(Show pShow, Program.Day pDay) {
		System.out.println("Added on " + pDay + ": " + pShow.description());
	}

	@Override
	public void showRemoved(Show pShow, Program.Day pDay) {
		System.out.println("Removed from " + pDay + ": " + pShow.description());
	}

	@Override
	public void programCleared() {
		System.out.println("Program cleared");
	}
}
