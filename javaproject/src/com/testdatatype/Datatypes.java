package com.testdatatype;

import java.math.BigInteger;

public class Datatypes {
   // byte b=128;                //error range in -128 to 127;
	byte b=(byte)345;                 //(and also we give (byte) 345 //  o/p is 89[here applying to change int to byte values.
    short s=12344;
    int i=1234567890;
    long l1=1234523456767993499l;
   // long l2=(long)l1;
   BigInteger l=new BigInteger("12345234567699973496890888");
   
    float f=(float) 67.8;
    double d=12.67;
   
    char c='8';
    boolean bo=false;
	public static void main(String[] args) {
		Datatypes k =new Datatypes();
		System.out.println("byte value:"+k.b);
		System.out.println("short value:"+k.s);
		System.out.println("int value:"+k.i);
		System.out.println("long value:"+k.l);
		System.out.println("long value:"+k.l1);
		System.out.println("float value:"+k.f);
		System.out.println("double value:"+k.d);
		System.out.println("char value:"+k.c);
		System.out.println("boolean value:"+k.bo);
		// TODO Auto-generated method stub
	}

}

