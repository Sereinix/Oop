/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MainUi;
import java.io.Serializable;
/**
 *
 * @author andrie
 */
public class partyMember implements Serializable{
    private static final long serialVersionUID = 1L;
    
    public String name;
    public int hp;
    public int maxHp;
    public int atk;
    public int def;
 
    public partyMember(String name, int hp, int atk, int def) {
        this.name  = name;
        this.hp    = hp;
        this.maxHp = hp;  // save max for HP bar calculation
        this.atk   = atk;
        this.def   = def;
    }
}
