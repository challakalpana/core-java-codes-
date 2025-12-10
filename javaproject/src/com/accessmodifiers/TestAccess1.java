package com.accessmodifiers;

public class TestAccess1 {
		private String name;
		private int  age;
		private int id;
		private String College_Name;
		
		
		public void setname(String name) {
			this.name=name;
		}
		
		
		public String getname() {
			return name;
			
		}
		
		public void setage(int age) {
			this.age=age;
			
		}
		
		public int getage() {
			return age;
		}
		
		public void setid(int id) {
			this.id=id;
			
		}
		
		public int getid() {
			return id;
		}
		
		public void setCollege_Name(String College_Name) {
			this.College_Name=College_Name;
		}
		 
		public String getCollege_Name() {
			return College_Name;
		}

		
	}
