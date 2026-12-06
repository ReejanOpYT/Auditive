package defpackage;

import android.media.MediaCodec;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yv extends Handler {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv(y54 y54Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 4;
        this.b = y54Var;
    }

    private final void a(Message message) {
        Set set;
        Set set2;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 0) {
            c71 c71Var = (c71) this.b;
            v63 v63Var = c71Var.c;
            if (obj == c71Var.y) {
                if (c71Var.p == 2 || c71Var.m()) {
                    c71Var.y = null;
                    if (obj2 instanceof Exception) {
                        v63Var.y((Exception) obj2, false);
                        return;
                    }
                    try {
                        c71Var.b.B((byte[]) obj2);
                        v63Var.n = null;
                        HashSet hashSet = (HashSet) v63Var.m;
                        m23 m23VarK = m23.k(hashSet);
                        hashSet.clear();
                        j23 j23VarListIterator = m23VarK.listIterator(0);
                        while (j23VarListIterator.hasNext()) {
                            c71 c71Var2 = (c71) j23VarListIterator.next();
                            if (c71Var2.p()) {
                                c71Var2.l(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        v63Var.y(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        c71 c71Var3 = (c71) this.b;
        if (obj == c71Var3.x && c71Var3.m()) {
            c71Var3.x = null;
            if (obj2 instanceof Exception) {
                c71Var3.o((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                byte b = c71Var3.e;
                yx1 yx1Var = c71Var3.b;
                if (b == 3) {
                    byte[] bArr2 = c71Var3.w;
                    int i2 = nl7.a;
                    yx1Var.y(bArr2, bArr);
                    ny0 ny0Var = c71Var3.i;
                    synchronized (ny0Var.i) {
                        set2 = ny0Var.n;
                    }
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        ((xp1) it.next()).b();
                    }
                    return;
                }
                byte[] bArrY = yx1Var.y(c71Var3.v, bArr);
                byte b2 = c71Var3.e;
                if ((b2 == 2 || (b2 == 0 && c71Var3.w != null)) && bArrY != null && bArrY.length != 0) {
                    c71Var3.w = bArrY;
                }
                c71Var3.p = (byte) 4;
                ny0 ny0Var2 = c71Var3.i;
                synchronized (ny0Var2.i) {
                    set = ny0Var2.n;
                }
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    ((xp1) it2.next()).a();
                }
                return;
            } catch (Exception e2) {
                c71Var3.o(e2, true);
            }
            c71Var3.o(e2, true);
        }
    }

    public void b(Runnable runnable) {
        if (Thread.currentThread() == getLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        n84 n84Var;
        s24 s24Var;
        yv yvVar;
        s24 s24Var2;
        zv zvVar = null;
        zvVar = null;
        zvVar = null;
        Object[] objArr = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                aw awVar = (aw) this.b;
                int i = message.what;
                if (i == 0) {
                    zv zvVar2 = (zv) message.obj;
                    try {
                        awVar.a.queueInputBuffer(zvVar2.a, 0, zvVar2.b, zvVar2.d, zvVar2.e);
                        break;
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = awVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                    zvVar = zvVar2;
                } else if (i == 1) {
                    zv zvVar3 = (zv) message.obj;
                    int i2 = zvVar3.a;
                    MediaCodec.CryptoInfo cryptoInfo = zvVar3.c;
                    long j = zvVar3.d;
                    byte b2 = zvVar3.e;
                    try {
                        synchronized (aw.h) {
                            awVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, b2);
                            break;
                        }
                    } catch (RuntimeException e2) {
                        AtomicReference atomicReference2 = awVar.d;
                        while (!atomicReference2.compareAndSet(null, e2) && atomicReference2.get() == null) {
                        }
                    }
                    zvVar = zvVar3;
                } else if (i != 2) {
                    AtomicReference atomicReference3 = awVar.d;
                    IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                    while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
                    }
                } else {
                    awVar.e.b();
                }
                if (zvVar != null) {
                    ArrayDeque arrayDeque = aw.g;
                    synchronized (arrayDeque) {
                        arrayDeque.add(zvVar);
                        break;
                    }
                    return;
                }
                return;
            case 1:
                a(message);
                return;
            case 2:
                byte[] bArr = (byte[]) message.obj;
                if (bArr == null) {
                    return;
                }
                for (c71 c71Var : ((g71) this.b).m) {
                    c71Var.r();
                    if (Arrays.equals(c71Var.v, bArr)) {
                        if (message.what == 2 && c71Var.e == 0 && c71Var.p == 4) {
                            int i3 = nl7.a;
                            c71Var.l(false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 3:
                sq2 sq2Var = (sq2) this.b;
                if (sq2Var == null) {
                    removeCallbacksAndMessages(null);
                    return;
                }
                c81 c81Var = sq2Var.m;
                Bundle data = message.getData();
                byte b3 = 28;
                switch (message.what) {
                    case 1:
                        Bundle bundle = data.getBundle("data_root_hints");
                        q84.v(bundle);
                        String string = data.getString("data_package_name");
                        int i4 = data.getInt("data_calling_pid");
                        int i5 = data.getInt("data_calling_uid");
                        c81 c81Var2 = new c81(message.replyTo, b3);
                        sq2 sq2Var2 = (sq2) c81Var.m;
                        if (string != null) {
                            for (String str : sq2Var2.getPackageManager().getPackagesForUid(i5)) {
                                if (str.equals(string)) {
                                    sq2Var2.p.b(new x24(c81Var, c81Var2, string, i4, i5, bundle));
                                    return;
                                }
                            }
                        }
                        throw new IllegalArgumentException("Package/uid mismatch: uid=" + i5 + " package=" + string);
                    case 2:
                        ((sq2) c81Var.m).p.b(new y24(c81Var, new c81(message.replyTo, b3), objArr == true ? 1 : 0));
                        return;
                    case 3:
                        Bundle bundle2 = data.getBundle("data_options");
                        q84.v(bundle2);
                        ((sq2) c81Var.m).p.b(new z24(c81Var, new c81(message.replyTo, b3), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), bundle2, (byte) 0));
                        return;
                    case 4:
                        ((sq2) c81Var.m).p.b(new bg0(c81Var, new c81(message.replyTo, b3), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), (byte) 1));
                        return;
                    case 5:
                        String string2 = data.getString("data_media_item_id");
                        ix5 ix5Var = (ix5) data.getParcelable("data_result_receiver");
                        c81 c81Var3 = new c81(message.replyTo, b3);
                        c81Var.getClass();
                        if (TextUtils.isEmpty(string2) || ix5Var == null) {
                            return;
                        }
                        ((sq2) c81Var.m).p.b(new a34(c81Var, c81Var3, string2, ix5Var));
                        return;
                    case 6:
                        Bundle bundle3 = data.getBundle("data_root_hints");
                        q84.v(bundle3);
                        ((sq2) c81Var.m).p.b(new x24(c81Var, new c81(message.replyTo, b3), data.getInt("data_calling_uid"), data.getString("data_package_name"), data.getInt("data_calling_pid"), bundle3));
                        return;
                    case 7:
                        ((sq2) c81Var.m).p.b(new y24(c81Var, new c81(message.replyTo, b3), b));
                        return;
                    case 8:
                        Bundle bundle4 = data.getBundle("data_search_extras");
                        q84.v(bundle4);
                        String string3 = data.getString("data_search_query");
                        ix5 ix5Var2 = (ix5) data.getParcelable("data_result_receiver");
                        c81 c81Var4 = new c81(message.replyTo, b3);
                        c81Var.getClass();
                        if (TextUtils.isEmpty(string3) || ix5Var2 == null) {
                            return;
                        }
                        ((sq2) c81Var.m).p.b(new a34(c81Var, c81Var4, string3, bundle4, ix5Var2));
                        return;
                    case 9:
                        Bundle bundle5 = data.getBundle("data_custom_action_extras");
                        q84.v(bundle5);
                        String string4 = data.getString("data_custom_action");
                        ix5 ix5Var3 = (ix5) data.getParcelable("data_result_receiver");
                        c81 c81Var5 = new c81(message.replyTo, b3);
                        c81Var.getClass();
                        if (TextUtils.isEmpty(string4) || ix5Var3 == null) {
                            return;
                        }
                        ((sq2) c81Var.m).p.b(new z24(c81Var, c81Var5, string4, bundle5, ix5Var3));
                        return;
                    default:
                        Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                        return;
                }
            case 4:
                int i6 = message.what;
                int i7 = message.arg1;
                Object obj = message.obj;
                Bundle bundlePeekData = message.peekData();
                SparseArray sparseArray = ((y54) this.b).j;
                mt5 mt5Var = (mt5) sparseArray.get(i7);
                if (mt5Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i7);
                if (i6 == 3) {
                    mt5Var.b((Bundle) obj);
                    return;
                } else {
                    if (i6 != 4) {
                        return;
                    }
                    mt5.a(bundlePeekData != null ? bundlePeekData.getString("error") : null, (Bundle) obj);
                    return;
                }
            case 5:
                i64 i64Var = (i64) this.b;
                yv yvVar2 = i64Var.H;
                int i8 = message.what;
                if (i8 == 1) {
                    i64Var.f((List) message.obj);
                    return;
                }
                if (i8 == 2) {
                    if (i64Var.t.isEmpty()) {
                        i64Var.k(2);
                        yvVar2.removeMessages(2);
                        yvVar2.removeMessages(3);
                        yvVar2.sendMessageDelayed(yvVar2.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i8 == 3 && i64Var.t.isEmpty()) {
                    i64Var.k(3);
                    yvVar2.removeMessages(2);
                    yvVar2.removeMessages(3);
                    yvVar2.removeMessages(1);
                    i64Var.q.h(i64Var.r);
                    return;
                }
                return;
            case 6:
                if (message.what != 1) {
                    return;
                }
                e74 e74Var = (e74) this.b;
                List list = (List) message.obj;
                e74Var.A = SystemClock.uptimeMillis();
                e74Var.u.clear();
                e74Var.u.addAll(list);
                e74Var.v.f();
                return;
            case 7:
                p74 p74Var = (p74) this.b;
                int i9 = message.what;
                if (i9 == 1) {
                    p74Var.o();
                    return;
                } else {
                    if (i9 == 2 && p74Var.H != null) {
                        p74Var.H = null;
                        p74Var.p();
                        return;
                    }
                    return;
                }
            case 8:
                v74 v74Var = (v74) this.b;
                int i10 = message.what;
                if (i10 != 1) {
                    if (i10 != 2) {
                        return;
                    }
                    v74Var.f = false;
                    v74Var.e(v74Var.e);
                    return;
                }
                v74Var.h = false;
                om2 om2Var = v74Var.d;
                if (om2Var != null) {
                    cc2 cc2Var = v74Var.g;
                    tm2 tm2Var = om2Var.a;
                    b84 b84VarD = tm2Var.d(v74Var);
                    if (b84VarD != null) {
                        tm2Var.o(b84VarD, cc2Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (message.what == 1) {
                    synchronized (((s24) this.b).a) {
                        n84Var = (n84) ((WeakReference) ((s24) this.b).c).get();
                        s24Var = (s24) this.b;
                        yvVar = (yv) s24Var.d;
                        break;
                    }
                    if (n84Var != null) {
                        o84 o84Var = (o84) n84Var;
                        synchronized (o84Var.d) {
                            s24Var2 = o84Var.k;
                            break;
                        }
                        if (s24Var != s24Var2 || yvVar == null) {
                            return;
                        }
                        ((s24) this.b).getClass();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j) {
        switch (this.a) {
            case 3:
                Bundle data = message.getData();
                data.setClassLoader(n24.class.getClassLoader());
                data.putInt("data_calling_uid", Binder.getCallingUid());
                int callingPid = Binder.getCallingPid();
                if (callingPid > 0) {
                    data.putInt("data_calling_pid", callingPid);
                } else if (!data.containsKey("data_calling_pid")) {
                    data.putInt("data_calling_pid", -1);
                }
                break;
        }
        return super.sendMessageAtTime(message, j);
    }

    public /* synthetic */ yv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yv(Object obj, Looper looper, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ yv() {
        this.a = (byte) 3;
    }
}
