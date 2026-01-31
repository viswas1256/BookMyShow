package com.javaintro;

public class PatientAppointment {
	static String hospitalName;
	static String doctorName;
	static String patientName;
	static String openTime;
	static String closeTime;
	static int appointmentCount = 1;
	static void  show() {
		hospitalName = "remedy hospital";
		doctorName = "ali";
		patientName = "ravi teja";
		openTime = "6 am";
		closeTime = "11 pm";
		appointmentCount += 1;

	}

	void patientDetails() {
		System.out.println("patient name : " + patientName);
		System.out.println("hospital name : " + hospitalName);
		System.out.println("doctor name : " + doctorName);
		System.out.println("open time : " + openTime);
		System.out.println("close name : " + closeTime);
		System.out.println("appointment  : " + appointmentCount);
		System.out.println("---------------------------------------------------");

	}



	public static void main(String[] args) {
		PatientAppointment obj = new PatientAppointment();
	    show();
	    show();
		obj.patientDetails();
		

	}

}
