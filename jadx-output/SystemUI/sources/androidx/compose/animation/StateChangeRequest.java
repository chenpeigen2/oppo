package androidx.compose.animation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StateChangeRequest {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StateChangeRequest[] $VALUES;
    public static final StateChangeRequest MatchFound;
    public static final StateChangeRequest NoRequest;
    public static final StateChangeRequest VisibleContentAbsentDuringTransition;

    static {
        StateChangeRequest stateChangeRequest = new StateChangeRequest("NoRequest", 0);
        NoRequest = stateChangeRequest;
        StateChangeRequest stateChangeRequest2 = new StateChangeRequest("MatchFound", 1);
        MatchFound = stateChangeRequest2;
        StateChangeRequest stateChangeRequest3 = new StateChangeRequest("VisibleContentAbsentDuringTransition", 2);
        VisibleContentAbsentDuringTransition = stateChangeRequest3;
        StateChangeRequest[] stateChangeRequestArr = {stateChangeRequest, stateChangeRequest2, stateChangeRequest3, new StateChangeRequest("NoMatchFound", 3)};
        $VALUES = stateChangeRequestArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stateChangeRequestArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static StateChangeRequest valueOf(String str) {
        return (StateChangeRequest) Enum.valueOf(StateChangeRequest.class, str);
    }

    public static StateChangeRequest[] values() {
        return (StateChangeRequest[]) $VALUES.clone();
    }
}
