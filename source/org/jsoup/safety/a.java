package org.jsoup.safety;

import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function {
    public final /* synthetic */ byte a;

    public /* synthetic */ a(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return Safelist.lambda$addAttributes$0((Safelist.TagName) obj);
            case 1:
                return Safelist.lambda$addProtocols$2((Safelist.TagName) obj);
            case 2:
                return Safelist.lambda$addProtocols$3((Safelist.AttributeKey) obj);
            default:
                return Safelist.lambda$addEnforcedAttribute$1((Safelist.TagName) obj);
        }
    }
}
