public class Student{
	private String id;
	private String name;
	private int prfMark;
	private int dbmsMark;
	
	Student(){
		
	}
	Student(String id,String name,int prfMark,int dbmsMark){
		this.id=id;
		this.name=name;
		this.prfMark=prfMark;
		this.dbmsMark=dbmsMark;
	}
	
	public String getId(){
		return id;
	}
	
	public String getName(){
		return name;
	}
	
	public void setName(String name){
		this.name=name;
	}
	
	public int getPrfMark(){
		return prfMark;
	}
	
	public int getDbmsMark(){
		return dbmsMark;
	}
	
	public void setPrfMark(int prfMark){
		this.prfMark=prfMark;
	}
	
	public void setDbmsMark(int dbmsMark){
		this.dbmsMark = dbmsMark;
	}
}
