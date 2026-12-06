package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ul implements CharSequence {
    public final List i;
    public final String m;
    public final ArrayList n;
    public final ArrayList o;

    static {
        pb4 pb4Var = e26.a;
    }

    public ul(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.i = list;
        this.m = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                tl tlVar = (tl) list.get(i);
                Object obj = tlVar.a;
                if (obj instanceof as6) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(tlVar);
                } else if (obj instanceof w25) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(tlVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.n = arrayList;
        this.o = arrayList2;
        List listL0 = arrayList2 != null ? on0.L0(arrayList2, new sa2((byte) 9)) : null;
        if (listL0 == null || listL0.isEmpty()) {
            return;
        }
        int i2 = ((tl) on0.k0(listL0)).c;
        ol4 ol4Var = y73.a;
        ol4 ol4Var2 = new ol4(1);
        ol4Var2.a(i2);
        int size2 = listL0.size();
        for (int i3 = 1; i3 < size2; i3++) {
            tl tlVar2 = (tl) listL0.get(i3);
            while (ol4Var2.b != 0) {
                int iD = ol4Var2.d();
                if (tlVar2.b < iD) {
                    int i4 = tlVar2.c;
                    if (i4 > iD) {
                        d43.a("Paragraph overlap not allowed, end " + i4 + " should be less than or equal to " + iD);
                        break;
                    }
                    break;
                }
                ol4Var2.e(ol4Var2.b - 1);
            }
            ol4Var2.a(tlVar2.c);
        }
    }

    public final List a(int i) {
        List list = this.i;
        if (list == null) {
            return pt1.i;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            tl tlVar = (tl) obj;
            if ((tlVar.a instanceof mo3) && vl.b(0, i, tlVar.b, tlVar.c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ul b(sf2 sf2Var) {
        sl slVar = new sl(this);
        ArrayList arrayList = slVar.n;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            tl tlVar = (tl) sf2Var.invoke(((rl) arrayList.get(i)).a(Integer.MIN_VALUE));
            Object obj = tlVar.a;
            arrayList.set(i, new rl(tlVar.b, tlVar.d, obj, tlVar.c));
        }
        return slVar.e();
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final ul subSequence(int i, int i2) {
        if (!(i <= i2)) {
            d43.a("start (" + i + ") should be less or equal to end (" + i2 + ")");
        }
        String str = this.m;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        ul ulVar = vl.a;
        if (i > i2) {
            d43.a("start (" + i + ") should be less than or equal to end (" + i2 + ")");
        }
        List list = this.i;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                tl tlVar = (tl) list.get(i3);
                int i4 = tlVar.b;
                int i5 = tlVar.c;
                if (vl.b(i, i2, i4, i5)) {
                    arrayList2.add(new tl(Math.max(i, tlVar.b) - i, tlVar.d, tlVar.a, Math.min(i2, i5) - i));
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return new ul(arrayList, strSubstring);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.m.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ul)) {
            return false;
        }
        ul ulVar = (ul) obj;
        return ua3.m(this.m, ulVar.m) && ua3.m(this.i, ulVar.i);
    }

    public final int hashCode() {
        int iHashCode = this.m.hashCode() * 31;
        List list = this.i;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.m.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.m;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ul(String str, ArrayList arrayList) {
        this(arrayList.isEmpty() ? null : arrayList, str);
        ul ulVar = vl.a;
    }

    public /* synthetic */ ul(String str) {
        this(str, pt1.i);
    }

    public ul(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
