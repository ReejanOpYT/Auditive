package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a31 implements g62 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final r73 i;
    public final w44 j;
    public final Uri k;
    public final fl5 l;
    public final List m;

    public a31(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, fl5 fl5Var, r73 r73Var, w44 w44Var, Uri uri, ArrayList arrayList) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.l = fl5Var;
        this.i = r73Var;
        this.k = uri;
        this.j = w44Var;
        this.m = arrayList;
    }

    @Override // defpackage.g62
    public final Object a(List list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new fv6(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            if (i >= this.m.size()) {
                break;
            }
            if (((fv6) linkedList.peek()).i != i) {
                long jC = c(i);
                if (jC != -9223372036854775807L) {
                    j2 += jC;
                }
            } else {
                v55 v55VarB = b(i);
                List list2 = v55VarB.c;
                fv6 fv6Var = (fv6) linkedList.poll();
                int i2 = fv6Var.i;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i3 = fv6Var.m;
                    o6 o6Var = (o6) list2.get(i3);
                    List list3 = o6Var.c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add((kv5) list3.get(fv6Var.n));
                        fv6Var = (fv6) linkedList.poll();
                        if (fv6Var.i != i2) {
                            break;
                        }
                    } while (fv6Var.m == i3);
                    j = j2;
                    arrayList2.add(new o6(o6Var.a, o6Var.b, arrayList3, o6Var.d, o6Var.e, o6Var.f));
                    if (fv6Var.i != i2) {
                        break;
                    }
                    j2 = j;
                }
                linkedList.addFirst(fv6Var);
                arrayList.add(new v55(v55VarB.a, v55VarB.b - j, arrayList2, v55VarB.d));
                j2 = j;
            }
            i++;
        }
        long j3 = j2;
        long j4 = this.b;
        return new a31(this.a, j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.l, this.i, this.j, this.k, arrayList);
    }

    public final v55 b(int i) {
        return (v55) this.m.get(i);
    }

    public final long c(int i) {
        long j;
        long j2;
        List list = this.m;
        if (i == list.size() - 1) {
            j = this.b;
            if (j == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j2 = ((v55) list.get(i)).b;
        } else {
            j = ((v55) list.get(i + 1)).b;
            j2 = ((v55) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return nl7.J(c(i));
    }
}
