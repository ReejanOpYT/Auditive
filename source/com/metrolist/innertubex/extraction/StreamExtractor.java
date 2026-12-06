package com.metrolist.innertubex.extraction;

import defpackage.cy0;
import defpackage.ed0;
import defpackage.wt1;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface StreamExtractor {

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object extract$default(StreamExtractor streamExtractor, String str, ContentHints contentHints, Set set, AudioQuality audioQuality, String str2, cy0 cy0Var, int i, Object obj) {
        if (obj != null) {
            ed0.h("Super calls with default arguments not supported in this target, function: extract");
            return null;
        }
        if ((i & 4) != 0) {
            set = wt1.i;
        }
        Set set2 = set;
        if ((i & 8) != 0) {
            audioQuality = AudioQuality.AUTO;
        }
        AudioQuality audioQuality2 = audioQuality;
        if ((i & 16) != 0) {
            str2 = PlaybackNonceKt.generateClientPlaybackNonce();
        }
        return streamExtractor.extract(str, contentHints, set2, audioQuality2, str2, cy0Var);
    }

    Object extract(String str, ContentHints contentHints, Set<String> set, AudioQuality audioQuality, String str2, cy0<? super ExtractedStream> cy0Var);

    Object prewarm(cy0<? super Unit> cy0Var);
}
