package defpackage;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class b21 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b21(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lx6 lx6Var = (lx6) obj;
                lx6Var.i = true;
                lx6Var.notifyDataSetChanged();
                break;
            default:
                wp3 wp3Var = (wp3) obj;
                if (wp3Var.K.isShowing()) {
                    wp3Var.g();
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lx6 lx6Var = (lx6) obj;
                lx6Var.i = false;
                lx6Var.notifyDataSetInvalidated();
                break;
            default:
                ((wp3) obj).dismiss();
                break;
        }
    }
}
