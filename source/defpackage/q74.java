package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q74 implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ q74(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.i = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.p = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        Object obj = this.p;
        Object obj2 = this.o;
        Object obj3 = this.n;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                ((om2) obj3).a((s74) obj4, (w64) obj2, (ArrayList) obj);
                break;
            case 1:
                ((om2) obj3).a((s74) obj4, (w64) obj2, (Collection) obj);
                break;
            default:
                ((y84) obj3).h(((ie2) obj4).m, (u84) obj2, (h54) obj);
                break;
        }
    }
}
