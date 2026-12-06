package defpackage;

import com.metrolist.innertubex.sabr.ProtoWriter;
import com.metrolist.innertubex.sabr.SabrBootstrap;
import com.metrolist.innertubex.sabr.SabrFormatId;
import com.metrolist.innertubex.sabr.SabrMediaType;
import com.metrolist.innertubex.sabr.SabrProtoCodec;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h06 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ SabrMediaType m;
    public final /* synthetic */ SabrFormatId n;
    public final /* synthetic */ SabrBootstrap o;

    public /* synthetic */ h06(SabrBootstrap sabrBootstrap, SabrFormatId sabrFormatId, SabrMediaType sabrMediaType) {
        this.i = (byte) 0;
        this.m = sabrMediaType;
        this.o = sabrBootstrap;
        this.n = sabrFormatId;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        SabrBootstrap sabrBootstrap = this.o;
        SabrFormatId sabrFormatId = this.n;
        SabrMediaType sabrMediaType = this.m;
        ProtoWriter protoWriter = (ProtoWriter) obj;
        switch (b) {
            case 0:
                return SabrProtoCodec.encodeRequest$lambda$2$1(sabrMediaType, sabrBootstrap, sabrFormatId, protoWriter);
            case 1:
                return SabrProtoCodec.encodeRequest$lambda$2$2(sabrMediaType, sabrFormatId, sabrBootstrap, protoWriter);
            default:
                return SabrProtoCodec.encodeRequest$lambda$2$4(sabrMediaType, sabrFormatId, sabrBootstrap, protoWriter);
        }
    }

    public /* synthetic */ h06(SabrMediaType sabrMediaType, SabrFormatId sabrFormatId, SabrBootstrap sabrBootstrap, byte b) {
        this.i = b;
        this.m = sabrMediaType;
        this.n = sabrFormatId;
        this.o = sabrBootstrap;
    }
}
