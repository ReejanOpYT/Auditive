package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class gm4 extends hm4 implements bf3, cf3 {
    public gm4(Class cls, String str, String str2, int i) {
        super(wd0.NO_RECEIVER, cls, str, str2, i);
    }

    @Override // defpackage.wd0
    public final oe3 computeReflected() {
        dt5.a.getClass();
        return this;
    }

    @Override // defpackage.bf3
    public Object get(Object obj) {
        getGetter();
        throw null;
    }

    @Override // defpackage.bf3
    public final Object getDelegate(Object obj) {
        return ((gm4) getReflected()).getDelegate(obj);
    }

    @Override // defpackage.bf3
    public final af3 getGetter() {
        ((gm4) getReflected()).getGetter();
        return null;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        return get(obj);
    }
}
