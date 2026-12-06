package defpackage;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class k66 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ SearchView m;

    public /* synthetic */ k66(SearchView searchView, byte b) {
        this.i = b;
        this.m = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        SearchView searchView = this.m;
        switch (b) {
            case 0:
                searchView.q();
                break;
            default:
                c21 c21Var = searchView.c0;
                if (c21Var instanceof lx6) {
                    c21Var.b(null);
                }
                break;
        }
    }
}
