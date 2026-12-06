package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qp3 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;

    public /* synthetic */ qp3(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        lq1 lq1Var;
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                if (i != -1 && (lq1Var = ((wp3) obj).n) != null) {
                    lq1Var.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) obj).m(i);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        byte b = this.i;
    }
}
