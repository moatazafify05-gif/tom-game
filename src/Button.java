import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Button extends JButton implements ActionListener {
  Button() {
      this.setBounds(300,540,200,50);
      this.setFocusable(false);
      this.setText("start");
      this.setFont(new Font("",35,25));
      this.setBackground(Color.GRAY);
      this.setVisible(true);
  }






    @Override
    public void actionPerformed(ActionEvent e) {
      if (e.getSource()== this){


    }
}


}
