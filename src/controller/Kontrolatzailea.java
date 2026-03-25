package controller;

import view.*;
import DAO.*;
import model.*;

import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class Kontrolatzailea implements ActionListener {

    private LeihoNagusia ikuspegia;
    private FutbolistaDAO futbolistaDAO;
    private TaldeaDAO taldeaDAO;

    getNAN getNanFrame = new getNAN();
    addFutbolista addFFrame = new addFutbolista();
    addTalde addTFrame = new addTalde();
    public KontrolatzaileNan kon;
    public KontrolatzaileNewFut konF;
    public KontrolAddTalde konT;

    public Kontrolatzailea(LeihoNagusia ikuspegia) {

        this.ikuspegia = ikuspegia;
        this.kon = new KontrolatzaileNan(getNanFrame, this.ikuspegia);
        this.konF = new KontrolatzaileNewFut(addFFrame,this.ikuspegia);
        this.konT = new KontrolAddTalde(this.ikuspegia,addTFrame);

        this.futbolistaDAO = new FutbolistaDAO();
        this.taldeaDAO = new TaldeaDAO();

        this.ikuspegia.btnJokalariak.addActionListener(this);
        this.ikuspegia.btnTaldeak.addActionListener(this);
        this.ikuspegia.btnJokalariaBilatu.addActionListener(this);
        this.ikuspegia.btnaddJokalariak.addActionListener(this);
        this.ikuspegia.btnaddTaldeak.addActionListener(this);
        this.ikuspegia.btnIrten.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == ikuspegia.btnJokalariak) {
            ArrayList<Futbolista> zerrenda = futbolistaDAO.getFutbolistak();
            
            String[] zutabeak = {"NAN", "Izena", "Abizena", "Soldata (€)", "Taldearen IDa"}; 
            
            DefaultTableModel eredua = new DefaultTableModel(zutabeak, 0);
            
            for (Futbolista f : zerrenda) {
                Object[] ilara = {
                    f.getNan(), 
                    f.getIzena(), 
                    f.getAbizena(), 
                    f.getSoldata(), 
                    f.getIdTaldea()
                };
                eredua.addRow(ilara);
            }
            
            ikuspegia.taula.setModel(eredua); 
        }

        if (e.getSource() == ikuspegia.btnTaldeak) {
            ArrayList<Taldea> zerrenda = taldeaDAO.getTaldeak();
            
            String[] zutabeak = {"ID Taldea", "Izena", "Herria"};
            
            DefaultTableModel eredua = new DefaultTableModel(zutabeak, 0);
            
            for (Taldea t : zerrenda) {
                Object[] ilara = {t.getIdTaldea(), t.getIzena(), t.getHerria()};
                eredua.addRow(ilara);
            }
            
            ikuspegia.taula.setModel(eredua);
        }

        if (e.getSource() == ikuspegia.btnJokalariaBilatu) {
            getNanFrame.setVisible(true);
        }

        if(e.getSource() == ikuspegia.btnaddJokalariak) {
            addFFrame.setVisible(true);
        }
        
        if(e.getSource() == ikuspegia.btnaddTaldeak) {
            addTFrame.setVisible(true);
        }
        
        if (e.getSource() == ikuspegia.btnIrten) {
            System.exit(0);
        }
    }
}