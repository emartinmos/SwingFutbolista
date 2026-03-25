package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import DAO.*;
import view.*;
import model.*;

public class KontrolAddTalde implements ActionListener {
	private addTalde addT;
	private LeihoNagusia ikuspegia;
	private TaldeaDAO tDAO;
	private Taldea Tal;

	public KontrolAddTalde(LeihoNagusia ikuspegia, addTalde addT) {
		this.addT = addT;
		this.ikuspegia = ikuspegia;
		this.tDAO = new TaldeaDAO();
		this.addT.taldeSortu.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == addT.taldeSortu) {
			Tal = new Taldea(Integer.parseInt(addT.idtalde.getText()), addT.izenTalde.getText(),
					addT.herriTalde.getText());
			tDAO.addTaldea(Tal);
			this.ikuspegia.btnTaldeak.doClick();
			addT.setVisible(false);
		}
	}

}
