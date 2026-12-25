package androidx.compose.material3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SnackbarDuration {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SnackbarDuration[] $VALUES;
    public static final SnackbarDuration Short;

    static {
        SnackbarDuration snackbarDuration = new SnackbarDuration("Short", 0);
        Short = snackbarDuration;
        SnackbarDuration[] snackbarDurationArr = {snackbarDuration, new SnackbarDuration("Long", 1), new SnackbarDuration("Indefinite", 2)};
        $VALUES = snackbarDurationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(snackbarDurationArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SnackbarDuration valueOf(String str) {
        return (SnackbarDuration) Enum.valueOf(SnackbarDuration.class, str);
    }

    public static SnackbarDuration[] values() {
        return (SnackbarDuration[]) $VALUES.clone();
    }
}
