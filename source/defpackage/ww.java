package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ww {
    private static final p23 a() {
        o23 o23Var = new o23();
        o23Var.b(8, 7);
        int i = nl7.a;
        if (i >= 31) {
            o23Var.b(26, 27);
        }
        if (i >= 33) {
            o23Var.a(30);
        }
        return o23Var.g();
    }

    public static final boolean b(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        audioManager.getClass();
        AudioDeviceInfo[] devices = audioManager.getDevices(2);
        p23 p23VarA = a();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (p23VarA.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                return true;
            }
        }
        return false;
    }
}
