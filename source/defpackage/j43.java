package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j43 {
    public final /* synthetic */ byte a;
    public final ru2 b;
    public final ru2 c;
    public final ru2 d;
    public final ru2 e;
    public final Serializable f;

    /* JADX WARN: Multi-variable type inference failed */
    public j43(j43[] j43VarArr) {
        final byte b = 0;
        this.a = (byte) 0;
        this.f = j43VarArr;
        int length = j43VarArr.length;
        final ru2[] ru2VarArr = new ru2[length];
        for (int i = 0; i < length; i++) {
            ru2VarArr[i] = ((j43[]) this.f)[i].b();
        }
        final byte b2 = 1;
        this.b = new ru2(new gg2() { // from class: vn7
            @Override // defpackage.gg2
            public final Object invoke(Object obj, Object obj2) {
                float fI0;
                byte b3 = b2;
                ru2[] ru2VarArr2 = ru2VarArr;
                z65 z65Var = (z65) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fI0 = ec1.i0(z65Var, false, ru2VarArr2, fFloatValue);
                        break;
                    default:
                        fI0 = ec1.i0(z65Var, true, ru2VarArr2, fFloatValue);
                        break;
                }
                return Float.valueOf(fI0);
            }
        }, (byte) 1);
        int length2 = ((j43[]) this.f).length;
        final ru2[] ru2VarArr2 = new ru2[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            ru2VarArr2[i2] = ((j43[]) this.f)[i2].d();
        }
        this.c = new ru2(new gg2() { // from class: qu2
            @Override // defpackage.gg2
            public final Object invoke(Object obj, Object obj2) {
                float fI0;
                byte b3 = b2;
                ru2[] ru2VarArr3 = ru2VarArr2;
                z65 z65Var = (z65) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fI0 = ec1.i0(z65Var, false, ru2VarArr3, fFloatValue);
                        break;
                    default:
                        fI0 = ec1.i0(z65Var, true, ru2VarArr3, fFloatValue);
                        break;
                }
                return Float.valueOf(fI0);
            }
        }, (byte) 0);
        int length3 = ((j43[]) this.f).length;
        final ru2[] ru2VarArr3 = new ru2[length3];
        for (int i3 = 0; i3 < length3; i3++) {
            ru2VarArr3[i3] = ((j43[]) this.f)[i3].c();
        }
        this.d = new ru2(new gg2() { // from class: vn7
            @Override // defpackage.gg2
            public final Object invoke(Object obj, Object obj2) {
                float fI0;
                byte b3 = b;
                ru2[] ru2VarArr4 = ru2VarArr3;
                z65 z65Var = (z65) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fI0 = ec1.i0(z65Var, false, ru2VarArr4, fFloatValue);
                        break;
                    default:
                        fI0 = ec1.i0(z65Var, true, ru2VarArr4, fFloatValue);
                        break;
                }
                return Float.valueOf(fI0);
            }
        }, (byte) 1);
        int length4 = ((j43[]) this.f).length;
        final ru2[] ru2VarArr4 = new ru2[length4];
        for (int i4 = 0; i4 < length4; i4++) {
            ru2VarArr4[i4] = ((j43[]) this.f)[i4].a();
        }
        this.e = new ru2(new gg2() { // from class: qu2
            @Override // defpackage.gg2
            public final Object invoke(Object obj, Object obj2) {
                float fI0;
                byte b3 = b;
                ru2[] ru2VarArr5 = ru2VarArr4;
                z65 z65Var = (z65) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (b3) {
                    case 0:
                        fI0 = ec1.i0(z65Var, false, ru2VarArr5, fFloatValue);
                        break;
                    default:
                        fI0 = ec1.i0(z65Var, true, ru2VarArr5, fFloatValue);
                        break;
                }
                return Float.valueOf(fI0);
            }
        }, (byte) 0);
    }

    public final ru2 a() {
        byte b = this.a;
        return this.e;
    }

    public final ru2 b() {
        byte b = this.a;
        return this.b;
    }

    public final ru2 c() {
        byte b = this.a;
        return this.d;
    }

    public final ru2 d() {
        byte b = this.a;
        return this.c;
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                return qr.b0(57, (j43[]) obj);
            default:
                return g21.o("RectRulers(", (String) obj, ")");
        }
    }

    public j43(String str) {
        this.a = (byte) 1;
        this.f = str;
        this.b = new ru2(null, (byte) 1);
        this.c = new ru2(null, (byte) 0);
        this.d = new ru2(null, (byte) 1);
        this.e = new ru2(null, (byte) 0);
    }
}
