package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wx7 {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String g;

    public wx7(String str, Integer num, String str2, String str3, String str4, boolean z, String str5) {
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = str5;
    }

    public static wx7 a(wx7 wx7Var, boolean z) {
        String str = wx7Var.a;
        Integer num = wx7Var.b;
        String str2 = wx7Var.c;
        String str3 = wx7Var.d;
        String str4 = wx7Var.e;
        String str5 = wx7Var.g;
        wx7Var.getClass();
        str2.getClass();
        str5.getClass();
        return new wx7(str, num, str2, str3, str4, z, str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wx7)) {
            return false;
        }
        wx7 wx7Var = (wx7) obj;
        return ua3.m(this.a, wx7Var.a) && ua3.m(this.b, wx7Var.b) && ua3.m(this.c, wx7Var.c) && ua3.m(this.d, wx7Var.d) && ua3.m(this.e, wx7Var.e) && this.f == wx7Var.f && ua3.m(this.g, wx7Var.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iD = gn4.d((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        int iHashCode2 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return this.g.hashCode() + gn4.e((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("YtChannelOption(channelId=");
        sb.append(this.a);
        sb.append(", authUserIndex=");
        sb.append(this.b);
        sb.append(", accountName=");
        g21.x(sb, this.c, ", channelHandle=", this.d, ", photoUrl=");
        sb.append(this.e);
        sb.append(", isActive=");
        sb.append(this.f);
        sb.append(", pageId=");
        return oj5.o(sb, this.g, ")");
    }

    public /* synthetic */ wx7(String str, Integer num, String str2, String str3, String str4, boolean z, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, str2, str3, str4, z, VideoStream.RESOLUTION_UNKNOWN);
    }
}
