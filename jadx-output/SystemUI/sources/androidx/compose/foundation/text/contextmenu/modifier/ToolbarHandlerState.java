package androidx.compose.foundation.text.contextmenu.modifier;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ToolbarHandlerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ToolbarHandlerState[] $VALUES;
    public static final ToolbarHandlerState Attached;
    public static final ToolbarHandlerState Detached;
    public static final ToolbarHandlerState Uninitialized;

    static {
        ToolbarHandlerState toolbarHandlerState = new ToolbarHandlerState("Uninitialized", 0);
        Uninitialized = toolbarHandlerState;
        ToolbarHandlerState toolbarHandlerState2 = new ToolbarHandlerState("Detached", 1);
        Detached = toolbarHandlerState2;
        ToolbarHandlerState toolbarHandlerState3 = new ToolbarHandlerState("Attached", 2);
        Attached = toolbarHandlerState3;
        ToolbarHandlerState[] toolbarHandlerStateArr = {toolbarHandlerState, toolbarHandlerState2, toolbarHandlerState3};
        $VALUES = toolbarHandlerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(toolbarHandlerStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ToolbarHandlerState valueOf(String str) {
        return (ToolbarHandlerState) Enum.valueOf(ToolbarHandlerState.class, str);
    }

    public static ToolbarHandlerState[] values() {
        return (ToolbarHandlerState[]) $VALUES.clone();
    }
}
