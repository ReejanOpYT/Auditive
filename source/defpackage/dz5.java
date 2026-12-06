package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dz5 implements ij6 {
    public final iz0 a;
    public final iz0 b;
    public final iz0 c;
    public final iz0 d;

    public dz5(iz0 iz0Var, iz0 iz0Var2, iz0 iz0Var3, iz0 iz0Var4) {
        this.a = iz0Var;
        this.b = iz0Var2;
        this.c = iz0Var3;
        this.d = iz0Var4;
    }

    public static dz5 a(dz5 dz5Var, iz0 iz0Var, iz0 iz0Var2, iz0 iz0Var3, iz0 iz0Var4, int i) {
        if ((i & 1) != 0) {
            iz0Var = dz5Var.a;
        }
        if ((i & 2) != 0) {
            iz0Var2 = dz5Var.b;
        }
        if ((i & 4) != 0) {
            iz0Var3 = dz5Var.c;
        }
        if ((i & 8) != 0) {
            iz0Var4 = dz5Var.d;
        }
        dz5Var.getClass();
        return new dz5(iz0Var, iz0Var2, iz0Var3, iz0Var4);
    }

    @Override // defpackage.ij6
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public final a05 mo88createOutlinePq9zytI(long j, th3 th3Var, jc1 jc1Var) {
        float fA = this.a.a(j, jc1Var);
        float fA2 = this.b.a(j, jc1Var);
        float fA3 = this.c.a(j, jc1Var);
        float fA4 = this.d.a(j, jc1Var);
        float fC = en6.c(j);
        float f = fA + fA4;
        if (f > fC) {
            float f2 = fC / f;
            fA *= f2;
            fA4 *= f2;
        }
        float f3 = fA2 + fA3;
        if (f3 > fC) {
            float f4 = fC / f3;
            fA2 *= f4;
            fA3 *= f4;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            StringBuilder sbS = g21.s("Corner size in Px can't be negative(topStart = ", fA, ", topEnd = ", fA2, ", bottomEnd = ");
            sbS.append(fA3);
            sbS.append(", bottomStart = ");
            sbS.append(fA4);
            sbS.append(")!");
            f43.a(sbS.toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new yz4(y91.p(0L, j));
        }
        tr5 tr5VarP = y91.p(0L, j);
        th3 th3Var2 = th3.i;
        float f5 = th3Var == th3Var2 ? fA : fA2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L);
        if (th3Var == th3Var2) {
            fA = fA2;
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L);
        float f6 = th3Var == th3Var2 ? fA3 : fA4;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        if (th3Var != th3Var2) {
            fA4 = fA3;
        }
        return new zz4(new cz5(tr5VarP.a, tr5VarP.b, tr5VarP.c, tr5VarP.d, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fA4)) << 32) | (((long) Float.floatToRawIntBits(fA4)) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz5)) {
            return false;
        }
        dz5 dz5Var = (dz5) obj;
        return ua3.m(this.a, dz5Var.a) && ua3.m(this.b, dz5Var.b) && ua3.m(this.c, dz5Var.c) && ua3.m(this.d, dz5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + ")";
    }
}
