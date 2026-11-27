package designbook.ex86;

public interface ProgramObserver {
	void showAdded(Show pShow, Program.Day pDay);
	void showRemoved(Show pShow, Program.Day pDay);
	void programCleared();
}
