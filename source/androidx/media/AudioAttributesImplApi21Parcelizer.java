package androidx.media;

import android.media.AudioAttributes;
import defpackage.pn7;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(pn7 pn7Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) pn7Var.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = pn7Var.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, pn7 pn7Var) {
        pn7Var.getClass();
        pn7Var.k(audioAttributesImplApi21.a, 1);
        pn7Var.j(audioAttributesImplApi21.b, 2);
    }
}
