package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class xl0 extends IllegalStateException {
    public final /* synthetic */ byte i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl0(uy2 uy2Var, String str) {
        super("Bad response: " + uy2Var + ". Text: \"" + str + '\"');
        this.i = (byte) 5;
        uy2Var.getClass();
        str.getClass();
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        switch (this.i) {
            case 0:
                return null;
            default:
                return super.getCause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xl0(String str, Throwable th, byte b) {
        super(str, th);
        this.i = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl0(byte b) {
        super("Client already closed");
        this.i = b;
        switch (b) {
            case 3:
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xl0(String str, byte b) {
        super(str);
        this.i = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl0(String str, Throwable th) {
        super("Concurrent " + str + " attempts", th);
        this.i = (byte) 1;
        str.getClass();
    }
}
