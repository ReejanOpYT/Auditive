package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bm7 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public boolean a;
    public int b;
    public final Object c;

    public bm7(cd3 cd3Var, bn bnVar) {
        this.c = bnVar;
        this.a = cd3Var.c;
    }

    public static long a(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    public JsonElement b() {
        JsonElement jsonObject;
        Object obj;
        bn bnVar = (bn) this.c;
        byte bW = bnVar.w();
        if (bW == 1) {
            return f(true);
        }
        if (bW == 0) {
            return f(false);
        }
        if (bW != 6) {
            if (bW == 8) {
                return c();
            }
            bn.n(bnVar, "Cannot read Json element because of unexpected ".concat(dr7.B(bW)), 0, null, 6);
            throw null;
        }
        int i = this.b + 1;
        this.b = i;
        if (i == 200) {
            ge3 ge3Var = new ge3(this, null);
            u51 u51Var = new u51();
            u51Var.i = ge3Var;
            u51Var.m = u51Var;
            vz0 vz0Var = kh7.z;
            u51Var.n = vz0Var;
            while (true) {
                obj = u51Var.n;
                cy0 cy0Var = u51Var.m;
                if (cy0Var == null) {
                    break;
                }
                if (ua3.m(vz0Var, obj)) {
                    try {
                        ge3 ge3Var2 = u51Var.i;
                        Unit unit = Unit.a;
                        kh7.f(3, ge3Var2);
                        Object objInvoke = ge3Var2.invoke(u51Var, unit, cy0Var);
                        if (objInvoke != vz0.i) {
                            cy0Var.resumeWith(objInvoke);
                        }
                    } catch (Throwable th) {
                        cy0Var.resumeWith(new dx5(th));
                    }
                } else {
                    u51Var.n = vz0Var;
                    cy0Var.resumeWith(obj);
                }
            }
            mt.R(obj);
            jsonObject = (JsonElement) obj;
        } else {
            byte bG = bnVar.g((byte) 6);
            if (bnVar.w() == 4) {
                bn.n(bnVar, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (bnVar.c()) {
                String strK = this.a ? bnVar.k() : bnVar.j();
                bnVar.g((byte) 5);
                linkedHashMap.put(strK, b());
                bG = bnVar.f();
                if (bG != 4) {
                    if (bG == 7) {
                        break;
                    }
                    bn.n(bnVar, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bG == 6) {
                bnVar.g((byte) 7);
            } else if (bG == 4) {
                mt.L(bnVar, "object");
                throw null;
            }
            jsonObject = new JsonObject(linkedHashMap);
        }
        this.b--;
        return jsonObject;
    }

    public JsonArray c() {
        bn bnVar = (bn) this.c;
        byte bF = bnVar.f();
        if (bnVar.w() == 4) {
            bn.n(bnVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (bnVar.c()) {
            arrayList.add(b());
            bF = bnVar.f();
            if (bF != 4) {
                boolean z = bF == 9;
                int i = bnVar.b;
                if (!z) {
                    bn.n(bnVar, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (bF == 8) {
            bnVar.g((byte) 9);
        } else if (bF == 4) {
            mt.L(bnVar, "array");
            throw null;
        }
        return new JsonArray(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object d(u51 u51Var, s20 s20Var) {
        he3 he3Var;
        LinkedHashMap linkedHashMap;
        u51 u51Var2;
        byte bF;
        bm7 bm7Var;
        bn bnVar;
        bn bnVar2 = (bn) this.c;
        if (s20Var instanceof he3) {
            he3Var = (he3) s20Var;
            int i = he3Var.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                he3Var.s = i - Integer.MIN_VALUE;
            } else {
                he3Var = new he3(this, s20Var);
            }
        } else {
            he3Var = new he3(this, s20Var);
        }
        Object obj = he3Var.q;
        int i2 = he3Var.s;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = he3Var.p;
            String str = he3Var.o;
            linkedHashMap = he3Var.n;
            bm7Var = he3Var.m;
            u51Var2 = he3Var.i;
            mt.R(obj);
            linkedHashMap.put(str, (JsonElement) obj);
            bF = ((bn) bm7Var.c).f();
            if (bF == 4) {
                i3 = i4;
                this = bm7Var;
            } else if (bF != 7) {
                bn.n((bn) bm7Var.c, "Expected end of the object or comma", 0, null, 6);
                throw null;
            }
            bnVar = (bn) bm7Var.c;
            if (bF == 6) {
                bnVar.g((byte) 7);
            } else if (bF == 4) {
                mt.L(bnVar, "object");
                throw null;
            }
            return new JsonObject(linkedHashMap);
        }
        mt.R(obj);
        byte bG = bnVar2.g((byte) 6);
        if (bnVar2.w() == 4) {
            bn.n(bnVar2, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        linkedHashMap = new LinkedHashMap();
        u51Var2 = u51Var;
        bF = bG;
        bn bnVar3 = (bn) this.c;
        if (!bnVar3.c()) {
            bm7Var = this;
            bnVar = (bn) bm7Var.c;
            if (bF == 6) {
                bnVar.g((byte) 7);
            } else if (bF == 4) {
                mt.L(bnVar, "object");
                throw null;
            }
            return new JsonObject(linkedHashMap);
        }
        String strK = this.a ? bnVar3.k() : bnVar3.j();
        bnVar3.g((byte) 5);
        he3Var.i = u51Var2;
        he3Var.m = this;
        he3Var.n = linkedHashMap;
        he3Var.o = strK;
        he3Var.p = i3;
        he3Var.s = 1;
        u51Var2.getClass();
        u51Var2.m = he3Var;
        return vz0.i;
    }

    public long e(k02 k02Var, boolean z, boolean z2, int i) {
        int i2;
        byte[] bArr = (byte[]) this.c;
        if (!this.a) {
            if (!k02Var.a(bArr, 0, 1, z)) {
                return -1L;
            }
            int i3 = bArr[0] & 255;
            int i4 = 0;
            while (true) {
                if (i4 >= 8) {
                    i2 = -1;
                    break;
                }
                if ((d[i4] & ((long) i3)) != 0) {
                    i2 = i4 + 1;
                    break;
                }
                i4++;
            }
            this.b = i2;
            if (i2 == -1) {
                ed0.l("No valid varint length mask found");
                return 0L;
            }
            this.a = true;
        }
        int i5 = this.b;
        if (i5 > i) {
            this.a = false;
            return -2L;
        }
        if (i5 != 1) {
            k02Var.readFully(bArr, 1, i5 - 1);
        }
        this.a = false;
        return a(bArr, this.b, z2);
    }

    public JsonPrimitive f(boolean z) {
        bn bnVar = (bn) this.c;
        String strK = (this.a || !z) ? bnVar.k() : bnVar.j();
        return (z || !ua3.m(strK, "null")) ? new JsonLiteral(strK, z, null) : JsonNull.INSTANCE;
    }

    public bm7() {
        this.c = new byte[8];
    }
}
