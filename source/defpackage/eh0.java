package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eh0 extends lh0 {
    public final int h;
    public final boolean i;
    public final boolean j;
    public List n;
    public List o;
    public byte p;
    public byte q;
    public boolean r;
    public boolean s;
    public byte t;
    public byte u;
    public boolean w;
    public long x;
    public static final int[] y = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] z = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, Context.VERSION_ECMASCRIPT, 97, 98, 99, 100, Token.ASSIGN_LOGICAL_OR, Token.ASSIGN_BITXOR, Token.ASSIGN_BITAND, Token.ASSIGN_LOGICAL_AND, Token.ASSIGN_LSH, Token.ASSIGN_RSH, Token.ASSIGN_URSH, Token.ASSIGN_ADD, Token.ASSIGN_SUB, 110, Token.ASSIGN_DIV, Token.ASSIGN_MOD, Token.ASSIGN_EXP, 114, Token.HOOK, Token.COLON, Token.OR, Token.AND, Token.INC, 120, Token.DOT, Token.FUNCTION, 231, 247, 209, 241, 9632};
    public static final int[] C = {Token.DEBUGGER, Token.GENEXPR, 189, 191, 8482, Token.XMLEND, Token.TO_OBJECT, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    public static final int[] D = {193, 201, 211, 218, 220, 252, 8216, Token.XMLATTR, 42, 39, 8212, Token.SETCONST, 8480, 8226, 8220, 8221, 192, 194, 199, Context.VERSION_ES6, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, Token.ARRAYCOMP, Token.LAST_TOKEN};
    public static final int[] E = {195, 227, 205, 204, 236, 210, 242, 213, 245, Token.EXPORT, Token.IF, 92, 94, 95, Token.IMPORT, Token.ELSE, 196, 228, 214, 246, 223, Token.GET, Token.TO_DOUBLE, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    public final y35 g = new y35();
    public final ArrayList l = new ArrayList();
    public dh0 m = new dh0(0, 4);
    public int v = 0;
    public final long k = 16000000;

    public eh0(String str, int i) {
        this.h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i == 1) {
            this.j = false;
            this.i = false;
        } else if (i == 2) {
            this.j = true;
            this.i = false;
        } else if (i == 3) {
            this.j = false;
            this.i = true;
        } else if (i != 4) {
            dr7.F("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.j = false;
            this.i = false;
        } else {
            this.j = true;
            this.i = true;
        }
        l(0);
        k();
        this.w = true;
        this.x = -9223372036854775807L;
    }

    @Override // defpackage.lh0, defpackage.k51
    public final void a() {
    }

    @Override // defpackage.lh0
    public final mh0 f() {
        List list = this.n;
        this.o = list;
        list.getClass();
        return new mh0(list, (byte) 0);
    }

    @Override // defpackage.lh0, defpackage.k51
    public final void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        l(0);
        this.q = (byte) 4;
        this.m.h = (byte) 4;
        k();
        this.r = false;
        this.s = false;
        this.t = (byte) 0;
        this.u = (byte) 0;
        this.v = 0;
        this.w = true;
        this.x = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0198  */
    /* JADX WARN: Code duplicated, block: B:123:0x019e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:134:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:143:0x01da  */
    /* JADX WARN: Code duplicated, block: B:148:0x0205 A[LOOP:1: B:146:0x01ff->B:148:0x0205, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x0209  */
    /* JADX WARN: Code duplicated, block: B:151:0x020f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0211  */
    /* JADX WARN: Code duplicated, block: B:153:0x0216  */
    /* JADX WARN: Code duplicated, block: B:154:0x021d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0228  */
    /* JADX WARN: Code duplicated, block: B:156:0x0233  */
    /* JADX WARN: Code duplicated, block: B:157:0x023e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0243  */
    /* JADX WARN: Code duplicated, block: B:159:0x0248  */
    /* JADX WARN: Code duplicated, block: B:161:0x0259  */
    /* JADX WARN: Code duplicated, block: B:179:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0102  */
    /* JADX WARN: Code duplicated, block: B:91:0x012a  */
    /* JADX WARN: Code duplicated, block: B:93:0x012e  */
    @Override // defpackage.lh0
    public final void g(jh0 jh0Var) {
        boolean z2;
        int i;
        int[] iArr;
        int i2;
        int i3;
        byte b;
        ArrayList arrayList;
        int iMin;
        ByteBuffer byteBuffer = jh0Var.p;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        y35 y35Var = this.g;
        y35Var.D(iLimit, bArrArray);
        boolean z3 = false;
        while (true) {
            int iA = y35Var.a();
            int i4 = this.h;
            if (iA < i4) {
                if (z3) {
                    byte b2 = this.p;
                    if (b2 == 1 || b2 == 3) {
                        this.n = j();
                        this.x = this.e;
                        return;
                    }
                    return;
                }
                return;
            }
            int iU = i4 == 2 ? -4 : y35Var.u();
            int iU2 = y35Var.u();
            int iU3 = y35Var.u();
            if ((iU & 2) == 0 && (iU & 1) == this.i) {
                byte b3 = (byte) (iU2 & Token.SWITCH);
                byte b4 = (byte) (iU3 & Token.SWITCH);
                if (b3 != 0 || b4 != 0) {
                    boolean z4 = this.r;
                    if ((iU & 4) == 4) {
                        boolean[] zArr = F;
                        if (zArr[iU2] && zArr[iU3]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.r = z2;
                    if (!z2 || (b3 & 240) != 16) {
                        this.s = false;
                        if (!z2) {
                            if (1 > b3 && b3 <= 15) {
                                this.w = false;
                            } else if ((b3 & 246) == 20) {
                                if (b4 == 32 && b4 != 47) {
                                    switch (b4) {
                                        default:
                                            switch (b4) {
                                                case 42:
                                                case 43:
                                                    this.w = false;
                                                    break;
                                            }
                                        case Token.SETPROP /* 37 */:
                                        case Token.SETPROP_SUPER /* 38 */:
                                        case Token.GETELEM /* 39 */:
                                            this.w = true;
                                            break;
                                    }
                                } else {
                                    this.w = true;
                                }
                            }
                            if (this.w) {
                                i = b3 & 224;
                                if (i == 0) {
                                    this.v = (b3 >> 3) & 1;
                                }
                                if (this.v != this.j) {
                                    if (i == 0) {
                                        i2 = b3 & 247;
                                        if (i2 == 17 || (b4 & 240) != 48) {
                                            i3 = b3 & 246;
                                            if (i3 != 18 && (b4 & 224) == 32) {
                                                this.m.b();
                                                this.m.a((char) ((b3 & 1) == 0 ? D[b4 & 31] : E[b4 & 31]));
                                            } else if (i2 != 17 && (b4 & 240) == 32) {
                                                this.m.a(' ');
                                                boolean z5 = (b4 & 1) == 1;
                                                dh0 dh0Var = this.m;
                                                dh0Var.a.add(new ch0((b4 >> 1) & 7, dh0Var.c.length(), z5));
                                            } else if ((b3 & 240) != 16 && (b4 & 192) == 64) {
                                                int i5 = y[b3 & 7];
                                                if ((b4 & 32) != 0) {
                                                    i5++;
                                                }
                                                dh0 dh0Var2 = this.m;
                                                if (i5 != dh0Var2.d) {
                                                    if (this.p != 1 && !dh0Var2.e()) {
                                                        dh0 dh0Var3 = new dh0(this.p, this.q);
                                                        this.m = dh0Var3;
                                                        this.l.add(dh0Var3);
                                                    }
                                                    dh0Var2 = this.m;
                                                    dh0Var2.d = i5;
                                                }
                                                boolean z6 = (b4 & 16) == 16;
                                                int i6 = (b4 >> 1) & 7;
                                                dh0Var2.a.add(new ch0(z6 ? 8 : i6, dh0Var2.c.length(), (b4 & 1) == 1));
                                                if (z6) {
                                                    this.m.e = z[i6];
                                                }
                                            } else if (i2 != 23 && b4 >= 33 && b4 <= 35) {
                                                this.m.f = b4 - 32;
                                            } else if (i3 == 20 && (b4 & 240) == 32) {
                                                if (b4 == 32) {
                                                    l(2);
                                                } else if (b4 != 41) {
                                                    switch (b4) {
                                                        case Token.SETPROP /* 37 */:
                                                            l(1);
                                                            this.q = (byte) 2;
                                                            this.m.h = (byte) 2;
                                                            break;
                                                        case Token.SETPROP_SUPER /* 38 */:
                                                            l(1);
                                                            this.q = (byte) 3;
                                                            this.m.h = (byte) 3;
                                                            break;
                                                        case Token.GETELEM /* 39 */:
                                                            l(1);
                                                            this.q = (byte) 4;
                                                            this.m.h = (byte) 4;
                                                            break;
                                                        default:
                                                            b = this.p;
                                                            if (b != 0) {
                                                                if (b4 != 33) {
                                                                    switch (b4) {
                                                                        case 44:
                                                                            this.n = Collections.EMPTY_LIST;
                                                                            if (b != 1 || b == 3) {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case Token.NUMBER /* 45 */:
                                                                            if (b == 1 && !this.m.e()) {
                                                                                dh0 dh0Var4 = this.m;
                                                                                arrayList = dh0Var4.b;
                                                                                arrayList.add(dh0Var4.d());
                                                                                dh0Var4.c.setLength(0);
                                                                                dh0Var4.a.clear();
                                                                                iMin = Math.min((int) dh0Var4.h, dh0Var4.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case Token.NULL /* 47 */:
                                                                            this.n = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        } else {
                                            this.m.a((char) C[b4 & 15]);
                                        }
                                    } else {
                                        dh0 dh0Var5 = this.m;
                                        iArr = B;
                                        dh0Var5.a((char) iArr[(b3 & 127) - 32]);
                                        if ((b4 & 224) != 0) {
                                            this.m.a((char) iArr[(b4 & 127) - 32]);
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            k();
                            z3 = true;
                        }
                    } else if (this.s && this.t == b3 && this.u == b4) {
                        this.s = false;
                    } else {
                        this.s = true;
                        this.t = b3;
                        this.u = b4;
                        if (!z2) {
                            if (1 > b3) {
                                if ((b3 & 246) == 20) {
                                    if (b4 == 32) {
                                        this.w = true;
                                    } else {
                                        this.w = true;
                                    }
                                }
                            } else if ((b3 & 246) == 20) {
                                if (b4 == 32) {
                                    this.w = true;
                                } else {
                                    this.w = true;
                                }
                            }
                            if (this.w) {
                                i = b3 & 224;
                                if (i == 0) {
                                    this.v = (b3 >> 3) & 1;
                                }
                                if (this.v != this.j) {
                                    if (i == 0) {
                                        i2 = b3 & 247;
                                        if (i2 == 17) {
                                            i3 = b3 & 246;
                                            if (i3 != 18) {
                                                if (i2 != 17) {
                                                    if ((b3 & 240) != 16) {
                                                        if (i2 != 23) {
                                                            if (i3 == 20) {
                                                                if (b4 == 32) {
                                                                    l(2);
                                                                } else if (b4 != 41) {
                                                                    switch (b4) {
                                                                        case Token.SETPROP /* 37 */:
                                                                            l(1);
                                                                            this.q = (byte) 2;
                                                                            this.m.h = (byte) 2;
                                                                            break;
                                                                        case Token.SETPROP_SUPER /* 38 */:
                                                                            l(1);
                                                                            this.q = (byte) 3;
                                                                            this.m.h = (byte) 3;
                                                                            break;
                                                                        case Token.GETELEM /* 39 */:
                                                                            l(1);
                                                                            this.q = (byte) 4;
                                                                            this.m.h = (byte) 4;
                                                                            break;
                                                                        default:
                                                                            b = this.p;
                                                                            if (b != 0) {
                                                                                if (b4 != 33) {
                                                                                    switch (b4) {
                                                                                        case 44:
                                                                                            this.n = Collections.EMPTY_LIST;
                                                                                            if (b != 1) {
                                                                                                k();
                                                                                            } else {
                                                                                                k();
                                                                                            }
                                                                                            break;
                                                                                        case Token.NUMBER /* 45 */:
                                                                                            if (b == 1) {
                                                                                                dh0 dh0Var6 = this.m;
                                                                                                arrayList = dh0Var6.b;
                                                                                                arrayList.add(dh0Var6.d());
                                                                                                dh0Var6.c.setLength(0);
                                                                                                dh0Var6.a.clear();
                                                                                                iMin = Math.min((int) dh0Var6.h, dh0Var6.d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            k();
                                                                                            break;
                                                                                        case Token.NULL /* 47 */:
                                                                                            this.n = j();
                                                                                            k();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.m.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    l(3);
                                                                }
                                                            }
                                                        } else if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case Token.SETPROP /* 37 */:
                                                                        l(1);
                                                                        this.q = (byte) 2;
                                                                        this.m.h = (byte) 2;
                                                                        break;
                                                                    case Token.SETPROP_SUPER /* 38 */:
                                                                        l(1);
                                                                        this.q = (byte) 3;
                                                                        this.m.h = (byte) 3;
                                                                        break;
                                                                    case Token.GETELEM /* 39 */:
                                                                        l(1);
                                                                        this.q = (byte) 4;
                                                                        this.m.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.p;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case Token.NUMBER /* 45 */:
                                                                                        if (b == 1) {
                                                                                            dh0 dh0Var7 = this.m;
                                                                                            arrayList = dh0Var7.b;
                                                                                            arrayList.add(dh0Var7.d());
                                                                                            dh0Var7.c.setLength(0);
                                                                                            dh0Var7.a.clear();
                                                                                            iMin = Math.min((int) dh0Var7.h, dh0Var7.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case Token.NULL /* 47 */:
                                                                                        this.n = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i2 != 23) {
                                                        if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case Token.SETPROP /* 37 */:
                                                                        l(1);
                                                                        this.q = (byte) 2;
                                                                        this.m.h = (byte) 2;
                                                                        break;
                                                                    case Token.SETPROP_SUPER /* 38 */:
                                                                        l(1);
                                                                        this.q = (byte) 3;
                                                                        this.m.h = (byte) 3;
                                                                        break;
                                                                    case Token.GETELEM /* 39 */:
                                                                        l(1);
                                                                        this.q = (byte) 4;
                                                                        this.m.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.p;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case Token.NUMBER /* 45 */:
                                                                                        if (b == 1) {
                                                                                            dh0 dh0Var8 = this.m;
                                                                                            arrayList = dh0Var8.b;
                                                                                            arrayList.add(dh0Var8.d());
                                                                                            dh0Var8.c.setLength(0);
                                                                                            dh0Var8.a.clear();
                                                                                            iMin = Math.min((int) dh0Var8.h, dh0Var8.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case Token.NULL /* 47 */:
                                                                                        this.n = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case Token.SETPROP /* 37 */:
                                                                    l(1);
                                                                    this.q = (byte) 2;
                                                                    this.m.h = (byte) 2;
                                                                    break;
                                                                case Token.SETPROP_SUPER /* 38 */:
                                                                    l(1);
                                                                    this.q = (byte) 3;
                                                                    this.m.h = (byte) 3;
                                                                    break;
                                                                case Token.GETELEM /* 39 */:
                                                                    l(1);
                                                                    this.q = (byte) 4;
                                                                    this.m.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.p;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case Token.NUMBER /* 45 */:
                                                                                    if (b == 1) {
                                                                                        dh0 dh0Var9 = this.m;
                                                                                        arrayList = dh0Var9.b;
                                                                                        arrayList.add(dh0Var9.d());
                                                                                        dh0Var9.c.setLength(0);
                                                                                        dh0Var9.a.clear();
                                                                                        iMin = Math.min((int) dh0Var9.h, dh0Var9.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case Token.NULL /* 47 */:
                                                                                    this.n = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if ((b3 & 240) != 16) {
                                                    if (i2 != 23) {
                                                        if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case Token.SETPROP /* 37 */:
                                                                        l(1);
                                                                        this.q = (byte) 2;
                                                                        this.m.h = (byte) 2;
                                                                        break;
                                                                    case Token.SETPROP_SUPER /* 38 */:
                                                                        l(1);
                                                                        this.q = (byte) 3;
                                                                        this.m.h = (byte) 3;
                                                                        break;
                                                                    case Token.GETELEM /* 39 */:
                                                                        l(1);
                                                                        this.q = (byte) 4;
                                                                        this.m.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.p;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case Token.NUMBER /* 45 */:
                                                                                        if (b == 1) {
                                                                                            dh0 dh0Var10 = this.m;
                                                                                            arrayList = dh0Var10.b;
                                                                                            arrayList.add(dh0Var10.d());
                                                                                            dh0Var10.c.setLength(0);
                                                                                            dh0Var10.a.clear();
                                                                                            iMin = Math.min((int) dh0Var10.h, dh0Var10.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case Token.NULL /* 47 */:
                                                                                        this.n = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case Token.SETPROP /* 37 */:
                                                                    l(1);
                                                                    this.q = (byte) 2;
                                                                    this.m.h = (byte) 2;
                                                                    break;
                                                                case Token.SETPROP_SUPER /* 38 */:
                                                                    l(1);
                                                                    this.q = (byte) 3;
                                                                    this.m.h = (byte) 3;
                                                                    break;
                                                                case Token.GETELEM /* 39 */:
                                                                    l(1);
                                                                    this.q = (byte) 4;
                                                                    this.m.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.p;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case Token.NUMBER /* 45 */:
                                                                                    if (b == 1) {
                                                                                        dh0 dh0Var11 = this.m;
                                                                                        arrayList = dh0Var11.b;
                                                                                        arrayList.add(dh0Var11.d());
                                                                                        dh0Var11.c.setLength(0);
                                                                                        dh0Var11.a.clear();
                                                                                        iMin = Math.min((int) dh0Var11.h, dh0Var11.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case Token.NULL /* 47 */:
                                                                                    this.n = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i2 != 23) {
                                                    if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case Token.SETPROP /* 37 */:
                                                                    l(1);
                                                                    this.q = (byte) 2;
                                                                    this.m.h = (byte) 2;
                                                                    break;
                                                                case Token.SETPROP_SUPER /* 38 */:
                                                                    l(1);
                                                                    this.q = (byte) 3;
                                                                    this.m.h = (byte) 3;
                                                                    break;
                                                                case Token.GETELEM /* 39 */:
                                                                    l(1);
                                                                    this.q = (byte) 4;
                                                                    this.m.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.p;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case Token.NUMBER /* 45 */:
                                                                                    if (b == 1) {
                                                                                        dh0 dh0Var12 = this.m;
                                                                                        arrayList = dh0Var12.b;
                                                                                        arrayList.add(dh0Var12.d());
                                                                                        dh0Var12.c.setLength(0);
                                                                                        dh0Var12.a.clear();
                                                                                        iMin = Math.min((int) dh0Var12.h, dh0Var12.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case Token.NULL /* 47 */:
                                                                                    this.n = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case Token.SETPROP /* 37 */:
                                                                l(1);
                                                                this.q = (byte) 2;
                                                                this.m.h = (byte) 2;
                                                                break;
                                                            case Token.SETPROP_SUPER /* 38 */:
                                                                l(1);
                                                                this.q = (byte) 3;
                                                                this.m.h = (byte) 3;
                                                                break;
                                                            case Token.GETELEM /* 39 */:
                                                                l(1);
                                                                this.q = (byte) 4;
                                                                this.m.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.p;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case Token.NUMBER /* 45 */:
                                                                                if (b == 1) {
                                                                                    dh0 dh0Var13 = this.m;
                                                                                    arrayList = dh0Var13.b;
                                                                                    arrayList.add(dh0Var13.d());
                                                                                    dh0Var13.c.setLength(0);
                                                                                    dh0Var13.a.clear();
                                                                                    iMin = Math.min((int) dh0Var13.h, dh0Var13.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case Token.NULL /* 47 */:
                                                                                this.n = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i2 != 17) {
                                                if ((b3 & 240) != 16) {
                                                    if (i2 != 23) {
                                                        if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case Token.SETPROP /* 37 */:
                                                                        l(1);
                                                                        this.q = (byte) 2;
                                                                        this.m.h = (byte) 2;
                                                                        break;
                                                                    case Token.SETPROP_SUPER /* 38 */:
                                                                        l(1);
                                                                        this.q = (byte) 3;
                                                                        this.m.h = (byte) 3;
                                                                        break;
                                                                    case Token.GETELEM /* 39 */:
                                                                        l(1);
                                                                        this.q = (byte) 4;
                                                                        this.m.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.p;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case Token.NUMBER /* 45 */:
                                                                                        if (b == 1) {
                                                                                            dh0 dh0Var14 = this.m;
                                                                                            arrayList = dh0Var14.b;
                                                                                            arrayList.add(dh0Var14.d());
                                                                                            dh0Var14.c.setLength(0);
                                                                                            dh0Var14.a.clear();
                                                                                            iMin = Math.min((int) dh0Var14.h, dh0Var14.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case Token.NULL /* 47 */:
                                                                                        this.n = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case Token.SETPROP /* 37 */:
                                                                    l(1);
                                                                    this.q = (byte) 2;
                                                                    this.m.h = (byte) 2;
                                                                    break;
                                                                case Token.SETPROP_SUPER /* 38 */:
                                                                    l(1);
                                                                    this.q = (byte) 3;
                                                                    this.m.h = (byte) 3;
                                                                    break;
                                                                case Token.GETELEM /* 39 */:
                                                                    l(1);
                                                                    this.q = (byte) 4;
                                                                    this.m.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.p;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case Token.NUMBER /* 45 */:
                                                                                    if (b == 1) {
                                                                                        dh0 dh0Var15 = this.m;
                                                                                        arrayList = dh0Var15.b;
                                                                                        arrayList.add(dh0Var15.d());
                                                                                        dh0Var15.c.setLength(0);
                                                                                        dh0Var15.a.clear();
                                                                                        iMin = Math.min((int) dh0Var15.h, dh0Var15.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case Token.NULL /* 47 */:
                                                                                    this.n = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i2 != 23) {
                                                    if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case Token.SETPROP /* 37 */:
                                                                    l(1);
                                                                    this.q = (byte) 2;
                                                                    this.m.h = (byte) 2;
                                                                    break;
                                                                case Token.SETPROP_SUPER /* 38 */:
                                                                    l(1);
                                                                    this.q = (byte) 3;
                                                                    this.m.h = (byte) 3;
                                                                    break;
                                                                case Token.GETELEM /* 39 */:
                                                                    l(1);
                                                                    this.q = (byte) 4;
                                                                    this.m.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.p;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case Token.NUMBER /* 45 */:
                                                                                    if (b == 1) {
                                                                                        dh0 dh0Var16 = this.m;
                                                                                        arrayList = dh0Var16.b;
                                                                                        arrayList.add(dh0Var16.d());
                                                                                        dh0Var16.c.setLength(0);
                                                                                        dh0Var16.a.clear();
                                                                                        iMin = Math.min((int) dh0Var16.h, dh0Var16.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case Token.NULL /* 47 */:
                                                                                    this.n = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case Token.SETPROP /* 37 */:
                                                                l(1);
                                                                this.q = (byte) 2;
                                                                this.m.h = (byte) 2;
                                                                break;
                                                            case Token.SETPROP_SUPER /* 38 */:
                                                                l(1);
                                                                this.q = (byte) 3;
                                                                this.m.h = (byte) 3;
                                                                break;
                                                            case Token.GETELEM /* 39 */:
                                                                l(1);
                                                                this.q = (byte) 4;
                                                                this.m.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.p;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case Token.NUMBER /* 45 */:
                                                                                if (b == 1) {
                                                                                    dh0 dh0Var17 = this.m;
                                                                                    arrayList = dh0Var17.b;
                                                                                    arrayList.add(dh0Var17.d());
                                                                                    dh0Var17.c.setLength(0);
                                                                                    dh0Var17.a.clear();
                                                                                    iMin = Math.min((int) dh0Var17.h, dh0Var17.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case Token.NULL /* 47 */:
                                                                                this.n = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if ((b3 & 240) != 16) {
                                                if (i2 != 23) {
                                                    if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case Token.SETPROP /* 37 */:
                                                                    l(1);
                                                                    this.q = (byte) 2;
                                                                    this.m.h = (byte) 2;
                                                                    break;
                                                                case Token.SETPROP_SUPER /* 38 */:
                                                                    l(1);
                                                                    this.q = (byte) 3;
                                                                    this.m.h = (byte) 3;
                                                                    break;
                                                                case Token.GETELEM /* 39 */:
                                                                    l(1);
                                                                    this.q = (byte) 4;
                                                                    this.m.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.p;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case Token.NUMBER /* 45 */:
                                                                                    if (b == 1) {
                                                                                        dh0 dh0Var18 = this.m;
                                                                                        arrayList = dh0Var18.b;
                                                                                        arrayList.add(dh0Var18.d());
                                                                                        dh0Var18.c.setLength(0);
                                                                                        dh0Var18.a.clear();
                                                                                        iMin = Math.min((int) dh0Var18.h, dh0Var18.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case Token.NULL /* 47 */:
                                                                                    this.n = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case Token.SETPROP /* 37 */:
                                                                l(1);
                                                                this.q = (byte) 2;
                                                                this.m.h = (byte) 2;
                                                                break;
                                                            case Token.SETPROP_SUPER /* 38 */:
                                                                l(1);
                                                                this.q = (byte) 3;
                                                                this.m.h = (byte) 3;
                                                                break;
                                                            case Token.GETELEM /* 39 */:
                                                                l(1);
                                                                this.q = (byte) 4;
                                                                this.m.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.p;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case Token.NUMBER /* 45 */:
                                                                                if (b == 1) {
                                                                                    dh0 dh0Var19 = this.m;
                                                                                    arrayList = dh0Var19.b;
                                                                                    arrayList.add(dh0Var19.d());
                                                                                    dh0Var19.c.setLength(0);
                                                                                    dh0Var19.a.clear();
                                                                                    iMin = Math.min((int) dh0Var19.h, dh0Var19.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case Token.NULL /* 47 */:
                                                                                this.n = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i2 != 23) {
                                                if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case Token.SETPROP /* 37 */:
                                                                l(1);
                                                                this.q = (byte) 2;
                                                                this.m.h = (byte) 2;
                                                                break;
                                                            case Token.SETPROP_SUPER /* 38 */:
                                                                l(1);
                                                                this.q = (byte) 3;
                                                                this.m.h = (byte) 3;
                                                                break;
                                                            case Token.GETELEM /* 39 */:
                                                                l(1);
                                                                this.q = (byte) 4;
                                                                this.m.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.p;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case Token.NUMBER /* 45 */:
                                                                                if (b == 1) {
                                                                                    dh0 dh0Var110 = this.m;
                                                                                    arrayList = dh0Var110.b;
                                                                                    arrayList.add(dh0Var110.d());
                                                                                    dh0Var110.c.setLength(0);
                                                                                    dh0Var110.a.clear();
                                                                                    iMin = Math.min((int) dh0Var110.h, dh0Var110.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case Token.NULL /* 47 */:
                                                                                this.n = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i3 == 20) {
                                                if (b4 == 32) {
                                                    l(2);
                                                } else if (b4 != 41) {
                                                    switch (b4) {
                                                        case Token.SETPROP /* 37 */:
                                                            l(1);
                                                            this.q = (byte) 2;
                                                            this.m.h = (byte) 2;
                                                            break;
                                                        case Token.SETPROP_SUPER /* 38 */:
                                                            l(1);
                                                            this.q = (byte) 3;
                                                            this.m.h = (byte) 3;
                                                            break;
                                                        case Token.GETELEM /* 39 */:
                                                            l(1);
                                                            this.q = (byte) 4;
                                                            this.m.h = (byte) 4;
                                                            break;
                                                        default:
                                                            b = this.p;
                                                            if (b != 0) {
                                                                if (b4 != 33) {
                                                                    switch (b4) {
                                                                        case 44:
                                                                            this.n = Collections.EMPTY_LIST;
                                                                            if (b != 1) {
                                                                                k();
                                                                            } else {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case Token.NUMBER /* 45 */:
                                                                            if (b == 1) {
                                                                                dh0 dh0Var111 = this.m;
                                                                                arrayList = dh0Var111.b;
                                                                                arrayList.add(dh0Var111.d());
                                                                                dh0Var111.c.setLength(0);
                                                                                dh0Var111.a.clear();
                                                                                iMin = Math.min((int) dh0Var111.h, dh0Var111.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case Token.NULL /* 47 */:
                                                                            this.n = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        } else {
                                            i3 = b3 & 246;
                                            if (i3 != 18) {
                                                if (i2 != 17) {
                                                    if ((b3 & 240) != 16) {
                                                        if (i2 != 23) {
                                                            if (i3 == 20) {
                                                                if (b4 == 32) {
                                                                    l(2);
                                                                } else if (b4 != 41) {
                                                                    switch (b4) {
                                                                        case Token.SETPROP /* 37 */:
                                                                            l(1);
                                                                            this.q = (byte) 2;
                                                                            this.m.h = (byte) 2;
                                                                            break;
                                                                        case Token.SETPROP_SUPER /* 38 */:
                                                                            l(1);
                                                                            this.q = (byte) 3;
                                                                            this.m.h = (byte) 3;
                                                                            break;
                                                                        case Token.GETELEM /* 39 */:
                                                                            l(1);
                                                                            this.q = (byte) 4;
                                                                            this.m.h = (byte) 4;
                                                                            break;
                                                                        default:
                                                                            b = this.p;
                                                                            if (b != 0) {
                                                                                if (b4 != 33) {
                                                                                    switch (b4) {
                                                                                        case 44:
                                                                                            this.n = Collections.EMPTY_LIST;
                                                                                            if (b != 1) {
                                                                                                k();
                                                                                            } else {
                                                                                                k();
                                                                                            }
                                                                                            break;
                                                                                        case Token.NUMBER /* 45 */:
                                                                                            if (b == 1) {
                                                                                                dh0 dh0Var112 = this.m;
                                                                                                arrayList = dh0Var112.b;
                                                                                                arrayList.add(dh0Var112.d());
                                                                                                dh0Var112.c.setLength(0);
                                                                                                dh0Var112.a.clear();
                                                                                                iMin = Math.min((int) dh0Var112.h, dh0Var112.d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            k();
                                                                                            break;
                                                                                        case Token.NULL /* 47 */:
                                                                                            this.n = j();
                                                                                            k();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.m.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    l(3);
                                                                }
                                                            }
                                                        } else if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case Token.SETPROP /* 37 */:
                                                                        l(1);
                                                                        this.q = (byte) 2;
                                                                        this.m.h = (byte) 2;
                                                                        break;
                                                                    case Token.SETPROP_SUPER /* 38 */:
                                                                        l(1);
                                                                        this.q = (byte) 3;
                                                                        this.m.h = (byte) 3;
                                                                        break;
                                                                    case Token.GETELEM /* 39 */:
                                                                        l(1);
                                                                        this.q = (byte) 4;
                                                                        this.m.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.p;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case Token.NUMBER /* 45 */:
                                                                                        if (b == 1) {
                                                                                            dh0 dh0Var113 = this.m;
                                                                                            arrayList = dh0Var113.b;
                                                                                            arrayList.add(dh0Var113.d());
                                                                                            dh0Var113.c.setLength(0);
                                                                                            dh0Var113.a.clear();
                                                                                            iMin = Math.min((int) dh0Var113.h, dh0Var113.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case Token.NULL /* 47 */:
                                                                                        this.n = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i2 != 23) {
                                                        if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case Token.SETPROP /* 37 */:
                                                                        l(1);
                                                                        this.q = (byte) 2;
                                                                        this.m.h = (byte) 2;
                                                                        break;
                                                                    case Token.SETPROP_SUPER /* 38 */:
                                                                        l(1);
                                                                        this.q = (byte) 3;
                                                                        this.m.h = (byte) 3;
                                                                        break;
                                                                    case Token.GETELEM /* 39 */:
                                                                        l(1);
                                                                        this.q = (byte) 4;
                                                                        this.m.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.p;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case Token.NUMBER /* 45 */:
                                                                                        if (b == 1) {
                                                                                            dh0 dh0Var114 = this.m;
                                                                                            arrayList = dh0Var114.b;
                                                                                            arrayList.add(dh0Var114.d());
                                                                                            dh0Var114.c.setLength(0);
                                                                                            dh0Var114.a.clear();
                                                                                            iMin = Math.min((int) dh0Var114.h, dh0Var114.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case Token.NULL /* 47 */:
                                                                                        this.n = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case Token.SETPROP /* 37 */:
                                                                    l(1);
                                                                    this.q = (byte) 2;
                                                                    this.m.h = (byte) 2;
                                                                    break;
                                                                case Token.SETPROP_SUPER /* 38 */:
                                                                    l(1);
                                                                    this.q = (byte) 3;
                                                                    this.m.h = (byte) 3;
                                                                    break;
                                                                case Token.GETELEM /* 39 */:
                                                                    l(1);
                                                                    this.q = (byte) 4;
                                                                    this.m.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.p;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case Token.NUMBER /* 45 */:
                                                                                    if (b == 1) {
                                                                                        dh0 dh0Var115 = this.m;
                                                                                        arrayList = dh0Var115.b;
                                                                                        arrayList.add(dh0Var115.d());
                                                                                        dh0Var115.c.setLength(0);
                                                                                        dh0Var115.a.clear();
                                                                                        iMin = Math.min((int) dh0Var115.h, dh0Var115.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case Token.NULL /* 47 */:
                                                                                    this.n = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if ((b3 & 240) != 16) {
                                                    if (i2 != 23) {
                                                        if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case Token.SETPROP /* 37 */:
                                                                        l(1);
                                                                        this.q = (byte) 2;
                                                                        this.m.h = (byte) 2;
                                                                        break;
                                                                    case Token.SETPROP_SUPER /* 38 */:
                                                                        l(1);
                                                                        this.q = (byte) 3;
                                                                        this.m.h = (byte) 3;
                                                                        break;
                                                                    case Token.GETELEM /* 39 */:
                                                                        l(1);
                                                                        this.q = (byte) 4;
                                                                        this.m.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.p;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case Token.NUMBER /* 45 */:
                                                                                        if (b == 1) {
                                                                                            dh0 dh0Var116 = this.m;
                                                                                            arrayList = dh0Var116.b;
                                                                                            arrayList.add(dh0Var116.d());
                                                                                            dh0Var116.c.setLength(0);
                                                                                            dh0Var116.a.clear();
                                                                                            iMin = Math.min((int) dh0Var116.h, dh0Var116.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case Token.NULL /* 47 */:
                                                                                        this.n = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case Token.SETPROP /* 37 */:
                                                                    l(1);
                                                                    this.q = (byte) 2;
                                                                    this.m.h = (byte) 2;
                                                                    break;
                                                                case Token.SETPROP_SUPER /* 38 */:
                                                                    l(1);
                                                                    this.q = (byte) 3;
                                                                    this.m.h = (byte) 3;
                                                                    break;
                                                                case Token.GETELEM /* 39 */:
                                                                    l(1);
                                                                    this.q = (byte) 4;
                                                                    this.m.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.p;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case Token.NUMBER /* 45 */:
                                                                                    if (b == 1) {
                                                                                        dh0 dh0Var117 = this.m;
                                                                                        arrayList = dh0Var117.b;
                                                                                        arrayList.add(dh0Var117.d());
                                                                                        dh0Var117.c.setLength(0);
                                                                                        dh0Var117.a.clear();
                                                                                        iMin = Math.min((int) dh0Var117.h, dh0Var117.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case Token.NULL /* 47 */:
                                                                                    this.n = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i2 != 23) {
                                                    if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case Token.SETPROP /* 37 */:
                                                                    l(1);
                                                                    this.q = (byte) 2;
                                                                    this.m.h = (byte) 2;
                                                                    break;
                                                                case Token.SETPROP_SUPER /* 38 */:
                                                                    l(1);
                                                                    this.q = (byte) 3;
                                                                    this.m.h = (byte) 3;
                                                                    break;
                                                                case Token.GETELEM /* 39 */:
                                                                    l(1);
                                                                    this.q = (byte) 4;
                                                                    this.m.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.p;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case Token.NUMBER /* 45 */:
                                                                                    if (b == 1) {
                                                                                        dh0 dh0Var118 = this.m;
                                                                                        arrayList = dh0Var118.b;
                                                                                        arrayList.add(dh0Var118.d());
                                                                                        dh0Var118.c.setLength(0);
                                                                                        dh0Var118.a.clear();
                                                                                        iMin = Math.min((int) dh0Var118.h, dh0Var118.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case Token.NULL /* 47 */:
                                                                                    this.n = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case Token.SETPROP /* 37 */:
                                                                l(1);
                                                                this.q = (byte) 2;
                                                                this.m.h = (byte) 2;
                                                                break;
                                                            case Token.SETPROP_SUPER /* 38 */:
                                                                l(1);
                                                                this.q = (byte) 3;
                                                                this.m.h = (byte) 3;
                                                                break;
                                                            case Token.GETELEM /* 39 */:
                                                                l(1);
                                                                this.q = (byte) 4;
                                                                this.m.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.p;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case Token.NUMBER /* 45 */:
                                                                                if (b == 1) {
                                                                                    dh0 dh0Var119 = this.m;
                                                                                    arrayList = dh0Var119.b;
                                                                                    arrayList.add(dh0Var119.d());
                                                                                    dh0Var119.c.setLength(0);
                                                                                    dh0Var119.a.clear();
                                                                                    iMin = Math.min((int) dh0Var119.h, dh0Var119.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case Token.NULL /* 47 */:
                                                                                this.n = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i2 != 17) {
                                                if ((b3 & 240) != 16) {
                                                    if (i2 != 23) {
                                                        if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case Token.SETPROP /* 37 */:
                                                                        l(1);
                                                                        this.q = (byte) 2;
                                                                        this.m.h = (byte) 2;
                                                                        break;
                                                                    case Token.SETPROP_SUPER /* 38 */:
                                                                        l(1);
                                                                        this.q = (byte) 3;
                                                                        this.m.h = (byte) 3;
                                                                        break;
                                                                    case Token.GETELEM /* 39 */:
                                                                        l(1);
                                                                        this.q = (byte) 4;
                                                                        this.m.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.p;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case Token.NUMBER /* 45 */:
                                                                                        if (b == 1) {
                                                                                            dh0 dh0Var1110 = this.m;
                                                                                            arrayList = dh0Var1110.b;
                                                                                            arrayList.add(dh0Var1110.d());
                                                                                            dh0Var1110.c.setLength(0);
                                                                                            dh0Var1110.a.clear();
                                                                                            iMin = Math.min((int) dh0Var1110.h, dh0Var1110.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case Token.NULL /* 47 */:
                                                                                        this.n = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case Token.SETPROP /* 37 */:
                                                                    l(1);
                                                                    this.q = (byte) 2;
                                                                    this.m.h = (byte) 2;
                                                                    break;
                                                                case Token.SETPROP_SUPER /* 38 */:
                                                                    l(1);
                                                                    this.q = (byte) 3;
                                                                    this.m.h = (byte) 3;
                                                                    break;
                                                                case Token.GETELEM /* 39 */:
                                                                    l(1);
                                                                    this.q = (byte) 4;
                                                                    this.m.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.p;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case Token.NUMBER /* 45 */:
                                                                                    if (b == 1) {
                                                                                        dh0 dh0Var1111 = this.m;
                                                                                        arrayList = dh0Var1111.b;
                                                                                        arrayList.add(dh0Var1111.d());
                                                                                        dh0Var1111.c.setLength(0);
                                                                                        dh0Var1111.a.clear();
                                                                                        iMin = Math.min((int) dh0Var1111.h, dh0Var1111.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case Token.NULL /* 47 */:
                                                                                    this.n = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i2 != 23) {
                                                    if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case Token.SETPROP /* 37 */:
                                                                    l(1);
                                                                    this.q = (byte) 2;
                                                                    this.m.h = (byte) 2;
                                                                    break;
                                                                case Token.SETPROP_SUPER /* 38 */:
                                                                    l(1);
                                                                    this.q = (byte) 3;
                                                                    this.m.h = (byte) 3;
                                                                    break;
                                                                case Token.GETELEM /* 39 */:
                                                                    l(1);
                                                                    this.q = (byte) 4;
                                                                    this.m.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.p;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case Token.NUMBER /* 45 */:
                                                                                    if (b == 1) {
                                                                                        dh0 dh0Var1112 = this.m;
                                                                                        arrayList = dh0Var1112.b;
                                                                                        arrayList.add(dh0Var1112.d());
                                                                                        dh0Var1112.c.setLength(0);
                                                                                        dh0Var1112.a.clear();
                                                                                        iMin = Math.min((int) dh0Var1112.h, dh0Var1112.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case Token.NULL /* 47 */:
                                                                                    this.n = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case Token.SETPROP /* 37 */:
                                                                l(1);
                                                                this.q = (byte) 2;
                                                                this.m.h = (byte) 2;
                                                                break;
                                                            case Token.SETPROP_SUPER /* 38 */:
                                                                l(1);
                                                                this.q = (byte) 3;
                                                                this.m.h = (byte) 3;
                                                                break;
                                                            case Token.GETELEM /* 39 */:
                                                                l(1);
                                                                this.q = (byte) 4;
                                                                this.m.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.p;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case Token.NUMBER /* 45 */:
                                                                                if (b == 1) {
                                                                                    dh0 dh0Var1113 = this.m;
                                                                                    arrayList = dh0Var1113.b;
                                                                                    arrayList.add(dh0Var1113.d());
                                                                                    dh0Var1113.c.setLength(0);
                                                                                    dh0Var1113.a.clear();
                                                                                    iMin = Math.min((int) dh0Var1113.h, dh0Var1113.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case Token.NULL /* 47 */:
                                                                                this.n = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if ((b3 & 240) != 16) {
                                                if (i2 != 23) {
                                                    if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case Token.SETPROP /* 37 */:
                                                                    l(1);
                                                                    this.q = (byte) 2;
                                                                    this.m.h = (byte) 2;
                                                                    break;
                                                                case Token.SETPROP_SUPER /* 38 */:
                                                                    l(1);
                                                                    this.q = (byte) 3;
                                                                    this.m.h = (byte) 3;
                                                                    break;
                                                                case Token.GETELEM /* 39 */:
                                                                    l(1);
                                                                    this.q = (byte) 4;
                                                                    this.m.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.p;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case Token.NUMBER /* 45 */:
                                                                                    if (b == 1) {
                                                                                        dh0 dh0Var1114 = this.m;
                                                                                        arrayList = dh0Var1114.b;
                                                                                        arrayList.add(dh0Var1114.d());
                                                                                        dh0Var1114.c.setLength(0);
                                                                                        dh0Var1114.a.clear();
                                                                                        iMin = Math.min((int) dh0Var1114.h, dh0Var1114.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case Token.NULL /* 47 */:
                                                                                    this.n = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case Token.SETPROP /* 37 */:
                                                                l(1);
                                                                this.q = (byte) 2;
                                                                this.m.h = (byte) 2;
                                                                break;
                                                            case Token.SETPROP_SUPER /* 38 */:
                                                                l(1);
                                                                this.q = (byte) 3;
                                                                this.m.h = (byte) 3;
                                                                break;
                                                            case Token.GETELEM /* 39 */:
                                                                l(1);
                                                                this.q = (byte) 4;
                                                                this.m.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.p;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case Token.NUMBER /* 45 */:
                                                                                if (b == 1) {
                                                                                    dh0 dh0Var1115 = this.m;
                                                                                    arrayList = dh0Var1115.b;
                                                                                    arrayList.add(dh0Var1115.d());
                                                                                    dh0Var1115.c.setLength(0);
                                                                                    dh0Var1115.a.clear();
                                                                                    iMin = Math.min((int) dh0Var1115.h, dh0Var1115.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case Token.NULL /* 47 */:
                                                                                this.n = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i2 != 23) {
                                                if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case Token.SETPROP /* 37 */:
                                                                l(1);
                                                                this.q = (byte) 2;
                                                                this.m.h = (byte) 2;
                                                                break;
                                                            case Token.SETPROP_SUPER /* 38 */:
                                                                l(1);
                                                                this.q = (byte) 3;
                                                                this.m.h = (byte) 3;
                                                                break;
                                                            case Token.GETELEM /* 39 */:
                                                                l(1);
                                                                this.q = (byte) 4;
                                                                this.m.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.p;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case Token.NUMBER /* 45 */:
                                                                                if (b == 1) {
                                                                                    dh0 dh0Var1116 = this.m;
                                                                                    arrayList = dh0Var1116.b;
                                                                                    arrayList.add(dh0Var1116.d());
                                                                                    dh0Var1116.c.setLength(0);
                                                                                    dh0Var1116.a.clear();
                                                                                    iMin = Math.min((int) dh0Var1116.h, dh0Var1116.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case Token.NULL /* 47 */:
                                                                                this.n = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i3 == 20) {
                                                if (b4 == 32) {
                                                    l(2);
                                                } else if (b4 != 41) {
                                                    switch (b4) {
                                                        case Token.SETPROP /* 37 */:
                                                            l(1);
                                                            this.q = (byte) 2;
                                                            this.m.h = (byte) 2;
                                                            break;
                                                        case Token.SETPROP_SUPER /* 38 */:
                                                            l(1);
                                                            this.q = (byte) 3;
                                                            this.m.h = (byte) 3;
                                                            break;
                                                        case Token.GETELEM /* 39 */:
                                                            l(1);
                                                            this.q = (byte) 4;
                                                            this.m.h = (byte) 4;
                                                            break;
                                                        default:
                                                            b = this.p;
                                                            if (b != 0) {
                                                                if (b4 != 33) {
                                                                    switch (b4) {
                                                                        case 44:
                                                                            this.n = Collections.EMPTY_LIST;
                                                                            if (b != 1) {
                                                                                k();
                                                                            } else {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case Token.NUMBER /* 45 */:
                                                                            if (b == 1) {
                                                                                dh0 dh0Var1117 = this.m;
                                                                                arrayList = dh0Var1117.b;
                                                                                arrayList.add(dh0Var1117.d());
                                                                                dh0Var1117.c.setLength(0);
                                                                                dh0Var1117.a.clear();
                                                                                iMin = Math.min((int) dh0Var1117.h, dh0Var1117.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case Token.NULL /* 47 */:
                                                                            this.n = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        }
                                    } else {
                                        dh0 dh0Var20 = this.m;
                                        iArr = B;
                                        dh0Var20.a((char) iArr[(b3 & 127) - 32]);
                                        if ((b4 & 224) != 0) {
                                            this.m.a((char) iArr[(b4 & 127) - 32]);
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            k();
                            z3 = true;
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.lh0, defpackage.k51
    /* JADX INFO: renamed from: h */
    public final gx6 c() {
        gx6 gx6Var;
        gx6 gx6VarC = super.c();
        if (gx6VarC != null) {
            return gx6VarC;
        }
        long j = this.k;
        if (j == -9223372036854775807L) {
            return null;
        }
        long j2 = this.x;
        if (j2 == -9223372036854775807L || this.e - j2 < j || (gx6Var = (gx6) this.b.pollFirst()) == null) {
            return null;
        }
        this.n = Collections.EMPTY_LIST;
        this.x = -9223372036854775807L;
        mh0 mh0VarF = f();
        long j3 = this.e;
        gx6Var.n = j3;
        gx6Var.q = mh0VarF;
        gx6Var.r = j3;
        return gx6Var;
    }

    @Override // defpackage.lh0
    public final boolean i() {
        return this.n != this.o;
    }

    public final ArrayList j() {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            v11 v11VarC = ((dh0) arrayList.get(i)).c(Integer.MIN_VALUE);
            arrayList2.add(v11VarC);
            if (v11VarC != null) {
                iMin = Math.min(iMin, v11VarC.t);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            v11 v11VarC2 = (v11) arrayList2.get(i2);
            if (v11VarC2 != null) {
                if (v11VarC2.t != iMin) {
                    v11VarC2 = ((dh0) arrayList.get(i2)).c(iMin);
                    v11VarC2.getClass();
                }
                arrayList3.add(v11VarC2);
            }
        }
        return arrayList3;
    }

    public final void k() {
        dh0 dh0Var = this.m;
        dh0Var.g = this.p;
        dh0Var.a.clear();
        dh0Var.b.clear();
        dh0Var.c.setLength(0);
        dh0Var.d = 15;
        dh0Var.e = 0;
        dh0Var.f = 0;
        ArrayList arrayList = this.l;
        arrayList.clear();
        arrayList.add(this.m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(int i) {
        byte b = this.p;
        if (b == i) {
            return;
        }
        this.p = i;
        if (i != 3) {
            k();
            if (b == 3 || i == 1 || i == 0) {
                this.n = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((dh0) arrayList.get(i2)).g = i;
            i2++;
        }
    }
}
