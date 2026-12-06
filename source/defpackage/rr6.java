package defpackage;

import java.util.function.IntUnaryOperator;
import org.schabi.newpipe.extractor.services.soundcloud.extractors.SoundcloudSearchExtractor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rr6 implements IntUnaryOperator {
    public final /* synthetic */ byte a;

    public /* synthetic */ rr6(byte b) {
        this.a = b;
    }

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i) {
        switch (this.a) {
            case 0:
                return SoundcloudSearchExtractor.lambda$getPage$1(i);
            case 1:
                return SoundcloudSearchExtractor.lambda$getInitialPage$0(i);
            default:
                int i2 = i - 1;
                if (i2 < 0) {
                    return 0;
                }
                return i2;
        }
    }
}
