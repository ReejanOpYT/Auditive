package defpackage;

import com.metrolist.innertubex.sabr.ProtoWriter;
import com.metrolist.innertubex.sabr.SabrBufferedRange;
import com.metrolist.innertubex.sabr.SabrProtoCodec;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f06 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ SabrBufferedRange m;

    public /* synthetic */ f06(SabrBufferedRange sabrBufferedRange, byte b) {
        this.i = b;
        this.m = sabrBufferedRange;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        SabrBufferedRange sabrBufferedRange = this.m;
        ProtoWriter protoWriter = (ProtoWriter) obj;
        switch (b) {
            case 0:
                return SabrProtoCodec.bufferedRange$lambda$0(sabrBufferedRange, protoWriter);
            case 1:
                return SabrProtoCodec.bufferedRange$lambda$1(sabrBufferedRange, protoWriter);
            default:
                return SabrProtoCodec.encodeRequest$lambda$2$3$0(sabrBufferedRange, protoWriter);
        }
    }
}
