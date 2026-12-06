package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Log;
import com.auditive.app.LastWaveApplication;
import com.auditive.app.R;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fc8 implements ey0, kz0, uw6, iq6, f70 {
    public static fc8 m;
    public static volatile v63 n;
    public static volatile fc8 s;
    public final /* synthetic */ byte i;
    public static final fc8 o = new fc8(2);
    public static final /* synthetic */ fc8 p = new fc8(3);
    public static final fa0 q = new fa0(null);
    public static final Object r = new Object();
    public static final fc8 t = new fc8(5);
    public static final fc8 u = new fc8(6);
    public static final fc8 v = new fc8(7);
    public static final /* synthetic */ fc8 w = new fc8(8);
    public static final /* synthetic */ fc8 x = new fc8(9);
    public static final fc8 y = new fc8(10);
    public static final fc8 z = new fc8(11);
    public static final fc8 A = new fc8(12);
    public static final fc8 B = new fc8(13);
    public static final fc8 C = new fc8(15);
    public static final fc8 D = new fc8(16);
    public static final fc8 E = new fc8(17);
    public static final fc8 F = new fc8(18);
    public static final fc8 G = new fc8(19);
    public static final fc8 H = new fc8(20);
    public static final fc8 I = new fc8(21);
    public static final fc8 J = new fc8(22);
    public static final fc8 K = new fc8(23);
    public static final fc8 L = new fc8(24);
    public static final fc8 M = new fc8(25);
    public static final fc8 N = new fc8(26);
    public static final fc8 O = new fc8(27);
    public static final fc8 P = new fc8(28);
    public static final fc8 Q = new fc8(29);

    public fc8() {
        this.i = (byte) 4;
        new ConcurrentHashMap();
    }

    public static StaticLayout f(CharSequence charSequence, TextPaint textPaint, int i, boolean z2, float f) {
        float f2;
        charSequence.getClass();
        Layout.Alignment alignment = z2 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        int iMax = Math.max(i, 10);
        if (iMax > 0) {
            List<String> listU0 = wv6.u0(charSequence, new String[]{"\n"}, 6);
            ArrayList arrayList = new ArrayList();
            for (String str : listU0) {
                float f3 = iMax;
                if (textPaint.measureText(str) <= f3) {
                    arrayList.add(str);
                } else {
                    List<String> listU1 = wv6.u0(str, new String[]{Stream.ID_UNKNOWN}, 6);
                    if (listU1.size() <= 1) {
                        arrayList.add(str);
                    } else {
                        StringBuilder sb = new StringBuilder();
                        for (String str2 : listU1) {
                            String str3 = sb.length() == 0 ? str2 : ((Object) sb) + Stream.ID_UNKNOWN + str2;
                            if (textPaint.measureText(str3) <= f3) {
                                sb = new StringBuilder(str3);
                            } else if (sb.length() > 0) {
                                arrayList.add(sb.toString());
                                sb = new StringBuilder(str2);
                            } else {
                                arrayList.add(str2);
                            }
                        }
                        if (sb.length() > 0) {
                            arrayList.add(sb.toString());
                        }
                    }
                }
            }
            charSequence = on0.s0(arrayList, "\n", null, null, null, 62);
        }
        CharSequence charSequence2 = charSequence;
        try {
            f2 = f;
            try {
                StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint, iMax).setAlignment(alignment).setLineSpacing(0.0f, f2).setIncludePad(true).build();
                staticLayoutBuild.getClass();
                return staticLayoutBuild;
            } catch (Throwable unused) {
                return new StaticLayout(charSequence2, 0, charSequence2.length(), textPaint, iMax, alignment, f2, 0.0f, true);
            }
        } catch (Throwable unused2) {
            f2 = f;
        }
    }

    public static void h(Canvas canvas, Context context, int i, int i2, float f, int i3) {
        float f2 = i2 - (60.0f * f);
        float f3 = 64.0f * f;
        int iD = u14.D(f3);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(l(context, 750));
        textPaint.setTextSize(f3);
        textPaint.setColor(i3);
        float f4 = iD;
        float f5 = f4 / 2.0f;
        i(canvas, context, i + f5, f2 - f5, iD, i3);
        canvas.drawText("Auditive", i + iD + (f * 14.0f), f2 - (f4 * 0.18f), textPaint);
    }

    public static void i(Canvas canvas, Context context, float f, float f2, int i, int i2) {
        Object dx5Var;
        try {
            dx5Var = context.getDrawable(R.drawable.ic_lastwave_logo_mono);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = null;
        }
        Drawable drawable = (Drawable) dx5Var;
        if (drawable == null) {
            return;
        }
        float f3 = i / 2;
        drawable.setBounds((int) (f - f3), (int) (f2 - f3), (int) (f + f3), (int) (f2 + f3));
        drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        drawable.draw(canvas);
    }

    public static int j(int i) {
        switch (i) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            case 13:
            case 19:
            default:
                cr4.m();
                return 0;
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
            case 20:
                return 63750;
        }
    }

    public static Bitmap k(Bitmap bitmap, float f, int i, int i2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, i, i2), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, i, i2), paint);
        return bitmapCreateBitmap;
    }

    public static Typeface l(Context context, int i) {
        context.getClass();
        try {
            Typeface typefaceA = ow5.a(context);
            if (typefaceA != null) {
                typefaceA = Typeface.create(typefaceA, i, false);
            } else if (typefaceA == null) {
                typefaceA = Typeface.create(Typeface.DEFAULT, i >= 600 ? 1 : 0);
            }
            typefaceA.getClass();
            return typefaceA;
        } catch (Throwable unused) {
            Typeface typefaceCreate = Typeface.create(Typeface.DEFAULT, i < 600 ? 0 : 1);
            typefaceCreate.getClass();
            return typefaceCreate;
        }
    }

    public static String m(Context context) {
        Object dx5Var;
        StringBuilder sb = new StringBuilder();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            dx5Var = packageInfo.versionName + " (" + packageInfo.getLongVersionCode() + ")";
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (ex5.a(dx5Var) != null) {
            dx5Var = "unknown";
        }
        sb.append("Auditive " + ((String) dx5Var) + " — operational log");
        sb.append('\n');
        sb.append("Session started " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date()));
        sb.append('\n');
        return sb.toString();
    }

    public static void n(LastWaveApplication lastWaveApplication) {
        gt3 gt3Var;
        try {
            Context applicationContext = lastWaveApplication.getApplicationContext();
            if (applicationContext != null) {
                lastWaveApplication = applicationContext;
            }
            try {
                bc1.e = (lastWaveApplication.getApplicationInfo().flags & 2) != 0;
                Context applicationContext2 = lastWaveApplication.getApplicationContext();
                if (applicationContext2 == null) {
                    applicationContext2 = lastWaveApplication;
                }
                bc1.g = applicationContext2.getSharedPreferences("diagnostics", 0);
                SharedPreferences sharedPreferences = bc1.g;
                bc1.f = sharedPreferences != null ? sharedPreferences.getBoolean("verbose_logging", false) : false;
            } catch (Throwable unused) {
            }
            m71 m71Var = new m71((byte) 25);
            File filesDir = lastWaveApplication.getFilesDir();
            filesDir.getClass();
            lt3 lt3Var = new lt3(c62.X(filesDir, "diagnostics/logs"), new ft3(), m(lastWaveApplication));
            m71 m71Var2 = new m71((byte) 24);
            nt3 nt3Var = new nt3(lt3Var, m71Var2, m71Var);
            ThreadLocal threadLocal = f01.a;
            Context applicationContext3 = lastWaveApplication.getApplicationContext();
            if (applicationContext3 != null) {
                lastWaveApplication = applicationContext3;
            }
            f01.b = lastWaveApplication;
            f01.c = m71Var;
            n = new v63(m71Var2, nt3Var, m71Var);
            if (!nt3Var.e) {
                nt3Var.e = true;
                Thread thread = new Thread(new e0(nt3Var, (byte) 15), "auditive-log-writer");
                thread.setDaemon(true);
                thread.start();
            }
            nt3Var.a();
            if (bc1.f) {
                gt3Var = gt3.n;
            } else {
                gt3Var = bc1.e ? gt3.o : gt3.q;
            }
            o(gt3.p, "AppLog", "Diagnostics ready; disk logging from " + gt3Var.name(), null);
        } catch (Throwable unused2) {
        }
    }

    public static void o(gt3 gt3Var, String str, String str2, Throwable th) {
        gt3 gt3Var2;
        int iOrdinal = gt3Var.ordinal();
        if (iOrdinal == 0) {
            Log.v(str, str2, th);
        } else if (iOrdinal == 1) {
            Log.d(str, str2, th);
        } else if (iOrdinal == 2) {
            Log.i(str, str2, th);
        } else if (iOrdinal == 3) {
            Log.w(str, str2, th);
        } else {
            if (iOrdinal != 4) {
                ed0.b();
                return;
            }
            Log.e(str, str2, th);
        }
        v63 v63Var = n;
        if (v63Var == null) {
            return;
        }
        if (bc1.f) {
            gt3Var2 = gt3.n;
        } else {
            gt3Var2 = bc1.e ? gt3.o : gt3.q;
        }
        if (gt3Var.i >= gt3Var2.i) {
            m71 m71Var = (m71) v63Var.m;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String name = Thread.currentThread().getName();
            name.getClass();
            if (((ArrayBlockingQueue) m71Var.m).offer(new ht3(jCurrentTimeMillis, gt3Var, str, name, str2, th))) {
                return;
            }
            ((AtomicLong) m71Var.n).incrementAndGet();
        }
    }

    public static Bitmap p(Context context, ck6 ck6Var) {
        wf0 wf0Var;
        int i;
        bk6 bk6Var;
        bk6 bk6Var2;
        bk6 bk6Var3;
        int i2;
        Canvas canvas;
        int i3;
        int i4;
        int iD;
        int iD2;
        rc1 rc1Var;
        Canvas canvas2;
        float f;
        float f2 = ck6Var.k;
        String str = ck6Var.d;
        String str2 = ck6Var.c;
        boolean z2 = ck6Var.j;
        Bitmap bitmap = ck6Var.e;
        wf0 wf0Var2 = ck6Var.a;
        rc1 rc1Var2 = ck6Var.h;
        int i5 = rc1Var2.e;
        int i6 = rc1Var2.a;
        int i7 = rc1Var2.c;
        int i8 = rc1Var2.b;
        int iD3 = u14.D(1080.0f * f2);
        if (iD3 < 320) {
            iD3 = 320;
        }
        float f3 = iD3;
        int iD4 = u14.D(1.0f * f3);
        int iD5 = u14.D((16.0f * f3) / 9.0f);
        float f4 = 60.0f * f2;
        int iD6 = u14.D(f4);
        int i9 = iD3 - (iD6 * 2);
        Typeface typefaceL = l(context, 700);
        Typeface typefaceL2 = l(context, 450);
        int iD7 = u14.D(f4);
        int iD8 = u14.D(f4);
        float f5 = 64.0f * f2;
        int iD9 = u14.D(f5);
        List<fk6> list = ck6Var.b;
        if (wf0Var2 == wf0.m) {
            int iD10 = u14.D(180.0f * f2);
            int iD11 = (i9 - iD10) - u14.D(24.0f * f2);
            i = iD6;
            if (iD11 < 100) {
                iD11 = 100;
            }
            wf0Var = wf0Var2;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTypeface(typefaceL);
            textPaint.setTextSize(f2 * 46.0f);
            textPaint.setColor(i8);
            StaticLayout staticLayoutF = f(str2, textPaint, iD11, z2, 1.15f);
            TextPaint textPaint2 = new TextPaint(1);
            textPaint2.setTypeface(typefaceL2);
            textPaint2.setTextSize(f2 * 40.0f);
            textPaint2.setColor(i7);
            StaticLayout staticLayoutF2 = f(str, textPaint2, iD11, z2, 1.15f);
            int iMax = Math.max(iD10, staticLayoutF2.getHeight() + u14.D(8.0f * f2) + staticLayoutF.getHeight());
            int iD12 = u14.D(32.0f * f2) + u14.D(26.0f * f2);
            float f6 = 84.0f * f2;
            int iD13 = u14.D(f6);
            float f7 = 52.0f * f2;
            bk6Var = null;
            while (true) {
                if (f6 >= f7) {
                    TextPaint textPaint3 = new TextPaint(1);
                    textPaint3.setTypeface(typefaceL);
                    textPaint3.setTextSize(f6);
                    textPaint3.setColor(i8);
                    ArrayList arrayList = new ArrayList(pn0.S(list, 10));
                    for (fk6 fk6Var : list) {
                        arrayList.add(f(fk6Var.a, textPaint3, i9, fk6Var.b, 1.18f));
                        iD12 = iD12;
                        f6 = f6;
                    }
                    float f8 = f6;
                    int i10 = iD12;
                    float f9 = f8 * 0.45f;
                    double height = 0.0d;
                    for (Iterator it = arrayList.iterator(); it.hasNext(); it = it) {
                        height += (double) ((StaticLayout) it.next()).getHeight();
                        iD13 = iD13;
                    }
                    int i11 = iD13;
                    int size = arrayList.size() - 1;
                    if (size < 0) {
                        size = 0;
                    }
                    int iC = u14.C(height + ((double) (size * f9)));
                    int i12 = iD7 + iMax + i10 + iC + i11 + iD9 + iD8;
                    bk6Var2 = new bk6(f8, arrayList, iC, i12, iMax, staticLayoutF, staticLayoutF2);
                    if (bk6Var == null || i12 <= iD5) {
                        bk6Var = bk6Var2;
                    }
                    if (i12 <= iD5) {
                        bk6Var3 = bk6Var2;
                    } else {
                        f6 = f8 - (f2 * 2.0f);
                        iD12 = i10;
                        iD13 = i11;
                    }
                } else {
                    bk6Var.getClass();
                    bk6Var3 = bk6Var;
                }
            }
        } else {
            wf0Var = wf0Var2;
            i = iD6;
            int iD14 = u14.D(680.0f * f2);
            float f10 = 28.0f * f2;
            int iD15 = u14.D(f10);
            TextPaint textPaint4 = new TextPaint(1);
            textPaint4.setTypeface(typefaceL);
            textPaint4.setTextSize(f2 * 46.0f);
            textPaint4.setColor(i8);
            StaticLayout staticLayoutF3 = f(str2, textPaint4, i9, z2, 1.15f);
            TextPaint textPaint5 = new TextPaint(1);
            textPaint5.setTypeface(typefaceL2);
            textPaint5.setTextSize(f2 * 40.0f);
            textPaint5.setColor(i7);
            StaticLayout staticLayoutF4 = f(str, textPaint5, i9, z2, 1.15f);
            int height2 = staticLayoutF4.getHeight() + u14.D(8.0f * f2) + staticLayoutF3.getHeight();
            int iD16 = u14.D(f10) + u14.D(24.0f * f2);
            int iD17 = u14.D(72.0f * f2);
            float f11 = 44.0f * f2;
            float f12 = f5;
            bk6Var = null;
            while (true) {
                if (f12 >= f11) {
                    TextPaint textPaint6 = new TextPaint(1);
                    textPaint6.setTypeface(typefaceL);
                    textPaint6.setTextSize(f12);
                    textPaint6.setColor(i8);
                    int i13 = iD16;
                    int i14 = height2;
                    ArrayList arrayList2 = new ArrayList(pn0.S(list, 10));
                    for (Iterator it2 = list.iterator(); it2.hasNext(); it2 = it2) {
                        fk6 fk6Var2 = (fk6) it2.next();
                        arrayList2.add(f(fk6Var2.a, textPaint6, i9, fk6Var2.b, 1.18f));
                        list = list;
                    }
                    List list2 = list;
                    float f13 = f12 * 0.45f;
                    Iterator it3 = arrayList2.iterator();
                    double height3 = 0.0d;
                    while (it3.hasNext()) {
                        height3 += (double) ((StaticLayout) it3.next()).getHeight();
                        iD17 = iD17;
                    }
                    int i15 = iD17;
                    int size2 = arrayList2.size() - 1;
                    if (size2 < 0) {
                        size2 = 0;
                    }
                    int iC2 = u14.C(height3 + ((double) (size2 * f13)));
                    int i16 = iD7 + iD14 + iD15 + i14 + i13 + iC2 + i15 + iD9 + iD8;
                    float f14 = f12;
                    bk6Var2 = new bk6(f14, arrayList2, iC2, i16, iD14, staticLayoutF3, staticLayoutF4);
                    if (bk6Var == null || i16 <= iD5) {
                        bk6Var = bk6Var2;
                    }
                    if (i16 <= iD5) {
                        bk6Var3 = bk6Var2;
                    } else {
                        f12 = f14 - (f2 * 2.0f);
                        iD17 = i15;
                        iD16 = i13;
                        height2 = i14;
                        list = list2;
                    }
                } else {
                    bk6Var.getClass();
                    bk6Var3 = bk6Var;
                }
            }
        }
        ArrayList<StaticLayout> arrayList3 = bk6Var3.b;
        float f15 = bk6Var3.a;
        StaticLayout staticLayout = bk6Var3.g;
        StaticLayout staticLayout2 = bk6Var3.f;
        int i17 = bk6Var3.e;
        int iM = zc1.m(bk6Var3.d, iD4, iD5);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iD3, iM, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas3 = new Canvas(bitmapCreateBitmap);
        if (wf0Var == wf0.i) {
            int i18 = i6 | (-16777216);
            float[] fArr = new float[3];
            Color.colorToHSV(i18, fArr);
            float f16 = fArr[2] * 0.82f;
            fArr[2] = f16 >= 0.08f ? f16 : 0.08f;
            int iHSVToColor = Color.HSVToColor(255, fArr) | (-16777216);
            canvas3.drawColor(i18);
            Paint paint = new Paint(1);
            float f17 = iM;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f17, new int[]{i18, iHSVToColor}, (float[]) null, Shader.TileMode.CLAMP));
            canvas3.drawRect(0.0f, 0.0f, f3, f17, paint);
            float f18 = f2 * 32.0f;
            int i19 = i;
            float f19 = i19;
            float f20 = i17;
            RectF rectF = new RectF(f19, f4, i19 + i17, f4 + f20);
            if (bitmap == null || bitmap.isRecycled()) {
                Paint paint2 = new Paint(1);
                paint2.setColor(Color.argb(40, 255, 255, 255));
                canvas3.drawRoundRect(rectF, f18, f18, paint2);
                rc1Var = rc1Var2;
                canvas2 = canvas3;
                f = f20;
                i(canvas2, context, rectF.centerX(), rectF.centerY(), u14.D(80.0f * f2), rc1Var.b);
            } else {
                canvas3.drawBitmap(k(bitmap, f18, i17, i17), rectF.left, rectF.top, (Paint) null);
                rc1Var = rc1Var2;
                canvas2 = canvas3;
                f = f20;
            }
            float f21 = 28.0f * f2;
            float f22 = f + f21 + f4;
            canvas2.save();
            canvas2.translate(f19, f22);
            staticLayout2.draw(canvas2);
            canvas2.restore();
            float height4 = (8.0f * f2) + staticLayout2.getHeight() + f22;
            canvas2.save();
            canvas2.translate(f19, height4);
            staticLayout.draw(canvas2);
            canvas2.restore();
            float height5 = (24.0f * f2) + staticLayout.getHeight() + height4;
            Paint paint3 = new Paint(1);
            paint3.setColor(i5);
            paint3.setStrokeWidth(f2 * 2.0f);
            canvas2.drawLine(f19, height5, iD3 - i19, height5, paint3);
            float f23 = f15 * 0.45f;
            float height6 = height5 + f21;
            for (StaticLayout staticLayout3 : arrayList3) {
                canvas2.save();
                canvas2.translate(f19, height6);
                staticLayout3.draw(canvas2);
                canvas2.restore();
                height6 += staticLayout3.getHeight() + f23;
            }
            h(canvas2, context, i19, iM, f2, rc1Var.d);
            return bitmapCreateBitmap;
        }
        int i20 = i;
        if (!ck6Var.i || bitmap == null || bitmap.isRecycled()) {
            i2 = iM;
            canvas = canvas3;
            int i21 = i6 | (-16777216);
            float[] fArr2 = new float[3];
            Color.colorToHSV(i21, fArr2);
            float f24 = fArr2[2] * 0.82f;
            fArr2[2] = f24 >= 0.08f ? f24 : 0.08f;
            int iHSVToColor2 = Color.HSVToColor(255, fArr2) | (-16777216);
            canvas.drawColor(i21);
            Paint paint4 = new Paint(1);
            float f25 = i2;
            paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f25, new int[]{i21, iHSVToColor2}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, f3, f25, paint4);
        } else {
            int width = bitmap.getWidth();
            int height7 = bitmap.getHeight();
            float f26 = width;
            float f27 = height7;
            float f28 = f26 / f27;
            float f29 = iM;
            float f30 = f3 / f29;
            if (f28 > f30) {
                iD2 = u14.D(f27 * f30);
                iD = height7;
            } else {
                iD = u14.D(f26 / f30);
                iD2 = width;
            }
            int i22 = (width - iD2) / 2;
            int i23 = (height7 - iD) / 2;
            canvas3.drawBitmap(bitmap, new Rect(i22, i23, i22 + iD2, i23 + iD), new Rect(0, 0, iD3, iM), new Paint(3));
            canvas3.drawColor(Integer.MIN_VALUE);
            Paint paint5 = new Paint(1);
            paint5.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f29, new int[]{1711276032, 268435456, -2013265920}, new float[]{0.0f, 0.4f, 1.0f}, Shader.TileMode.CLAMP));
            i2 = iM;
            canvas3.drawRect(0.0f, 0.0f, f3, f29, paint5);
            canvas = canvas3;
        }
        int iD18 = u14.D(180.0f * f2);
        float f31 = 22.0f * f2;
        int i24 = i20 + iD18;
        float fD = u14.D(24.0f * f2) + i24;
        if (bitmap == null || bitmap.isRecycled()) {
            RectF rectF2 = new RectF(i20, f4, i24, iD18 + f4);
            Paint paint6 = new Paint(1);
            paint6.setColor(Color.argb(40, 255, 255, 255));
            canvas.drawRoundRect(rectF2, f31, f31, paint6);
            i3 = r2;
            i4 = i20;
            i(canvas, context, rectF2.centerX(), rectF2.centerY(), u14.D(48.0f * f2), rc1Var2.b);
        } else {
            canvas.drawBitmap(k(bitmap, f31, iD18, iD18), i20, f4, (Paint) null);
            i3 = i5;
            i4 = i20;
        }
        float f32 = 8.0f * f2;
        int height8 = staticLayout.getHeight() + u14.D(f32) + staticLayout2.getHeight();
        float f33 = r6 + (iD18 > height8 ? (iD18 - height8) / 2.0f : 0.0f);
        canvas.save();
        canvas.translate(fD, f33);
        staticLayout2.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(fD, f33 + staticLayout2.getHeight() + f32);
        staticLayout.draw(canvas);
        canvas.restore();
        float f34 = (26.0f * f2) + i17 + r6;
        Paint paint7 = new Paint(1);
        paint7.setColor(i3);
        paint7.setStrokeWidth(f2 * 2.0f);
        float f35 = i4;
        canvas.drawLine(f35, f34, iD3 - i4, f34, paint7);
        float f36 = (32.0f * f2) + f34;
        float f37 = f15 * 0.45f;
        float f38 = ((i2 - f36) - bk6Var3.c) - (f5 + f4);
        if (f38 > 40.0f * f2) {
            f36 = (f38 * 0.35f) + f36;
        }
        float height9 = f36;
        for (StaticLayout staticLayout4 : arrayList3) {
            canvas.save();
            canvas.translate(f35, height9);
            staticLayout4.draw(canvas);
            canvas.restore();
            height9 += staticLayout4.getHeight() + f37;
        }
        h(canvas, context, i4, i2, f2, rc1Var2.d);
        return bitmapCreateBitmap;
    }

    public void a(Drawable drawable, ct0 ct0Var, int i) {
        dh2 dh2Var = (dh2) ct0Var;
        dh2Var.d0(257732500);
        byte b = 4;
        int i2 = (dh2Var.h(drawable) ? 4 : 2) | i;
        byte b2 = 0;
        if (dh2Var.S(i2 & 1, (i2 & 3) != 2)) {
            me4 me4VarM = kn6.m(je4.a, xx0.e);
            boolean zH = dh2Var.h(drawable);
            Object objP = dh2Var.P();
            if (zH || objP == bt0.a) {
                objP = new z37(drawable, b2);
                dh2Var.l0(objP);
            }
            n70.a(l13.t(me4VarM, (sf2) objP), dh2Var, 0);
        } else {
            dh2Var.V();
        }
        jr5 jr5VarU = dh2Var.u();
        if (jr5VarU != null) {
            jr5VarU.d = new lg6(this, drawable, i, b);
        }
    }

    @Override // defpackage.uw6
    public void b(tw6 tw6Var) {
        tw6Var.clear();
    }

    @Override // defpackage.iq6
    public boolean c(Object obj, Object obj2) {
        return obj == obj2;
    }

    @Override // defpackage.uw6
    public boolean d(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.f70
    public long e(zk0 zk0Var, int i) {
        return ((q67) zk0Var.e).j(i);
    }

    @Override // defpackage.ey0
    public Object g(Object obj) {
        vw5 vw5Var = (vw5) obj;
        try {
            t80 t80Var = new t80();
            vw5Var.j().D(t80Var);
            return new lq5(vw5Var.h(), vw5Var.e(), t80Var, (byte) 1);
        } finally {
            vw5Var.close();
        }
    }

    public void q(Context context, z88 z88Var) {
        try {
            context.unbindService(z88Var);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    public boolean r(Context context, String str, Intent intent, z88 z88Var, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((lv7.a(context).i.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (executor == null) {
            executor = null;
        }
        return executor != null ? context.bindService(intent, 4225, executor, z88Var) : context.bindService(intent, z88Var, 4225);
    }

    public String toString() {
        switch (this.i) {
            case 12:
                return "ReferentialEqualityPolicy";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ fc8(byte b) {
        this.i = b;
    }
}
