package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class v31 extends IOException {
    public final int i;

    public v31(int i) {
        this.i = i;
    }

    public v31(Exception exc, int i) {
        super(exc);
        this.i = i;
    }

    public v31(String str, int i) {
        super(str);
        this.i = i;
    }

    public v31(String str, Exception exc, int i) {
        super(str, exc);
        this.i = i;
    }
}
