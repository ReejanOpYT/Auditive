package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jx {
    public final AudioManager a;
    public final ix b;
    public ly1 c;
    public tw d;
    public byte e;
    public int f;
    public float g = 1.0f;
    public AudioFocusRequest h;

    public jx(Context context, Handler handler, ly1 ly1Var) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.a = audioManager;
        this.c = ly1Var;
        this.b = new ix(this, handler);
        this.e = (byte) 0;
    }

    public final void a() {
        if (this.e == 0) {
            return;
        }
        int i = nl7.a;
        AudioManager audioManager = this.a;
        if (i >= 26) {
            AudioFocusRequest audioFocusRequest = this.h;
            if (audioFocusRequest != null) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
        } else {
            audioManager.abandonAudioFocus(this.b);
        }
        c(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public final void b(tw twVar) {
        int i;
        if (nl7.a(this.d, twVar)) {
            return;
        }
        this.d = twVar;
        if (twVar != null) {
            int i2 = twVar.n;
            i = 3;
            switch (i2) {
                case 0:
                    dr7.F("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                    i = 1;
                    break;
                case 1:
                case 14:
                    i = 1;
                    break;
                case 2:
                case 4:
                    i = 2;
                    break;
                case 3:
                    i = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 12:
                case 13:
                    break;
                case 11:
                    if (twVar.i == 1) {
                        i = 2;
                    }
                    break;
                case 15:
                default:
                    gn4.w(i2, "Unidentified audio usage: ", "AudioFocusManager");
                    i = 0;
                    break;
                case 16:
                    i = nl7.a < 19 ? 2 : 4;
                    break;
            }
        } else {
            i = 0;
        }
        this.f = i;
        l5.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i == 1 || i == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        float f = i == 3 ? 0.2f : 1.0f;
        if (this.g == f) {
            return;
        }
        this.g = f;
        ly1 ly1Var = this.c;
        if (ly1Var != null) {
            oy1 oy1Var = ly1Var.a;
            oy1Var.P(Float.valueOf(oy1Var.U * oy1Var.y.g), 1, 2);
        }
    }

    public final int d(int i, boolean z) {
        int i2;
        int iRequestAudioFocus;
        if (i == 1 || this.f != 1) {
            a();
            return z ? 1 : -1;
        }
        if (z) {
            if (this.e != 1) {
                int i3 = nl7.a;
                AudioManager audioManager = this.a;
                ix ixVar = this.b;
                if (i3 >= 26) {
                    AudioFocusRequest audioFocusRequestBuild = this.h;
                    if (audioFocusRequestBuild == null) {
                        AudioFocusRequest.Builder builder = audioFocusRequestBuild == null ? new AudioFocusRequest.Builder(this.f) : new AudioFocusRequest.Builder(this.h);
                        tw twVar = this.d;
                        boolean z2 = twVar != null && twVar.i == 1;
                        twVar.getClass();
                        audioFocusRequestBuild = builder.setAudioAttributes((AudioAttributes) twVar.a().i).setWillPauseWhenDucked(z2).setOnAudioFocusChangeListener(ixVar).build();
                        this.h = audioFocusRequestBuild;
                    }
                    iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequestBuild);
                } else {
                    tw twVar2 = this.d;
                    twVar2.getClass();
                    int i4 = twVar2.n;
                    if (i4 != 13) {
                        switch (i4) {
                            case 2:
                                i2 = 0;
                                break;
                            case 3:
                                i2 = 8;
                                break;
                            case 4:
                                i2 = 4;
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i2 = 5;
                                break;
                            case 6:
                                i2 = 2;
                                break;
                            default:
                                i2 = 3;
                                break;
                        }
                    } else {
                        i2 = 1;
                    }
                    iRequestAudioFocus = audioManager.requestAudioFocus(ixVar, i2, this.f);
                }
                if (iRequestAudioFocus == 1) {
                    c(1);
                    return 1;
                }
                c(0);
                return -1;
            }
        }
    }
}
