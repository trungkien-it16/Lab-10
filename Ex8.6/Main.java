package designbook.ex86;

public class Main {
	public static void main(String[] args) {
		ObservableProgram program = new ObservableProgram();
		program.addObserver(new ConcreteProgramObserver());
		Show show = new SimpleShow("Hamlet", 120);
		program.add(show, Program.Day.FRIDAY);
		program.add(show, Program.Day.SATURDAY);
		program.remove(Program.Day.FRIDAY);
		program.clear();
		System.out.println(Program.isNull(program.get(Program.Day.SATURDAY)));
	}
}
