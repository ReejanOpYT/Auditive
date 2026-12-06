package defpackage;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ku0 implements qw {
    public final /* synthetic */ byte a;
    public final AbstractMap b;

    public ku0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new HashMap();
                break;
            default:
                this.b = new ConcurrentHashMap();
                break;
        }
    }

    @Override // defpackage.qw
    public final Object b(pw pwVar, qf2 qf2Var) {
        byte b = this.a;
        AbstractMap abstractMap = this.b;
        switch (b) {
            case 0:
                pwVar.getClass();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) abstractMap;
                Object obj = concurrentHashMap.get(pwVar);
                if (obj == null) {
                    Object objB = qf2Var.b();
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(pwVar, objB);
                    obj = objPutIfAbsent == null ? objB : objPutIfAbsent;
                    obj.getClass();
                }
                return obj;
            default:
                pwVar.getClass();
                HashMap map = (HashMap) abstractMap;
                Object obj2 = map.get(pwVar);
                if (obj2 == null) {
                    Object objB2 = qf2Var.b();
                    Object objPut = map.put(pwVar, objB2);
                    obj2 = objPut == null ? objB2 : objPut;
                    obj2.getClass();
                }
                return obj2;
        }
    }

    public final Map c() {
        byte b = this.a;
        AbstractMap abstractMap = this.b;
        switch (b) {
            case 0:
                return (ConcurrentHashMap) abstractMap;
            default:
                return (HashMap) abstractMap;
        }
    }

    public final Object d(pw pwVar) {
        pwVar.getClass();
        return c().get(pwVar);
    }

    public final void e(pw pwVar, Object obj) {
        pwVar.getClass();
        obj.getClass();
        c().put(pwVar, obj);
    }
}
