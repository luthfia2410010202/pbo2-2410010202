/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.util.Format;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author ACER
 */
/** Menampilkan angka denda sebagai Rp3.000 tanpa mengubah nilai aslinya di model. */
public class RupiahRenderer extends DefaultTableCellRenderer {
    
    public RupiahRenderer() {
        setHorizontalAlignment(SwingConstants.RIGHT);
    }

    @Override
    protected void setValue(Object nilai) {
        setText(nilai instanceof Number angka ? Format.rupiah(angka.longValue()) : "");
    }
    
}
