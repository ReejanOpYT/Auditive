package defpackage;

import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g91 {
    public static final e91 h = new e91((byte) 0);
    public static final Random i = new Random();
    public n54 d;
    public String f;
    public final t97 a = new t97();
    public final s97 b = new s97();
    public final HashMap c = new HashMap();
    public u97 e = u97.i;
    public long g = -1;

    public final void a(f91 f91Var) {
        long j = f91Var.c;
        if (j != -1) {
            this.g = j;
        }
        this.f = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final f91 b(int i2, u84 u84Var) {
        long j;
        long j2;
        long j3;
        HashMap map = this.c;
        f91 f91Var = null;
        long j4 = Long.MAX_VALUE;
        for (f91 f91Var2 : map.values()) {
            long j5 = f91Var2.c;
            u84 u84Var2 = f91Var2.d;
            if (j5 == -1 && i2 == f91Var2.b && u84Var != null) {
                long j6 = u84Var.d;
                g91 g91Var = f91Var2.g;
                j = -1;
                f91 f91Var3 = (f91) g91Var.c.get(g91Var.f);
                if (f91Var3 != null) {
                    j3 = f91Var3.c;
                    if (j3 == -1) {
                        j3 = g91Var.g + 1;
                    }
                } else {
                    j3 = g91Var.g + 1;
                }
                if (j6 >= j3) {
                    f91Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (u84Var != null) {
                long j7 = u84Var.d;
                if (u84Var2 == null) {
                    if (!u84Var.b() && j7 == f91Var2.c) {
                        j2 = f91Var2.c;
                        if (j2 != j) {
                        }
                        f91Var = f91Var2;
                        j4 = j2;
                    }
                } else if (j7 == u84Var2.d && u84Var.b == u84Var2.b && u84Var.c == u84Var2.c) {
                    j2 = f91Var2.c;
                    if (j2 != j) {
                    }
                    f91Var = f91Var2;
                    j4 = j2;
                }
            } else if (i2 == f91Var2.b) {
                j2 = f91Var2.c;
                if (j2 != j || j2 < j4) {
                    f91Var = f91Var2;
                    j4 = j2;
                } else if (j2 == j4) {
                    int i3 = nl7.a;
                    if (f91Var.d != null && u84Var2 != null) {
                        f91Var = f91Var2;
                    }
                }
            }
        }
        if (f91Var != null) {
            return f91Var;
        }
        String str = (String) h.get();
        f91 f91Var4 = new f91(this, str, i2, u84Var);
        map.put(str, f91Var4);
        return f91Var4;
    }

    public final synchronized String c(u97 u97Var, u84 u84Var) {
        return b(u97Var.g(u84Var.a, this.b).n, u84Var).a;
    }

    public final void d(qa qaVar) {
        u84 u84Var;
        u97 u97Var = qaVar.b;
        int i2 = qaVar.c;
        u84 u84Var2 = qaVar.d;
        boolean zP = u97Var.p();
        String str = this.f;
        HashMap map = this.c;
        if (zP) {
            if (str != null) {
                f91 f91Var = (f91) map.get(str);
                f91Var.getClass();
                a(f91Var);
                return;
            }
            return;
        }
        f91 f91Var2 = (f91) map.get(str);
        this.f = b(i2, u84Var2).a;
        e(qaVar);
        if (u84Var2 != null) {
            long j = u84Var2.d;
            if (u84Var2.b()) {
                if (f91Var2 != null && f91Var2.c == j && (u84Var = f91Var2.d) != null && u84Var.b == u84Var2.b && u84Var.c == u84Var2.c) {
                    return;
                }
                b(i2, new u84(j, u84Var2.a));
                this.d.getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0014, B:11:0x0024, B:20:0x0036, B:22:0x0042, B:24:0x0048, B:14:0x002b, B:30:0x0052, B:32:0x005e, B:33:0x0062, B:35:0x0067, B:37:0x006d, B:39:0x0084, B:40:0x00a1, B:42:0x00a5, B:43:0x00ac, B:45:0x00b6, B:47:0x00ba), top: B:52:0x0001 }] */
    public final synchronized void e(qa qaVar) {
        long j;
        this.d.getClass();
        if (qaVar.b.p()) {
            return;
        }
        u84 u84Var = qaVar.d;
        if (u84Var != null) {
            long j2 = u84Var.d;
            f91 f91Var = (f91) this.c.get(this.f);
            if (f91Var != null) {
                j = f91Var.c;
                if (j == -1) {
                    j = this.g + 1;
                }
            } else {
                j = this.g + 1;
            }
            if (j2 < j) {
                return;
            }
            f91 f91Var2 = (f91) this.c.get(this.f);
            if (f91Var2 != null && f91Var2.c == -1 && f91Var2.b != qaVar.c) {
                return;
            }
        }
        f91 f91VarB = b(qaVar.c, qaVar.d);
        if (this.f == null) {
            this.f = f91VarB.a;
        }
        u84 u84Var2 = qaVar.d;
        if (u84Var2 != null && u84Var2.b()) {
            u84 u84Var3 = qaVar.d;
            f91 f91VarB2 = b(qaVar.c, new u84(u84Var3.a, u84Var3.d, u84Var3.b));
            if (!f91VarB2.e) {
                f91VarB2.e = true;
                qaVar.b.g(qaVar.d.a, this.b);
                this.b.d(qaVar.d.b);
                int i2 = nl7.a;
                this.d.getClass();
            }
        }
        if (!f91VarB.e) {
            f91VarB.e = true;
            this.d.getClass();
        }
        if (f91VarB.a.equals(this.f) && !f91VarB.f) {
            f91VarB.f = true;
            this.d.m(qaVar, f91VarB.a);
        }
    }
}
