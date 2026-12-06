package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class up2 implements Iterable, se3 {
    public final String[] i;

    public up2(String[] strArr) {
        this.i = strArr;
    }

    public final String a(String str) {
        str.getClass();
        String[] strArr = this.i;
        int length = strArr.length - 2;
        int iQ = ad1.q(length, 0, -2);
        if (iQ > length) {
            return null;
        }
        while (!dw6.C(str, strArr[length], true)) {
            if (length == iQ) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final String b(int i) {
        return this.i[i * 2];
    }

    public final o11 d() {
        o11 o11Var = new o11((byte) 1);
        tn0.X(o11Var.m, this.i);
        return o11Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof up2) {
            return Arrays.equals(this.i, ((up2) obj).i);
        }
        return false;
    }

    public final TreeMap f() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeMap treeMap = new TreeMap(comparator);
        int size = size();
        for (int i = 0; i < size; i++) {
            String strB = b(i);
            Locale locale = Locale.US;
            String strQ = oj5.q(locale, strB, locale);
            List arrayList = (List) treeMap.get(strQ);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(strQ, arrayList);
            }
            arrayList.add(g(i));
        }
        return treeMap;
    }

    public final String g(int i) {
        return this.i[(i * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.i);
    }

    public final List i(String str) {
        str.getClass();
        int size = size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(b(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(g(i));
            }
        }
        if (arrayList == null) {
            return pt1.i;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i = 0; i < size; i++) {
            pairArr[i] = new Pair(b(i), g(i));
        }
        return new f1(pairArr);
    }

    public final int size() {
        return this.i.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strB = b(i);
            String strG = g(i);
            sb.append(strB);
            sb.append(": ");
            if (ml7.p(strB)) {
                strG = "██";
            }
            sb.append(strG);
            sb.append("\n");
        }
        return sb.toString();
    }
}
