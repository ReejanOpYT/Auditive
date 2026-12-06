package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q98 extends h18 {
    public final r03 o(fv4 fv4Var, int i, fv4 fv4Var2) {
        Parcel parcelE = e();
        b68.b(parcelE, fv4Var);
        parcelE.writeString("com.google.android.gms.cast.framework.dynamite");
        parcelE.writeInt(i);
        b68.b(parcelE, fv4Var2);
        Parcel parcelA = a(parcelE, 2);
        r03 r03VarN = fv4.n(parcelA.readStrongBinder());
        parcelA.recycle();
        return r03VarN;
    }

    public final r03 p(fv4 fv4Var, int i, fv4 fv4Var2) {
        Parcel parcelE = e();
        b68.b(parcelE, fv4Var);
        parcelE.writeString("com.google.android.gms.cast.framework.dynamite");
        parcelE.writeInt(i);
        b68.b(parcelE, fv4Var2);
        Parcel parcelA = a(parcelE, 3);
        r03 r03VarN = fv4.n(parcelA.readStrongBinder());
        parcelA.recycle();
        return r03VarN;
    }
}
