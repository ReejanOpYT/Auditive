package defpackage;

import android.media.AudioAttributes;
import android.util.Log;
import com.metrolist.innertubex.models.response.GetTranscriptResponse;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlinx.serialization.json.JsonElementSerializer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bm2 implements qf2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ bm2(byte b) {
        this.i = b;
    }

    @Override // defpackage.qf2
    public final Object b() {
        Object dx5Var;
        byte b = this.i;
        Unit unit = Unit.a;
        switch (b) {
            case 0:
                return GetTranscriptResponse._childSerializers$_anonymous_();
            case 1:
                return GetTranscriptResponse.TranscriptBodyRenderer._childSerializers$_anonymous_();
            case 2:
                return GetTranscriptResponse.TranscriptCueGroupRenderer._childSerializers$_anonymous_();
            case 3:
                throw new IllegalStateException("CompositionLocal LocalHostDefaultProvider not present");
            case 4:
                return fu4.F(true);
            case 5:
                return new ArrayList();
            case 6:
                return new ArrayList();
            case 7:
                return new LinkedHashMap();
            case 8:
                return new hw4(new gw4());
            case 9:
                return null;
            case 10:
                gr1 gr1Var = a33.a;
                return y61.a;
            case 11:
                try {
                    dx5Var = s63.b();
                    break;
                } catch (Throwable th) {
                    dx5Var = new dx5(th);
                }
                Throwable thA = ex5.a(dx5Var);
                if (thA != null) {
                    Log.w("InnerTubeXStreamExtractor", "InnerTubeX unavailable; legacy resolver remains fallback", thA);
                }
                return (q63) (dx5Var instanceof dx5 ? null : dx5Var);
            case 12:
                return null;
            case 13:
                return new hm1(48.0f);
            case 14:
                return new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
            case 15:
            case 16:
                return unit;
            case 17:
                return JsonElementSerializer.descriptor$lambda$0$0();
            case 18:
                return JsonElementSerializer.descriptor$lambda$0$1();
            case 19:
                return JsonElementSerializer.descriptor$lambda$0$2();
            case 20:
                return JsonElementSerializer.descriptor$lambda$0$3();
            case 21:
                return JsonElementSerializer.descriptor$lambda$0$4();
            case 22:
                return new ki3(3);
            case 23:
                return new pl3(0, 0);
            case 24:
                return Boolean.FALSE;
            case 25:
            case 26:
                return null;
            case 27:
                return Float.valueOf(0.0f);
            case 28:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            default:
                gr1 gr1Var2 = wr3.a;
                return nn2.x;
        }
    }
}
