package designbook.ex86;

import java.util.ArrayList;
import java.util.List;

public class ObservableProgram {

	private final Program aProgram = new Program();
	private final List<ProgramObserver> aObservers = new ArrayList<>();

	public void addObserver(ProgramObserver pObserver) {
		assert pObserver != null;
		aObservers.add(pObserver);
	}

	public void add(Show pShow, Program.Day pDay) {
		aProgram.add(pShow, pDay);
		for (ProgramObserver observer : aObservers) {
			observer.showAdded(pShow, pDay);
		}
	}

	public void remove(Program.Day pDay) {
		Show removed = aProgram.get(pDay);
		aProgram.remove(pDay);
		for (ProgramObserver observer : aObservers) {
			observer.showRemoved(removed, pDay);
		}
	}

	public void clear() {
		aProgram.clear();
		for (ProgramObserver observer : aObservers) {
			observer.programCleared();
		}
	}

	public Show get(Program.Day pDay) {
		return aProgram.get(pDay);
	}
}
