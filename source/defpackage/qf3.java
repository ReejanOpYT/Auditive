package defpackage;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qf3 extends le4 implements pf3 {
    public sf2 i;
    public sf2 m;

    @Override // defpackage.pf3
    public final boolean d(KeyEvent keyEvent) {
        sf2 sf2Var = this.m;
        if (sf2Var != null) {
            return ((Boolean) sf2Var.invoke(new lf3(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // defpackage.pf3
    public final boolean r(KeyEvent keyEvent) {
        sf2 sf2Var = this.i;
        if (sf2Var != null) {
            return ((Boolean) sf2Var.invoke(new lf3(keyEvent))).booleanValue();
        }
        return false;
    }
}
