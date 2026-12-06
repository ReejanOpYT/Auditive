package org.schabi.newpipe.extractor.localization;

import defpackage.g21;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeParseException;
import org.schabi.newpipe.extractor.exceptions.ParsingException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class DateWrapper implements Serializable {
    private final Instant instant;
    private final boolean isApproximation;

    public DateWrapper(LocalDateTime localDateTime, boolean z) {
        this(localDateTime.atZone(ZoneId.systemDefault()).toInstant(), z);
    }

    public static DateWrapper fromInstant(String str) throws ParsingException {
        if (str == null) {
            return null;
        }
        try {
            return new DateWrapper(Instant.parse(str));
        } catch (DateTimeParseException e) {
            throw new ParsingException(g21.o("Could not parse date: \"", str, "\""), e);
        }
    }

    public static DateWrapper fromOffsetDateTime(String str) throws ParsingException {
        if (str == null) {
            return null;
        }
        try {
            return new DateWrapper(OffsetDateTime.parse(str));
        } catch (DateTimeParseException e) {
            throw new ParsingException(g21.o("Could not parse date: \"", str, "\""), e);
        }
    }

    public Instant getInstant() {
        return this.instant;
    }

    public LocalDateTime getLocalDateTime() {
        return getLocalDateTime(ZoneId.systemDefault());
    }

    public boolean isApproximation() {
        return this.isApproximation;
    }

    public OffsetDateTime offsetDateTime() {
        return this.instant.atOffset(ZoneOffset.UTC);
    }

    public String toString() {
        return "DateWrapper{instant=" + this.instant + ", isApproximation=" + this.isApproximation + "}";
    }

    public LocalDateTime getLocalDateTime(ZoneId zoneId) {
        return LocalDateTime.ofInstant(this.instant, zoneId);
    }

    public DateWrapper(OffsetDateTime offsetDateTime, boolean z) {
        this(offsetDateTime.toInstant(), z);
    }

    public DateWrapper(Instant instant) {
        this(instant, false);
    }

    public DateWrapper(Instant instant, boolean z) {
        this.instant = instant;
        this.isApproximation = z;
    }

    public DateWrapper(OffsetDateTime offsetDateTime) {
        this(offsetDateTime, false);
    }
}
