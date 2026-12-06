package defpackage;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gd3 implements au1 {
    public static final ed3 f;
    public static final ed3 g;
    public final HashMap a;
    public final HashMap b;
    public final dd3 c;
    public boolean d;
    public static final dd3 e = new dd3((byte) 0);
    public static final fd3 h = new fd3();

    /* JADX WARN: Type inference failed for: r0v1, types: [ed3] */
    /* JADX WARN: Type inference failed for: r0v2, types: [ed3] */
    static {
        final byte b = 0;
        f = new xl7() { // from class: ed3
            @Override // defpackage.zt1
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((yl7) obj2).b((String) obj);
                        break;
                    default:
                        ((yl7) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new xl7() { // from class: ed3
            @Override // defpackage.zt1
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((yl7) obj2).b((String) obj);
                        break;
                    default:
                        ((yl7) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public gd3() {
        HashMap map = new HashMap();
        this.a = map;
        HashMap map2 = new HashMap();
        this.b = map2;
        this.c = e;
        this.d = false;
        map2.put(String.class, f);
        map.remove(String.class);
        map2.put(Boolean.class, g);
        map.remove(Boolean.class);
        map2.put(Date.class, h);
        map.remove(Date.class);
    }

    public final au1 a(Class cls, zu4 zu4Var) {
        this.a.put(cls, zu4Var);
        this.b.remove(cls);
        return this;
    }
}
