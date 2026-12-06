package defpackage;

import com.metrolist.innertubex.extraction.YtConfigParserImpl;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xx7 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ String m;

    public /* synthetic */ xx7(String str, byte b) {
        this.i = b;
        this.m = str;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        String str = this.m;
        gt5 gt5Var = (gt5) obj;
        switch (b) {
            case 0:
                return YtConfigParserImpl.extractPlayerUrl$lambda$0(str, gt5Var);
            default:
                return YtConfigParserImpl.extractSignatureTimestamp$lambda$0(str, gt5Var);
        }
    }
}
