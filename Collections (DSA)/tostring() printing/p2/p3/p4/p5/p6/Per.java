class Per {
	static Per p;
	 int x;
	private Per(){
		this.x=10;
	}
	static Per getobject(){
		p=new Per();
		return p;
	}

	
}
