package defpackage;

import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class iz5 {
    public final String a;

    public iz5(oh1 oh1Var) {
        this.a = oh1Var.m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iz5) && this.a.equals(((iz5) obj).a) && TextUtils.equals(null, null);
    }

    public final int hashCode() {
        return Objects.hash(this.a, 1, 0, 0, null);
    }
}
