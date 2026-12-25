package kotlin.io;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnErrorAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OnErrorAction[] $VALUES;
    public static final OnErrorAction TERMINATE;

    static {
        OnErrorAction onErrorAction = new OnErrorAction("SKIP", 0);
        OnErrorAction onErrorAction2 = new OnErrorAction("TERMINATE", 1);
        TERMINATE = onErrorAction2;
        OnErrorAction[] onErrorActionArr = {onErrorAction, onErrorAction2};
        $VALUES = onErrorActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(onErrorActionArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OnErrorAction valueOf(String str) {
        return (OnErrorAction) Enum.valueOf(OnErrorAction.class, str);
    }

    public static OnErrorAction[] values() {
        return (OnErrorAction[]) $VALUES.clone();
    }
}
