package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes.dex */
public final class ParamFormat {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ParamFormat[] $VALUES;
    private final int format;

    @SerializedName("1")
    public static final ParamFormat INT = new ParamFormat("INT", 0, 1);

    @SerializedName("2")
    public static final ParamFormat STRING = new ParamFormat("STRING", 1, 2);

    @SerializedName("3")
    public static final ParamFormat BOOLEAN = new ParamFormat("BOOLEAN", 2, 3);

    private static final /* synthetic */ ParamFormat[] $values() {
        return new ParamFormat[]{INT, STRING, BOOLEAN};
    }

    static {
        ParamFormat[] paramFormatArr$values = $values();
        $VALUES = paramFormatArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(paramFormatArr$values);
    }

    private ParamFormat(String str, int i, int i2) {
        this.format = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ParamFormat valueOf(String str) {
        return (ParamFormat) Enum.valueOf(ParamFormat.class, str);
    }

    public static ParamFormat[] values() {
        return (ParamFormat[]) $VALUES.clone();
    }

    public final int getFormat() {
        return this.format;
    }
}
