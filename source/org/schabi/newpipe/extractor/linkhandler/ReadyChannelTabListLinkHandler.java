package org.schabi.newpipe.extractor.linkhandler;

import defpackage.ph7;
import java.io.Serializable;
import java.util.ArrayList;
import org.schabi.newpipe.extractor.StreamingService;
import org.schabi.newpipe.extractor.channel.tabs.ChannelTabExtractor;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class ReadyChannelTabListLinkHandler extends ListLinkHandler {
    private final ChannelTabExtractorBuilder extractorBuilder;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public interface ChannelTabExtractorBuilder extends Serializable {
        ChannelTabExtractor build(StreamingService streamingService, ListLinkHandler listLinkHandler);
    }

    public ReadyChannelTabListLinkHandler(String str, String str2, String str3, ChannelTabExtractorBuilder channelTabExtractorBuilder) {
        ArrayList arrayList = new ArrayList(1);
        Object obj = new Object[]{str3}[0];
        super(str, str, str2, ph7.f(obj, arrayList, obj, arrayList), VideoStream.RESOLUTION_UNKNOWN);
        this.extractorBuilder = channelTabExtractorBuilder;
    }

    public ChannelTabExtractor getChannelTabExtractor(StreamingService streamingService) {
        return this.extractorBuilder.build(streamingService, new ListLinkHandler((ListLinkHandler) this));
    }
}
