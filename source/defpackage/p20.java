package defpackage;

import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class p20 {
    public static final n20 e = new n20(-1, false, false);
    public static final byte[] f = {13, 10};
    public static final p20 g = new p20(-1, true, false);
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;

    static {
        new p20(76, false, true);
        new p20(64, false, true);
    }

    public p20(int i, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = i;
        if (z && z2) {
            ed0.j("Failed requirement.");
            throw null;
        }
        this.d = i / 4;
    }

    public static byte[] a(p20 p20Var, String str) {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int length = str.length();
        p20Var.getClass();
        str.getClass();
        d18.r(0, length, str.length());
        byte[] bytes = str.substring(0, length).getBytes(cj0.e);
        bytes.getClass();
        int length2 = bytes.length;
        boolean z = p20Var.b;
        d18.r(0, length2, bytes.length);
        int i5 = 1;
        int i6 = -2;
        if (length2 == 0) {
            i2 = 0;
        } else {
            if (length2 == 1) {
                ed0.j(gn4.l(length2, "Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: "));
                return null;
            }
            if (z) {
                i = length2;
                for (int i7 = 0; i7 < length2; i7++) {
                    int i8 = q20.b[bytes[i7] & 255];
                    if (i8 < 0) {
                        if (i8 == -2) {
                            i -= length2 - i7;
                            break;
                        }
                        i--;
                    }
                }
            } else if (bytes[length2 - 1] == 61) {
                i = length2 - 1;
                if (bytes[length2 - 2] == 61) {
                    i = length2 - 2;
                }
            } else {
                i = length2;
            }
            i2 = (int) ((((long) i) * 6) / 8);
        }
        byte[] bArr = new byte[i2];
        int[] iArr = p20Var.a ? q20.d : q20.b;
        int i9 = -8;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = -8;
        while (true) {
            i5 = i5;
            if (i10 >= length2) {
                i3 = 0;
                break;
            }
            if (i13 == i9) {
                i4 = 8;
                int i14 = i10 + 3;
                if (i14 < length2) {
                    int i15 = i10 + 4;
                    int i16 = (iArr[bytes[i10] & 255] << 18) | (iArr[bytes[i10 + 1] & 255] << 12) | (iArr[bytes[i10 + 2] & 255] << 6) | iArr[bytes[i14] & 255];
                    if (i16 >= 0) {
                        bArr[i12] = (byte) (i16 >> 16);
                        int i17 = i12 + 2;
                        bArr[i12 + 1] = (byte) (i16 >> 8);
                        i12 += 3;
                        bArr[i17] = (byte) i16;
                        i10 = i15;
                    }
                }
                i6 = -2;
                i9 = -8;
            } else {
                i4 = 8;
            }
            int i18 = bytes[i10] & 255;
            int i19 = iArr[i18];
            if (i19 >= 0) {
                c = '=';
                i10++;
                i11 = (i11 << 6) | i19;
                int i20 = i13 + 6;
                if (i20 >= 0) {
                    bArr[i12] = (byte) (i11 >>> i20);
                    i11 &= (i5 << i20) - 1;
                    i13 -= 2;
                    i12++;
                } else {
                    i13 = i20;
                }
            } else {
                if (i19 == -2) {
                    if (i13 == -8) {
                        ed0.j(gn4.l(i10, "Redundant pad character at index "));
                        return null;
                    }
                    if (i13 == -6) {
                        i10++;
                    } else if (i13 != -4) {
                        if (i13 != -2) {
                            ed0.l("Unreachable");
                            return null;
                        }
                        i10++;
                    } else {
                        int i21 = i10 + 1;
                        if (z) {
                            while (i21 < length2) {
                                if (q20.b[bytes[i21] & 255] != -1) {
                                    break;
                                }
                                i21++;
                            }
                        }
                        if (i21 == length2 || bytes[i21] != 61) {
                            ed0.j(gn4.l(i21, "Missing one pad character at index "));
                            return null;
                        }
                        i10 = i21 + 1;
                    }
                    i3 = i5;
                    i6 = -2;
                    break;
                }
                c = '=';
                if (!z) {
                    char c2 = (char) i18;
                    kh7.k(i4);
                    String string = Integer.toString(i18, i4);
                    string.getClass();
                    throw new IllegalArgumentException("Invalid symbol '" + c2 + "'(" + string + ") at index " + i10);
                }
                i10++;
            }
            i6 = -2;
            i9 = -8;
        }
        if (i13 == i6) {
            ed0.j("The last unit of input does not have enough bits");
            return null;
        }
        if (i13 != -8 && i3 == 0) {
            ed0.j("The padding option is set to PRESENT, but the input is not properly padded");
            return null;
        }
        if (i11 != 0) {
            ed0.j("The pad bits must be zeros");
            return null;
        }
        if (z) {
            while (i10 < length2) {
                if (q20.b[bytes[i10] & 255] != -1) {
                    break;
                }
                i10++;
            }
        }
        if (i10 >= length2) {
            if (i12 == i2) {
                return bArr;
            }
            ed0.l("Check failed.");
            return null;
        }
        int i22 = bytes[i10] & 255;
        StringBuilder sb = new StringBuilder("Symbol '");
        sb.append((char) i22);
        sb.append("'(");
        kh7.k(8);
        String string2 = Integer.toString(i22, 8);
        string2.getClass();
        sb.append(string2);
        sb.append(") at index ");
        ed0.j(gn4.n(i10 - 1, " is prohibited after the pad character", sb));
        return null;
    }

    public static String b(p20 p20Var, byte[] bArr) {
        int i;
        int length = bArr.length;
        p20Var.getClass();
        d18.r(0, length, bArr.length);
        int iC = p20Var.c(length);
        byte[] bArr2 = new byte[iC];
        d18.r(0, length, bArr.length);
        int iC2 = p20Var.c(length);
        if (iC < 0) {
            ed0.k(gn4.l(iC, "destination offset: 0, destination size: "));
            return null;
        }
        if (iC2 < 0 || iC2 > iC) {
            ed0.k(oj5.k("The destination array does not have enough capacity, destination offset: 0, destination size: ", iC, ", capacity needed: ", iC2));
            return null;
        }
        byte[] bArr3 = p20Var.a ? q20.c : q20.a;
        int i2 = p20Var.b ? p20Var.d : ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = i3 + 2;
            if (i >= length) {
                break;
            }
            int iMin = Math.min((length - i3) / 3, i2);
            for (int i5 = 0; i5 < iMin; i5++) {
                int i6 = bArr[i3] & 255;
                int i7 = i3 + 2;
                int i8 = bArr[i3 + 1] & 255;
                i3 += 3;
                int i9 = (i8 << 8) | (i6 << 16) | (bArr[i7] & 255);
                bArr2[i4] = bArr3[i9 >>> 18];
                bArr2[i4 + 1] = bArr3[(i9 >>> 12) & 63];
                int i10 = i4 + 3;
                bArr2[i4 + 2] = bArr3[(i9 >>> 6) & 63];
                i4 += 4;
                bArr2[i10] = bArr3[i9 & 63];
            }
            if (iMin == i2 && i3 != length) {
                int i11 = i4 + 1;
                byte[] bArr4 = f;
                bArr2[i4] = bArr4[0];
                i4 += 2;
                bArr2[i11] = bArr4[1];
            }
        }
        int i12 = length - i3;
        if (i12 == 1) {
            int i13 = (bArr[i3] & 255) << 4;
            bArr2[i4] = bArr3[i13 >>> 6];
            bArr2[i4 + 1] = bArr3[i13 & 63];
            bArr2[i4 + 2] = 61;
            bArr2[i4 + 3] = 61;
            i3++;
        } else if (i12 == 2) {
            int i14 = ((bArr[i3 + 1] & 255) << 2) | ((bArr[i3] & 255) << 10);
            bArr2[i4] = bArr3[i14 >>> 12];
            bArr2[i4 + 1] = bArr3[(i14 >>> 6) & 63];
            bArr2[i4 + 2] = bArr3[i14 & 63];
            bArr2[i4 + 3] = 61;
            i3 = i;
        }
        if (i3 == length) {
            return new String(bArr2, cj0.e);
        }
        ed0.l("Check failed.");
        return null;
    }

    public final int c(int i) {
        int iB = (i / 3) * 4;
        if (i % 3 != 0) {
            iB += 4;
        }
        if (iB < 0) {
            ed0.j("Input is too big");
            return 0;
        }
        if (this.b) {
            iB = g21.B(iB - 1, this.c, 2, iB);
        }
        if (iB >= 0) {
            return iB;
        }
        ed0.j("Input is too big");
        return 0;
    }
}
