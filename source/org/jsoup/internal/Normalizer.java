package org.jsoup.internal;

import java.util.Locale;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Document;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class Normalizer {
    public static String lowerCase(String str) {
        return str != null ? str.toLowerCase(Locale.ROOT) : VideoStream.RESOLUTION_UNKNOWN;
    }

    @Deprecated
    public static String normalize(String str, boolean z) {
        return z ? lowerCase(str) : normalize(str);
    }

    public static String xmlSafeTagName(String str) {
        return Attribute.getValidKey(str, Document.OutputSettings.Syntax.xml);
    }

    public static String normalize(String str) {
        return lowerCase(str).trim();
    }
}
