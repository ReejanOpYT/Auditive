package defpackage;

import android.graphics.PathMeasure;
import android.media.AudioAttributes;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Log;
import androidx.media3.decoder.ffmpeg.FfmpegLibrary;
import com.auditive.app.data.lyrics.LyricsPlusLine;
import com.auditive.app.data.lyrics.LyricsPlusResponse;
import com.auditive.app.data.lyrics.LyricsTranslation$CachedTranslation;
import com.auditive.app.playback.PersistedPlaybackSession;
import com.metrolist.innertubex.models.MusicResponsiveListItemRenderer;
import com.metrolist.innertubex.models.MusicShelfRenderer;
import com.metrolist.innertubex.models.response.MultiPageMenuRenderer;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xr3 implements qf2 {
    public final /* synthetic */ byte i;

    public /* synthetic */ xr3(byte b) {
        this.i = b;
    }

    @Override // defpackage.qf2
    public final Object b() {
        Object dx5Var;
        Object dx5Var2;
        Object dx5Var3;
        boolean z;
        switch (this.i) {
            case 0:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 1:
                return null;
            case 2:
                return LyricsPlusLine._childSerializers$_anonymous_();
            case 3:
                return LyricsPlusResponse._childSerializers$_anonymous_();
            case 4:
                gw4 gw4Var = new gw4();
                gw4Var.a(12L, TimeUnit.SECONDS);
                gw4Var.b(5L);
                return new hw4(gw4Var);
            case 5:
                return LyricsTranslation$CachedTranslation._childSerializers$_anonymous_();
            case 6:
                return zf4.a;
            case 7:
                return UUID.randomUUID();
            case 8:
                return jm6.k(Boolean.FALSE);
            case 9:
                return jm6.k(Boolean.FALSE);
            case 10:
                return jm6.k(Boolean.FALSE);
            case 11:
                return MultiPageMenuRenderer._childSerializers$_anonymous_();
            case 12:
                n71 n71Var = new n71();
                synchronized (n71Var) {
                    n71Var.a = true;
                }
                synchronized (n71Var) {
                    n71Var.b = true;
                }
                synchronized (n71Var) {
                    n71Var.d = (byte) 5;
                }
                synchronized (n71Var) {
                    n71Var.c = true;
                }
                return n71Var;
            case 13:
                try {
                    dx5Var = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
                    break;
                } catch (Throwable th) {
                    dx5Var = new dx5(th);
                }
                return (AudioAttributes) (dx5Var instanceof dx5 ? null : dx5Var);
            case 14:
                try {
                    MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
                    codecInfos.getClass();
                    int length = codecInfos.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            MediaCodecInfo mediaCodecInfo = codecInfos[i];
                            if (!mediaCodecInfo.isEncoder()) {
                                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                                supportedTypes.getClass();
                                int length2 = supportedTypes.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 < length2) {
                                        String str = supportedTypes[i2];
                                        if (!dw6.C(str, "audio/eac3-joc", true) && !dw6.C(str, "audio/eac3", true) && !dw6.C(str, "audio/ac3", true)) {
                                            i2++;
                                        }
                                        z = true;
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            i++;
                        } else {
                            z = false;
                        }
                    }
                    dx5Var2 = Boolean.valueOf(z);
                    break;
                } catch (Throwable th2) {
                    dx5Var2 = new dx5(th2);
                }
                Object obj = Boolean.FALSE;
                if (dx5Var2 instanceof dx5) {
                    dx5Var2 = obj;
                }
                boolean zBooleanValue = ((Boolean) dx5Var2).booleanValue();
                try {
                    dx5Var3 = Boolean.valueOf(FfmpegLibrary.d() && FfmpegLibrary.e("audio/eac3"));
                    break;
                } catch (Throwable th3) {
                    dx5Var3 = new dx5(th3);
                }
                Object obj2 = Boolean.FALSE;
                if (dx5Var3 instanceof dx5) {
                    dx5Var3 = obj2;
                }
                boolean zBooleanValue2 = ((Boolean) dx5Var3).booleanValue();
                Log.i("MusicPlayer", "[ATMOS] decoder availability platform=" + zBooleanValue + " ffmpeg=" + zBooleanValue2);
                return Boolean.valueOf(zBooleanValue || zBooleanValue2);
            case 15:
                return MusicResponsiveListItemRenderer._childSerializers$_anonymous_();
            case 16:
                return MusicShelfRenderer._childSerializers$_anonymous_();
            case 17:
                float f = ar4.a;
                return z81.a;
            case 18:
                jc0 jc0VarB = oe.b(mt1.i);
                oe.j(jc0VarB, null);
                return jc0VarB;
            case 19:
                return Unit.a;
            case 20:
                return new l05();
            case 21:
                return new yg(new PathMeasure());
            case 22:
                return PersistedPlaybackSession._childSerializers$_anonymous_();
            case 23:
                return null;
            case 24:
                n91 n91Var = wg1.a;
                return e81.n;
            case 25:
                return null;
            case 26:
                j85 j85Var = j85.c;
                String property = System.getProperty("java.version");
                property.getClass();
                try {
                    List listT0 = wv6.t0(property, new char[]{'-', '_'}, 6);
                    return listT0.size() == 2 ? new j85((String) listT0.get(0), Integer.parseInt((String) listT0.get(1))) : new j85(property, -1);
                } catch (Throwable unused) {
                    return j85.c;
                }
            case 27:
                return Long.valueOf(System.currentTimeMillis());
            case 28:
                return jm6.k(Boolean.FALSE);
            default:
                return jm6.k(of2.i);
        }
    }
}
