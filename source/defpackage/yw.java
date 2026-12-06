package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yw {
    public static final yw c = new yw(10, new int[]{2});
    public static final rt5 d;
    public static final wt5 e;
    public final int[] a;
    public final int b;

    static {
        Object[] objArr = {2, 5, 6};
        pd1.s(3, objArr);
        d = m23.j(3, objArr);
        ie2 ie2Var = new ie2(4);
        ie2Var.P(5, 6);
        ie2Var.P(17, 6);
        ie2Var.P(7, 6);
        ie2Var.P(30, 10);
        ie2Var.P(18, 6);
        ie2Var.P(6, 8);
        ie2Var.P(8, 8);
        ie2Var.P(14, 8);
        e = ie2Var.g();
    }

    public yw(int i, int[] iArr) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.a = new int[0];
        }
        this.b = i;
    }

    public static yw a(Context context) {
        return b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    public static yw b(Context context, Intent intent) {
        int i = nl7.a;
        if (i < 23 || !ww.b(context)) {
            o23 o23Var = new o23();
            if (i >= 17) {
                String str = nl7.c;
                if (("Amazon".equals(str) || "Xiaomi".equals(str)) && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
                    rt5 rt5Var = d;
                    rt5Var.getClass();
                    o23Var.d(rt5Var);
                }
            }
            if (i >= 29 && (nl7.H(context) || (i >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
                m23 m23VarA = xw.a();
                m23VarA.getClass();
                o23Var.d(m23VarA);
                return new yw(10, ad1.K(o23Var.g()));
            }
            if (intent != null && intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 1) {
                int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
                if (intArrayExtra != null) {
                    List cb3Var = intArrayExtra.length == 0 ? Collections.EMPTY_LIST : new cb3(intArrayExtra, 0, intArrayExtra.length);
                    cb3Var.getClass();
                    o23Var.d(cb3Var);
                }
                return new yw(intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10), ad1.K(o23Var.g()));
            }
            p23 p23VarG = o23Var.g();
            if (!p23VarG.isEmpty()) {
                return new yw(10, ad1.K(p23VarG));
            }
        }
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    public final Pair c(pc2 pc2Var) {
        int iIntValue;
        String str = pc2Var.w;
        str.getClass();
        int iB = zb4.b(str, pc2Var.t);
        Integer numValueOf = Integer.valueOf(iB);
        wt5 wt5Var = e;
        if (wt5Var.containsKey(numValueOf)) {
            int[] iArr = this.a;
            int i = 6;
            if (iB == 18 && Arrays.binarySearch(iArr, 18) < 0) {
                iB = 6;
            } else if ((iB == 8 && Arrays.binarySearch(iArr, 8) < 0) || (iB == 30 && Arrays.binarySearch(iArr, 30) < 0)) {
                iB = 7;
            }
            if (Arrays.binarySearch(iArr, iB) < 0) {
                return null;
            }
            int i2 = pc2Var.J;
            if (i2 == -1 || iB == 18) {
                int i3 = pc2Var.K;
                if (i3 == -1) {
                    i3 = 48000;
                }
                if (nl7.a >= 29) {
                    iIntValue = xw.b(iB, i3);
                } else {
                    Object obj = wt5Var.get(Integer.valueOf(iB));
                    iIntValue = ((Integer) (obj != null ? obj : 0)).intValue();
                }
                i2 = iIntValue;
            } else if (!pc2Var.w.equals("audio/vnd.dts.uhd;profile=p2") ? i2 <= this.b : i2 <= 10) {
            }
            int i4 = nl7.a;
            if (i4 > 28) {
                i = i2;
            } else if (i2 == 7) {
                i = 8;
            } else if (i2 != 3 && i2 != 4 && i2 != 5) {
                i = i2;
            }
            if (i4 <= 26 && "fugu".equals(nl7.b) && i == 1) {
                i = 2;
            }
            int iR = nl7.r(i);
            if (iR != 0) {
                return Pair.create(Integer.valueOf(iB), Integer.valueOf(iR));
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yw)) {
            return false;
        }
        yw ywVar = (yw) obj;
        return Arrays.equals(this.a, ywVar.a) && this.b == ywVar.b;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.a) * 31) + this.b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", supportedEncodings=" + Arrays.toString(this.a) + "]";
    }
}
