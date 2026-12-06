package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yt1 {
    public final bu1 a;
    public final byte[] b;

    public yt1(bu1 bu1Var, byte[] bArr) {
        if (bu1Var == null) {
            cr4.o("encoding is null");
            throw null;
        }
        if (bArr == null) {
            cr4.o("bytes is null");
            throw null;
        }
        this.a = bu1Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt1)) {
            return false;
        }
        yt1 yt1Var = (yt1) obj;
        if (this.a.equals(yt1Var.a)) {
            return Arrays.equals(this.b, yt1Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
