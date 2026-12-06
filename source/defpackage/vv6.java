package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class vv6 implements tv6 {
    public final boolean c;
    public final String[] d;
    public final List[] e;
    public final int f;
    public final int[] g;
    public final int[] h;

    public vv6(boolean z, Map map) {
        map.getClass();
        this.c = z;
        if (map.isEmpty()) {
            this.f = 0;
            this.d = new String[0];
            this.e = new List[0];
            this.g = new int[0];
            this.h = new int[0];
            return;
        }
        if (!z) {
            int size = map.size();
            this.f = size;
            this.d = new String[size];
            this.e = new List[size];
            int iN = dk6.n(size);
            int[] iArr = new int[iN];
            for (int i = 0; i < iN; i++) {
                iArr[i] = -1;
            }
            this.g = iArr;
            int i2 = this.f;
            int[] iArr2 = new int[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                iArr2[i3] = -1;
            }
            this.h = iArr2;
            int i4 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                this.d[i4] = str;
                List[] listArr = this.e;
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i5 = 0; i5 < size2; i5++) {
                    arrayList.add((String) list.get(i5));
                }
                listArr[i4] = arrayList;
                int iA = a(str) & (iN - 1);
                int[] iArr3 = this.h;
                int[] iArr4 = this.g;
                iArr3[i4] = iArr4[iA];
                iArr4[iA] = i4;
                i4++;
            }
            return;
        }
        ig0 ig0Var = new ig0();
        ig0Var.i = ig0.t;
        ig0Var.m = ig0.u;
        ig0Var.o = ig0.v;
        for (Map.Entry entry2 : map.entrySet()) {
            String str2 = (String) entry2.getKey();
            List list2 = (List) entry2.getValue();
            List list3 = (List) ig0Var.get(str2);
            if (list3 != null) {
                ig0Var.put(str2, on0.B0(list2, list3));
            } else {
                ig0Var.put(str2, list2);
            }
        }
        int i6 = ig0Var.n;
        this.f = i6;
        this.d = new String[i6];
        this.e = new List[i6];
        int iN2 = dk6.n(i6);
        int[] iArr5 = new int[iN2];
        for (int i7 = 0; i7 < iN2; i7++) {
            iArr5[i7] = -1;
        }
        this.g = iArr5;
        int i8 = this.f;
        int[] iArr6 = new int[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            iArr6[i9] = -1;
        }
        this.h = iArr6;
        int i10 = 0;
        for (Map.Entry entry3 : (fg0) ig0Var.entrySet()) {
            String str3 = (String) entry3.getKey();
            List list4 = (List) entry3.getValue();
            this.d[i10] = str3;
            List[] listArr2 = this.e;
            int size3 = list4.size();
            ArrayList arrayList2 = new ArrayList(size3);
            for (int i11 = 0; i11 < size3; i11++) {
                arrayList2.add((String) list4.get(i11));
            }
            listArr2[i10] = arrayList2;
            int iA2 = a(str3) & (iN2 - 1);
            int[] iArr7 = this.h;
            int[] iArr8 = this.g;
            iArr7[i10] = iArr8[iA2];
            iArr8[iA2] = i10;
            i10++;
        }
    }

    public final int a(String str) {
        if (!this.c) {
            return str.hashCode();
        }
        int length = str.length();
        int lowerCase = 0;
        for (int i = 0; i < length; i++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i));
        }
        return lowerCase;
    }

    @Override // defpackage.tv6
    public final Set b() {
        int i = this.f;
        if (i == 0) {
            return wt1.i;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i2 = 0; i2 < i; i2++) {
            linkedHashSet.add(new d04(this.d[i2], this.e[i2]));
        }
        return linkedHashSet;
    }

    @Override // defpackage.tv6
    public final boolean c() {
        return this.c;
    }

    @Override // defpackage.tv6
    public final boolean contains(String str) {
        return g(str) != null;
    }

    @Override // defpackage.tv6
    public final void d(gg2 gg2Var) {
        for (int i = 0; i < this.f; i++) {
            gg2Var.invoke(this.d[i], this.e[i]);
        }
    }

    @Override // defpackage.tv6
    public final List e(String str) {
        str.getClass();
        return g(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tv6)) {
            return false;
        }
        tv6 tv6Var = (tv6) obj;
        if (this.c != tv6Var.c()) {
            return false;
        }
        return b().equals(tv6Var.b());
    }

    @Override // defpackage.tv6
    public final String f(String str) {
        List listG = g(str);
        if (listG != null) {
            return (String) on0.m0(listG);
        }
        return null;
    }

    public final List g(String str) {
        if (this.f == 0) {
            return null;
        }
        int iA = a(str);
        int[] iArr = this.g;
        int i = iArr[iA & (iArr.length - 1)];
        while (i >= 0) {
            if (dw6.C(this.d[i], str, this.c)) {
                return this.e[i];
            }
            i = this.h[i];
        }
        return null;
    }

    public final int hashCode() {
        Set setB = b();
        return setB.hashCode() + (Boolean.hashCode(this.c) * 961);
    }

    @Override // defpackage.tv6
    public final boolean isEmpty() {
        return this.f == 0;
    }

    @Override // defpackage.tv6
    public final Set names() {
        int i = this.f;
        if (i == 0) {
            return wt1.i;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i2 = 0; i2 < i; i2++) {
            linkedHashSet.add(this.d[i2]);
        }
        return linkedHashSet;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StringValues(case=");
        sb.append(!this.c);
        sb.append(") ");
        sb.append(b());
        return sb.toString();
    }
}
