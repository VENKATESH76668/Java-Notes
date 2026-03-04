package p1.p2.p3.p4.p5;

public class Collection {
	private Object[] elementdata;
	private int count;
	public Collection() {
		elementdata=new Object[10];
	}
	
	public void add(Object obj) {
		// TODO Auto-generated method stub
		if(size()==capacity()) {
			grow();
		}
		elementdata[count]=obj;
		count++;
		
	}
	
	private void grow() {
		// TODO Auto-generated method stub
		Object[] array=new Object[capacity()*2];
		for(int i=0;i<elementdata.length;i++) {
			array[i]=elementdata[i];
		}
		elementdata=array;
		
	}

	public int capacity() {
		// TODO Auto-generated method stub
		return elementdata.length;
	}

	public int size() {
		// TODO Auto-generated method stub
		return count;
		
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return java.util.Arrays.toString(elementdata);
	}

}
