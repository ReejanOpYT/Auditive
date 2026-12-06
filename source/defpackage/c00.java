package defpackage;

import java.util.HashMap;
import java.util.Map;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class c00 {
    public final String a;
    public final Integer b;
    public final yt1 c;
    public final long d;
    public final long e;
    public final Map f;

    public c00(String str, Integer num, yt1 yt1Var, long j, long j2, HashMap map) {
        this.a = str;
        this.b = num;
        this.c = yt1Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    public final String a(String str) {
        String str2 = (String) this.f.get(str);
        return str2 == null ? VideoStream.RESOLUTION_UNKNOWN : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final vn c() {
        vn vnVar = new vn((byte) 1);
        String str = this.a;
        if (str == null) {
            cr4.o("Null transportName");
            return null;
        }
        vnVar.b = str;
        vnVar.c = this.b;
        yt1 yt1Var = this.c;
        if (yt1Var == null) {
            cr4.o("Null encodedPayload");
            return null;
        }
        vnVar.d = yt1Var;
        vnVar.e = Long.valueOf(this.d);
        vnVar.f = Long.valueOf(this.e);
        vnVar.g = new HashMap(this.f);
        return vnVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c00) {
            c00 c00Var = (c00) obj;
            if (this.a.equals(c00Var.a)) {
                Integer num = c00Var.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    if (this.c.equals(c00Var.c) && this.d == c00Var.d && this.e == c00Var.e && this.f.equals(c00Var.f)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return this.f.hashCode() ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }
}
