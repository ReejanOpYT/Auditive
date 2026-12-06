package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r5 extends ta3 {
    public final /* synthetic */ byte a0;
    public final /* synthetic */ qq0 b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ l5 d0;

    public /* synthetic */ r5(qq0 qq0Var, String str, l5 l5Var, byte b) {
        this.a0 = b;
        this.b0 = qq0Var;
        this.c0 = str;
        this.d0 = l5Var;
    }

    public final void N(Object obj) throws Exception {
        byte b = this.a0;
        l5 l5Var = this.d0;
        String str = this.c0;
        qq0 qq0Var = this.b0;
        switch (b) {
            case 0:
                LinkedHashMap linkedHashMap = qq0Var.b;
                ArrayList arrayList = qq0Var.d;
                Object obj2 = linkedHashMap.get(str);
                if (obj2 == null) {
                    b54.g("Attempting to launch an unregistered ActivityResultLauncher with contract ", l5Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    qq0Var.b(iIntValue, l5Var, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                ArrayList arrayList2 = qq0Var.d;
                Object obj3 = qq0Var.b.get(str);
                if (obj3 == null) {
                    b54.g("Attempting to launch an unregistered ActivityResultLauncher with contract ", l5Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    qq0Var.b(iIntValue2, l5Var, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }

    public void O() {
        this.b0.e(this.c0);
    }
}
