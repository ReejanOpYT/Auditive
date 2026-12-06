package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class ka6 extends la6 {
    public static fa6 O(Iterator it) {
        it.getClass();
        return new xv0(new sr(it, (byte) 4));
    }

    public static i62 P(fa6 fa6Var, sf2 sf2Var) {
        fa6Var.getClass();
        return new i62(fa6Var, true, sf2Var);
    }

    public static Object Q(fa6 fa6Var) {
        Iterator it = fa6Var.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static fa6 R(Object obj, sf2 sf2Var) {
        return obj == null ? vt1.a : new nh1(new pi3(obj, (byte) 26), sf2Var, (byte) 2);
    }

    public static String S(fa6 fa6Var, String str, xv5 xv5Var, int i) {
        if ((i & 32) != 0) {
            xv5Var = null;
        }
        fa6Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) VideoStream.RESOLUTION_UNKNOWN);
        int i2 = 0;
        for (Object obj : fa6Var) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            pk6.c(sb, obj, xv5Var);
        }
        sb.append((CharSequence) VideoStream.RESOLUTION_UNKNOWN);
        return sb.toString();
    }

    public static w17 T(fa6 fa6Var, sf2 sf2Var) {
        return new w17(fa6Var, sf2Var, (byte) 1);
    }

    public static i62 U(fa6 fa6Var, sf2 sf2Var) {
        return new i62(new w17(fa6Var, sf2Var, (byte) 1), false, new z56((byte) 11));
    }

    public static fa6 V(fa6 fa6Var, int i) {
        if (i < 0) {
            ed0.d(gn4.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return vt1.a;
        }
        return fa6Var instanceof oq1 ? ((oq1) fa6Var).a(i) : new nq1(fa6Var, i, (byte) 1);
    }

    public static List W(fa6 fa6Var) {
        fa6Var.getClass();
        Iterator it = fa6Var.iterator();
        if (!it.hasNext()) {
            return pt1.i;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return o90.D(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static Set X(w17 w17Var) {
        sf2 sf2Var = w17Var.c;
        Iterator it = w17Var.b.iterator();
        if (!it.hasNext()) {
            return wt1.i;
        }
        Object objInvoke = sf2Var.invoke(it.next());
        if (!it.hasNext()) {
            return ic6.w(objInvoke);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(objInvoke);
        while (it.hasNext()) {
            linkedHashSet.add(sf2Var.invoke(it.next()));
        }
        return linkedHashSet;
    }
}
