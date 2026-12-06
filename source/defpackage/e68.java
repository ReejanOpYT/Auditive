package defpackage;

import android.os.Looper;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e68 {
    public static final rt3 g = new rt3("SessionTransController", null);
    public final og0 a;
    public final Set b = Collections.synchronizedSet(new HashSet());
    public final lt5 c = new lt5(Looper.getMainLooper(), (byte) 3);
    public final d68 d = new d68(this, 1);
    public boolean e;
    public ab6 f;

    public e68(og0 og0Var) {
        this.a = og0Var;
    }

    public final void a() {
        this.c.removeCallbacks(this.d);
    }
}
