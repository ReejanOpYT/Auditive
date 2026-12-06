package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.LinkAddress;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.metrolist.innertubex.CaptionsKt;
import io.ktor.client.engine.cio.ConnectionFactory;
import kotlin.Pair;
import kotlin.Unit;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o70 implements sf2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ o70(byte b) {
        this.i = b;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        switch (b) {
            case 0:
                return unit;
            case 1:
                y55 y55Var = (y55) obj;
                gr1 gr1Var = AndroidCompositionLocals_androidKt.b;
                y55Var.getClass();
                if (((Context) l5.O(y55Var, gr1Var)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return m80.b;
                }
                k80.a.getClass();
                return j80.c;
            case 2:
                q96.i((s96) obj, 0);
                return unit;
            case 3:
                CharSequence charSequence = (CharSequence) obj;
                charSequence.getClass();
                return charSequence.toString();
            case 4:
                ((Boolean) obj).getClass();
                return unit;
            case 5:
                ((Bitmap) obj).getClass();
                return unit;
            case 6:
                ((Long) obj).getClass();
                return unit;
            case 7:
                return CaptionsKt.RESPONSE_JSON$lambda$0((zc3) obj);
            case 8:
                return ((LinkAddress) obj).getAddress();
            case 9:
                zc3 zc3Var = (zc3) obj;
                zc3Var.getClass();
                zc3Var.c = true;
                return unit;
            case 10:
                return String.valueOf(((Byte) obj).byteValue() & 255);
            case 11:
                return String.valueOf(((Byte) obj).byteValue() & 255);
            case 12:
                rx2 rx2Var = (rx2) obj;
                rx2Var.getClass();
                return Integer.valueOf(rx2Var.a.length());
            case 13:
                return unit;
            case 14:
                uf7 uf7Var = (uf7) obj;
                uf7Var.getClass();
                u35 u35Var = (u35) uf7Var;
                u35Var.m = false;
                nb1.J(u35Var).H();
                return Boolean.FALSE;
            case 15:
                q96.i((s96) obj, 1);
                return unit;
            case 16:
                q96.i((s96) obj, 0);
                return unit;
            case 17:
                ((s80) obj).getClass();
                return unit;
            case 18:
                zc3 zc3Var2 = (zc3) obj;
                zc3Var2.getClass();
                zc3Var2.c = true;
                zc3Var2.d = true;
                return unit;
            case 19:
                wn2 wn2Var = (wn2) obj;
                wn2Var.getClass();
                wn2Var.setRotationZ(135.0f);
                return unit;
            case 20:
                ((Long) obj).getClass();
                return unit;
            case 21:
                vs0 vs0Var = (vs0) obj;
                ki3 ki3Var = vs0Var instanceof ki3 ? (ki3) vs0Var : null;
                if (ki3Var != null && ki3Var.b0) {
                    c43.b("Apply is called on deactivated node " + vs0Var);
                }
                return unit;
            case 22:
                return Boolean.valueOf(!(((ke4) obj) instanceof at0));
            case 23:
                return ConnectionFactory.connect$lambda$0((xq6) obj);
            case 24:
                Pair pair = (Pair) obj;
                pair.getClass();
                return Integer.valueOf(((String) pair.i).length());
            case 25:
                return Boolean.valueOf(ua3.T(((Character) obj).charValue()));
            case 26:
                return Boolean.valueOf(ua3.V(((Character) obj).charValue()));
            case 27:
                return Boolean.valueOf(ua3.T(((Character) obj).charValue()));
            case 28:
                b14 b14Var = (b14) obj;
                b14Var.getClass();
                e14 e14Var = ((f14) b14Var).c;
                a14 a14VarB = e14Var.b(2);
                String str = VideoStream.RESOLUTION_UNKNOWN;
                String str2 = a14VarB != null ? a14VarB.a : VideoStream.RESOLUTION_UNKNOWN;
                a14 a14VarB2 = e14Var.b(4);
                if (a14VarB2 != null) {
                    str = a14VarB2.a;
                }
                return new Pair(str2, str);
            default:
                ((Pair) obj).getClass();
                return true;
        }
    }
}
