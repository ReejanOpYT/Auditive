package com.auditive.app.ui.common;

import defpackage.ec1;
import defpackage.pt1;
import defpackage.ta6;
import defpackage.ua3;
import defpackage.xl3;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
final class ITunesSearchResponse {
    private final int resultCount;
    private final List<ITunesTrackResult> results;
    public static final Companion Companion = new Companion();
    private static final Lazy[] $childSerializers = {null, ec1.g0(xl3.m, new a())};

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public final KSerializer serializer() {
            return ITunesSearchResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ITunesSearchResponse(int i, int i2, List list, SerializationConstructorMarker serializationConstructorMarker) {
        this.resultCount = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.results = pt1.i;
        } else {
            this.results = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(ITunesTrackResult$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ITunesSearchResponse copy$default(ITunesSearchResponse iTunesSearchResponse, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = iTunesSearchResponse.resultCount;
        }
        if ((i2 & 2) != 0) {
            list = iTunesSearchResponse.results;
        }
        return iTunesSearchResponse.copy(i, list);
    }

    public static final /* synthetic */ void write$Self$LastWave_app_release(ITunesSearchResponse iTunesSearchResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy[] lazyArr = $childSerializers;
        if (compositeEncoder.D(serialDescriptor) || iTunesSearchResponse.resultCount != 0) {
            compositeEncoder.o(0, iTunesSearchResponse.resultCount, serialDescriptor);
        }
        if (!compositeEncoder.D(serialDescriptor) && ua3.m(iTunesSearchResponse.results, pt1.i)) {
            return;
        }
        compositeEncoder.x(serialDescriptor, 1, (SerializationStrategy) lazyArr[1].getValue(), iTunesSearchResponse.results);
    }

    public final int component1() {
        return this.resultCount;
    }

    public final List<ITunesTrackResult> component2() {
        return this.results;
    }

    public final ITunesSearchResponse copy(int i, List<ITunesTrackResult> list) {
        list.getClass();
        return new ITunesSearchResponse(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ITunesSearchResponse)) {
            return false;
        }
        ITunesSearchResponse iTunesSearchResponse = (ITunesSearchResponse) obj;
        return this.resultCount == iTunesSearchResponse.resultCount && ua3.m(this.results, iTunesSearchResponse.results);
    }

    public final int getResultCount() {
        return this.resultCount;
    }

    public final List<ITunesTrackResult> getResults() {
        return this.results;
    }

    public int hashCode() {
        return this.results.hashCode() + (Integer.hashCode(this.resultCount) * 31);
    }

    public String toString() {
        return "ITunesSearchResponse(resultCount=" + this.resultCount + ", results=" + this.results + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ITunesSearchResponse() {
        this(0, (List) null, 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public ITunesSearchResponse(int i, List<ITunesTrackResult> list) {
        list.getClass();
        this.resultCount = i;
        this.results = list;
    }

    public /* synthetic */ ITunesSearchResponse(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? pt1.i : list);
    }
}
