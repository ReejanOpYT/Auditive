package defpackage;

import com.auditive.app.data.ytmusic.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pg5 implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ zg5 m;

    public /* synthetic */ pg5(zg5 zg5Var, byte b) {
        this.i = b;
        this.m = zg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public Object a(List list, cy0 cy0Var) {
        qg5 qg5Var;
        Object value;
        og5 og5Var;
        ArrayList arrayList;
        zg5 zg5Var = this.m;
        iu6 iu6Var = zg5Var.p;
        if (cy0Var instanceof qg5) {
            qg5Var = (qg5) cy0Var;
            int i = qg5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                qg5Var.n = i - Integer.MIN_VALUE;
            } else {
                qg5Var = new qg5(this, cy0Var);
            }
        } else {
            qg5Var = new qg5(this, cy0Var);
        }
        Object objD = qg5Var.i;
        int i2 = qg5Var.n;
        Long l = null;
        if (i2 == 0) {
            mt.R(objD);
            j16 j16Var = ((og5) iu6Var.getValue()).p;
            if (j16Var != null) {
                if (j16Var.j == null) {
                    j16Var = null;
                }
                if (j16Var != null) {
                    l = new Long(j16Var.a);
                }
            }
            do {
                value = iu6Var.getValue();
                og5Var = (og5) value;
                List list2 = og5Var.b;
                arrayList = new ArrayList();
                for (Object obj : list2) {
                    j16 j16Var2 = (j16) obj;
                    j16Var2.getClass();
                    if (j16Var2.j == null) {
                        arrayList.add(obj);
                    }
                }
            } while (!iu6Var.c(value, og5.a(og5Var, false, zg5.y(on0.B0(list, arrayList), og5Var.c), null, null, null, false, null, null, null, null, false, false, null, false, null, null, false, 131069)));
            if (l != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((j16) it.next()).a != l.longValue());
                c cVar = zg5Var.k;
                long jLongValue = l.longValue();
                qg5Var.n = 1;
                objD = c.d(cVar, jLongValue, qg5Var);
                vz0 vz0Var = vz0.i;
                if (objD == vz0Var) {
                    return vz0Var;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(objD);
        j16 j16Var3 = (j16) objD;
        if (j16Var3 != null) {
            while (true) {
                Object value2 = iu6Var.getValue();
                og5 og5Var2 = (og5) value2;
                List<j16> list3 = og5Var2.b;
                ArrayList arrayList2 = new ArrayList(pn0.S(list3, 10));
                for (j16 j16Var4 : list3) {
                    if (j16Var4.a == j16Var3.a) {
                        j16Var4 = j16Var3;
                    }
                    arrayList2.add(j16Var4);
                }
                j16 j16Var5 = j16Var3;
                if (iu6Var.c(value2, og5.a(og5Var2, false, arrayList2, null, null, null, false, null, null, null, null, false, false, null, false, null, j16Var5, false, 98301))) {
                    break;
                }
                j16Var3 = j16Var5;
            }
        }
        return Unit.a;
    }

    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        Object value;
        byte b = this.i;
        Unit unit = Unit.a;
        zg5 zg5Var = this.m;
        switch (b) {
            case 0:
                String str = (String) obj;
                iu6 iu6Var = zg5Var.p;
                do {
                    value = iu6Var.getValue();
                } while (!iu6Var.c(value, og5.a((og5) value, false, null, null, null, null, false, null, null, null, str, false, false, null, false, null, null, false, 130559)));
                return unit;
            case 1:
                zg5Var.p(null);
                return unit;
            default:
                return a((List) obj, cy0Var);
        }
    }
}
