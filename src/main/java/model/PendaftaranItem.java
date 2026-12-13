package model;

public class PendaftaranItem {
    private final int idPendaftaran;
    private final String label;

    public PendaftaranItem(int idPendaftaran, String label) {
        this.idPendaftaran = idPendaftaran;
        this.label = label;
    }

    public int getIdPendaftaran() {
        return idPendaftaran;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}