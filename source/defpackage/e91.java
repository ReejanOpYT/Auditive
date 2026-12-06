package defpackage;

import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e91 implements qx6 {
    public final /* synthetic */ byte i;

    @Override // defpackage.qx6
    public final Object get() {
        switch (this.i) {
            case 0:
                byte[] bArr = new byte[12];
                g91.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 1:
                return new t81(new zk0(), 50000, 50000, 2500, 5000, false, 0, false);
            default:
                try {
                    Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                    Object objInvoke = cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null);
                    objInvoke.getClass();
                    return (f44) objInvoke;
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
        }
    }
}
