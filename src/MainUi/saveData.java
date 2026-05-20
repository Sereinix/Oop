/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MainUi;

import MainUi.partyMember;
import java.io.Serializable;

public class saveData implements Serializable {

    private static final long serialVersionUID = 1L;

    public partyMember[] party;
    public int currentWave;

    public saveData(partyMember[] party, int currentWave) {
        this.party = party;
        this.currentWave = currentWave;
    }
}