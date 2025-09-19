public class Student{

	public static int Counter=1;
	private String studentId;
	private String studentName;
	private Date dateBirth;
	private String gender;
	private String address;
	
	public Student(){
		this.studentId = generateId();
    		this.studentName = "Unknown";
    		this.gender = "Unknown";
    		this.dateBirth = new Date(1, 1, 2000); // default date
    		this.address = "Unknown";	
	}
	
	public Student(String studentName,Date dateBirth, String gender, String address){
		this.studentName=studentName;
		this.dateBirth=dateBirth;
		this.gender=gender;
		this.address=address;
	}

	
	public Student(String studentName, String gender, Date dateBirth, String address) {
        	this.studentId = generateId();
        	this.studentName = studentName;
        	this.gender = gender;
        	this.dateBirth = dateBirth;
        	this.address = address;
	}

	
	public Student(Student n) {
        	this.studentId = n.studentId;
        	this.studentName = n.studentName;
        	this.gender = n.gender;
        	this.dateBirth = n.dateBirth;
        	this.address = n.address;
   	}

	private String generateId(){
		return String.format("SP25-BCS-%03d", Counter++);
	}

	public String getId(){
		return studentId;
	}
	
	public String getName(){
		return studentName;
	}
	
	public Date getdateBirth(){
		return dateBirth;
	}
	
	public String getGender(){
		return gender;
	}
	
	public String getAddress(){
		return address;
	}
	
	public void setName(String studentName){
		this.studentName=studentName;
	}
	
	public void setID(String studentId){
		this.studentId=studentId;
	}

	public void setdateBirth(Date dateBirth){
		this.dateBirth=dateBirth;
	}
	
	public void setGender(String gender){
		this.gender=gender;
	}
	
	public void setAddress(String address){
		this.address=address;
	}
	
	@Override
        public String toString() {
		return String.format("Student ID: %s\tName: %s\tGender: %s\tDate of Birth: %s\tAddress: %s\t",studentId, studentName, gender, dateBirth.toString(), address); 
         }
}