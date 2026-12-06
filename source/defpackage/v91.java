package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v91 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;

    public /* synthetic */ v91(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, nf3] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v3, types: [bm4] */
    /* JADX WARN: Type inference failed for: r9v2, types: [bm4] */
    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                lb7 lb7Var = ((qm6) obj).h;
                return new vn0(l13.A(nr1.b.b(0.0f), lb7Var.a, lb7Var.b));
            default:
                ArrayList arrayList = ((gh2) obj).a;
                jm4 jm4Var = new jm4(arrayList.size());
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ?? r4 = (nf3) arrayList.get(i);
                    Object obj2 = r4.b;
                    int i2 = r4.a;
                    Object sc3Var = obj2 != null ? new sc3(Integer.valueOf(i2), r4.b) : Integer.valueOf(i2);
                    int iF = jm4Var.f(sc3Var);
                    boolean z = iF < 0;
                    Object obj3 = z ? null : jm4Var.c[iF];
                    if (obj3 != null) {
                        if (obj3 instanceof bm4) {
                            ?? r8 = (bm4) obj3;
                            r8.a(r4);
                            r4 = r8;
                        } else {
                            Object[] objArr = cv4.a;
                            ?? bm4Var = new bm4(2);
                            bm4Var.a(obj3);
                            bm4Var.a(r4);
                            r4 = bm4Var;
                        }
                    }
                    if (z) {
                        int i3 = ~iF;
                        jm4Var.b[i3] = sc3Var;
                        jm4Var.c[i3] = r4;
                    } else {
                        jm4Var.c[iF] = r4;
                    }
                }
                return new dh4(jm4Var);
        }
    }
}
