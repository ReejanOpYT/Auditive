package com.auditive.app.data.lossless;

import android.content.Context;
import defpackage.to4;
import defpackage.wv6;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class NativeSecrets {
    public static final to4 Companion = new to4();
    public final Context a;

    static {
        try {
            System.loadLibrary("auditive_audio");
        } catch (Throwable unused) {
        }
    }

    public NativeSecrets(Context context) {
        this.a = context;
    }

    private static final native String nativeSignAddonRequest(Context context, String str, String str2);

    public final Pair a(String str) {
        try {
            to4 to4Var = Companion;
            Context context = this.a;
            to4Var.getClass();
            String strNativeSignAddonRequest = nativeSignAddonRequest(context, str, "GET");
            if (strNativeSignAddonRequest != null && !wv6.f0(strNativeSignAddonRequest) && wv6.P(strNativeSignAddonRequest, "|", false)) {
                List listU0 = wv6.u0(strNativeSignAddonRequest, new String[]{"|"}, 2);
                if (listU0.size() == 2 && !wv6.f0((CharSequence) listU0.get(0)) && !wv6.f0((CharSequence) listU0.get(1))) {
                    return new Pair(listU0.get(0), listU0.get(1));
                }
                return null;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
