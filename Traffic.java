import java.applet.*;
import java.awt.*;
//<applet code="Traffic.class" width="700" height="500">
public class Traffic
{
public void paint(Graphic g)
{
for(int i=1;i<10;i++)
{
g.setColor(Color.GREY);
g.fillRect(100,100,100,500);
g.setColor(Color.RED);
g.fillOval(120,120,50,50);
g.setColor(Color.GREY);
g.fillOval(120,220,50,50);
g.setColor(Color.GREY);
g.fillOval(120,320,50,50);
Thread.sleep(5000);
}
}
}
