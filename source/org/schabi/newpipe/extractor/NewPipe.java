package org.schabi.newpipe.extractor;

import defpackage.e34;
import defpackage.g21;
import defpackage.gn4;
import defpackage.o44;
import defpackage.qs3;
import java.util.List;
import java.util.function.Supplier;
import org.schabi.newpipe.extractor.NewPipe;
import org.schabi.newpipe.extractor.downloader.Downloader;
import org.schabi.newpipe.extractor.exceptions.ExtractionException;
import org.schabi.newpipe.extractor.localization.ContentCountry;
import org.schabi.newpipe.extractor.localization.Localization;
import org.schabi.newpipe.extractor.utils.ExtractorLogger;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class NewPipe {
    private static final String TAG = "NewPipe";
    private static Downloader downloader;
    private static ContentCountry preferredContentCountry;
    private static Localization preferredLocalization;

    private NewPipe() {
    }

    public static Downloader getDownloader() {
        return downloader;
    }

    public static ContentCountry getPreferredContentCountry() {
        ContentCountry contentCountry = preferredContentCountry;
        return contentCountry == null ? ContentCountry.DEFAULT : contentCountry;
    }

    public static Localization getPreferredLocalization() {
        Localization localization = preferredLocalization;
        return localization == null ? Localization.DEFAULT : localization;
    }

    public static StreamingService getService(String str) {
        return ServiceList.all().stream().filter(new e34(str, (byte) 5)).findFirst().orElseThrow(new qs3(str, (byte) 2));
    }

    public static StreamingService getServiceByUrl(String str) throws ExtractionException {
        for (StreamingService streamingService : ServiceList.all()) {
            if (streamingService.getLinkTypeByUrl(str) != StreamingService.LinkType.NONE) {
                return streamingService;
            }
        }
        throw new ExtractionException(g21.o("No service can handle the url = \"", str, "\""));
    }

    public static List<StreamingService> getServices() {
        return ServiceList.all();
    }

    public static void init(Downloader downloader2, Localization localization) {
        ExtractorLogger.d(TAG, "Default init called with localization={}");
        init(downloader2, localization, localization.getCountryCode().isEmpty() ? ContentCountry.DEFAULT : new ContentCountry(localization.getCountryCode()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getService$0(int i, StreamingService streamingService) {
        return streamingService.getServiceId() == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ExtractionException lambda$getService$1(int i) {
        return new ExtractionException(gn4.m(i, "There's no service with the id = \"", "\""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getService$2(String str, StreamingService streamingService) {
        return streamingService.getServiceInfo().getName().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ExtractionException lambda$getService$3(String str) {
        return new ExtractionException(g21.o("There's no service with the name = \"", str, "\""));
    }

    public static void setPreferredContentCountry(ContentCountry contentCountry) {
        preferredContentCountry = contentCountry;
    }

    public static void setPreferredLocalization(Localization localization) {
        preferredLocalization = localization;
    }

    public static void setupLocalization(Localization localization, ContentCountry contentCountry) {
        preferredLocalization = localization;
        if (contentCountry != null) {
            preferredContentCountry = contentCountry;
        } else {
            preferredContentCountry = localization.getCountryCode().isEmpty() ? ContentCountry.DEFAULT : new ContentCountry(localization.getCountryCode());
        }
    }

    public static void init(Downloader downloader2) {
        ExtractorLogger.d(TAG, "Default init called");
        init(downloader2, Localization.DEFAULT);
    }

    public static void setupLocalization(Localization localization) {
        setupLocalization(localization, null);
    }

    public static StreamingService getService(final int i) {
        return ServiceList.all().stream().filter(new o44(i, (byte) 1)).findFirst().orElseThrow(new Supplier() { // from class: qs4
            @Override // java.util.function.Supplier
            public final Object get() {
                return NewPipe.lambda$getService$1(i);
            }
        });
    }

    public static void init(Downloader downloader2, Localization localization, ContentCountry contentCountry) {
        ExtractorLogger.d(TAG, "Initializing with downloader={}, localization={}, country={}", downloader2, localization, contentCountry);
        downloader = downloader2;
        preferredLocalization = localization;
        preferredContentCountry = contentCountry;
    }
}
