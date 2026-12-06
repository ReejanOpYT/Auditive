package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a17 implements kz0, pu5, ox4 {
    public static a17 i;
    public static final /* synthetic */ a17 m = new a17();

    @Override // defpackage.ox4
    public void a(Object obj) {
        we6.r("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override // defpackage.pu5
    public void accept(Object obj, Object obj2) {
        rt3 rt3Var = r58.G;
        s38 s38Var = (s38) ((ne8) obj).i();
        sm smVarX = dj6.x();
        Parcel parcelE = s38Var.e();
        a68.b(parcelE, smVarX);
        s38Var.n(parcelE, 19);
        ((n27) obj2).b(Boolean.TRUE);
    }
}
