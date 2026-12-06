package org.schabi.newpipe.extractor.timeago;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class PatternsManager {
    public static PatternsHolder getPatterns(String str, String str2) {
        return PatternMap.getPattern(str + ((str2 == null || str2.isEmpty()) ? VideoStream.RESOLUTION_UNKNOWN : "_".concat(str2)));
    }
}
