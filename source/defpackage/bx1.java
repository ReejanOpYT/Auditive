package defpackage;

import com.metrolist.innertubex.sabr.SabrMediaStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bx1 implements tm5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ bx1(byte b) {
        this.a = b;
    }

    @Override // defpackage.tm5
    public final Object get() {
        switch (this.a) {
            case 0:
                return new r06(Executors.newSingleThreadExecutor(), (byte) 0);
            default:
                x07 x07Var = new x07((byte) 3);
                HashMap map = new HashMap();
                Set set = Collections.EMPTY_SET;
                if (set == null) {
                    cr4.o("Null flags");
                    return null;
                }
                map.put(lk5.i, new k00(SabrMediaStream.MAX_BACKOFF_MS, 86400000L, set));
                if (set == null) {
                    cr4.o("Null flags");
                    return null;
                }
                map.put(lk5.n, new k00(1000L, 86400000L, set));
                if (set == null) {
                    cr4.o("Null flags");
                    return null;
                }
                Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(t26.i, t26.m)));
                if (setUnmodifiableSet == null) {
                    cr4.o("Null flags");
                    return null;
                }
                map.put(lk5.m, new k00(86400000L, 86400000L, setUnmodifiableSet));
                if (map.keySet().size() >= lk5.values().length) {
                    new HashMap();
                    return new j00(x07Var, map);
                }
                ed0.l("Not all priorities have been configured");
                return null;
        }
    }
}
