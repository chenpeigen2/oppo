package com.android.wm.shell.desktopmode.common;

import android.graphics.Rect;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.heytap.accessory.constant.AFConstants;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ToggleTaskSizeInteraction {
    private final Rect animationStartBounds;
    private final Integer cujTracing;
    private final Direction direction;
    private final DesktopModeEventLogger.Companion.InputMethod inputMethod;
    private final String jankTag;
    private final DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger;
    private final Source source;
    private final DesktopModeUiEventLogger.DesktopUiEventEnum uiEvent;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AmbiguousSource {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AmbiguousSource[] $VALUES;
        public static final AmbiguousSource HEADER_BUTTON = new AmbiguousSource("HEADER_BUTTON", 0);
        public static final AmbiguousSource MAXIMIZE_MENU = new AmbiguousSource("MAXIMIZE_MENU", 1);
        public static final AmbiguousSource DOUBLE_TAP = new AmbiguousSource("DOUBLE_TAP", 2);

        private static final /* synthetic */ AmbiguousSource[] $values() {
            return new AmbiguousSource[]{HEADER_BUTTON, MAXIMIZE_MENU, DOUBLE_TAP};
        }

        static {
            AmbiguousSource[] ambiguousSourceArr$values = $values();
            $VALUES = ambiguousSourceArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(ambiguousSourceArr$values);
        }

        private AmbiguousSource(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AmbiguousSource valueOf(String str) {
            return (AmbiguousSource) Enum.valueOf(AmbiguousSource.class, str);
        }

        public static AmbiguousSource[] values() {
            return (AmbiguousSource[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Direction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Direction[] $VALUES;
        public static final Direction MAXIMIZE = new Direction("MAXIMIZE", 0);
        public static final Direction RESTORE = new Direction("RESTORE", 1);

        private static final /* synthetic */ Direction[] $values() {
            return new Direction[]{MAXIMIZE, RESTORE};
        }

        static {
            Direction[] directionArr$values = $values();
            $VALUES = directionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(directionArr$values);
        }

        private Direction(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Source {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Source[] $VALUES;
        public static final Source HEADER_BUTTON_TO_MAXIMIZE = new Source("HEADER_BUTTON_TO_MAXIMIZE", 0);
        public static final Source HEADER_BUTTON_TO_RESTORE = new Source("HEADER_BUTTON_TO_RESTORE", 1);
        public static final Source KEYBOARD_SHORTCUT = new Source("KEYBOARD_SHORTCUT", 2);
        public static final Source HEADER_DRAG_TO_TOP = new Source("HEADER_DRAG_TO_TOP", 3);
        public static final Source MAXIMIZE_MENU_TO_MAXIMIZE = new Source("MAXIMIZE_MENU_TO_MAXIMIZE", 4);
        public static final Source MAXIMIZE_MENU_TO_RESTORE = new Source("MAXIMIZE_MENU_TO_RESTORE", 5);
        public static final Source DOUBLE_TAP_TO_MAXIMIZE = new Source("DOUBLE_TAP_TO_MAXIMIZE", 6);
        public static final Source DOUBLE_TAP_TO_RESTORE = new Source("DOUBLE_TAP_TO_RESTORE", 7);

        private static final /* synthetic */ Source[] $values() {
            return new Source[]{HEADER_BUTTON_TO_MAXIMIZE, HEADER_BUTTON_TO_RESTORE, KEYBOARD_SHORTCUT, HEADER_DRAG_TO_TOP, MAXIMIZE_MENU_TO_MAXIMIZE, MAXIMIZE_MENU_TO_RESTORE, DOUBLE_TAP_TO_MAXIMIZE, DOUBLE_TAP_TO_RESTORE};
        }

        static {
            Source[] sourceArr$values = $values();
            $VALUES = sourceArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(sourceArr$values);
        }

        private Source(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Source valueOf(String str) {
            return (Source) Enum.valueOf(Source.class, str);
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Source.values().length];
            try {
                iArr[Source.HEADER_BUTTON_TO_MAXIMIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Source.HEADER_BUTTON_TO_RESTORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Source.KEYBOARD_SHORTCUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Source.HEADER_DRAG_TO_TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Source.MAXIMIZE_MENU_TO_MAXIMIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Source.MAXIMIZE_MENU_TO_RESTORE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Source.DOUBLE_TAP_TO_MAXIMIZE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Source.DOUBLE_TAP_TO_RESTORE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ToggleTaskSizeInteraction(Direction direction, Source source, DesktopModeEventLogger.Companion.InputMethod inputMethod, Rect rect) {
        DesktopModeUiEventLogger.DesktopUiEventEnum desktopUiEventEnum;
        DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger;
        Integer num = 104;
        Integer numValueOf = Integer.valueOf(AFConstants.ACTION_DEVICE_ACCEPTED);
        this.direction = direction;
        this.source = source;
        this.inputMethod = inputMethod;
        this.animationStartBounds = rect;
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        String str = "caption_bar_button";
        switch (iArr[source.ordinal()]) {
            case 1:
            case 2:
                break;
            case 3:
            case 4:
                str = null;
                break;
            case 5:
            case 6:
                str = "maximize_menu";
                break;
            case 7:
            case 8:
                str = "double_tap";
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                throw null;
        }
        this.jankTag = str;
        switch (iArr[source.ordinal()]) {
            case 1:
                desktopUiEventEnum = DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_TAP;
                break;
            case 2:
                desktopUiEventEnum = DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_RESTORE_BUTTON_TAP;
                break;
            case 3:
            case 4:
                desktopUiEventEnum = null;
                break;
            case 5:
                desktopUiEventEnum = DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_MAXIMIZE;
                break;
            case 6:
                desktopUiEventEnum = DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_RESTORE;
                break;
            case 7:
                desktopUiEventEnum = DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_HEADER_DOUBLE_TAP_TO_MAXIMIZE;
                break;
            case 8:
                desktopUiEventEnum = DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_HEADER_DOUBLE_TAP_TO_RESTORE;
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                throw null;
        }
        this.uiEvent = desktopUiEventEnum;
        switch (iArr[source.ordinal()]) {
            case 1:
                resizeTrigger = DesktopModeEventLogger.Companion.ResizeTrigger.MAXIMIZE_BUTTON;
                break;
            case 2:
                resizeTrigger = DesktopModeEventLogger.Companion.ResizeTrigger.MAXIMIZE_BUTTON;
                break;
            case 3:
                resizeTrigger = DesktopModeEventLogger.Companion.ResizeTrigger.UNKNOWN_RESIZE_TRIGGER;
                break;
            case 4:
                resizeTrigger = DesktopModeEventLogger.Companion.ResizeTrigger.DRAG_TO_TOP_RESIZE_TRIGGER;
                break;
            case 5:
                resizeTrigger = DesktopModeEventLogger.Companion.ResizeTrigger.MAXIMIZE_MENU;
                break;
            case 6:
                resizeTrigger = DesktopModeEventLogger.Companion.ResizeTrigger.MAXIMIZE_MENU;
                break;
            case 7:
                resizeTrigger = DesktopModeEventLogger.Companion.ResizeTrigger.DOUBLE_TAP_APP_HEADER;
                break;
            case 8:
                resizeTrigger = DesktopModeEventLogger.Companion.ResizeTrigger.DOUBLE_TAP_APP_HEADER;
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                throw null;
        }
        this.resizeTrigger = resizeTrigger;
        switch (iArr[source.ordinal()]) {
            case 1:
            case 5:
            case 7:
                break;
            case 2:
            case 6:
            case 8:
                num = numValueOf;
                break;
            case 3:
            case 4:
                num = null;
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                throw null;
        }
        this.cujTracing = num;
    }

    public static /* synthetic */ ToggleTaskSizeInteraction copy$default(ToggleTaskSizeInteraction toggleTaskSizeInteraction, Direction direction, Source source, DesktopModeEventLogger.Companion.InputMethod inputMethod, Rect rect, int i, Object obj) {
        if ((i & 1) != 0) {
            direction = toggleTaskSizeInteraction.direction;
        }
        if ((i & 2) != 0) {
            source = toggleTaskSizeInteraction.source;
        }
        if ((i & 4) != 0) {
            inputMethod = toggleTaskSizeInteraction.inputMethod;
        }
        if ((i & 8) != 0) {
            rect = toggleTaskSizeInteraction.animationStartBounds;
        }
        return toggleTaskSizeInteraction.copy(direction, source, inputMethod, rect);
    }

    public final Direction component1() {
        return this.direction;
    }

    public final Source component2() {
        return this.source;
    }

    public final DesktopModeEventLogger.Companion.InputMethod component3() {
        return this.inputMethod;
    }

    public final Rect component4() {
        return this.animationStartBounds;
    }

    public final ToggleTaskSizeInteraction copy(Direction direction, Source source, DesktopModeEventLogger.Companion.InputMethod inputMethod, Rect rect) {
        return new ToggleTaskSizeInteraction(direction, source, inputMethod, rect);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToggleTaskSizeInteraction)) {
            return false;
        }
        ToggleTaskSizeInteraction toggleTaskSizeInteraction = (ToggleTaskSizeInteraction) obj;
        return this.direction == toggleTaskSizeInteraction.direction && this.source == toggleTaskSizeInteraction.source && this.inputMethod == toggleTaskSizeInteraction.inputMethod && Intrinsics.areEqual(this.animationStartBounds, toggleTaskSizeInteraction.animationStartBounds);
    }

    public final Rect getAnimationStartBounds() {
        return this.animationStartBounds;
    }

    public final Integer getCujTracing() {
        return this.cujTracing;
    }

    public final Direction getDirection() {
        return this.direction;
    }

    public final DesktopModeEventLogger.Companion.InputMethod getInputMethod() {
        return this.inputMethod;
    }

    public final String getJankTag() {
        return this.jankTag;
    }

    public final DesktopModeEventLogger.Companion.ResizeTrigger getResizeTrigger() {
        return this.resizeTrigger;
    }

    public final Source getSource() {
        return this.source;
    }

    public final DesktopModeUiEventLogger.DesktopUiEventEnum getUiEvent() {
        return this.uiEvent;
    }

    public int hashCode() {
        int iHashCode = (this.inputMethod.hashCode() + ((this.source.hashCode() + (this.direction.hashCode() * 31)) * 31)) * 31;
        Rect rect = this.animationStartBounds;
        return iHashCode + (rect == null ? 0 : rect.hashCode());
    }

    public String toString() {
        return "ToggleTaskSizeInteraction(direction=" + this.direction + ", source=" + this.source + ", inputMethod=" + this.inputMethod + ", animationStartBounds=" + this.animationStartBounds + ")";
    }

    public /* synthetic */ ToggleTaskSizeInteraction(Direction direction, Source source, DesktopModeEventLogger.Companion.InputMethod inputMethod, Rect rect, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(direction, source, inputMethod, (i & 8) != 0 ? null : rect);
    }

    public ToggleTaskSizeInteraction(boolean z, Source source, DesktopModeEventLogger.Companion.InputMethod inputMethod) {
        this(z ? Direction.RESTORE : Direction.MAXIMIZE, source, inputMethod, null, 8, null);
    }

    public ToggleTaskSizeInteraction(Direction direction, Source source, DesktopModeEventLogger.Companion.InputMethod inputMethod) {
        this(direction, source, inputMethod, null, 8, null);
    }
}
