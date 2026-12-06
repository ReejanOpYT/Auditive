package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class iq2 {
    public static final iq2 c = new iq2();
    public final boolean a = true;
    public final boolean b = true;

    public iq2() {
        if (y81.K("  ") || y81.K(VideoStream.RESOLUTION_UNKNOWN) || y81.K(VideoStream.RESOLUTION_UNKNOWN)) {
            return;
        }
        y81.K(VideoStream.RESOLUTION_UNKNOWN);
    }

    public final void a(StringBuilder sb, String str) {
        sb.append(str);
        sb.append("bytesPerLine = ");
        sb.append(ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE);
        sb.append(",");
        sb.append('\n');
        sb.append(str);
        sb.append("bytesPerGroup = ");
        sb.append(ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE);
        sb.append(",");
        sb.append('\n');
        sb.append(str);
        sb.append("groupSeparator = \"");
        sb.append("  ");
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSeparator = \"");
        sb.append(VideoStream.RESOLUTION_UNKNOWN);
        sb.append("\",");
        sb.append('\n');
        g21.x(sb, str, "bytePrefix = \"", VideoStream.RESOLUTION_UNKNOWN, "\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSuffix = \"");
        sb.append(VideoStream.RESOLUTION_UNKNOWN);
        sb.append("\"");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BytesHexFormat(\n");
        a(sb, "    ");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
