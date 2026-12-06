package defpackage;

import com.metrolist.innertubex.sabr.ProtoWriter;
import com.metrolist.innertubex.sabr.SabrBootstrap;
import com.metrolist.innertubex.sabr.SabrProtoCodec;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d06 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ SabrBootstrap m;

    public /* synthetic */ d06(SabrBootstrap sabrBootstrap, byte b) {
        this.i = b;
        this.m = sabrBootstrap;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        SabrBootstrap sabrBootstrap = this.m;
        ProtoWriter protoWriter = (ProtoWriter) obj;
        switch (b) {
            case 0:
                return SabrProtoCodec.encodeRequest$lambda$2$7$0(sabrBootstrap, protoWriter);
            default:
                return SabrProtoCodec.encodeRequest$lambda$2$5(sabrBootstrap, protoWriter);
        }
    }
}
