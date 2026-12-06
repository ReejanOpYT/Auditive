package defpackage;

import java.nio.charset.MalformedInputException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class sa7 extends MalformedInputException {
    public final String i;

    public sa7(String str) {
        super(0);
        this.i = str;
    }

    @Override // java.nio.charset.MalformedInputException, java.lang.Throwable
    public final String getMessage() {
        return this.i;
    }
}
