package defpackage;

import com.metrolist.innertubex.sabr.ProtoWriter;
import com.metrolist.innertubex.sabr.SabrFormatId;
import com.metrolist.innertubex.sabr.SabrProtoCodec;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e06 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ SabrFormatId m;

    public /* synthetic */ e06(SabrFormatId sabrFormatId, byte b) {
        this.i = b;
        this.m = sabrFormatId;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        SabrFormatId sabrFormatId = this.m;
        ProtoWriter protoWriter = (ProtoWriter) obj;
        switch (b) {
            case 0:
                return SabrProtoCodec.encodeRequest$lambda$2$6(sabrFormatId, protoWriter);
            default:
                return SabrProtoCodec.discardRange$lambda$0(sabrFormatId, protoWriter);
        }
    }
}
