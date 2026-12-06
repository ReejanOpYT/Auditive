package defpackage;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mt5 {
    public final /* synthetic */ nt5 a;

    public mt5(nt5 nt5Var) {
        this.a = nt5Var;
    }

    public static void a(String str, Bundle bundle) {
        Log.d("MediaRouteProviderProxy", "Error: " + str + ", data: " + bundle);
    }

    public final void b(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        nt5 nt5Var = this.a;
        nt5Var.h = string;
        nt5Var.i = bundle.getString("transferableTitle");
    }
}
