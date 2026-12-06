package defpackage;

import android.util.Base64;
import java.util.Arrays;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l00 {
    public final String a;
    public final byte[] b;
    public final lk5 c;

    public l00(String str, byte[] bArr, lk5 lk5Var) {
        this.a = str;
        this.b = bArr;
        this.c = lk5Var;
    }

    public static dm0 a() {
        dm0 dm0Var = new dm0((byte) 4, false);
        dm0Var.o = lk5.i;
        return dm0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l00) {
            l00 l00Var = (l00) obj;
            if (this.a.equals(l00Var.a) && Arrays.equals(this.b, l00Var.b) && this.c.equals(l00Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? VideoStream.RESOLUTION_UNKNOWN : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return oj5.o(sb, strEncodeToString, ")");
    }
}
