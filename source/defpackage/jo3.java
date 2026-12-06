package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jo3 implements Iterator, se3 {
    public String i;
    public boolean m;
    public final /* synthetic */ sr n;

    public jo3(sr srVar) {
        this.n = srVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        String line = this.i;
        if (line == null && !this.m) {
            line = ((BufferedReader) this.n.b).readLine();
            this.i = line;
            if (line == null) {
                this.m = true;
            }
        }
        return line != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            hs6.l();
            return null;
        }
        String str = this.i;
        this.i = null;
        str.getClass();
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
