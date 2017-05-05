package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;
import java.awt.Toolkit;

import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

import controller.CinemaBalanceImpl;

/**
 *This is the GUI for view the cinema's balance.
 */
public class CinemaBalance extends JDialog {

    private static final long serialVersionUID = -2585360265374396684L;
    private static final double WIDTH_PERC = 0.3;
    private static final double HEIGHT_PERC = 0.15;
    private Double balance;
    private Double boxOffice;
    private Double cinemaExpanse;

    /**
     * Create the JDialog for view the cinema balance.
     */
    public CinemaBalance() {
        super(); //CENTRA IL TESTO, VALUTA SE TRASFORMARE ANCHE INSERTPASSWORD() IN JDIALOG,
        //VALUTA SE USARE IN QUALCHE CLASSE DISPOSE_ON_CLOSE IN setDefaultCloseOperation PER TORNARE INDIETRO DI VIEW
        //SENZA DOVERLA RICHIAMARE

        //Set dimension of the window
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));

        //Set layout and add components to it
        this.getContentPane().setLayout(new BorderLayout());
        this.setBalanceVariable();
        final JPanel centralPanel = new JPanel();
        this.getContentPane().add(centralPanel, BorderLayout.CENTER);
        centralPanel.setLayout(new GridLayout(3, 1));
        centralPanel.add(new JLabel("Balance: " + this.balance));
        centralPanel.add(new JLabel("BoxOffice: " + this.boxOffice));
        centralPanel.add(new JLabel("CinemaExpanse: " + this.cinemaExpanse));

        //Fix Setting of this JDialog
        this.setModalityType(JDialog.DEFAULT_MODALITY_TYPE);
        this.setTitle("Cinema Balance");
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void setBalanceVariable() {
        this.balance = 5.0; //new CinemaBalanceImpl().getTotBalance();
        this.boxOffice = 3.0; //new CinemaBalanceImpl().getCinemaBoxOffice();
        this.cinemaExpanse = 1.0; //new CinemaBalanceImpl().getCinemaExpense();
    }

    public static void main(String[] args) {
        new CinemaBalance();
    }

}
