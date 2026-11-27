package designbook.ex87;

public interface ProgramRemovalObserver {
	void showRemoved(Iterable<Show> pShows);
	void programCleared();
}
