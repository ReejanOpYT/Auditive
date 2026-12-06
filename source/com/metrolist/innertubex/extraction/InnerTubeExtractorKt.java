package com.metrolist.innertubex.extraction;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class InnerTubeExtractorKt {
    public static final long mediaRangeChunkSize(String str) {
        str.getClass();
        return usesChunkedMediaRanges(str) ? 524288L : 1048576L;
    }

    public static final boolean requiresBoundedMediaRange(String str) {
        str.getClass();
        return str.equals("ANDROID_VR") || str.equals("IOS") || str.equals("TVHTML5_SIMPLY");
    }

    public static final boolean usesChunkedMediaRanges(String str) {
        str.getClass();
        return str.equals("ANDROID_VR") || str.equals("TVHTML5_SIMPLY");
    }
}
