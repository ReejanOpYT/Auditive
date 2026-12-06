package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import org.schabi.newpipe.extractor.MultiInfoItemsCollector;
import org.schabi.newpipe.extractor.services.soundcloud.extractors.SoundcloudPlaylistExtractor;
import org.schabi.newpipe.extractor.services.soundcloud.extractors.SoundcloudStreamExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeChannelExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeMusicSearchExtractor;
import org.schabi.newpipe.extractor.stream.StreamInfoItemsCollector;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qr6 implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qr6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                SoundcloudPlaylistExtractor.lambda$getInitialPage$0((StreamInfoItemsCollector) obj3, (ArrayList) obj2, (td3) obj);
                break;
            case 1:
                ((SoundcloudStreamExtractor) obj3).lambda$extractAudioStreams$0((List) obj2, (td3) obj);
                break;
            case 2:
                ((YoutubeChannelExtractor) obj3).lambda$getTabsForNonAgeRestrictedChannels$4((ArrayList) obj2, (String) obj);
                break;
            default:
                YoutubeMusicSearchExtractor.lambda$collectMusicStreamsFrom$5((String) obj3, (MultiInfoItemsCollector) obj2, (td3) obj);
                break;
        }
    }
}
