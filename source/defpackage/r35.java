package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r35 extends nu6 implements Parcelable, gq6 {
    public static final Parcelable.Creator<r35> CREATOR = new q35(0);
    public final iq6 m;
    public hq6 n;

    public r35(Object obj, iq6 iq6Var) {
        this.m = iq6Var;
        wp6 wp6VarH = bq6.h();
        hq6 hq6Var = new hq6(wp6VarH.g(), obj);
        if (!(wp6VarH instanceof zm2)) {
            hq6Var.b = new hq6(1L, obj);
        }
        this.n = hq6Var;
    }

    @Override // defpackage.mu6
    public final ou6 a() {
        return this.n;
    }

    @Override // defpackage.mu6
    public final ou6 b(ou6 ou6Var, ou6 ou6Var2, ou6 ou6Var3) {
        if (this.m.c(((hq6) ou6Var2).c, ((hq6) ou6Var3).c)) {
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
        return this.m;
    }

    @Override // defpackage.mu6
    public final void f(ou6 ou6Var) {
        this.n = (hq6) ou6Var;
    }

    @Override // defpackage.fu6
    public final Object getValue() {
        return ((hq6) bq6.s(this.n, this)).c;
    }

    @Override // androidx.compose.runtime.MutableState
    public final void setValue(Object obj) {
        wp6 wp6VarH;
        hq6 hq6Var = (hq6) bq6.f(this.n);
        if (this.m.c(hq6Var.c, obj)) {
            return;
        }
        hq6 hq6Var2 = this.n;
        synchronized (bq6.c) {
            wp6VarH = bq6.h();
            ((hq6) bq6.n(hq6Var2, this, wp6VarH, hq6Var)).c = obj;
        }
        bq6.l(wp6VarH, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((hq6) bq6.f(this.n)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        y06 y06Var = y06.B;
        iq6 iq6Var = this.m;
        if (iq6Var.equals(y06Var)) {
            i2 = 0;
        } else if (iq6Var.equals(y06.G)) {
            i2 = 1;
        } else {
            if (!iq6Var.equals(fc8.A)) {
                ed0.l("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
