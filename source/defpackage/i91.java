package defpackage;

import android.content.Context;
import android.os.Handler;
import androidx.media3.decoder.ffmpeg.b;
import com.metrolist.innertubex.sabr.SabrMediaStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class i91 {
    public final Context a;
    public boolean d;
    public final b98 b = new b98((byte) 12);
    public byte c = 0;
    public w34 e = w34.k;

    public i91(Context context) {
        this.a = context;
    }

    public void a(Context context, int i, w34 w34Var, boolean z, yx yxVar, Handler handler, ly1 ly1Var, ArrayList arrayList) {
        int i2;
        int i3;
        int i4;
        arrayList.add(new o34(context, this.b, w34Var, z, handler, ly1Var, yxVar));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
                try {
                    arrayList.add(size, (a30) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class).newInstance(context));
                    dr7.t("DefaultRenderersFactory", "Loaded MidiRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i2;
                    i2 = size;
                }
            } catch (Exception e) {
                cr4.l("Error instantiating MIDI extension", e);
                return;
            }
        } catch (ClassNotFoundException unused2) {
        }
        try {
            try {
                i3 = i2 + 1;
                try {
                    arrayList.add(i2, (a30) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, sx.class, yx.class).newInstance(handler, ly1Var, yxVar));
                    dr7.t("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                } catch (ClassNotFoundException unused3) {
                    i2 = i3;
                    i3 = i2;
                }
            } catch (ClassNotFoundException unused4) {
            }
            try {
                try {
                    i4 = i3 + 1;
                    try {
                        arrayList.add(i3, (a30) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, sx.class, yx.class).newInstance(handler, ly1Var, yxVar));
                        dr7.t("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused5) {
                        i3 = i4;
                        i4 = i3;
                    }
                } catch (ClassNotFoundException unused6) {
                }
                try {
                    arrayList.add(i4, (a30) b.class.getConstructor(Handler.class, sx.class, yx.class).newInstance(handler, ly1Var, yxVar));
                    dr7.t("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                } catch (ClassNotFoundException unused7) {
                } catch (Exception e2) {
                    cr4.l("Error instantiating FFmpeg extension", e2);
                }
            } catch (Exception e3) {
                cr4.l("Error instantiating FLAC extension", e3);
            }
        } catch (Exception e4) {
            cr4.l("Error instantiating Opus extension", e4);
        }
    }

    public yx b(Context context) {
        h61 h61Var = new h61(context);
        h61Var.a = false;
        return h61Var.a();
    }

    public final a30[] c(Handler handler, ly1 ly1Var, ly1 ly1Var2, ly1 ly1Var3, ly1 ly1Var4) {
        int i;
        ArrayList arrayList = new ArrayList();
        byte b = this.c;
        w34 w34Var = this.e;
        boolean z = this.d;
        Long lValueOf = Long.valueOf(SabrMediaStream.RETRY_MAX_DELAY_MS);
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        arrayList.add(new g44(this.a, this.b, w34Var, z, handler, ly1Var));
        if (b != 0) {
            int size = arrayList.size();
            if (b == 2) {
                size--;
            }
            try {
                try {
                    i = size + 1;
                    try {
                        arrayList.add(size, (a30) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, ly1.class, cls).newInstance(lValueOf, handler, ly1Var, 50));
                        dr7.t("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i;
                        i = size;
                    }
                } catch (ClassNotFoundException unused2) {
                }
                try {
                    arrayList.add(i, (a30) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(cls2, Handler.class, ly1.class, cls).newInstance(lValueOf, handler, ly1Var, 50));
                    dr7.t("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
                } catch (ClassNotFoundException unused3) {
                } catch (Exception e) {
                    cr4.l("Error instantiating AV1 extension", e);
                    return null;
                }
            } catch (Exception e2) {
                cr4.l("Error instantiating VP9 extension", e2);
                return null;
            }
        }
        yx yxVarB = b(this.a);
        if (yxVarB != null) {
            a(this.a, this.c, this.e, this.d, yxVarB, handler, ly1Var2, arrayList);
        }
        arrayList.add(new d77(ly1Var3, handler.getLooper()));
        arrayList.add(new vb4(ly1Var4, handler.getLooper()));
        arrayList.add(new de0());
        return (a30[]) arrayList.toArray(new a30[0]);
    }
}
