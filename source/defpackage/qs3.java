package defpackage;

import java.util.function.Supplier;
import org.jsoup.internal.StringUtil;
import org.schabi.newpipe.extractor.NewPipe;
import org.schabi.newpipe.extractor.localization.Localization;
import org.schabi.newpipe.extractor.localization.TimeAgoParser;
import org.schabi.newpipe.extractor.services.media_ccc.extractors.MediaCCCStreamExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamExtractor;
import org.schabi.newpipe.extractor.stream.SubtitlesStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qs3 implements Supplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ qs3(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 0:
                return Localization.lambda$listFrom$0(str);
            case 1:
                return MediaCCCStreamExtractor.lambda$getAudioStreams$0(str);
            case 2:
                return NewPipe.lambda$getService$3(str);
            case 3:
                return StringUtil.lambda$joining$1(str);
            case 4:
                return SubtitlesStream.lambda$new$0(str);
            case 5:
                return TimeAgoParser.lambda$parseChronoUnit$2(str);
            default:
                return YoutubeStreamExtractor.lambda$getUploadDate$2(str);
        }
    }
}
