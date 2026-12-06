package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.jsoup.nodes.Entities;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ph implements Comparator {
    public final /* synthetic */ byte i;

    public /* synthetic */ ph(byte b) {
        this.i = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        oz4 oz4Var;
        oz4 oz4VarA;
        switch (this.i) {
            case 0:
                return ua3.x(((nk5) obj2).a ? 1 : 0, ((nk5) obj).a ? 1 : 0);
            case 1:
                return ((pc2) obj2).s - ((pc2) obj).s;
            case 2:
                d30 d30Var = (d30) obj;
                d30 d30Var2 = (d30) obj2;
                int iCompare = Integer.compare(d30Var.c, d30Var2.c);
                return iCompare != 0 ? iCompare : d30Var.b.compareTo(d30Var2.b);
            case 3:
                return Integer.compare(((fh0) obj2).b, ((fh0) obj).b);
            case 4:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 5:
                return 0;
            case 6:
                return ((ka1) Collections.max((List) obj)).compareTo((ka1) Collections.max((List) obj2));
            case 7:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b = 9;
                byte b2 = 10;
                return qp0.f(ua1.c((ua1) Collections.max(list, new ph(b)), (ua1) Collections.max(list2, new ph(b)))).a(list.size(), list2.size()).b((ua1) Collections.max(list, new ph(b2)), (ua1) Collections.max(list2, new ph(b2)), new ph(b2)).e();
            case 8:
                return ((ra1) ((List) obj).get(0)).compareTo((ra1) ((List) obj2).get(0));
            case 9:
                return ua1.c((ua1) obj, (ua1) obj2);
            case 10:
                ua1 ua1Var = (ua1) obj;
                ua1 ua1Var2 = (ua1) obj2;
                boolean z = ua1Var.p;
                int i = ua1Var.t;
                if (z && ua1Var.s) {
                    oz4VarA = va1.j;
                    oz4Var = oz4VarA;
                } else {
                    oz4 oz4Var2 = va1.j;
                    oz4Var = oz4Var2;
                    oz4VarA = oz4Var2.a();
                }
                return sp0.a.b(Integer.valueOf(i), Integer.valueOf(ua1Var2.t), ua1Var.q.I ? oz4Var.a() : va1.k).b(Integer.valueOf(ua1Var.u), Integer.valueOf(ua1Var2.u), oz4VarA).b(Integer.valueOf(i), Integer.valueOf(ua1Var2.t), oz4VarA).e();
            case 11:
                return Entities.EscapeMode.lambda$static$0((String) obj, (String) obj2);
            case 12:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    byte b3 = bArr[i2];
                    byte b4 = bArr2[i2];
                    if (b3 != b4) {
                        return b3 - b4;
                    }
                }
                return 0;
            case 13:
                return ua3.x(((kb3) obj).b, ((kb3) obj2).b);
            case 14:
                f83 f83Var = (f83) obj;
                f83 f83Var2 = (f83) obj2;
                return (f83Var.m - f83Var.i) - (f83Var2.m - f83Var2.i);
            case 15:
                ki3 ki3Var = (ki3) obj;
                ki3 ki3Var2 = (ki3) obj2;
                float f = ki3Var.R.p.Q;
                float f2 = ki3Var2.R.p.Q;
                return f == f2 ? ua3.x(ki3Var.x(), ki3Var2.x()) : Float.compare(f, f2);
            case 16:
                return ua3.x(((jl3) obj).a, ((jl3) obj2).a);
            case 17:
                em6 em6Var = (em6) obj;
                em6 em6Var2 = (em6) obj2;
                long j = em6Var.q;
                long j2 = em6Var2.q;
                if (j - j2 == 0) {
                    return em6Var.compareTo(em6Var2);
                }
                return j < j2 ? -1 : 1;
            case 18:
                return ((Number) t96.b.invoke(obj, obj2)).intValue();
            case 19:
                return ((go6) obj).a - ((go6) obj2).a;
            case 20:
                return Float.compare(((go6) obj).c, ((go6) obj2).c);
            case 21:
                return Integer.compare(((jr7) obj).a.b, ((jr7) obj2).a.b);
            default:
                return Long.compare(((ir7) obj).b, ((ir7) obj2).b);
        }
    }
}
