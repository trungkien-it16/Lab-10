package designbook.ex87;

public class Main {
	public static void main(String[] args) {
		ObservableProgram program = new ObservableProgram();
		ConcreteObserver3 observer3 = new ConcreteObserver3();
		program.addObserver(new ConcreteObserver1());
		program.addObserver(new ConcreteObserver2());
		program.addObserver((ProgramAdditionObserver) observer3);
		program.addObserver((ProgramRemovalObserver) observer3);
		Show show = new SimpleShow("Hamlet", 120);
		program.add(show, Program.Day.FRIDAY);
		program.add(new SimpleShow("Macbeth", 150), Program.Day.SATURDAY);
		program.remove(Program.Day.FRIDAY);
		program.clear();
	}
}
