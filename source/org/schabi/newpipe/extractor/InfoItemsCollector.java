package org.schabi.newpipe.extractor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.schabi.newpipe.extractor.InfoItem;
import org.schabi.newpipe.extractor.InfoItemExtractor;
import org.schabi.newpipe.extractor.exceptions.FoundAdException;
import org.schabi.newpipe.extractor.exceptions.ParsingException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class InfoItemsCollector<I extends InfoItem, E extends InfoItemExtractor> implements Collector<I, E> {
    private final Comparator<I> comparator;
    private final List<Throwable> errors;
    private final List<I> itemList;
    private final int serviceId;

    public InfoItemsCollector(int i, Comparator<I> comparator) {
        this.itemList = new ArrayList();
        this.errors = new ArrayList();
        this.serviceId = i;
        this.comparator = comparator;
    }

    public void addError(Exception exc) {
        this.errors.add(exc);
    }

    public void addItem(I i) {
        this.itemList.add(i);
    }

    @Override // org.schabi.newpipe.extractor.Collector
    public void commit(E e) {
        try {
            addItem(extract(e));
        } catch (FoundAdException unused) {
        } catch (ParsingException e2) {
            addError(e2);
        }
    }

    @Override // org.schabi.newpipe.extractor.Collector
    public List<Throwable> getErrors() {
        return Collections.unmodifiableList(this.errors);
    }

    @Override // org.schabi.newpipe.extractor.Collector
    public List<I> getItems() {
        Comparator<I> comparator = this.comparator;
        if (comparator != null) {
            this.itemList.sort(comparator);
        }
        return Collections.unmodifiableList(this.itemList);
    }

    public int getServiceId() {
        return this.serviceId;
    }

    @Override // org.schabi.newpipe.extractor.Collector
    public void reset() {
        this.itemList.clear();
        this.errors.clear();
    }

    public InfoItemsCollector(int i) {
        this(i, null);
    }
}
