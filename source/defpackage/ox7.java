package defpackage;

import java.util.function.Function;
import org.schabi.newpipe.extractor.localization.TimeAgoParser;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeMixPlaylistExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamExtractor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ox7 implements Function {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TimeAgoParser b;

    public /* synthetic */ ox7(TimeAgoParser timeAgoParser, byte b) {
        this.a = b;
        this.b = timeAgoParser;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        byte b = this.a;
        TimeAgoParser timeAgoParser = this.b;
        td3 td3Var = (td3) obj;
        switch (b) {
            case 0:
                return YoutubeMixPlaylistExtractor.lambda$collectStreamsFrom$0(timeAgoParser, td3Var);
            default:
                return YoutubeStreamExtractor.lambda$getRelatedItems$11(timeAgoParser, td3Var);
        }
    }
}
