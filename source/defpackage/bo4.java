package defpackage;

import com.auditive.app.playback.NativeAudioEngine;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bo4 implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ NativeAudioEngine m;

    public /* synthetic */ bo4(NativeAudioEngine nativeAudioEngine, byte b) {
        this.i = b;
        this.m = nativeAudioEngine;
    }

    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        byte b = this.i;
        Unit unit = Unit.a;
        NativeAudioEngine nativeAudioEngine = this.m;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (!nativeAudioEngine.getSystemFlattened()) {
                    nativeAudioEngine.setStudioMasterClarity(zBooleanValue);
                }
                break;
            case 1:
                int iIntValue = ((Number) obj).intValue();
                if (!nativeAudioEngine.getSystemFlattened()) {
                    nativeAudioEngine.setClarityPreset(cl0.a(iIntValue));
                }
                break;
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                if (!nativeAudioEngine.getSystemFlattened()) {
                    nativeAudioEngine.setClarityAtmosBypass(zBooleanValue2);
                }
                break;
            default:
                vv1 vv1Var = (vv1) obj;
                if (!nativeAudioEngine.getSystemFlattened()) {
                    nativeAudioEngine.setEqualizer(vv1Var.a, on0.Q0(vv1Var.c));
                }
                break;
        }
        return unit;
    }
}
