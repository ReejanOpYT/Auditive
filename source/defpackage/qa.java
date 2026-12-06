package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qa {
    public final long a;
    public final u97 b;
    public final int c;
    public final u84 d;
    public final long e;
    public final u97 f;
    public final int g;
    public final u84 h;
    public final long i;
    public final long j;

    public qa(long j, u97 u97Var, int i, u84 u84Var, long j2, u97 u97Var2, int i2, u84 u84Var2, long j3, long j4) {
        this.a = j;
        this.b = u97Var;
        this.c = i;
        this.d = u84Var;
        this.e = j2;
        this.f = u97Var2;
        this.g = i2;
        this.h = u84Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qa.class != obj.getClass()) {
            return false;
        }
        qa qaVar = (qa) obj;
        return this.a == qaVar.a && this.c == qaVar.c && this.e == qaVar.e && this.g == qaVar.g && this.i == qaVar.i && this.j == qaVar.j && be1.T(this.b, qaVar.b) && be1.T(this.d, qaVar.d) && be1.T(this.f, qaVar.f) && be1.T(this.h, qaVar.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j)});
    }
}
