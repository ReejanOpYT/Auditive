package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eg0 implements Iterator, se3 {
    public final /* synthetic */ byte i;
    public int m;
    public String n;
    public final /* synthetic */ ig0 o;

    public eg0(ig0 ig0Var, byte b) {
        this.i = b;
        switch (b) {
            case 1:
                this.o = ig0Var;
                while (true) {
                    int i = this.m;
                    ig0 ig0Var2 = this.o;
                    if (i < ig0Var2.p) {
                        int i2 = ig0Var2.o[i];
                        if (i2 < 0 || ig0Var2.i[i2] == null) {
                            this.m = i + 1;
                        }
                    }
                    break;
                }
                break;
            case 2:
                this.o = ig0Var;
                while (true) {
                    int i3 = this.m;
                    ig0 ig0Var3 = this.o;
                    if (i3 < ig0Var3.p) {
                        int i4 = ig0Var3.o[i3];
                        if (i4 < 0 || ig0Var3.i[i4] == null) {
                            this.m = i3 + 1;
                        }
                    }
                    break;
                }
                break;
            default:
                this.o = ig0Var;
                while (true) {
                    int i5 = this.m;
                    ig0 ig0Var4 = this.o;
                    if (i5 < ig0Var4.p) {
                        int i6 = ig0Var4.o[i5];
                        if (i6 < 0 || ig0Var4.i[i6] == null) {
                            this.m = i5 + 1;
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.i;
        ig0 ig0Var = this.o;
        switch (b) {
            case 0:
                return this.m < ig0Var.p;
            case 1:
                return this.m < ig0Var.p;
            default:
                return this.m < ig0Var.p;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i;
        int i2;
        int i3;
        byte b = this.i;
        Object obj = null;
        ig0 ig0Var = this.o;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    hs6.l();
                    return null;
                }
                int i4 = ig0Var.o[this.m];
                String str = ig0Var.i[i4];
                str.getClass();
                this.n = str;
                Object obj2 = ig0Var.m[i4];
                obj2.getClass();
                gg0 gg0Var = new gg0(ig0Var, str, obj2);
                this.m++;
                while (true) {
                    int i5 = this.m;
                    if (i5 < ig0Var.p && ((i = ig0Var.o[i5]) < 0 || ig0Var.i[i] == null)) {
                        this.m = i5 + 1;
                    }
                }
                return gg0Var;
            case 1:
                if (!hasNext()) {
                    hs6.l();
                    return null;
                }
                String str2 = ig0Var.i[ig0Var.o[this.m]];
                str2.getClass();
                this.n = str2;
                this.m++;
                while (true) {
                    int i6 = this.m;
                    if (i6 < ig0Var.p && ((i2 = ig0Var.o[i6]) < 0 || ig0Var.i[i2] == null)) {
                        this.m = i6 + 1;
                    }
                }
                String str3 = this.n;
                str3.getClass();
                return str3;
            default:
                if (hasNext()) {
                    int i7 = ig0Var.o[this.m];
                    String str4 = ig0Var.i[i7];
                    str4.getClass();
                    this.n = str4;
                    obj = ig0Var.m[i7];
                    obj.getClass();
                    this.m++;
                    while (true) {
                        int i8 = this.m;
                        if (i8 < ig0Var.p && ((i3 = ig0Var.o[i8]) < 0 || ig0Var.i[i3] == null)) {
                            this.m = i8 + 1;
                        }
                    }
                } else {
                    hs6.l();
                }
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.i;
        ig0 ig0Var = this.o;
        switch (b) {
            case 0:
                String str = this.n;
                if (str == null) {
                    ed0.l("next() must be called before remove()");
                } else {
                    ig0Var.remove(str);
                    this.n = null;
                }
                break;
            case 1:
                String str2 = this.n;
                if (str2 == null) {
                    ed0.l("next() must be called before remove()");
                } else {
                    ig0Var.remove(str2);
                    this.n = null;
                }
                break;
            default:
                String str3 = this.n;
                if (str3 == null) {
                    ed0.l("next() must be called before remove()");
                } else {
                    ig0Var.remove(str3);
                    this.n = null;
                }
                break;
        }
    }
}
