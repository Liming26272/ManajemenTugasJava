package id.ac.kampus.inventaris.entity;

public class Tugas {
    private String idTugas;
    private String judulTugas;
    private int sisaHari;
    private String pathFile;

    public Tugas() {}

    public Tugas(String idTugas, String judulTugas, int sisaHari, String pathFile) {
        this.idTugas = idTugas;
        this.judulTugas = judulTugas;
        this.sisaHari = sisaHari;
        this.pathFile = pathFile;
    }

    public String getIdTugas() { return idTugas; }
    public void setIdTugas(String idTugas) { this.idTugas = idTugas; }
    public String getJudulTugas() { return judulTugas; }
    public void setJudulTugas(String judulTugas) { this.judulTugas = judulTugas; }
    public int getSisaHari() { return sisaHari; }
    public void setSisaHari(int sisaHari) { this.sisaHari = sisaHari; }
    public String getPathFile() { return pathFile; }
    public void setPathFile(String pathFile) { this.pathFile = pathFile; }
}
