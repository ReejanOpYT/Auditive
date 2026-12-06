package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d98 extends h18 {
    public final r03 o(fv4 fv4Var, int i) {
        Parcel parcelE = e();
        b68.b(parcelE, fv4Var);
        parcelE.writeString("com.google.android.gms.cast.framework.dynamite");
        parcelE.writeInt(i);
        Parcel parcelA = a(parcelE, 2);
        r03 r03VarN = fv4.n(parcelA.readStrongBinder());
        parcelA.recycle();
        return r03VarN;
    }

    public final r03 p(fv4 fv4Var, int i) {
        Parcel parcelE = e();
        b68.b(parcelE, fv4Var);
        parcelE.writeString("com.google.android.gms.cast.framework.dynamite");
        parcelE.writeInt(i);
        Parcel parcelA = a(parcelE, 4);
        r03 r03VarN = fv4.n(parcelA.readStrongBinder());
        parcelA.recycle();
        return r03VarN;
    }

    public final r03 q(fv4 fv4Var, boolean z, long j) {
        Parcel parcelE = e();
        b68.b(parcelE, fv4Var);
        parcelE.writeString("com.google.android.gms.cast.framework.dynamite");
        parcelE.writeInt(z ? 1 : 0);
        parcelE.writeLong(j);
        Parcel parcelA = a(parcelE, 7);
        r03 r03VarN = fv4.n(parcelA.readStrongBinder());
        parcelA.recycle();
        return r03VarN;
    }

    public final r03 r(fv4 fv4Var, int i, fv4 fv4Var2) {
        Parcel parcelE = e();
        b68.b(parcelE, fv4Var);
        parcelE.writeString("com.google.android.gms.cast.framework.dynamite");
        parcelE.writeInt(i);
        b68.b(parcelE, fv4Var2);
        Parcel parcelA = a(parcelE, 8);
        r03 r03VarN = fv4.n(parcelA.readStrongBinder());
        parcelA.recycle();
        return r03VarN;
    }
}
