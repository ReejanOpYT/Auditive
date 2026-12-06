package org.mozilla.javascript;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ byte i;
    public final /* synthetic */ NativePromise.Reaction m;
    public final /* synthetic */ Context n;
    public final /* synthetic */ Scriptable o;
    public final /* synthetic */ Object p;

    public /* synthetic */ k(NativePromise.Reaction reaction, Context context, Scriptable scriptable, Object obj, byte b) {
        this.i = b;
        this.m = reaction;
        this.n = context;
        this.o = scriptable;
        this.p = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.i;
        Object obj = this.p;
        Scriptable scriptable = this.o;
        Context context = this.n;
        NativePromise.Reaction reaction = this.m;
        switch (b) {
            case 0:
                reaction.invoke(context, scriptable, obj);
                break;
            default:
                reaction.invoke(context, scriptable, obj);
                break;
        }
    }
}
