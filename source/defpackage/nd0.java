package defpackage;

import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nd0 {
    public final int a;
    public final String b;
    public final TreeSet c = new TreeSet();
    public final ArrayList d = new ArrayList();
    public r61 e;

    public nd0(int i, String str, r61 r61Var) {
        this.a = i;
        this.b = str;
        this.e = r61Var;
    }

    public final long a(long j, long j2) {
        l5.f(j >= 0);
        l5.f(j2 >= 0);
        em6 em6VarB = b(j, j2);
        long j3 = em6VarB.n;
        if (!em6VarB.o) {
            if (j3 == -1) {
                j3 = Long.MAX_VALUE;
            }
            return -Math.min(j3, j2);
        }
        long j4 = j + j2;
        long j5 = j4 >= 0 ? j4 : Long.MAX_VALUE;
        long jMax = em6VarB.m + j3;
        if (jMax < j5) {
            for (em6 em6Var : this.c.tailSet(em6VarB, false)) {
                long j6 = em6Var.m;
                if (j6 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j6 + em6Var.n);
                if (jMax >= j5) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j2);
    }

    public final em6 b(long j, long j2) {
        long jMin = j2;
        em6 em6Var = new em6(this.b, j, -1L, -9223372036854775807L, null);
        TreeSet treeSet = this.c;
        em6 em6Var2 = (em6) treeSet.floor(em6Var);
        if (em6Var2 != null && em6Var2.m + em6Var2.n > j) {
            return em6Var2;
        }
        em6 em6Var3 = (em6) treeSet.ceiling(em6Var);
        if (em6Var3 != null) {
            long j3 = em6Var3.m - j;
            jMin = jMin == -1 ? j3 : Math.min(j3, jMin);
        }
        return new em6(this.b, j, jMin, -9223372036854775807L, null);
    }

    public final boolean c(long j, long j2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return false;
            }
            md0 md0Var = (md0) arrayList.get(i);
            long j3 = md0Var.a;
            long j4 = md0Var.b;
            if (j4 == -1) {
                if (j >= j3) {
                    return true;
                }
            } else if (j2 != -1 && j3 <= j && j + j2 <= j3 + j4) {
                return true;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nd0.class != obj.getClass()) {
            return false;
        }
        nd0 nd0Var = (nd0) obj;
        return this.a == nd0Var.a && this.b.equals(nd0Var.b) && this.c.equals(nd0Var.c) && this.e.equals(nd0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + gn4.d(this.a * 31, 31, this.b);
    }
}
