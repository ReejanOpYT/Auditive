package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o25 {
    public final Bitmap a;
    public final ArrayList b;
    public byte c;
    public final ArrayList d;

    public o25(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (bitmap == null || bitmap.isRecycled()) {
            ed0.j("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(q25.e);
        this.a = bitmap;
        arrayList.add(i27.d);
        arrayList.add(i27.e);
        arrayList.add(i27.f);
        arrayList.add(i27.g);
        arrayList.add(i27.h);
        arrayList.add(i27.i);
    }

    public final q25 a() {
        int i;
        char c;
        wn0 wn0Var;
        ArrayList arrayList;
        int i2;
        Bitmap bitmap = this.a;
        if (bitmap == null) {
            hs6.e();
            return null;
        }
        int height = bitmap.getHeight() * bitmap.getWidth();
        double dSqrt = height > 12544 ? Math.sqrt(12544.0d / ((double) height)) : -1.0d;
        Bitmap bitmapCreateScaledBitmap = dSqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmap.getHeight()) * dSqrt), false);
        int width = bitmapCreateScaledBitmap.getWidth();
        int height2 = bitmapCreateScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        byte b = this.c;
        ArrayList arrayList2 = this.d;
        n25[] n25VarArr = arrayList2.isEmpty() ? null : (n25[]) arrayList2.toArray(new n25[arrayList2.size()]);
        xn0 xn0Var = new xn0();
        xn0Var.p = new float[3];
        xn0Var.o = n25VarArr;
        int[] iArr2 = new int[32768];
        xn0Var.n = iArr2;
        int i3 = 0;
        while (true) {
            i = 1;
            if (i3 >= iArr.length) {
                break;
            }
            int i4 = iArr[i3];
            int iE = (xn0.E(Color.green(i4), 8, 5) << 5) | (xn0.E(Color.red(i4), 8, 5) << 10) | xn0.E(Color.blue(i4), 8, 5);
            iArr[i3] = iE;
            iArr2[iE] = iArr2[iE] + 1;
            i3++;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < 32768) {
            if (iArr2[i5] > 0) {
                int iRgb = Color.rgb(xn0.E((i5 >> 10) & 31, 5, 8), xn0.E((i5 >> 5) & 31, 5, 8), xn0.E(i5 & 31, 5, 8));
                float[] fArr = (float[]) xn0Var.p;
                ThreadLocal threadLocal = qo0.a;
                i2 = i;
                qo0.a(Color.red(iRgb), Color.green(iRgb), Color.blue(iRgb), fArr);
                if (xn0Var.K(fArr)) {
                    iArr2[i5] = 0;
                }
            } else {
                i2 = i;
            }
            if (iArr2[i5] > 0) {
                i6++;
            }
            i5++;
            i = i2;
        }
        int i7 = i;
        int[] iArr3 = new int[i6];
        xn0Var.m = iArr3;
        int i8 = 0;
        for (int i9 = 0; i9 < 32768; i9++) {
            if (iArr2[i9] > 0) {
                iArr3[i8] = i9;
                i8++;
            }
        }
        if (i6 <= b) {
            xn0Var.i = new ArrayList();
            for (int i10 = 0; i10 < i6; i10++) {
                int i11 = iArr3[i10];
                ((ArrayList) xn0Var.i).add(new p25(Color.rgb(xn0.E((i11 >> 10) & 31, 5, 8), xn0.E((i11 >> 5) & 31, 5, 8), xn0.E(i11 & 31, 5, 8)), iArr2[i11]));
            }
            c = 2;
        } else {
            c = 2;
            PriorityQueue<wn0> priorityQueue = new PriorityQueue(b, xn0.q);
            priorityQueue.offer(new wn0(xn0Var, 0, ((int[]) xn0Var.m).length - 1));
            while (priorityQueue.size() < b && (wn0Var = (wn0) priorityQueue.poll()) != null) {
                int i12 = wn0Var.b;
                int iMin = wn0Var.a;
                int i13 = i7;
                if ((i12 + 1) - iMin <= i13) {
                    break;
                }
                xn0 xn0Var2 = wn0Var.j;
                if ((i12 + 1) - iMin <= i13) {
                    ed0.l("Can not split a box with only 1 color");
                    throw null;
                }
                int i14 = wn0Var.e - wn0Var.d;
                int i15 = wn0Var.g - wn0Var.f;
                int i16 = wn0Var.i - wn0Var.h;
                int i17 = (i14 < i15 || i14 < i16) ? (i15 < i14 || i15 < i16) ? -1 : -2 : -3;
                int[] iArr4 = (int[]) xn0Var2.m;
                int[] iArr5 = (int[]) xn0Var2.n;
                xn0.D(i17, iMin, i12, iArr4);
                Arrays.sort(iArr4, iMin, wn0Var.b + 1);
                xn0.D(i17, iMin, wn0Var.b, iArr4);
                int i18 = wn0Var.c / 2;
                int i19 = iMin;
                int i20 = 0;
                while (true) {
                    int i21 = wn0Var.b;
                    if (i19 > i21) {
                        break;
                    }
                    i20 += iArr5[iArr4[i19]];
                    if (i20 >= i18) {
                        iMin = Math.min(i21 - 1, i19);
                        break;
                    }
                    i19++;
                }
                wn0 wn0Var2 = new wn0(xn0Var2, iMin + 1, wn0Var.b);
                wn0Var.b = iMin;
                wn0Var.a();
                priorityQueue.offer(wn0Var2);
                priorityQueue.offer(wn0Var);
                i7 = 1;
            }
            ArrayList arrayList3 = new ArrayList(priorityQueue.size());
            for (wn0 wn0Var3 : priorityQueue) {
                xn0 xn0Var3 = wn0Var3.j;
                int[] iArr6 = (int[]) xn0Var3.m;
                int[] iArr7 = (int[]) xn0Var3.n;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                for (int i26 = wn0Var3.a; i26 <= wn0Var3.b; i26++) {
                    int i27 = iArr6[i26];
                    int i28 = iArr7[i27];
                    i23 += i28;
                    i22 = (((i27 >> 10) & 31) * i28) + i22;
                    i24 = (((i27 >> 5) & 31) * i28) + i24;
                    i25 = (i28 * (i27 & 31)) + i25;
                }
                float f = i23;
                p25 p25Var = new p25(Color.rgb(xn0.E(Math.round(i22 / f), 5, 8), xn0.E(Math.round(i24 / f), 5, 8), xn0.E(Math.round(i25 / f), 5, 8)), i23);
                if (!xn0Var.K(p25Var.b())) {
                    arrayList3.add(p25Var);
                }
            }
            xn0Var.i = arrayList3;
        }
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        ArrayList arrayList4 = (ArrayList) xn0Var.i;
        ArrayList arrayList5 = this.b;
        q25 q25Var = new q25(arrayList4, arrayList5);
        int size = arrayList5.size();
        int i29 = 0;
        while (true) {
            SparseBooleanArray sparseBooleanArray = q25Var.c;
            if (i29 >= size) {
                sparseBooleanArray.clear();
                return q25Var;
            }
            i27 i27Var = (i27) arrayList5.get(i29);
            float[] fArr2 = i27Var.c;
            float[] fArr3 = i27Var.a;
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (float f4 : fArr2) {
                if (f4 > 0.0f) {
                    f3 += f4;
                }
            }
            if (f3 != 0.0f) {
                int length = fArr2.length;
                for (int i30 = 0; i30 < length; i30++) {
                    float f5 = fArr2[i30];
                    if (f5 > 0.0f) {
                        fArr2[i30] = f5 / f3;
                    }
                }
            }
            List list = q25Var.a;
            int size2 = list.size();
            float f6 = 0.0f;
            p25 p25Var2 = null;
            int i31 = 0;
            while (i31 < size2) {
                p25 p25Var3 = (p25) list.get(i31);
                float[] fArrB = p25Var3.b();
                float f7 = fArrB[1];
                float f8 = f2;
                float[] fArr4 = i27Var.b;
                if (f7 < fArr3[0] || f7 > fArr3[c]) {
                    arrayList = arrayList5;
                } else {
                    float f9 = fArrB[c];
                    if (f9 < fArr4[0] || f9 > fArr4[c] || sparseBooleanArray.get(p25Var3.d)) {
                        arrayList = arrayList5;
                    } else {
                        float[] fArrB2 = p25Var3.b();
                        p25 p25Var4 = q25Var.d;
                        int i32 = p25Var4 != null ? p25Var4.e : 1;
                        arrayList = arrayList5;
                        float[] fArr5 = i27Var.c;
                        float f10 = fArr5[0];
                        float fAbs = f10 > f8 ? (1.0f - Math.abs(fArrB2[1] - fArr3[1])) * f10 : f8;
                        float f11 = fArr5[1];
                        float fAbs2 = f11 > f8 ? (1.0f - Math.abs(fArrB2[c] - fArr4[1])) * f11 : f8;
                        float f12 = fArr5[c];
                        float f13 = fAbs + fAbs2 + (f12 > f8 ? (p25Var3.e / i32) * f12 : f8);
                        if (p25Var2 == null || f13 > f6) {
                            p25Var2 = p25Var3;
                            f6 = f13;
                        }
                    }
                }
                i31++;
                f2 = f8;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            if (p25Var2 != null) {
                sparseBooleanArray.append(p25Var2.d, true);
            }
            q25Var.b.put(i27Var, p25Var2);
            i29++;
            arrayList5 = arrayList6;
        }
    }
}
