package org.schabi.newpipe.extractor.services.peertube.extractors;

import defpackage.td3;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class PeertubeSepiaStreamInfoItemExtractor extends PeertubeStreamInfoItemExtractor {
    public PeertubeSepiaStreamInfoItemExtractor(td3 td3Var, String str) {
        super(td3Var, str);
        setBaseUrl(this.item.g("embedUrl", null).replace(this.item.g("embedPath", null), VideoStream.RESOLUTION_UNKNOWN));
    }
}
