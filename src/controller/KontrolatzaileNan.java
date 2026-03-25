package controller;

import view.*;
import DAO.*;
import model.*; // <-- IMPORTANTE: Necesitamos importar el modelo Futbolista

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel; // <-- Importamos para la tabla

public class KontrolatzaileNan implements ActionListener {

    private getNAN getnan;
    private FutbolistaDAO fDAO;
    private LeihoNagusia ikuspegia;

    public KontrolatzaileNan(getNAN getnan, LeihoNagusia ikuspegia) {
        this.getnan = getnan;
        this.ikuspegia = ikuspegia;
        this.fDAO = new FutbolistaDAO();

        this.getnan.btnBilatuByNAN.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == getnan.btnBilatuByNAN) {
            
            // 1. Buscamos el futbolista (Asumiendo que tu DAO ahora devuelve un objeto Futbolista)
            Futbolista f = fDAO.getFutbolistaByDNI(getnan.NanField.getText());
            
            // 2. Preparamos las columnas de la tabla (igual que en el controlador principal)
            String[] zutabeak = {"NAN", "Izena", "Abizena", "Soldata (€)", "Taldearen IDa"};
            DefaultTableModel eredua = new DefaultTableModel(zutabeak, 0);
            
            // 3. Comprobamos si el jugador existe
            if (f != null) {
                // Si existe, extraemos sus datos y los metemos como una fila
                Object[] ilara = {
                    f.getNan(), 
                    f.getIzena(), 
                    f.getAbizena(), 
                    f.getSoldata(), 
                    f.getIdTaldea()
                };
                eredua.addRow(ilara);
            } else {
                // Si es null, no añadimos filas. La tabla aparecerá vacía.
                System.out.println("Ez da aurkitu jokalaria."); 
            }
            
            // 4. Le inyectamos el modelo a la tabla de la vista principal
            this.ikuspegia.taula.setModel(eredua);

            // 5. Cerramos la ventana de búsqueda
            getnan.setVisible(false);
        }
    }
}