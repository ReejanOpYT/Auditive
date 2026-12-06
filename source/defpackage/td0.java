package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class td0 {
    public ud0 a(Type type, Annotation[] annotationArr) {
        if (ua3.L(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            ed0.l("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
            return null;
        }
        byte b = 0;
        Type typeK = ua3.K(0, (ParameterizedType) type);
        if (ua3.L(typeK) != sw5.class) {
            return new xp0(typeK, b);
        }
        if (typeK instanceof ParameterizedType) {
            return new xp0(ua3.K(0, (ParameterizedType) typeK), (byte) 1);
        }
        ed0.l("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        return null;
    }
}
