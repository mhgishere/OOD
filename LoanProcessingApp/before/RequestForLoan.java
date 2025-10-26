package before;

public class RequestForLoan {

	public static enum ApplicantType {
		CORPORATE, GOVERNMENT, INDIVIDUAL;
	}

	// We don’t want external modules to directly modify sensitive information (e.g. address), hence the use of the private access modifier.
	// If a class exposes only getters and no setters, its objects become immutable.

	// In concurrency-heavy applications, immutable objects are highly desirable since they can be safely shared across multiple threads (read-only).
	// In real-world applications, objects often have many fields, with some being mandatory, some optional, and some conditionally required.
	// To maintain immutability (no setters), data must be supplied via constructors.
	// However, as the number of fields grows, constructors end up having a long parameter list, reducing readability and making usage error-prone.
	// This issue is known as the Telescoping Constructor Anti-Pattern.

	// Analogy:
	// At McDonald’s, a meal combo can be ordered.
	// Instead of directly coordinating with each person in the kitchen (burger maker, fries cook, drink filler), we interact with the counter person.
	// We can provide our order details in any order, not bound by a fixed sequence like constructor parameters.
	// The counter person validates the order (e.g. ensures a drink is not missed, checks if the combination is valid) and then assembles everything neatly into a meal tray.
	// This is exactly what the Builder Pattern does for object creation.
	// It simplifies construction, allows flexibility in parameter order, enforces validation, and finally returns a fully assembled immutable object.

	private String applicantName; // always needed
	private String address; // optional
	private String purposeOfLoan; // optional
	private String specialRequests; // optional
	private ApplicantType type; // always needed
	private int cibilScore; // needed for all types other than government
	private int requiredTerm; // optional

	// Here we have tried to create multiple constructors to handle different combinations (along with validations).
	public RequestForLoan(String applicantName, ApplicantType type) {
		super();
		this.applicantName = applicantName;
		this.type = type;
		if(this.type != ApplicantType.GOVERNMENT)
			throw new IllegalArgumentException("Only government can avail loan without CIBIL score!!");
	}
	public RequestForLoan(String applicantName, String address,	ApplicantType type) {
		super();
		this.applicantName = applicantName;
		this.address = address;
		this.type = type;
		if(this.type != ApplicantType.GOVERNMENT)
			throw new IllegalArgumentException("Only government can avail loan without CIBIL score!!");
	}
	public RequestForLoan(String applicantName, String address, String purposeOfLoan, ApplicantType type) {
		super();
		this.applicantName = applicantName;
		this.address = address;
		this.purposeOfLoan = purposeOfLoan;
		this.type = type;
		if(this.type != ApplicantType.GOVERNMENT)
			throw new IllegalArgumentException("Only government can avail loan without CIBIL score!!");
	}
	public RequestForLoan(String applicantName, String address,String purposeOfLoan, String specialRequests, ApplicantType type) {
		super();
		this.applicantName = applicantName;
		this.address = address;
		this.purposeOfLoan = purposeOfLoan;
		this.specialRequests = specialRequests;
		this.type = type;
		if(this.type != ApplicantType.GOVERNMENT)
			throw new IllegalArgumentException("Only government can avail loan without CIBIL score!!");
	}
	public RequestForLoan(String applicantName, String address, String purposeOfLoan, String specialRequests, ApplicantType type, int cibilScore) {
		super();
		this.applicantName = applicantName;
		this.address = address;
		this.purposeOfLoan = purposeOfLoan;
		this.specialRequests = specialRequests;
		this.type = type;
		this.cibilScore = cibilScore;
	}
	public RequestForLoan(String applicantName, String address,	String purposeOfLoan, String specialRequests, ApplicantType type, int cibilScore, int requiredTerm) {
		super();
		this.applicantName = applicantName;
		this.address = address;
		this.purposeOfLoan = purposeOfLoan;
		this.specialRequests = specialRequests;
		this.type = type;
		this.cibilScore = cibilScore;
		this.requiredTerm = requiredTerm;
	}
}