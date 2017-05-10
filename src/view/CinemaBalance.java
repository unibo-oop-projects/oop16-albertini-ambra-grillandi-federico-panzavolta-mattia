package view;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;

import javax.swing.JDialog;
import javax.swing.JLabel;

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
        super(); //CENTRA IL TESTO,
        //VALUTA SE USARE IN QUALCHE CLASSE DISPOSE_ON_CLOSE IN setDefaultCloseOperation PER TORNARE INDIETRO DI VIEW
        //SENZA DOVERLA RICHIAMARE

        //Set dimension of the window
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));

        //Set layout and add components to it
        this.setBalanceVariable();
        this.getContentPane().setLayout(new GridLayout(3, 1));
        this.getContentPane().add(new JLabel("Balance: " + this.balance));
        this.getContentPane().add(new JLabel("BoxOffice: " + this.boxOffice));
        this.getContentPane().add(new JLabel("CinemaExpanse: " + this.cinemaExpanse));

        //Fix Setting of this JDialog
        this.setModalityType(JDialog.DEFAULT_MODALITY_TYPE);
        this.setTitle("Cinema Balance");
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void setBalanceVariable() {
        this.balance = 3.5; //controller.CinemaBalance.getTotBalance();
        this.boxOffice = 4.0; //controller.CinemaBalance.getCinemaBoxOffice();
        this.cinemaExpanse = 0.5; //controller.CinemaBalance.getCinemaExpense();
    }

    public static void main(String[] args) {
        new CinemaBalance();
    }

}
