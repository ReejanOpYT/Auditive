package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rs1 implements Runnable {
    public static final /* synthetic */ rs1 m = new rs1(1);
    public final /* synthetic */ byte i;

    public /* synthetic */ rs1(byte b) {
        this.i = b;
    }

    private final /* synthetic */ void a() {
    }

    private final void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.i) {
            case 0:
                try {
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (os1.d()) {
                        os1.a().e();
                        break;
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 1:
            default:
                return;
        }
    }
}
