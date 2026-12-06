package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class os1 {
    public static final Object j = new Object();
    public static volatile os1 k;
    public final ReentrantReadWriteLock a;
    public final pr b;
    public volatile byte c;
    public final Handler d;
    public final ks1 e;
    public final ns1 f;
    public final g98 g;
    public final boolean h;
    public final r71 i;

    public os1(ib2 ib2Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = (byte) 3;
        ns1 ns1Var = ib2Var.a;
        this.f = ns1Var;
        boolean z = ib2Var.b;
        this.h = z;
        this.i = ib2Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new pr(0);
        this.g = new g98((byte) 13);
        ks1 ks1Var = new ks1(this);
        this.e = ks1Var;
        reentrantReadWriteLock.writeLock().lock();
        if (!z) {
            try {
                this.c = (byte) 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (c() == 0) {
            try {
                ns1Var.a(new js1(ks1Var));
            } catch (Throwable th2) {
                f(th2);
            }
        }
    }

    public static os1 a() {
        os1 os1Var;
        synchronized (j) {
            try {
                os1Var = k;
                if (!(os1Var != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return os1Var;
    }

    public static boolean d() {
        return k != null;
    }

    public final int b(CharSequence charSequence, int i) {
        if (!(c() == 1)) {
            ed0.l("Not initialized yet");
            return 0;
        }
        vf1.o(charSequence, "charSequence cannot be null");
        dm0 dm0Var = this.e.b;
        dm0Var.getClass();
        if (i < 0 || i >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            th7[] th7VarArr = (th7[]) spanned.getSpans(i, i + 1, th7.class);
            if (th7VarArr.length > 0) {
                return spanned.getSpanStart(th7VarArr[0]);
            }
        }
        return ((at1) dm0Var.l0(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE, true, new at1(i))).m;
    }

    public final int c() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void e() {
        if (!(this.h)) {
            ed0.l("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (c() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = (byte) 0;
            this.a.writeLock().unlock();
            ks1 ks1Var = this.e;
            os1 os1Var = ks1Var.a;
            try {
                os1Var.f.a(new js1(ks1Var));
            } catch (Throwable th) {
                os1Var.f(th);
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = (byte) 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new ms1(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x009c A[Catch: all -> 0x007f, TryCatch #2 {all -> 0x007f, blocks: (B:38:0x0057, B:41:0x005c, B:43:0x0060, B:45:0x006d, B:52:0x008c, B:54:0x0096, B:56:0x0099, B:58:0x009c, B:60:0x00ac, B:61:0x00af), top: B:105:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac A[Catch: all -> 0x007f, TryCatch #2 {all -> 0x007f, blocks: (B:38:0x0057, B:41:0x005c, B:43:0x0060, B:45:0x006d, B:52:0x008c, B:54:0x0096, B:56:0x0099, B:58:0x009c, B:60:0x00ac, B:61:0x00af), top: B:105:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fb  */
    public final CharSequence g(int i, int i2, int i3, CharSequence charSequence) throws Throwable {
        CharSequence charSequence2;
        Throwable th;
        int i4;
        int i5;
        th7[] th7VarArr;
        int spanStart;
        pj7 pj7Var = null;
        if (!(c() == 1)) {
            ed0.l("Not initialized yet");
            return null;
        }
        if (i < 0) {
            ed0.j("start cannot be negative");
            return null;
        }
        if (i2 < 0) {
            ed0.j("end cannot be negative");
            return null;
        }
        if (!(i <= i2)) {
            ed0.j("start should be <= than end");
            return null;
        }
        if (charSequence == null) {
            return null;
        }
        if (!(i <= charSequence.length())) {
            ed0.j("start should be < than charSequence length");
            return null;
        }
        if (!(i2 <= charSequence.length())) {
            ed0.j("end should be < than charSequence length");
            return null;
        }
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        boolean z = i3 == 1;
        dm0 dm0Var = this.e.b;
        dm0Var.getClass();
        boolean z2 = charSequence instanceof ds6;
        if (z2) {
            ((ds6) charSequence).a();
        }
        if (z2) {
            pj7Var = new pj7((Spannable) charSequence);
            if (pj7Var != null) {
                for (th7 th7Var : th7VarArr) {
                    spanStart = pj7Var.m.getSpanStart(th7Var);
                    int spanEnd = pj7Var.m.getSpanEnd(th7Var);
                    if (spanStart != i2) {
                        pj7Var.removeSpan(th7Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd, i2);
                }
            }
            i4 = i;
            i5 = i2;
            if (i4 != i5) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            }
            ((ds6) charSequence2).b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    pj7Var = new pj7((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((ds6) charSequence2).b();
                    throw th;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, th7.class) <= i2) {
                pj7Var = new pj7();
                pj7Var.i = false;
                pj7Var.m = new SpannableString(charSequence);
            }
            if (pj7Var != null && (th7VarArr = (th7[]) pj7Var.m.getSpans(i, i2, th7.class)) != null && th7VarArr.length > 0) {
                while (i < r0) {
                    spanStart = pj7Var.m.getSpanStart(th7Var);
                    int spanEnd2 = pj7Var.m.getSpanEnd(th7Var);
                    if (spanStart != i2) {
                        pj7Var.removeSpan(th7Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd2, i2);
                }
            }
            i4 = i;
            i5 = i2;
            if (i4 != i5 || i4 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                try {
                    pj7 pj7Var2 = (pj7) dm0Var.l0(charSequence2, i4, i5, ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE, z, new m71((Object) pj7Var, dm0Var.m, (byte) 6));
                    if (pj7Var2 != null) {
                        Spannable spannable = pj7Var2.m;
                        if (z2) {
                            ((ds6) charSequence2).b();
                        }
                        return spannable;
                    }
                    if (!z2) {
                        return charSequence2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((ds6) charSequence2).b();
                    throw th;
                }
            }
            ((ds6) charSequence2).b();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
        if (!z2) {
            throw th;
        }
        ((ds6) charSequence2).b();
        throw th;
    }

    public final void h(ls1 ls1Var) {
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new ms1(Arrays.asList(ls1Var), this.c, null));
            } else {
                this.b.add(ls1Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public final void i(EditorInfo editorInfo) {
        if (c() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        ks1 ks1Var = this.e;
        ks1Var.getClass();
        Bundle bundle = editorInfo.extras;
        ub4 ub4Var = (ub4) ks1Var.c.i;
        int iA = ub4Var.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) ub4Var.o).getInt(iA + ub4Var.i) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
