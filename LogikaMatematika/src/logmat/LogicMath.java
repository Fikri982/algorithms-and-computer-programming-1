package logmat;
public class LogicMath {
    public static void main(String[] args) {
        // Header tabel
        System.out.println("p\tq\t!p\t!q\tp v q\t(p v q) ^ !q\t(pvq)^!q<=>p\tp => q\tp <=> q");

        // Kemungkinan nilai p dan q
        boolean[] nilai = {true, false};

        // Loop melalui semua kombinasi p dan q
        for (boolean p : nilai) {
            for (boolean q : nilai) {
                // Hitung operator logika
                boolean notP = !p;
                boolean notQ = !q;
                boolean orResult = p || q;          // P v Q
                boolean andResult = orResult && notQ; // (P v Q) ^ !Q
                boolean equivalence = andResult == p; // (P v Q) ^ !Q <=> P

                // Menampilkan hasil dalam bentuk tabel
                System.out.println(
                        (p ? "B" : "S") + "\t" +
                        (q ? "B" : "S") + "\t" +
                        (notP ? "B" : "S") + "\t" +
                        (notQ ? "B" : "S") + "\t" +
                        (orResult ? "B" : "S") + "\t" +
                        (andResult ? "B" : "S") + "\t" +
                        (equivalence ? "B" : "S") + "\t");
            }
        }
    }
}
