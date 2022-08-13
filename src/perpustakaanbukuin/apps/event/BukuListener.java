/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.event;

import perpustakaanbukuin.apps.entity.Buku;
import perpustakaanbukuin.apps.model.BukuModel;

/**
 *
 * @author IchsanN
 */
public interface BukuListener {
    public void onChange(BukuModel bukuModel);
    public void onInsert(Buku buku);
    public void onUpdate(Buku buku);
    public void onDelete();
}
