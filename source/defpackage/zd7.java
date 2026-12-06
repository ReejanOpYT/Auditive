package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zd7 {
    public final int a;
    public final byte[] b;
    public final int c;
    public final int d;

    public zd7(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zd7.class != obj.getClass()) {
            return false;
        }
        zd7 zd7Var = (zd7) obj;
        return this.a == zd7Var.a && this.c == zd7Var.c && this.d == zd7Var.d && Arrays.equals(this.b, zd7Var.b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c) * 31) + this.d;
    }
}
