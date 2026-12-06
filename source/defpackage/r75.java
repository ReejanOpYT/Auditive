package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r75 extends CancellationException {
    public final /* synthetic */ byte i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r75(String str, byte b) {
        super(str);
        this.i = b;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.i) {
            case 0:
                setStackTrace(j90.e0);
                break;
            case 1:
                setStackTrace(l13.I);
                break;
            default:
                setStackTrace(o90.s);
                break;
        }
        return this;
    }
}
