
package projekti_final_dominusoft;
   
public class Product {
    private String emri;
    private int ID;
    private String VendiProdhimit;
    private String Kategoria;
    private int VitiProdhimit;
    private double Cmimi;
    private String imagePath;

    public Product(int ID, String emri, String VendiProdhimit, String Kategoria, int VitiProdhimit, double Cmimi, String imagePath) {
        this.ID = ID;
        this.emri = emri;
        this.VendiProdhimit = VendiProdhimit;
        this.Kategoria = Kategoria;
        this.VitiProdhimit = VitiProdhimit;
        this.Cmimi = Cmimi;
        this.imagePath = imagePath;
    }

    public String getemri() {
        return emri;
    }

    public int getID() {
        return ID;
    }

    public String getVendiProdhimit() {
        return VendiProdhimit;
    }

    public String getKategoria() {
        return Kategoria;
    }

    public int getVitiProdhimit() {
        return VitiProdhimit;
    }

    public double getCmimi() {
        return Cmimi;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setEmri(String emri) {
        this.emri = emri;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public void setVendiProdhimit(String VendiProdhimit) {
        this.VendiProdhimit = VendiProdhimit;
    }

    public void setKategoria(String Kategoria) {
        this.Kategoria = Kategoria;
    }

    public void setVitiProdhimit(int VitiProdhimit) {
        this.VitiProdhimit = VitiProdhimit;
    }

    public void setCmimi(double Cmimi) {
        this.Cmimi = Cmimi;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public String toString() {
        return "Produkti: " + emri + ", Vendi: " + VendiProdhimit +
               ", Kategoria: " + Kategoria + ", Viti: " + VitiProdhimit +
               ", Cmimi: " + Cmimi + " €";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Product)) return false;
        Product p = (Product) obj;
        return this.ID == p.getID();
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(ID);
    }
}