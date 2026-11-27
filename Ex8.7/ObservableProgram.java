package designbook.ex87;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ObservableProgram implements Iterable<Show> {

	private final Program aProgram = new Program();
	private final List<ProgramAdditionObserver> aAdditionObservers = new ArrayList<>();
	private final List<ProgramRemovalObserver> aRemovalObservers = new ArrayList<>();

	public void addObserver(ProgramAdditionObserver pObserver) {
		assert pObserver != null;
		aAdditionObservers.add(pObserver);
	}

	public void addObserver(ProgramRemovalObserver pObserver) {
		assert pObserver != null;
		aRemovalObservers.add(pObserver);
	}

	public void add(Show pShow, Program.Day pDay) {
		aProgram.add(pShow, pDay);
		for (ProgramAdditionObserver observer : aAdditionObservers) {
			observer.showAdded(this);
		}
	}

	public void remove(Program.Day pDay) {
		aProgram.remove(pDay);
		for (ProgramRemovalObserver observer : aRemovalObservers) {
			observer.showRemoved(this);
		}
	}

	public void clear() {
		aProgram.clear();
		for (ProgramRemovalObserver observer : aRemovalObservers) {
			observer.programCleared();
		}
	}

	public Show get(Program.Day pDay) {
		return aProgram.get(pDay);
	}

	@Override
	public Iterator<Show> iterator() {
		List<Show> shows = new ArrayList<>();
		for (Program.Day day : Program.Day.values()) {
			shows.add(aProgram.get(day));
		}
		return Collections.unmodifiableList(shows).iterator();
	}
}
