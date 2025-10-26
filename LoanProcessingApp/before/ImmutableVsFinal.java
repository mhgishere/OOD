package before;

public class ImmutableVsFinal {
	public static void main(String[] args) {
		Student s = new Student();
		s.setName("Mohak");
		s.setMarks(100);

		// s = new Student();
		// Above won't work if s is final

		// finality doesn't mean immutability, values inside it can be changed
		// const keyword in C++ brings immutability too, so const of cpp is not exactly same as final of Java

		ImmStudent st = new ImmStudent("Mohak", 100);
		// no setter methods, so no way to change the values
		// this is immutable but can be reassigned

		st = new ImmStudent("MHG", 99);
	}
}

class Student {
	String name;
	int marks;

	public String getName() {
		return name;
	}

	public int getMarks() {
		return marks;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}
}

class ImmStudent {
	private String name;
	private int marks;

	public ImmStudent(String name, int marks) {
		this.name = name;
		this.marks = marks;
	}

	public String getName() {
		return name;
	}

	public int getMarks() {
		return marks;
	}
}
