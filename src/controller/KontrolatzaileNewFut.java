package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import DAO.*;
import view.*;
import model.*;

public class KontrolatzaileNewFut implements ActionListener {
	private addFutbolista addF;
	private LeihoNagusia ikuspegia;
	private FutbolistaDAO fDAO;
	private Futbolista fut;

	public KontrolatzaileNewFut(addFutbolista addF, LeihoNagusia ikuspegia) {
		this.addF = addF;
		this.ikuspegia = ikuspegia;
		this.fDAO = new FutbolistaDAO();

		this.addF.btnSortu.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == addF.btnSortu) {
			fut = new Futbolista(addF.nanField.getText(), addF.nameField.getText(), addF.abizenField.getText(),
					Double.parseDouble(addF.soldataField.getText()), Integer.parseInt(addF.idtTaldeField.getText()));
			fDAO.addFutbolista(fut);
			this.ikuspegia.btnJokalariak.doClick();
			addF.setVisible(false);
		}
	}

}
