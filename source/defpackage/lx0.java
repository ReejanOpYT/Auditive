package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lx0 {
    public static final nx0 a;

    static {
        pt1 pt1Var = pt1.i;
        new nx0("multipart", "*", pt1Var);
        new nx0("multipart", "mixed", pt1Var);
        new nx0("multipart", "alternative", pt1Var);
        new nx0("multipart", "related", pt1Var);
        a = new nx0("multipart", "form-data", pt1Var);
        new nx0("multipart", "signed", pt1Var);
        new nx0("multipart", "encrypted", pt1Var);
        new nx0("multipart", "byteranges", pt1Var);
    }
}
