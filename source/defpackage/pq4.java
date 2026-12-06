package defpackage;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class pq4 extends qq4 {
    public final Class k;

    public pq4(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            gc2.n(cls, " does not implement Serializable.");
            throw null;
        }
        if (cls.isEnum()) {
            gc2.n(cls, " is an Enum. You should use EnumType instead.");
            throw null;
        }
        this.k = cls;
    }

    @Override // defpackage.qq4
    public final Object a(String str, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        return (Serializable) bundle.get(str);
    }

    @Override // defpackage.qq4
    public String b() {
        return this.k.getName();
    }

    @Override // defpackage.qq4
    public final void e(Bundle bundle, String str, Object obj) {
        Serializable serializable = (Serializable) obj;
        str.getClass();
        serializable.getClass();
        this.k.cast(serializable);
        bundle.putSerializable(str, serializable);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pq4)) {
            return false;
        }
        return this.k.equals(((pq4) obj).k);
    }

    @Override // defpackage.qq4
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Serializable c(String str) {
        throw new UnsupportedOperationException("Serializables don't support default values.");
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public pq4(int i, Class cls) {
        super(false);
        if (Serializable.class.isAssignableFrom(cls)) {
            this.k = cls;
        } else {
            gc2.n(cls, " does not implement Serializable.");
            throw null;
        }
    }
}
