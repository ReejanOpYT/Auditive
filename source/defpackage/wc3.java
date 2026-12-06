package defpackage;

import java.util.ArrayList;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes3.dex */
public final class wc3 extends ArrayList {
    public final td3 a(int i) {
        td3 td3Var = new td3();
        Object obj = get(i);
        return obj instanceof td3 ? (td3) obj : td3Var;
    }

    public final Stream b() {
        return stream().filter(new f20((byte) 3)).map(new i0((byte) 23));
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object get(int i) {
        if (i < size()) {
            return super.get(i);
        }
        return null;
    }
}
