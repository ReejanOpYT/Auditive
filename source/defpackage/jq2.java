package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jq2 {
    public static final jq2 a;

    static {
        jq2 jq2Var = new jq2();
        if (!y81.K(VideoStream.RESOLUTION_UNKNOWN)) {
            y81.K(VideoStream.RESOLUTION_UNKNOWN);
        }
        a = jq2Var;
    }

    public final void a(StringBuilder sb, String str) {
        g21.x(sb, str, "prefix = \"", VideoStream.RESOLUTION_UNKNOWN, "\",");
        sb.append('\n');
        sb.append(str);
        sb.append("suffix = \"");
        sb.append(VideoStream.RESOLUTION_UNKNOWN);
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("removeLeadingZeros = ");
        sb.append(false);
        sb.append(',');
        sb.append('\n');
        sb.append(str);
        sb.append("minLength = ");
        sb.append(1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NumberHexFormat(\n");
        a(sb, "    ");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
