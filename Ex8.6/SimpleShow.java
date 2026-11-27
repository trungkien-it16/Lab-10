package designbook.ex86;

public class SimpleShow implements Show {

	private final String aTitle;
	private final int aRunningTime;

	public SimpleShow(String pTitle, int pRunningTime) {
		aTitle = pTitle;
		aRunningTime = pRunningTime;
	}

	@Override
	public String description() {
		return aTitle;
	}

	@Override
	public int runningTime() {
		return aRunningTime;
	}

	@Override
	public Show copy() {
		return new SimpleShow(aTitle, aRunningTime);
	}
}
