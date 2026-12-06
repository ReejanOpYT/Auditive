package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lk2 extends z1 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static final Map<Class<?>, lk2> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected hj7 unknownFields;

    public lk2() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = hj7.f;
    }

    public static jk2 access$100(oz1 oz1Var) {
        oz1Var.getClass();
        return (jk2) oz1Var;
    }

    public static void b(lk2 lk2Var) throws hb3 {
        if (lk2Var != null && !lk2Var.isInitialized()) {
            throw new hb3(lk2Var.newUninitializedMessageException().getMessage());
        }
    }

    public static final boolean c(lk2 lk2Var, boolean z) {
        byte bByteValue = ((Byte) lk2Var.dynamicMethod(kk2.i, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        im5 im5Var = im5.c;
        im5Var.getClass();
        boolean zC = im5Var.a(lk2Var.getClass()).c(lk2Var);
        if (z) {
            lk2Var.dynamicMethod(kk2.m, zC ? lk2Var : null, null);
        }
        return zC;
    }

    public static lk2 d(lk2 lk2Var, InputStream inputStream, rz1 rz1Var) throws hb3 {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            gn0 gn0VarG = gn0.g(new x1(inputStream, gn0.s(inputStream, i)));
            lk2 partialFrom = parsePartialFrom(lk2Var, gn0VarG, rz1Var);
            gn0VarG.a(0);
            return partialFrom;
        } catch (hb3 e) {
            if (e.i) {
                throw new hb3(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            throw new hb3(e2.getMessage(), e2);
        }
    }

    public static lk2 e(lk2 lk2Var, byte[] bArr, int i, int i2, rz1 rz1Var) throws hb3 {
        if (i2 == 0) {
            return lk2Var;
        }
        lk2 lk2VarNewMutableInstance = lk2Var.newMutableInstance();
        try {
            im5 im5Var = im5.c;
            im5Var.getClass();
            w26 w26VarA = im5Var.a(lk2VarNewMutableInstance.getClass());
            w26VarA.h(lk2VarNewMutableInstance, bArr, i, i + i2, new gr(rz1Var));
            w26VarA.b(lk2VarNewMutableInstance);
            return lk2VarNewMutableInstance;
        } catch (hb3 e) {
            if (e.i) {
                throw new hb3(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof hb3) {
                throw ((hb3) e2.getCause());
            }
            throw new hb3(e2.getMessage(), e2);
        } catch (IndexOutOfBoundsException unused) {
            throw hb3.g();
        } catch (xi7 e3) {
            throw new hb3(e3.getMessage());
        }
    }

    public static a93 emptyBooleanList() {
        return d60.p;
    }

    public static b93 emptyDoubleList() {
        return ph1.p;
    }

    public static d93 emptyFloatList() {
        return l72.p;
    }

    public static e93 emptyIntList() {
        return u73.p;
    }

    public static f93 emptyLongList() {
        return xt3.p;
    }

    public static <E> g93 emptyProtobufList() {
        return km5.p;
    }

    public static <T extends lk2> T getDefaultInstance(Class<T> cls) {
        Map<Class<?>, lk2> map = defaultInstanceMap;
        T t = (T) map.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (T) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (t != null) {
            return t;
        }
        try {
            T t2 = (T) ((lk2) vj7.a.allocateInstance(cls)).getDefaultInstanceForType();
            if (t2 != null) {
                map.put((Class<?>) cls, t2);
                return t2;
            }
            lo0.i();
            return null;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            cr4.l("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            cr4.l("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static e93 mutableCopy(e93 e93Var) {
        return ((u73) e93Var).c(((u73) e93Var).n * 2);
    }

    public static Object newMessageInfo(fb4 fb4Var, String str, Object[] objArr) {
        return new cp5(fb4Var, str, objArr);
    }

    public static <ContainingType extends fb4, Type> jk2 newRepeatedGeneratedExtension(ContainingType containingtype, fb4 fb4Var, c93 c93Var, int i, cu7 cu7Var, boolean z, Class<?> cls) {
        return new jk2(containingtype, km5.p, fb4Var, new ik2(i, cu7Var, true, z));
    }

    public static <ContainingType extends fb4, Type> jk2 newSingularGeneratedExtension(ContainingType containingtype, Type type, fb4 fb4Var, c93 c93Var, int i, cu7 cu7Var, Class<?> cls) {
        return new jk2(containingtype, type, fb4Var, new ik2(i, cu7Var, false, false));
    }

    public static <T extends lk2> T parseDelimitedFrom(T t, InputStream inputStream) throws hb3 {
        T t2 = (T) d(t, inputStream, rz1.a());
        b(t2);
        return t2;
    }

    public static <T extends lk2> T parseFrom(T t, ByteBuffer byteBuffer, rz1 rz1Var) throws hb3 {
        dn0 dn0VarF;
        if (byteBuffer.hasArray()) {
            dn0VarF = gn0.f(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), false);
        } else {
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.duplicate().get(bArr);
            dn0VarF = gn0.f(bArr, 0, iRemaining, true);
        }
        T t2 = (T) parseFrom(t, dn0VarF, rz1Var);
        b(t2);
        return t2;
    }

    public static <T extends lk2> T parsePartialFrom(T t, gn0 gn0Var, rz1 rz1Var) throws hb3 {
        T t2 = (T) t.newMutableInstance();
        try {
            im5 im5Var = im5.c;
            im5Var.getClass();
            w26 w26VarA = im5Var.a(t2.getClass());
            zk0 zk0Var = gn0Var.b;
            if (zk0Var == null) {
                zk0Var = new zk0(gn0Var);
            }
            w26VarA.j(t2, zk0Var, rz1Var);
            w26VarA.b(t2);
            return t2;
        } catch (hb3 e) {
            if (e.i) {
                throw new hb3(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof hb3) {
                throw ((hb3) e2.getCause());
            }
            throw new hb3(e2.getMessage(), e2);
        } catch (xi7 e3) {
            throw new hb3(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof hb3) {
                throw ((hb3) e4.getCause());
            }
            throw e4;
        }
    }

    public static <T extends lk2> void registerDefaultInstance(Class<T> cls, T t) {
        t.markImmutable();
        defaultInstanceMap.put(cls, t);
    }

    public final Object buildMessageInfo() {
        return dynamicMethod(kk2.n, null, null);
    }

    public final void clearMemoizedHashCode() {
        this.memoizedHashCode = 0;
    }

    public final void clearMemoizedSerializedSize() {
        setMemoizedSerializedSize(ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE);
    }

    public final int computeHashCode() {
        im5 im5Var = im5.c;
        im5Var.getClass();
        return im5Var.a(getClass()).g(this);
    }

    public final <MessageType2 extends lk2, BuilderType2 extends ek2> BuilderType2 createBuilder() {
        return (BuilderType2) dynamicMethod(kk2.p, null, null);
    }

    public abstract Object dynamicMethod(kk2 kk2Var, Object obj, Object obj2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        im5 im5Var = im5.c;
        im5Var.getClass();
        return im5Var.a(getClass()).i(this, (lk2) obj);
    }

    @Override // defpackage.gb4
    public final lk2 getDefaultInstanceForType() {
        return (lk2) dynamicMethod(kk2.q, null, null);
    }

    public final int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    public final int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    }

    public final a45 getParserForType() {
        return (a45) dynamicMethod(kk2.r, null, null);
    }

    @Override // defpackage.z1
    public int getSerializedSize(w26 w26Var) {
        int iE;
        int iE2;
        if (isMutable()) {
            if (w26Var == null) {
                im5 im5Var = im5.c;
                im5Var.getClass();
                iE2 = im5Var.a(getClass()).e(this);
            } else {
                iE2 = w26Var.e(this);
            }
            if (iE2 >= 0) {
                return iE2;
            }
            ed0.l(gn4.l(iE2, "serialized size must be non-negative, was "));
            return 0;
        }
        if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
            return getMemoizedSerializedSize();
        }
        if (w26Var == null) {
            im5 im5Var2 = im5.c;
            im5Var2.getClass();
            iE = im5Var2.a(getClass()).e(this);
        } else {
            iE = w26Var.e(this);
        }
        setMemoizedSerializedSize(iE);
        return iE;
    }

    public int hashCode() {
        if (isMutable()) {
            return computeHashCode();
        }
        if (hashCodeIsNotMemoized()) {
            setMemoizedHashCode(computeHashCode());
        }
        return getMemoizedHashCode();
    }

    public final boolean hashCodeIsNotMemoized() {
        return getMemoizedHashCode() == 0;
    }

    public final boolean isInitialized() {
        return c(this, true);
    }

    public final boolean isMutable() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void makeImmutable() {
        im5 im5Var = im5.c;
        im5Var.getClass();
        im5Var.a(getClass()).b(this);
        markImmutable();
    }

    public final void markImmutable() {
        this.memoizedSerializedSize &= ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    }

    public final void mergeLengthDelimitedField(int i, xb0 xb0Var) {
        hj7 hj7Var = this.unknownFields;
        if (hj7Var == hj7.f) {
            hj7Var = new hj7();
            this.unknownFields = hj7Var;
        }
        hj7Var.a();
        if (i != 0) {
            hj7Var.f((i << 3) | 2, xb0Var);
        } else {
            ed0.j("Zero is not a valid field number.");
        }
    }

    public final void mergeUnknownFields(hj7 hj7Var) {
        this.unknownFields = hj7.e(this.unknownFields, hj7Var);
    }

    public final void mergeVarintField(int i, int i2) {
        hj7 hj7Var = this.unknownFields;
        if (hj7Var == hj7.f) {
            hj7Var = new hj7();
            this.unknownFields = hj7Var;
        }
        hj7Var.a();
        if (i != 0) {
            hj7Var.f(i << 3, Long.valueOf(i2));
        } else {
            ed0.j("Zero is not a valid field number.");
        }
    }

    @Override // defpackage.fb4
    public final ek2 newBuilderForType() {
        return (ek2) dynamicMethod(kk2.p, null, null);
    }

    public final lk2 newMutableInstance() {
        return (lk2) dynamicMethod(kk2.o, null, null);
    }

    public final boolean parseUnknownField(int i, gn0 gn0Var) {
        if ((i & 7) == 4) {
            return false;
        }
        hj7 hj7Var = this.unknownFields;
        if (hj7Var == hj7.f) {
            hj7Var = new hj7();
            this.unknownFields = hj7Var;
        }
        return hj7Var.d(i, gn0Var);
    }

    public final void setMemoizedHashCode(int i) {
        this.memoizedHashCode = i;
    }

    public void setMemoizedSerializedSize(int i) {
        if (i < 0) {
            ed0.l(gn4.l(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final ek2 toBuilder() {
        return ((ek2) dynamicMethod(kk2.p, null, null)).mergeFrom(this);
    }

    public String toString() {
        String string = super.toString();
        char[] cArr = hb4.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        hb4.c(this, sb, 0);
        return sb.toString();
    }

    @Override // defpackage.fb4
    public void writeTo(ln0 ln0Var) {
        im5 im5Var = im5.c;
        im5Var.getClass();
        w26 w26VarA = im5Var.a(getClass());
        az5 az5Var = ln0Var.a;
        if (az5Var == null) {
            az5Var = new az5();
            byte[] bArr = i93.a;
            if (ln0Var == null) {
                cr4.o("output");
                throw null;
            }
            az5Var.i = ln0Var;
            ln0Var.a = az5Var;
        }
        w26VarA.f(this, az5Var);
    }

    public final <MessageType2 extends lk2, BuilderType2 extends ek2> BuilderType2 createBuilder(MessageType2 messagetype2) {
        return (BuilderType2) createBuilder().mergeFrom((lk2) messagetype2);
    }

    public static <T extends lk2> T parseDelimitedFrom(T t, InputStream inputStream, rz1 rz1Var) throws hb3 {
        T t2 = (T) d(t, inputStream, rz1Var);
        b(t2);
        return t2;
    }

    public static f93 mutableCopy(f93 f93Var) {
        return ((xt3) f93Var).c(((xt3) f93Var).n * 2);
    }

    public static d93 mutableCopy(d93 d93Var) {
        return ((l72) d93Var).c(((l72) d93Var).n * 2);
    }

    public static b93 mutableCopy(b93 b93Var) {
        return ((ph1) b93Var).c(((ph1) b93Var).n * 2);
    }

    public static a93 mutableCopy(a93 a93Var) {
        return ((d60) a93Var).c(((d60) a93Var).n * 2);
    }

    public static <E> g93 mutableCopy(g93 g93Var) {
        return g93Var.c(g93Var.size() * 2);
    }

    public static <T extends lk2> T parseFrom(T t, ByteBuffer byteBuffer) {
        return (T) parseFrom(t, byteBuffer, rz1.a());
    }

    public static <T extends lk2> T parseFrom(T t, xb0 xb0Var) throws hb3 {
        T t2 = (T) parseFrom(t, xb0Var, rz1.a());
        b(t2);
        return t2;
    }

    public static <T extends lk2> T parseFrom(T t, xb0 xb0Var, rz1 rz1Var) throws hb3 {
        dn0 dn0VarL = xb0Var.l();
        T t2 = (T) parsePartialFrom(t, dn0VarL, rz1Var);
        dn0VarL.a(0);
        b(t2);
        return t2;
    }

    public static <T extends lk2> T parseFrom(T t, byte[] bArr) throws hb3 {
        T t2 = (T) e(t, bArr, 0, bArr.length, rz1.a());
        b(t2);
        return t2;
    }

    public static <T extends lk2> T parseFrom(T t, byte[] bArr, rz1 rz1Var) throws hb3 {
        T t2 = (T) e(t, bArr, 0, bArr.length, rz1Var);
        b(t2);
        return t2;
    }

    public static <T extends lk2> T parseFrom(T t, InputStream inputStream) throws hb3 {
        T t2 = (T) parsePartialFrom(t, gn0.g(inputStream), rz1.a());
        b(t2);
        return t2;
    }

    public static <T extends lk2> T parseFrom(T t, InputStream inputStream, rz1 rz1Var) throws hb3 {
        T t2 = (T) parsePartialFrom(t, gn0.g(inputStream), rz1Var);
        b(t2);
        return t2;
    }

    public static <T extends lk2> T parseFrom(T t, gn0 gn0Var) {
        return (T) parseFrom(t, gn0Var, rz1.a());
    }

    public static <T extends lk2> T parseFrom(T t, gn0 gn0Var, rz1 rz1Var) throws hb3 {
        T t2 = (T) parsePartialFrom(t, gn0Var, rz1Var);
        b(t2);
        return t2;
    }

    @Override // defpackage.fb4
    public int getSerializedSize() {
        return getSerializedSize(null);
    }

    public static <T extends lk2> T parsePartialFrom(T t, gn0 gn0Var) {
        return (T) parsePartialFrom(t, gn0Var, rz1.a());
    }
}
