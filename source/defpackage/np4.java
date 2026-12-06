package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class np4 extends ig3 implements sf2 {
    public final /* synthetic */ byte m;
    public final /* synthetic */ Bundle n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ np4(Bundle bundle, byte b) {
        super(1);
        this.m = b;
        this.n = bundle;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.m;
        Bundle bundle = this.n;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(!bundle.containsKey(str));
            default:
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf(!bundle.containsKey(str2));
        }
    }
}
