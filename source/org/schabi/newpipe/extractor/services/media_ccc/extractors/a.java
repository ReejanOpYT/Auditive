package org.schabi.newpipe.extractor.services.media_ccc.extractors;

import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function {
    public final /* synthetic */ byte a;

    public /* synthetic */ a(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        MediaCCCLiveStreamExtractor.MediaCCCLiveStreamMapperDTO mediaCCCLiveStreamMapperDTO = (MediaCCCLiveStreamExtractor.MediaCCCLiveStreamMapperDTO) obj;
        switch (this.a) {
            case 0:
                return MediaCCCLiveStreamExtractor.lambda$getAudioStreams$3(mediaCCCLiveStreamMapperDTO);
            default:
                return MediaCCCLiveStreamExtractor.lambda$getVideoStreams$4(mediaCCCLiveStreamMapperDTO);
        }
    }
}
