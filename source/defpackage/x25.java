package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x25 {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        p77[] p77VarArr = o77.b;
        a = o77.c;
    }

    public static final w25 a(w25 w25Var, int i, int i2, long j, f67 f67Var, s75 s75Var, yn3 yn3Var, int i3, int i4, z67 z67Var) {
        long j2;
        int i5 = i;
        int i6 = i2;
        long j3 = j;
        f67 f67Var2 = f67Var;
        s75 s75Var2 = s75Var;
        yn3 yn3Var2 = yn3Var;
        int i7 = i3;
        int i8 = i4;
        z67 z67Var2 = z67Var;
        if (i5 == 0 || i5 == w25Var.a) {
            p77[] p77VarArr = o77.b;
            if ((j3 & 1095216660480L) == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                if (o77.a(j3, w25Var.c)) {
                }
            }
            if ((f67Var2 == null || f67Var2.equals(w25Var.d)) && ((i6 == 0 || i6 == w25Var.b) && ((s75Var2 == null || s75Var2.equals(w25Var.e)) && ((yn3Var2 == null || yn3Var2.equals(w25Var.f)) && ((i7 == 0 || i7 == w25Var.g) && ((i8 == 0 || i8 == w25Var.h) && (z67Var2 == null || z67Var2.equals(w25Var.i)))))))) {
                return w25Var;
            }
        } else {
            j2 = 0;
        }
        p77[] p77VarArr2 = o77.b;
        if ((j3 & 1095216660480L) == j2) {
            j3 = w25Var.c;
        }
        if (f67Var2 == null) {
            f67Var2 = w25Var.d;
        }
        if (i5 == 0) {
            i5 = w25Var.a;
        }
        if (i6 == 0) {
            i6 = w25Var.b;
        }
        s75 s75Var3 = w25Var.e;
        if (s75Var3 != null && s75Var2 == null) {
            s75Var2 = s75Var3;
        }
        if (yn3Var2 == null) {
            yn3Var2 = w25Var.f;
        }
        if (i7 == 0) {
            i7 = w25Var.g;
        }
        if (i8 == 0) {
            i8 = w25Var.h;
        }
        if (z67Var2 == null) {
            z67Var2 = w25Var.i;
        }
        return new w25(i5, i6, j3, f67Var2, s75Var2, yn3Var2, i7, i8, z67Var2);
    }
}
