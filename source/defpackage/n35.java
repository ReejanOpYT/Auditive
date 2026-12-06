package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n35 extends nu6 implements Parcelable, ml4, gq6 {
    public static final Parcelable.Creator<n35> CREATOR = new m54((byte) 12);
    public dq6 m;

    public n35(float f) {
        wp6 wp6VarH = bq6.h();
        dq6 dq6Var = new dq6(wp6VarH.g(), f);
        if (!(wp6VarH instanceof zm2)) {
            dq6Var.b = new dq6(1L, f);
        }
        this.m = dq6Var;
    }

    @Override // defpackage.mu6
    public final ou6 a() {
        return this.m;
    }

    @Override // defpackage.mu6
    public final ou6 b(ou6 ou6Var, ou6 ou6Var2, ou6 ou6Var3) {
        if (((dq6) ou6Var2).c == ((dq6) ou6Var3).c) {
            return ou6Var2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.gq6
    public final iq6 e() {
        return y06.G;
    }

    @Override // defpackage.mu6
    public final void f(ou6 ou6Var) {
        this.m = (dq6) ou6Var;
    }

    public final float k() {
        return ((dq6) bq6.s(this.m, this)).c;
    }

    public final void l(float f) {
        wp6 wp6VarH;
        dq6 dq6Var = (dq6) bq6.f(this.m);
        if (dq6Var.c == f) {
            return;
        }
        dq6 dq6Var2 = this.m;
        synchronized (bq6.c) {
            wp6VarH = bq6.h();
            ((dq6) bq6.n(dq6Var2, this, wp6VarH, dq6Var)).c = f;
        }
        bq6.l(wp6VarH, this);
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((dq6) bq6.f(this.m)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(k());
    }
}
