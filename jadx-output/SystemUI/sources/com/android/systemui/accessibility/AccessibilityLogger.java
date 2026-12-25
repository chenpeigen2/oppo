package com.android.systemui.accessibility;

import com.android.internal.annotations.GuardedBy;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AccessibilityLogger {
    private final SystemClock clock;

    @GuardedBy({"clock"})
    private UiEventLogger.UiEventEnum lastEventThrottled;
    public long lastTimeThrottledMs;
    private final UiEventLogger uiEventLogger;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class MagnificationSettingsEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MagnificationSettingsEvent[] $VALUES;
        public static final MagnificationSettingsEvent MAGNIFICATION_SETTINGS_PANEL_CLOSED;
        public static final MagnificationSettingsEvent MAGNIFICATION_SETTINGS_PANEL_FOLLOW_TYPING_DISABLED;
        public static final MagnificationSettingsEvent MAGNIFICATION_SETTINGS_PANEL_FOLLOW_TYPING_ENABLED;
        public static final MagnificationSettingsEvent MAGNIFICATION_SETTINGS_PANEL_MAGNIFY_IME_DISABLED;
        public static final MagnificationSettingsEvent MAGNIFICATION_SETTINGS_PANEL_MAGNIFY_IME_ENABLED;
        public static final MagnificationSettingsEvent MAGNIFICATION_SETTINGS_PANEL_OPENED;
        public static final MagnificationSettingsEvent MAGNIFICATION_SETTINGS_SIZE_EDITING_ACTIVATED;
        public static final MagnificationSettingsEvent MAGNIFICATION_SETTINGS_SIZE_EDITING_DEACTIVATED;
        public static final MagnificationSettingsEvent MAGNIFICATION_SETTINGS_WINDOW_SIZE_SELECTED;
        public static final MagnificationSettingsEvent MAGNIFICATION_SETTINGS_ZOOM_SLIDER_CHANGED;
        private final int id;

        static {
            MagnificationSettingsEvent magnificationSettingsEvent = new MagnificationSettingsEvent("MAGNIFICATION_SETTINGS_PANEL_OPENED", 0, 1381);
            MAGNIFICATION_SETTINGS_PANEL_OPENED = magnificationSettingsEvent;
            MagnificationSettingsEvent magnificationSettingsEvent2 = new MagnificationSettingsEvent("MAGNIFICATION_SETTINGS_PANEL_CLOSED", 1, 1382);
            MAGNIFICATION_SETTINGS_PANEL_CLOSED = magnificationSettingsEvent2;
            MagnificationSettingsEvent magnificationSettingsEvent3 = new MagnificationSettingsEvent("MAGNIFICATION_SETTINGS_SIZE_EDITING_ACTIVATED", 2, 1383);
            MAGNIFICATION_SETTINGS_SIZE_EDITING_ACTIVATED = magnificationSettingsEvent3;
            MagnificationSettingsEvent magnificationSettingsEvent4 = new MagnificationSettingsEvent("MAGNIFICATION_SETTINGS_SIZE_EDITING_DEACTIVATED", 3, 1384);
            MAGNIFICATION_SETTINGS_SIZE_EDITING_DEACTIVATED = magnificationSettingsEvent4;
            MagnificationSettingsEvent magnificationSettingsEvent5 = new MagnificationSettingsEvent("MAGNIFICATION_SETTINGS_ZOOM_SLIDER_CHANGED", 4, 1385);
            MAGNIFICATION_SETTINGS_ZOOM_SLIDER_CHANGED = magnificationSettingsEvent5;
            MagnificationSettingsEvent magnificationSettingsEvent6 = new MagnificationSettingsEvent("MAGNIFICATION_SETTINGS_WINDOW_SIZE_SELECTED", 5, 1386);
            MAGNIFICATION_SETTINGS_WINDOW_SIZE_SELECTED = magnificationSettingsEvent6;
            MagnificationSettingsEvent magnificationSettingsEvent7 = new MagnificationSettingsEvent("MAGNIFICATION_SETTINGS_PANEL_MAGNIFY_IME_ENABLED", 6, 2321);
            MAGNIFICATION_SETTINGS_PANEL_MAGNIFY_IME_ENABLED = magnificationSettingsEvent7;
            MagnificationSettingsEvent magnificationSettingsEvent8 = new MagnificationSettingsEvent("MAGNIFICATION_SETTINGS_PANEL_MAGNIFY_IME_DISABLED", 7, 2322);
            MAGNIFICATION_SETTINGS_PANEL_MAGNIFY_IME_DISABLED = magnificationSettingsEvent8;
            MagnificationSettingsEvent magnificationSettingsEvent9 = new MagnificationSettingsEvent("MAGNIFICATION_SETTINGS_PANEL_FOLLOW_TYPING_ENABLED", 8, 2323);
            MAGNIFICATION_SETTINGS_PANEL_FOLLOW_TYPING_ENABLED = magnificationSettingsEvent9;
            MagnificationSettingsEvent magnificationSettingsEvent10 = new MagnificationSettingsEvent("MAGNIFICATION_SETTINGS_PANEL_FOLLOW_TYPING_DISABLED", 9, 2324);
            MAGNIFICATION_SETTINGS_PANEL_FOLLOW_TYPING_DISABLED = magnificationSettingsEvent10;
            MagnificationSettingsEvent[] magnificationSettingsEventArr = {magnificationSettingsEvent, magnificationSettingsEvent2, magnificationSettingsEvent3, magnificationSettingsEvent4, magnificationSettingsEvent5, magnificationSettingsEvent6, magnificationSettingsEvent7, magnificationSettingsEvent8, magnificationSettingsEvent9, magnificationSettingsEvent10};
            $VALUES = magnificationSettingsEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(magnificationSettingsEventArr);
        }

        public MagnificationSettingsEvent(String str, int i, int i2) {
            this.id = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static MagnificationSettingsEvent valueOf(String str) {
            return (MagnificationSettingsEvent) Enum.valueOf(MagnificationSettingsEvent.class, str);
        }

        public static MagnificationSettingsEvent[] values() {
            return (MagnificationSettingsEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.id;
        }
    }

    public AccessibilityLogger(UiEventLogger uiEventLogger, SystemClock systemClock) {
        this.uiEventLogger = uiEventLogger;
        this.clock = systemClock;
    }

    public final void log(UiEventLogger.UiEventEnum uiEventEnum) {
        this.uiEventLogger.log(uiEventEnum);
    }

    public final void logThrottled(UiEventLogger.UiEventEnum uiEventEnum, int i) {
        synchronized (this.clock) {
            try {
                ((SystemClockImpl) this.clock).getClass();
                long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                boolean z = Intrinsics.areEqual(uiEventEnum, this.lastEventThrottled) && jElapsedRealtime - this.lastTimeThrottledMs < ((long) i);
                this.lastEventThrottled = uiEventEnum;
                this.lastTimeThrottledMs = jElapsedRealtime;
                if (z) {
                    return;
                }
                log(uiEventEnum);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void logWithPosition(UiEventLogger.UiEventEnum uiEventEnum, int i) {
        this.uiEventLogger.logWithPosition(uiEventEnum, 0, (String) null, i);
    }

    public final void logThrottled(UiEventLogger.UiEventEnum uiEventEnum) {
        logThrottled(uiEventEnum, 2000);
    }
}
