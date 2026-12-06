package androidx.media;

import android.media.AudioAttributes;
import defpackage.pn7;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(pn7 pn7Var) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) pn7Var.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = pn7Var.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, pn7 pn7Var) {
        pn7Var.getClass();
        pn7Var.k(audioAttributesImplApi26.a, 1);
        pn7Var.j(audioAttributesImplApi26.b, 2);
    }
}
