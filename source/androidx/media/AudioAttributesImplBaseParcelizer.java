package androidx.media;

import defpackage.pn7;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(pn7 pn7Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = 0;
        audioAttributesImplBase.b = 0;
        audioAttributesImplBase.c = 0;
        audioAttributesImplBase.d = -1;
        audioAttributesImplBase.a = pn7Var.f(0, 1);
        audioAttributesImplBase.b = pn7Var.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = pn7Var.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = pn7Var.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, pn7 pn7Var) {
        pn7Var.getClass();
        pn7Var.j(audioAttributesImplBase.a, 1);
        pn7Var.j(audioAttributesImplBase.b, 2);
        pn7Var.j(audioAttributesImplBase.c, 3);
        pn7Var.j(audioAttributesImplBase.d, 4);
    }
}
