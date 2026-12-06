package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ex5 implements Serializable {
    public final Object i;

    public /* synthetic */ ex5(Object obj) {
        this.i = obj;
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof dx5) {
            return ((dx5) obj).i;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ex5) {
            return ua3.m(this.i, ((ex5) obj).i);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.i;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.i;
        if (obj instanceof dx5) {
            return ((dx5) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
