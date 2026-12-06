package defpackage;

import java.util.Map;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zx7 {
    public static final yx7 Companion = new yx7();
    public static final zx7 i = new zx7(null, 0 == true ? 1 : 0, 255);
    public final Map a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final String f;
    public final Integer g;
    public final String h;

    public /* synthetic */ zx7(Map map, String str, int i2) {
        this((i2 & 1) != 0 ? qt1.i : map, (i2 & 2) != 0 ? VideoStream.RESOLUTION_UNKNOWN : str, null, null, 0L, null, null, VideoStream.RESOLUTION_UNKNOWN);
    }

    public final boolean a() {
        return (this.a.isEmpty() || wv6.f0(this.b)) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zx7)) {
            return false;
        }
        zx7 zx7Var = (zx7) obj;
        return ua3.m(this.a, zx7Var.a) && ua3.m(this.b, zx7Var.b) && ua3.m(this.c, zx7Var.c) && ua3.m(this.d, zx7Var.d) && this.e == zx7Var.e && ua3.m(this.f, zx7Var.f) && ua3.m(this.g, zx7Var.g) && ua3.m(this.h, zx7Var.h);
    }

    public final int hashCode() {
        int iD = gn4.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iC = gn4.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.e);
        String str3 = this.f;
        int iHashCode2 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.g;
        return this.h.hashCode() + ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("YtConnection(cookies=");
        sb.append(this.a);
        sb.append(", accountName=");
        sb.append(this.b);
        sb.append(", channelHandle=");
        g21.x(sb, this.c, ", photoUrl=", this.d, ", connectedAtMillis=");
        sb.append(this.e);
        sb.append(", onBehalfOfUser=");
        sb.append(this.f);
        sb.append(", authUserIndex=");
        sb.append(this.g);
        sb.append(", pageId=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }

    public zx7(Map map, String str, String str2, String str3, long j, String str4, Integer num, String str5) {
        map.getClass();
        str.getClass();
        this.a = map;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = j;
        this.f = str4;
        this.g = num;
        this.h = str5;
    }
}
