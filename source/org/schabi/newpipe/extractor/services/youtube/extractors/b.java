package org.schabi.newpipe.extractor.services.youtube.extractors;

import defpackage.td3;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function {
    public final /* synthetic */ byte a;

    public /* synthetic */ b(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        td3 td3Var = (td3) obj;
        switch (this.a) {
            case 0:
                return YoutubeCommentsEUVMInfoItemExtractor.lambda$getReplies$0(td3Var);
            case 1:
                return YoutubeCommentsEUVMInfoItemExtractor.lambda$getReplies$1(td3Var);
            default:
                return YoutubeStreamInfoItemLockupExtractor.MultiChannelImageViewModel.lambda$forUploaderUrlExtraction$0(td3Var);
        }
    }
}
