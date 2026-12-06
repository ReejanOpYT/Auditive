package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f91 {
    public final String a;
    public int b;
    public long c;
    public final u84 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ g91 g;

    public f91(g91 g91Var, String str, int i, u84 u84Var) {
        this.g = g91Var;
        this.a = str;
        this.b = i;
        this.c = u84Var == null ? -1L : u84Var.d;
        if (u84Var == null || !u84Var.b()) {
            return;
        }
        this.d = u84Var;
    }

    public final boolean a(qa qaVar) {
        u84 u84Var = qaVar.d;
        u97 u97Var = qaVar.b;
        if (u84Var == null) {
            return this.b != qaVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (u84Var.d > j) {
            return true;
        }
        u84 u84Var2 = this.d;
        if (u84Var2 == null) {
            return false;
        }
        int i = u84Var2.b;
        int iB = u97Var.b(u84Var.a);
        int iB2 = u97Var.b(u84Var2.a);
        if (u84Var.d < u84Var2.d || iB < iB2) {
            return false;
        }
        if (iB > iB2) {
            return true;
        }
        if (!u84Var.b()) {
            int i2 = u84Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = u84Var.b;
        int i4 = u84Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > u84Var2.c;
        }
        return true;
    }

    public final boolean b(u97 u97Var, u97 u97Var2) {
        u84 u84Var;
        int i = this.b;
        if (i < u97Var.o()) {
            g91 g91Var = this.g;
            t97 t97Var = g91Var.a;
            u97Var.n(i, t97Var);
            int i2 = t97Var.z;
            while (true) {
                if (i2 > t97Var.A) {
                    i = -1;
                    break;
                }
                int iB = u97Var2.b(u97Var.l(i2));
                if (iB != -1) {
                    i = u97Var2.f(iB, g91Var.b, false).n;
                    break;
                }
                i2++;
            }
        } else if (i >= u97Var2.o()) {
            i = -1;
            break;
        }
        this.b = i;
        return i != -1 && ((u84Var = this.d) == null || u97Var2.b(u84Var.a) != -1);
    }
}
