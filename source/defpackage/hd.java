package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hd implements im0 {
    public final Context a;
    public ClipboardManager b;

    public hd(Context context) {
        this.a = context;
    }

    public final ClipboardManager a() {
        ClipboardManager clipboardManager = this.b;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        Object systemService = this.a.getSystemService("clipboard");
        systemService.getClass();
        ClipboardManager clipboardManager2 = (ClipboardManager) systemService;
        this.b = clipboardManager2;
        return clipboardManager2;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    public final ul b() {
        k47 k47Var;
        long j;
        long j2;
        long j3;
        ClipData primaryClip = a().getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        int i = 0;
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        CharSequence text = itemAt != null ? itemAt.getText() : null;
        if (text == null) {
            return null;
        }
        if (!(text instanceof Spanned)) {
            return new ul(text.toString());
        }
        Spanned spanned = (Spanned) text;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        annotationArr.getClass();
        int length = annotationArr.length - 1;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                Annotation annotation = annotationArr[i2];
                if (ua3.m(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    int spanStart = spanned.getSpanStart(annotation);
                    int spanEnd = spanned.getSpanEnd(annotation);
                    String value = annotation.getValue();
                    Parcel parcelObtain = Parcel.obtain();
                    byte[] bArrDecode = Base64.decode(value, i);
                    parcelObtain.unmarshall(bArrDecode, i, bArrDecode.length);
                    parcelObtain.setDataPosition(i);
                    long jW = vn0.g;
                    long jW2 = jW;
                    long jP = o77.c;
                    long jP2 = jP;
                    ac2 ac2Var = null;
                    ub2 ub2Var = null;
                    vb2 vb2Var = null;
                    String string = null;
                    e30 e30Var = null;
                    e67 e67Var = null;
                    k47 k47Var2 = null;
                    bj6 bj6Var = null;
                    while (true) {
                        if (parcelObtain.dataAvail() > 1) {
                            byte b = parcelObtain.readByte();
                            if (b != 1) {
                                int i3 = 2;
                                if (b != 2) {
                                    if (b != 3) {
                                        if (b != 4) {
                                            if (b != 5) {
                                                if (b != 6) {
                                                    if (b != 7) {
                                                        if (b != 8) {
                                                            if (b != 9) {
                                                                if (b != 10) {
                                                                    if (b != 11) {
                                                                        if (b == 12) {
                                                                            if (parcelObtain.dataAvail() < 20) {
                                                                                break;
                                                                            }
                                                                            int i4 = vn0.h;
                                                                            bj6Var = new bj6(parcelObtain.readFloat(), o90.w(parcelObtain.readLong()), (((long) Float.floatToRawIntBits(parcelObtain.readFloat())) << 32) | (((long) Float.floatToRawIntBits(parcelObtain.readFloat())) & 4294967295L));
                                                                        }
                                                                    } else {
                                                                        if (parcelObtain.dataAvail() < 4) {
                                                                            break;
                                                                        }
                                                                        int i5 = parcelObtain.readInt();
                                                                        if ((i5 | 3) != 3) {
                                                                            d43.a("The given mask=" + i5 + " is not recognized by TextDecoration.");
                                                                        }
                                                                        if (i5 == 0) {
                                                                            k47Var = k47.b;
                                                                        } else if (i5 == 1) {
                                                                            k47Var = k47.c;
                                                                        } else if (i5 != 2) {
                                                                            k47Var2 = new k47(i5);
                                                                        } else {
                                                                            k47Var = k47.d;
                                                                        }
                                                                        k47Var2 = k47Var;
                                                                    }
                                                                } else {
                                                                    if (parcelObtain.dataAvail() < 8) {
                                                                        break;
                                                                    }
                                                                    int i6 = vn0.h;
                                                                    jW2 = o90.w(parcelObtain.readLong());
                                                                }
                                                            } else {
                                                                if (parcelObtain.dataAvail() < 8) {
                                                                    break;
                                                                }
                                                                e67Var = new e67(parcelObtain.readFloat(), parcelObtain.readFloat());
                                                            }
                                                        } else {
                                                            if (parcelObtain.dataAvail() < 4) {
                                                                break;
                                                            }
                                                            e30Var = new e30(parcelObtain.readFloat());
                                                        }
                                                    } else {
                                                        if (parcelObtain.dataAvail() < 5) {
                                                            break;
                                                        }
                                                        byte b2 = parcelObtain.readByte();
                                                        if (b2 == 1) {
                                                            j2 = 4294967296L;
                                                            j = 0;
                                                        } else if (b2 == 2) {
                                                            j = 0;
                                                            j2 = 8589934592L;
                                                        } else {
                                                            j = 0;
                                                            j2 = 0;
                                                        }
                                                        jP2 = p77.a(j2, j) ? o77.c : rl6.p(j2, parcelObtain.readFloat());
                                                    }
                                                } else {
                                                    string = parcelObtain.readString();
                                                }
                                            } else {
                                                if (parcelObtain.dataAvail() < 1) {
                                                    break;
                                                }
                                                byte b3 = parcelObtain.readByte();
                                                if (b3 == 0) {
                                                    i3 = 0;
                                                } else if (b3 == 1) {
                                                    i3 = 65535;
                                                } else if (b3 != 3) {
                                                    if (b3 == 2) {
                                                        i3 = 1;
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                }
                                                vb2Var = new vb2(i3);
                                            }
                                        } else {
                                            if (parcelObtain.dataAvail() < 1) {
                                                break;
                                            }
                                            byte b4 = parcelObtain.readByte();
                                            ub2Var = new ub2((b4 != 0 && b4 == 1) ? 1 : 0);
                                        }
                                    } else {
                                        if (parcelObtain.dataAvail() < 4) {
                                            break;
                                        }
                                        ac2Var = new ac2(parcelObtain.readInt());
                                    }
                                } else {
                                    if (parcelObtain.dataAvail() < 5) {
                                        break;
                                    }
                                    byte b5 = parcelObtain.readByte();
                                    if (b5 == 1) {
                                        j3 = 4294967296L;
                                    } else {
                                        j3 = b5 == 2 ? 8589934592L : 0L;
                                    }
                                    jP = p77.a(j3, 0L) ? o77.c : rl6.p(j3, parcelObtain.readFloat());
                                }
                            } else if (parcelObtain.dataAvail() >= 8) {
                                int i7 = vn0.h;
                                jW = o90.w(parcelObtain.readLong());
                            }
                        }
                        break;
                    }
                    arrayList.add(new tl(new as6(jW, jP, ac2Var, ub2Var, vb2Var, (ya2) null, string, jP2, e30Var, e67Var, (ms3) null, jW2, k47Var2, bj6Var, 49152), spanStart, spanEnd));
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                i = 0;
            }
        }
        return new ul(text.toString(), arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    public final void c(ul ulVar) {
        SpannableString spannableString;
        ClipboardManager clipboardManagerA = a();
        List list = ulVar.n;
        pt1 pt1Var = pt1.i;
        List list2 = list == null ? pt1Var : list;
        CharSequence charSequence = ulVar.m;
        if (!list2.isEmpty()) {
            SpannableString spannableString2 = new SpannableString(charSequence);
            xt1 xt1Var = new xt1((byte) 0);
            xt1Var.b = Parcel.obtain();
            if (list == null) {
                list = pt1Var;
            }
            int size = list.size();
            int i = 0;
            while (i < size) {
                tl tlVar = (tl) list.get(i);
                as6 as6Var = (as6) tlVar.a;
                int i2 = tlVar.b;
                int i3 = tlVar.c;
                xt1Var.b.recycle();
                xt1Var.b = Parcel.obtain();
                d67 d67Var = as6Var.a;
                long j = as6Var.l;
                long j2 = as6Var.h;
                int i4 = i;
                long j3 = as6Var.b;
                List list3 = list;
                int i5 = size;
                long jMo22getColor0d7_KjU = d67Var.mo22getColor0d7_KjU();
                long j4 = vn0.g;
                if (hi7.a(jMo22getColor0d7_KjU, j4)) {
                    spannableString = spannableString2;
                } else {
                    xt1Var.a((byte) 1);
                    spannableString = spannableString2;
                    xt1Var.b.writeLong(o90.P(as6Var.a.mo22getColor0d7_KjU()));
                }
                long j5 = o77.c;
                byte b = 2;
                if (!o77.a(j3, j5)) {
                    xt1Var.a((byte) 2);
                    xt1Var.c(j3);
                }
                ac2 ac2Var = as6Var.c;
                if (ac2Var != null) {
                    xt1Var.a((byte) 3);
                    xt1Var.b.writeInt(ac2Var.i);
                }
                ub2 ub2Var = as6Var.d;
                if (ub2Var != null) {
                    int i6 = ub2Var.a;
                    xt1Var.a((byte) 4);
                    xt1Var.a((i6 != 0 && i6 == 1) ? (byte) 1 : (byte) 0);
                }
                vb2 vb2Var = as6Var.e;
                if (vb2Var != null) {
                    int i7 = vb2Var.a;
                    xt1Var.a((byte) 5);
                    if (i7 == 0) {
                        b = 0;
                    } else if (i7 == 65535) {
                        b = 1;
                    } else if (i7 != 1) {
                        if (i7 == 2) {
                            b = 3;
                        } else {
                            b = 0;
                        }
                    }
                    xt1Var.a(b);
                }
                String str = as6Var.g;
                if (str != null) {
                    xt1Var.a((byte) 6);
                    xt1Var.b.writeString(str);
                }
                if (!o77.a(j2, j5)) {
                    xt1Var.a((byte) 7);
                    xt1Var.c(j2);
                }
                e30 e30Var = as6Var.i;
                if (e30Var != null) {
                    float f = e30Var.a;
                    xt1Var.a((byte) 8);
                    xt1Var.b(f);
                }
                e67 e67Var = as6Var.j;
                if (e67Var != null) {
                    xt1Var.a((byte) 9);
                    xt1Var.b(e67Var.a);
                    xt1Var.b(e67Var.b);
                }
                if (!hi7.a(j, j4)) {
                    xt1Var.a((byte) 10);
                    xt1Var.b.writeLong(o90.P(j));
                }
                k47 k47Var = as6Var.m;
                if (k47Var != null) {
                    xt1Var.a((byte) 11);
                    xt1Var.b.writeInt(k47Var.a);
                }
                bj6 bj6Var = as6Var.n;
                if (bj6Var != null) {
                    xt1Var.a((byte) 12);
                    xt1Var.b.writeLong(o90.P(bj6Var.a));
                    long j6 = bj6Var.b;
                    xt1Var.b(Float.intBitsToFloat((int) (j6 >> 32)));
                    xt1Var.b(Float.intBitsToFloat((int) (j6 & 4294967295L)));
                    xt1Var.b(bj6Var.c);
                }
                SpannableString spannableString3 = spannableString;
                spannableString3.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(xt1Var.b.marshall(), 0)), i2, i3, 33);
                i = i4 + 1;
                spannableString2 = spannableString3;
                list = list3;
                size = i5;
            }
            charSequence = spannableString2;
        }
        clipboardManagerA.setPrimaryClip(ClipData.newPlainText("plain text", charSequence));
    }
}
