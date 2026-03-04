package p1.p2.p3.p4.p5.p6;

import java.lang.StringBuilder;
 class Collections {
	private Object[] elementdata;
	private int count;
	StringBuilder sb;
	public Collections() {
		// TODO Auto-generated constructor stub
        elementdata=new Object[10];
	}
	public void add(Object obj) {
		if(size()==capacity()) {
			grow();
		}
		elementdata[count]=obj;
		count++;
	}
	public int size() {
		// TODO Auto-generated method stub
		return count;
	}
	private void grow() {
		// TODO Auto-generated method stub
		Object[] nextarray=new Object[capacity()*2];
		for(int i=0;i<elementdata.length;i++) {
			nextarray[i]=elementdata[i];
		}
		elementdata=nextarray;
		
	}
	public int capacity() {
		// TODO Auto-generated method stub
		return elementdata.length;
	}
	@Override
	public String toString() {
		if(count==0) {
		     return "[]" ;
		}
		 sb=new StringBuilder();
		sb.append("[");
		for(int i=0;i<count;i++) {
			if(sblength()==16) {
				increasecapacity();
			}
			sb.append(elementdata[i].toString());
			sb.append(",");
			
		}
		
		sb.append("]");   
		
		return sb.toString();
		
		
		
		
		
	}
	private void increasecapacity() {
		// TODO Auto-generated method stub
		StringBuilder ic=new StringBuilder(sblength()*2);
		for(int i=0;i<sb.length();i++) {
			ic.append(sb.charAt(i));
		}
		sb=ic;
		
	}
	public int sblength() {
		return sb.length();
	}

}
