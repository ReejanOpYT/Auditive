package androidx.media;

import defpackage.pn7;
import defpackage.rn7;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(pn7 pn7Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        rn7 rn7VarH = audioAttributesCompat.a;
        if (pn7Var.e(1)) {
            rn7VarH = pn7Var.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) rn7VarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, pn7 pn7Var) {
        pn7Var.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        pn7Var.i(1);
        pn7Var.l(audioAttributesImpl);
    }
}
