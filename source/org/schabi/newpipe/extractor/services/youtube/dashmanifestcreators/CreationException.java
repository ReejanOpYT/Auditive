package org.schabi.newpipe.extractor.services.youtube.dashmanifestcreators;

import defpackage.g21;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class CreationException extends RuntimeException {
    public CreationException(String str) {
        super(str);
    }

    public static CreationException couldNotAddElement(String str, Exception exc) {
        return new CreationException(g21.o("Could not add ", str, " element"), exc);
    }

    public CreationException(String str, Exception exc) {
        super(str, exc);
    }

    public static CreationException couldNotAddElement(String str, String str2) {
        return new CreationException(g21.p("Could not add ", str, " element: ", str2));
    }
}
