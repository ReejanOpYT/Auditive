package defpackage;

import io.ktor.http.Parameters;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class st1 implements Parameters {
    public static final st1 c = new st1();

    @Override // defpackage.tv6
    public final Set b() {
        return wt1.i;
    }

    @Override // defpackage.tv6
    public final boolean c() {
        return true;
    }

    @Override // defpackage.tv6
    public final List e(String str) {
        str.getClass();
        return null;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Parameters) && ((Parameters) obj).isEmpty();
    }

    @Override // defpackage.tv6
    public final boolean isEmpty() {
        return true;
    }

    @Override // defpackage.tv6
    public final Set names() {
        return wt1.i;
    }

    public final String toString() {
        return "Parameters " + wt1.i;
    }
}
