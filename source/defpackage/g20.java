package defpackage;

import java.util.Optional;
import java.util.function.BinaryOperator;
import org.jsoup.internal.StringUtil;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampCommentsExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeChannelTabExtractor;
import org.schabi.newpipe.extractor.utils.Parser;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g20 implements BinaryOperator {
    public final /* synthetic */ byte a;

    public /* synthetic */ g20(byte b) {
        this.a = b;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return BandcampCommentsExtractor.lambda$getNextPageToken$1((String) obj, (String) obj2);
            case 1:
                return Parser.lambda$compatParseMap$4((String) obj, (String) obj2);
            case 2:
                return StringUtil.lambda$joining$2((StringUtil.StringJoiner) obj, (StringUtil.StringJoiner) obj2);
            default:
                return YoutubeChannelTabExtractor.lambda$collectItemsFrom$8((Optional) obj, (Optional) obj2);
        }
    }
}
