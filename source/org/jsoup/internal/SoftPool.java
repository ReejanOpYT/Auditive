package org.jsoup.internal;

import defpackage.h20;
import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class SoftPool<T> {
    static final int MaxIdle = 12;
    private final Supplier<T> initializer;
    final ThreadLocal<SoftReference<ArrayDeque<T>>> threadLocalStack = ThreadLocal.withInitial(new h20(9));

    public SoftPool(Supplier<T> supplier) {
        this.initializer = supplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SoftReference lambda$new$0() {
        return new SoftReference(new ArrayDeque());
    }

    public T borrow() {
        ArrayDeque<T> stack = getStack();
        return !stack.isEmpty() ? stack.pop() : this.initializer.get();
    }

    public ArrayDeque<T> getStack() {
        ArrayDeque<T> arrayDeque = this.threadLocalStack.get().get();
        if (arrayDeque != null) {
            return arrayDeque;
        }
        ArrayDeque<T> arrayDeque2 = new ArrayDeque<>();
        this.threadLocalStack.set(new SoftReference<>(arrayDeque2));
        return arrayDeque2;
    }

    public void release(T t) {
        ArrayDeque<T> stack = getStack();
        if (stack.size() < 12) {
            stack.push(t);
        }
    }
}
