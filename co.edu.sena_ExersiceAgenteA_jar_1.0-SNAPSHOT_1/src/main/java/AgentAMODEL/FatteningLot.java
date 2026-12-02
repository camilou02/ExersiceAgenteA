package AgentAMODEL;

import java.util.Date;

/**
 * objetivo: se crea el modelo de lote de engorde
 * @author camilo
 * fecha: 2/12/2026
 */
public class FatteningLot {

    private int id;
    private String lot_code;
    private Date birthday;
    private int density;
    private int initial_number;
    private int final_number;
    private Double initial_weight;
    private Line line;
    private Shed shed;

    public FatteningLot() {
    }

    public FatteningLot(int id, String lot_code, Date birthday, int density, int initial_number,
            int final_number, Double initial_weight, Line line, Shed shed) {
        this.id = id;
        this.lot_code = lot_code;
        this.birthday = birthday;
        this.density = density;
        this.initial_number = initial_number;
        this.final_number = final_number;
        this.initial_weight = initial_weight;
        this.line = line;
        this.shed = shed;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLot_code() {
        return lot_code;
    }

    public void setLot_code(String lot_code) {
        this.lot_code = lot_code;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public int getDensity() {
        return density;
    }

    public void setDensity(int density) {
        this.density = density;
    }

    public int getInitial_number() {
        return initial_number;
    }

    public void setInitial_number(int initial_number) {
        this.initial_number = initial_number;
    }

    public int getFinal_number() {
        return final_number;
    }

    public void setFinal_number(int final_number) {
        this.final_number = final_number;
    }

    public Double getInitial_weight() {
        return initial_weight;
    }

    public void setInitial_weight(Double initial_weight) {
        this.initial_weight = initial_weight;
    }

    public Line getLine() {
        return line;
    }

    public void setLine(Line line) {
        this.line = line;
    }

    public Shed getShed() {
        return shed;
    }

    public void setShed(Shed shed) {
        this.shed = shed;
    }

    @Override
    public String toString() {
        return "FattingLot{" + "id=" + id + ", lot_code=" + lot_code + ", birthday=" + birthday + ", density=" + density + ", initial_number=" + initial_number + ", final_number=" + final_number + ", initial_weight=" + initial_weight + ", line=" + line + ", shed=" + shed + '}';
    }
    
    
}