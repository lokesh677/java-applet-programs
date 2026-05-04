import java.awt.*;
import java.awt.event.*;
class Arith extends Frame
{
public static void main(String args[])
{
Arith f=new Arith();
f.setTitle("Arithmetic");
f.setSize(500,700);
f.setVisible(true);
}
Arith()
{
Label l0=new Label("Arithmetic operator");
l0.setBounds(100,100,500,50);
add(l0);

Label l1=new Label("Number 1");
l1.setBounds(100,200,100,50);
add(l1);

TextField t1=new TextField(20);
t1.setBounds(200,210,100,30);
add(t1);

Label l2=new Label("Number 2");
l2.setBounds(100,250,100,50);
add(l2);

TextField t2=new TextField(20);
t2.setBounds(200,260,100,30);
add(t2);

Label l3=new Label("Result");
l3.setBounds(100,300,100,50);
add(l3);

TextField t3=new TextField(20);
t3.setBounds(200,310,100,30);
add(t3);

}
}