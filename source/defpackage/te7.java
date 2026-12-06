package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class te7 {
    public final File a;
    public final int b;
    public final int c;

    public te7(File file, int i, int i2) {
        this.a = file;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof te7)) {
            return false;
        }
        te7 te7Var = (te7) obj;
        return this.a.equals(te7Var.a) && this.b == te7Var.b && this.c == te7Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + g21.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TranscodedFlac(file=");
        sb.append(this.a);
        sb.append(", sampleRate=");
        sb.append(this.b);
        sb.append(", channels=");
        return gn4.n(this.c, ")", sb);
    }
}
