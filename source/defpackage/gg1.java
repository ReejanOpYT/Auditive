package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gg1 {
    public final String a;
    public final long[] b;
    public final ArrayList c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public eg1 g;
    public int h;
    public long i;
    public final /* synthetic */ mg1 j;

    public gg1(mg1 mg1Var, String str) {
        str.getClass();
        this.j = mg1Var;
        this.a = str;
        mg1Var.getClass();
        this.b = new long[2];
        this.c = new ArrayList();
        this.d = new ArrayList();
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.c.add(new File(this.j.i, sb.toString()));
            sb.append(".tmp");
            this.d.add(new File(this.j.i, sb.toString()));
            sb.setLength(length);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [rv] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    public final ig1 a() {
        byte[] bArr = ml7.a;
        if (!this.e) {
            return null;
        }
        mg1 mg1Var = this.j;
        if (!mg1Var.u && (this.g != null || this.f)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = (long[]) this.b.clone();
        for (int i = 0; i < 2; i++) {
            try {
                File file = (File) this.c.get(i);
                file.getClass();
                Logger logger = sw4.a;
                ?? rvVar = new rv(new FileInputStream(file), x97.d);
                if (!mg1Var.u) {
                    this.h++;
                    rvVar = new fg1(rvVar, mg1Var, this);
                }
                arrayList.add(rvVar);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ml7.d((sr6) it.next());
                }
                try {
                    mg1Var.E(this);
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            }
        }
        return new ig1(this.j, this.a, this.i, arrayList, jArr);
    }
}
