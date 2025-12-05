package learnautomation1;

public class Mobile {
	//methods - actions can be performed in moblie 
	//takepphoto, makeCall
	//ClassName objectName=new ClassName();
	public void takephoto() {
		System.out.println("take photo");
	}
	public void makeCall(String number) {
		System.out.println(number);
	}
	public static void main(String[] args) {
		Mobile obj=new Mobile();
		obj.takephoto();
		obj.makeCall("1234567891");


	}

}
