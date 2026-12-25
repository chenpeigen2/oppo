package androidx.compose.material3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SearchBarValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchBarValue[] $VALUES;
    public static final SearchBarValue Collapsed;
    public static final SearchBarValue Expanded;

    static {
        SearchBarValue searchBarValue = new SearchBarValue("Collapsed", 0);
        Collapsed = searchBarValue;
        SearchBarValue searchBarValue2 = new SearchBarValue("Expanded", 1);
        Expanded = searchBarValue2;
        SearchBarValue[] searchBarValueArr = {searchBarValue, searchBarValue2};
        $VALUES = searchBarValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchBarValueArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SearchBarValue valueOf(String str) {
        return (SearchBarValue) Enum.valueOf(SearchBarValue.class, str);
    }

    public static SearchBarValue[] values() {
        return (SearchBarValue[]) $VALUES.clone();
    }
}
