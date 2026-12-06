package defpackage;

import android.database.Observable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zr5 extends Observable {
    public final void a() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            RecyclerView recyclerView = ((ns5) ((Observable) this).mObservers.get(size)).a;
            recyclerView.f(null);
            recyclerView.m0.e = true;
            recyclerView.O(true);
            if (!recyclerView.o.z()) {
                recyclerView.requestLayout();
            }
        }
    }
}
