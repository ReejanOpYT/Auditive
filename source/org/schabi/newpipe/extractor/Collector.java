package org.schabi.newpipe.extractor;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public interface Collector<I, E> {
    void commit(E e);

    I extract(E e);

    List<Throwable> getErrors();

    List<I> getItems();

    void reset();
}
