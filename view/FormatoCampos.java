package view;

import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public final class FormatoCampos {
    private FormatoCampos() {}

    private interface Formateador { String dar(String soloDigitos); }

    public static void moneda(JTextField campo) {
        aplicar(campo, 12, FormatoCampos::conPuntos);
    }

    public static void fecha(JTextField campo) {
        aplicar(campo, 8, FormatoCampos::conBarras);
    }

    /** Quita puntos y símbolos: "3.200.000" -> "3200000". */
    public static String soloDigitos(String texto) {
        return texto.replaceAll("\\D", "");
    }

    private static String conPuntos(String d) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < d.length(); i++) {
            if (i > 0 && (d.length() - i) % 3 == 0) sb.append('.');
            sb.append(d.charAt(i));
        }
        return sb.toString();
    }

    private static String conBarras(String d) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < d.length(); i++) {
            if (i == 2 || i == 4) sb.append('/');
            sb.append(d.charAt(i));
        }
        return sb.toString();
    }

    private static int contarDigitos(String t) {
        int n = 0;
        for (char c : t.toCharArray()) if (Character.isDigit(c)) n++;
        return n;
    }

    /** Posición justo después del n-ésimo dígito. */
    private static int posicionTrasDigitos(String formateado, int n) {
        if (n <= 0) return 0;
        int vistos = 0;
        for (int i = 0; i < formateado.length(); i++) {
            if (Character.isDigit(formateado.charAt(i))) vistos++;
            if (vistos == n) return i + 1;
        }
        return formateado.length();
    }

    private static void aplicar(JTextField campo, int maxDigitos, Formateador fmt) {
        ((AbstractDocument) campo.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int off, String s, AttributeSet a)
                    throws BadLocationException {
                replace(fb, off, 0, s, a);
            }

            @Override
            public void remove(FilterBypass fb, int off, int len) throws BadLocationException {
                replace(fb, off, len, "", null);
            }

            @Override
            public void replace(FilterBypass fb, int off, int len, String texto, AttributeSet a)
                    throws BadLocationException {
                String actual = fb.getDocument().getText(0, fb.getDocument().getLength());
                String ins = texto == null ? "" : texto;
                String nuevo = actual.substring(0, off) + ins + actual.substring(off + len);
                String digitos = soloDigitos(nuevo);
                if (digitos.length() > maxDigitos) return;
                int digitosAntes = contarDigitos(actual.substring(0, off) + ins);
                String formateado = fmt.dar(digitos);
                fb.replace(0, actual.length(), formateado, a);
                int pos = posicionTrasDigitos(formateado, digitosAntes);
                SwingUtilities.invokeLater(() -> {
                    if (pos <= campo.getDocument().getLength()) campo.setCaretPosition(pos);
                });
            }
        });
    }
}
