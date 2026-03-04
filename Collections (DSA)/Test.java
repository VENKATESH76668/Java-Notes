package p1.p2.p3.p4.p5;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Collection col=new Collection();
		col.add("a");
		col.add("b");
		col.add("c");
		col.add("d");
		col.add(10);
		col.add(11);
		col.add("b");
		col.add(true);
		col.add(20.2);
		col.add('a');
		col.add(new Person("venkatesh","Balapur"));
		col.add(new Student("shyam",101));
		col.add(new slash());
		col.add(20);
		col.add(40);
		col.add(50);
		col.add(60);
		col.add(70);
		col.add(80);
		col.add(90);
		col.add(100);
		col.add(55);
		col.add(50);
		System.out.println(col.size());
		System.out.println(col.capacity());
	}

}
