package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.discord.socialsdk.rpc.IDiscordRpcService;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ne1 {
    public static ComponentName b(PackageManager packageManager, String str) {
        ServiceInfo[] serviceInfoArr = Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L)).services : packageManager.getPackageInfo(str, 4).services;
        if (serviceInfoArr == null) {
            return null;
        }
        for (ServiceInfo serviceInfo : serviceInfoArr) {
            if (serviceInfo.exported) {
                String str2 = serviceInfo.name;
                if (str2 == null) {
                    str2 = VideoStream.RESOLUTION_UNKNOWN;
                }
                if (wv6.P(str2, "rpc", true)) {
                    return new ComponentName(str, str2);
                }
            }
        }
        return null;
    }

    public static ComponentName c(Context context) {
        ComponentName componentName;
        Object dx5Var;
        Object dx5Var2;
        context.getClass();
        PackageManager packageManager = context.getPackageManager();
        Iterator it = oe1.e.iterator();
        do {
            componentName = null;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            try {
                packageManager.getClass();
                dx5Var = b(packageManager, str);
            } catch (Throwable th) {
                dx5Var = new dx5(th);
            }
            boolean z = dx5Var instanceof dx5;
            Object obj = dx5Var;
            if (z) {
                obj = null;
            }
            ComponentName componentName2 = (ComponentName) obj;
            if (componentName2 != null) {
                return componentName2;
            }
            try {
                packageManager.getClass();
                dx5Var2 = d(packageManager, str);
            } catch (Throwable th2) {
                dx5Var2 = new dx5(th2);
            }
            componentName = (ComponentName) (dx5Var2 instanceof dx5 ? null : dx5Var2);
        } while (componentName == null);
        return componentName;
    }

    public static ComponentName d(PackageManager packageManager, String str) {
        ServiceInfo serviceInfo;
        ServiceInfo serviceInfo2;
        Intent intent = new Intent("com.discord.socialsdk.rpc.IDiscordRpcService").setPackage(str);
        intent.getClass();
        int i = Build.VERSION.SDK_INT;
        List<ResolveInfo> listQueryIntentServices = i >= 33 ? packageManager.queryIntentServices(intent, PackageManager.ResolveInfoFlags.of(131072L)) : packageManager.queryIntentServices(intent, 131072);
        listQueryIntentServices.getClass();
        ResolveInfo resolveInfo = (ResolveInfo) on0.m0(listQueryIntentServices);
        if (resolveInfo != null && (serviceInfo2 = resolveInfo.serviceInfo) != null) {
            return new ComponentName(serviceInfo2.packageName, serviceInfo2.name);
        }
        ResolveInfo resolveInfoResolveService = i >= 33 ? packageManager.resolveService(intent, PackageManager.ResolveInfoFlags.of(131072L)) : packageManager.resolveService(intent, 131072);
        if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
            return null;
        }
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r11v2, types: [int, short] */
    public final Object a(Context context, long j, dy0 dy0Var) {
        ke1 ke1Var;
        Object dx5Var;
        ComponentName componentName;
        Context context2;
        Object dx5Var2;
        Object dx5Var3;
        if (dy0Var instanceof ke1) {
            ke1Var = (ke1) dy0Var;
            int i = ke1Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                ke1Var.q = i - Integer.MIN_VALUE;
            } else {
                ke1Var = new ke1(this, dy0Var);
            }
        } else {
            ke1Var = new ke1(this, dy0Var);
        }
        ke1 ke1Var2 = ke1Var;
        Object objU = ke1Var2.o;
        int i2 = ke1Var2.q;
        cy0 cy0Var = null;
        if (i2 == 0) {
            mt.R(objU);
            try {
                dx5Var = c(context);
            } catch (Throwable th) {
                dx5Var = new dx5(th);
            }
            if (dx5Var instanceof dx5) {
                dx5Var = null;
            }
            ComponentName componentName2 = (ComponentName) dx5Var;
            if (componentName2 == null) {
                Log.w("DiscordIpcTransport", "Discord RPC service not found (Discord missing, outdated, or queries blocked)");
                return null;
            }
            Context applicationContext = context.getApplicationContext();
            Intent component = new Intent("com.discord.socialsdk.rpc.IDiscordRpcService").setComponent(componentName2);
            component.getClass();
            c6 c6Var = new c6((Object) componentName2, (Object) applicationContext, (Object) component, cy0Var, (byte) 12);
            ke1Var2.i = componentName2;
            ke1Var2.m = applicationContext;
            ke1Var2.n = (int) j;
            ke1Var2.q = 1;
            objU = dj6.u(j, c6Var, ke1Var2);
            vz0 vz0Var = vz0.i;
            if (objU == vz0Var) {
                return vz0Var;
            }
            componentName = componentName2;
            context2 = applicationContext;
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = ke1Var2.n;
            context2 = ke1Var2.m;
            componentName = ke1Var2.i;
            mt.R(objU);
        }
        je1 je1Var = (je1) objU;
        if (je1Var == null) {
            Log.w("DiscordIpcTransport", "Discord RPC bind timed out after " + j + "ms for " + componentName);
            return null;
        }
        le1 le1Var = je1Var.b;
        IBinder iBinder = je1Var.a;
        int i3 = i03.d;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.discord.socialsdk.rpc.IDiscordRpcService");
        IInterface h03Var = iInterfaceQueryLocalInterface instanceof IDiscordRpcService ? (IDiscordRpcService) iInterfaceQueryLocalInterface : new h03(iBinder);
        me1 me1Var = new me1();
        me1Var.attachInterface(me1Var, "com.discord.socialsdk.rpc.IDiscordRpcCallback");
        try {
            dx5Var2 = ((h03) h03Var).a(Long.parseLong("1552563991426105414"), me1Var);
        } catch (Throwable th2) {
            dx5Var2 = new dx5(th2);
        }
        Throwable thA = ex5.a(dx5Var2);
        if (thA != null) {
            Log.w("DiscordIpcTransport", "Discord RPC connect() failed for appId=1552563991426105414", thA);
        }
        if (dx5Var2 instanceof dx5) {
            dx5Var2 = null;
        }
        g03 g03Var = (g03) dx5Var2;
        if (g03Var != null) {
            Log.d("DiscordIpcTransport", "Discord RPC connected via " + componentName);
            context2.getClass();
            return new oe1(context2, le1Var, g03Var);
        }
        Log.w("DiscordIpcTransport", "Discord RPC connect() returned null for " + componentName + "; unbinding");
        try {
            context2.unbindService(le1Var);
            dx5Var3 = Unit.a;
        } catch (Throwable th3) {
            dx5Var3 = new dx5(th3);
        }
        Throwable thA2 = ex5.a(dx5Var3);
        if (thA2 != null) {
            Log.d("DiscordIpcTransport", "Unbind ignored after failed connect", thA2);
        }
        return null;
    }
}
