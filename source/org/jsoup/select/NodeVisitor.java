package org.jsoup.select;

import org.jsoup.nodes.Node;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface NodeVisitor {
    void head(Node node, int i);

    default void tail(Node node, int i) {
    }

    default void traverse(Node node) {
        NodeTraversor.traverse(this, node);
    }
}
