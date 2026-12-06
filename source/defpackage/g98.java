package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g98 implements z40, tb0, kz0, hx0, j03, al5, bw4 {
    public static final g98 m = new g98(0);
    public static final g98 n = new g98(1);
    public static final g98 o = new g98(2);
    public static final g98 p = new g98(3);
    public final /* synthetic */ byte i;

    public /* synthetic */ g98(byte b) {
        this.i = b;
    }

    public static ArrayList h(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((om5) obj) != om5.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(pn0.S(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((om5) it.next()).i);
        }
        return arrayList2;
    }

    public static byte[] i(List list) {
        t80 t80Var = new t80();
        for (String str : h(list)) {
            t80Var.V(str.length());
            t80Var.h0(str);
        }
        return t80Var.B(t80Var.m);
    }

    public static ep4 j(Context context, qp4 qp4Var, Bundle bundle, pm3 pm3Var, kp4 kp4Var) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        qp4Var.getClass();
        pm3Var.getClass();
        return new ep4(context, qp4Var, bundle, pm3Var, kp4Var, string, null);
    }

    public static boolean k() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean o(pc2 pc2Var) {
        String str = pc2Var.w;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // defpackage.j03
    public qt3 a(String str) {
        return dn4.i;
    }

    @Override // defpackage.tb0
    public byte[] b(int i, byte[] bArr, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // defpackage.z40
    public long c(long j) {
        return j;
    }

    @Override // defpackage.hx0
    public long d(long j, long j2) {
        if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
            int i = o26.a;
            return jFloatToRawIntBits;
        }
        float fO = kh7.o(j, j2);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fO)) << 32) | (((long) Float.floatToRawIntBits(fO)) & 4294967295L);
        int i2 = o26.a;
        return jFloatToRawIntBits2;
    }

    @Override // defpackage.bw4
    public long e(k02 k02Var) {
        return -1L;
    }

    @Override // defpackage.bw4
    public b76 f() {
        return new v00(-9223372036854775807L);
    }

    @Override // defpackage.bw4
    public void g(long j) {
    }

    @Override // defpackage.al5
    public void l() {
    }

    @Override // defpackage.al5
    public void m(int i, Object obj) {
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0065->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:25:0x0065). Please report as a decompilation issue!!! */
    public Object n(List list, c41 c41Var, dy0 dy0Var) throws Throwable {
        n31 n31Var;
        List list2;
        Iterator it;
        at5 at5Var;
        Throwable th;
        sf2 sf2Var;
        if (dy0Var instanceof n31) {
            n31Var = (n31) dy0Var;
            int i = n31Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                n31Var.p = i - Integer.MIN_VALUE;
            } else {
                n31Var = new n31(this, dy0Var);
            }
        } else {
            n31Var = new n31(this, dy0Var);
        }
        Object obj = n31Var.n;
        int i2 = n31Var.p;
        cy0 cy0Var = null;
        Object obj2 = vz0.i;
        if (i2 == 0) {
            mt.R(obj);
            ArrayList arrayList = new ArrayList();
            m9 m9Var = new m9((Object) list, (Object) arrayList, cy0Var, (byte) 3);
            n31Var.i = arrayList;
            n31Var.p = 1;
            if (c41Var.a(m9Var, n31Var) != obj2) {
                list2 = arrayList;
            }
            return obj2;
        }
        if (i2 == 1) {
            list2 = (List) n31Var.i;
            mt.R(obj);
        } else {
            if (i2 != 2) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = n31Var.m;
            at5Var = (at5) n31Var.i;
            try {
                mt.R(obj);
            } catch (Throwable th2) {
                Object obj3 = at5Var.i;
                if (obj3 == null) {
                    at5Var.i = th2;
                } else {
                    bc1.f((Throwable) obj3, th2);
                }
            }
        }
        while (it.hasNext()) {
            sf2Var = (sf2) it.next();
            n31Var.i = at5Var;
            n31Var.m = it;
            n31Var.p = 2;
            if (sf2Var.invoke(n31Var) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) at5Var.i;
        if (th == null) {
            return Unit.a;
        }
        throw th;
        at5 at5Var2 = new at5();
        it = list2.iterator();
        at5Var = at5Var2;
        while (it.hasNext()) {
            sf2Var = (sf2) it.next();
            n31Var.i = at5Var;
            n31Var.m = it;
            n31Var.p = 2;
            if (sf2Var.invoke(n31Var) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) at5Var.i;
        if (th == null) {
            return Unit.a;
        }
        throw th;
    }

    public String toString() {
        switch (this.i) {
            case 9:
                return "CompositionErrorContext";
            case 20:
                return "REMOVE_FROZEN";
            default:
                return super.toString();
        }
    }
}
