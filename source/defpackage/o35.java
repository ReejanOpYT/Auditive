package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.MutableState;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o35 extends nu6 implements Parcelable, gq6, fu6, MutableState {
    public static final Parcelable.Creator<o35> CREATOR = new m54((byte) 13);
    public eq6 m;

    public o35(int i) {
        wp6 wp6VarH = bq6.h();
        eq6 eq6Var = new eq6(wp6VarH.g(), i);
        if (!(wp6VarH instanceof zm2)) {
            eq6Var.b = new eq6(1L, i);
        }
        this.m = eq6Var;
    }

    @Override // defpackage.mu6
    public final ou6 a() {
        return this.m;
    }

    @Override // defpackage.mu6
    public final ou6 b(ou6 ou6Var, ou6 ou6Var2, ou6 ou6Var3) {
        if (((eq6) ou6Var2).c == ((eq6) ou6Var3).c) {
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
        this.m = (eq6) ou6Var;
    }

    @Override // defpackage.fu6
    public final Object getValue() {
        return Integer.valueOf(k());
    }

    public final int k() {
        return ((eq6) bq6.s(this.m, this)).c;
    }

    public final void l(int i) {
        wp6 wp6VarH;
        eq6 eq6Var = (eq6) bq6.f(this.m);
        if (eq6Var.c != i) {
            eq6 eq6Var2 = this.m;
            synchronized (bq6.c) {
                wp6VarH = bq6.h();
                ((eq6) bq6.n(eq6Var2, this, wp6VarH, eq6Var)).c = i;
            }
            bq6.l(wp6VarH, this);
        }
    }

    @Override // androidx.compose.runtime.MutableState
    public final void setValue(Object obj) {
        l(((Number) obj).intValue());
    }

    public final String toString() {
        return oj5.k("MutableIntState(value=", ((eq6) bq6.f(this.m)).c, ")@", hashCode());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(k());
    }
}
