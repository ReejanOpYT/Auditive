package defpackage;

import android.view.View;
import java.util.List;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class go3 {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int iB;
        int size = this.k.size();
        View view2 = null;
        int i = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((ss5) this.k.get(i2)).a;
            gs5 gs5Var = (gs5) view3.getLayoutParams();
            if (view3 != view && !gs5Var.a.g() && (iB = (gs5Var.a.b() - this.d) * this.e) >= 0 && iB < i) {
                view2 = view3;
                if (iB == 0) {
                    break;
                } else {
                    i = iB;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((gs5) view2.getLayoutParams()).a.b();
        }
    }

    public final View b(ls5 ls5Var) {
        List list = this.k;
        if (list == null) {
            View view = ls5Var.i(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((ss5) this.k.get(i)).a;
            gs5 gs5Var = (gs5) view2.getLayoutParams();
            if (!gs5Var.a.g() && this.d == gs5Var.a.b()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
