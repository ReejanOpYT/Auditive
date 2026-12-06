package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nq4 extends qq4 {
    public final Class k;

    public nq4(Class cls) {
        super(true);
        if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
            this.k = cls;
        } else {
            gc2.n(cls, " does not implement Parcelable or Serializable.");
            throw null;
        }
    }

    @Override // defpackage.qq4
    public final Object a(String str, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        return bundle.get(str);
    }

    @Override // defpackage.qq4
    public final String b() {
        return this.k.getName();
    }

    @Override // defpackage.qq4
    public final Object c(String str) {
        throw new UnsupportedOperationException("Parcelables don't support default values.");
    }

    @Override // defpackage.qq4
    public final void e(Bundle bundle, String str, Object obj) {
        str.getClass();
        this.k.cast(obj);
        if (obj == null || (obj instanceof Parcelable)) {
            bundle.putParcelable(str, (Parcelable) obj);
        } else if (obj instanceof Serializable) {
            bundle.putSerializable(str, (Serializable) obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !nq4.class.equals(obj.getClass())) {
            return false;
        }
        return this.k.equals(((nq4) obj).k);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
