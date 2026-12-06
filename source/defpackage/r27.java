package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.glance.appwidget.UnmanagedSessionReceiver;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r27 implements kz0, jr1 {
    public static az5 c(kp7 kp7Var, bb1 bb1Var, int i) {
        hp7 hp7VarC = bb1Var;
        if ((i & 2) != 0) {
            kp7Var.getClass();
            hp7VarC = kp7Var instanceof fp2 ? ((fp2) kp7Var).c() : bb1.b;
        }
        kp7Var.getClass();
        j01 j01VarD = kp7Var instanceof fp2 ? ((fp2) kp7Var).d() : i01.b;
        kp7Var.getClass();
        hp7VarC.getClass();
        j01VarD.getClass();
        return new az5(kp7Var.f(), hp7VarC, j01VarD);
    }

    public static void d(int i) {
        synchronized (UnmanagedSessionReceiver.a) {
            if (UnmanagedSessionReceiver.b.get(Integer.valueOf(i)) != null) {
                throw new ClassCastException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009b A[Catch: all -> 0x003c, TryCatch #9 {all -> 0x003c, blocks: (B:10:0x002d, B:12:0x0039, B:49:0x00a4, B:17:0x0040, B:19:0x0046, B:21:0x004c, B:26:0x0052, B:28:0x0056, B:31:0x005f, B:33:0x0067, B:36:0x006e, B:40:0x0083, B:41:0x008b, B:39:0x0075, B:44:0x008e, B:47:0x0091, B:48:0x009b, B:18:0x0043), top: B:142:0x002d, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x016f  */
    @Override // defpackage.jr1
    public int a(Context context, boolean z) {
        int i;
        Cursor cursor;
        try {
            synchronized (kr1.class) {
                Boolean bool = kr1.c;
                boolean z2 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        kr1.d(classLoader);
                                    } catch (ir1 unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!kr1.b(context)) {
                                        return 0;
                                    }
                                    if (kr1.e) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iC = kr1.c(context, z, true);
                                                String str = kr1.d;
                                                if (str != null && !str.isEmpty()) {
                                                    ClassLoader classLoaderE = e58.E();
                                                    if (classLoaderE == null) {
                                                        String str2 = kr1.d;
                                                        fd1.o(str2);
                                                        classLoaderE = new DelegateLastClassLoader(str2, ClassLoader.getSystemClassLoader());
                                                    }
                                                    kr1.d(classLoaderE);
                                                    declaredField.set(null, classLoaderE);
                                                    kr1.c = bool2;
                                                    return iC;
                                                }
                                                return iC;
                                            } catch (ir1 unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                kr1.c = bool;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                        String string = e.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return kr1.c(context, z, false);
                    } catch (ir1 e2) {
                        String message = e2.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                d98 d98VarE = kr1.e(context);
                try {
                    if (d98VarE == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelA = d98VarE.a(d98VarE.e(), 6);
                        int i2 = parcelA.readInt();
                        parcelA.recycle();
                        if (i2 < 3) {
                            if (i2 == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                fv4 fv4Var = new fv4(context);
                                Parcel parcelE = d98VarE.e();
                                b68.b(parcelE, fv4Var);
                                parcelE.writeString("com.google.android.gms.cast.framework.dynamite");
                                parcelE.writeInt(z ? 1 : 0);
                                Parcel parcelA2 = d98VarE.a(parcelE, 5);
                                i = parcelA2.readInt();
                                parcelA2.recycle();
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                fv4 fv4Var2 = new fv4(context);
                                Parcel parcelE2 = d98VarE.e();
                                b68.b(parcelE2, fv4Var2);
                                parcelE2.writeString("com.google.android.gms.cast.framework.dynamite");
                                parcelE2.writeInt(z ? 1 : 0);
                                Parcel parcelA3 = d98VarE.a(parcelE2, 3);
                                i = parcelA3.readInt();
                                parcelA3.recycle();
                            }
                            return i;
                        }
                        ThreadLocal threadLocal = kr1.h;
                        v88 v88Var = (v88) threadLocal.get();
                        if (v88Var != null && (cursor = v88Var.a) != null) {
                            return cursor.getInt(0);
                        }
                        Cursor cursor3 = (Cursor) fv4.o(d98VarE.q(new fv4(context), z, ((Long) kr1.i.get()).longValue()));
                        if (cursor3 != null) {
                            try {
                                if (cursor3.moveToFirst()) {
                                    int i3 = cursor3.getInt(0);
                                    if (i3 > 0) {
                                        v88 v88Var2 = (v88) threadLocal.get();
                                        if (v88Var2 == null || v88Var2.a != null) {
                                            z2 = false;
                                        } else {
                                            v88Var2.a = cursor3;
                                        }
                                        cursor2 = z2 ? null : cursor3;
                                    }
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    return i3;
                                }
                            } catch (RemoteException e3) {
                                e = e3;
                                cursor2 = cursor3;
                                String message2 = e.getMessage();
                                StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                sb3.append("Failed to retrieve remote module version: ");
                                sb3.append(message2);
                                Log.w("DynamiteModule", sb3.toString());
                                if (cursor2 == null) {
                                    return 0;
                                }
                                cursor2.close();
                                return 0;
                            } catch (Throwable th2) {
                                th = th2;
                                cursor2 = cursor3;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        }
                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                        if (cursor3 == null) {
                            return 0;
                        }
                        cursor3.close();
                        return 0;
                    } catch (RemoteException e4) {
                        e = e4;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            try {
                fd1.o(context);
            } catch (Exception e5) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e5);
            }
            throw th4;
        }
    }

    @Override // defpackage.jr1
    public int b(Context context) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder("com.google.android.gms.cast.framework.dynamite".length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.com.google.android.gms.cast.framework.dynamite.ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (vf1.s(declaredField.get(null), "com.google.android.gms.cast.framework.dynamite")) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + "com.google.android.gms.cast.framework.dynamite".length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id 'com.google.android.gms.cast.framework.dynamite'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder("com.google.android.gms.cast.framework.dynamite".length() + 45);
            sb3.append("Local module descriptor class for com.google.android.gms.cast.framework.dynamite not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
            return 0;
        }
    }
}
