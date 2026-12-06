package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bm5 extends em5 implements bf3 {
    @Override // defpackage.wd0
    public oe3 computeReflected() {
        dt5.a.getClass();
        return this;
    }

    @Override // defpackage.bf3
    public Object getDelegate(Object obj) {
        return ((bf3) getReflected()).getDelegate(obj);
    }

    @Override // defpackage.bf3
    public af3 getGetter() {
        ((bf3) getReflected()).getGetter();
        return null;
    }

    @Override // defpackage.sf2
    public Object invoke(Object obj) {
        return get(obj);
    }

    /* JADX INFO: renamed from: getGetter, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ye3 m21getGetter() {
        getGetter();
        return null;
    }
}
