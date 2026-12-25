package com.android.systemui.screencapture;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenCaptureEvent[] $VALUES;
    public static final Companion Companion;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_APP_WINDOW_SCREENSHOT_KEYBOARD_SHORTCUT;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_APP_WINDOW_SCREENSHOT_REQUESTED;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_CLOSE_UI_WITHOUT_CAPTURE;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_FULLSCREEN_SCREENSHOT_REQUESTED;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_PARTIAL_SCREENSHOT_KEYBOARD_SHORTCUT;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_PARTIAL_SCREENSHOT_REQUESTED;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_APP_WINDOW_RECORDING;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_APP_WINDOW_SCREENSHOT;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_FULLSCREEN_RECORDING;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_FULLSCREEN_SCREENSHOT;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_PARTIAL_RECORDING;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_PARTIAL_SCREENSHOT;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_TOOK_APP_WINDOW_RECORDING;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_TOOK_FULLSCREEN_RECORDING;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_UI_SOURCE_NOTIFICATION;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_UI_SOURCE_QUICK_SETTINGS;
    private final int id;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ScreenCaptureEvent fromRegionAndType(ScreenCaptureRegion screenCaptureRegion, ScreenCaptureType screenCaptureType) {
            int iOrdinal = screenCaptureRegion.ordinal();
            if (iOrdinal == 0) {
                int iOrdinal2 = screenCaptureType.ordinal();
                if (iOrdinal2 == 0) {
                    return ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_FULLSCREEN_SCREENSHOT;
                }
                if (iOrdinal2 == 1) {
                    return ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_FULLSCREEN_RECORDING;
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            if (iOrdinal == 1) {
                int iOrdinal3 = screenCaptureType.ordinal();
                if (iOrdinal3 == 0) {
                    return ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_PARTIAL_SCREENSHOT;
                }
                if (iOrdinal3 == 1) {
                    return ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_PARTIAL_RECORDING;
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            if (iOrdinal != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            int iOrdinal4 = screenCaptureType.ordinal();
            if (iOrdinal4 == 0) {
                return ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_APP_WINDOW_SCREENSHOT;
            }
            if (iOrdinal4 == 1) {
                return ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_APP_WINDOW_RECORDING;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    static {
        ScreenCaptureEvent screenCaptureEvent = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_CLOSE_UI_WITHOUT_CAPTURE", 0, 2486);
        SCREEN_CAPTURE_LARGE_SCREEN_CLOSE_UI_WITHOUT_CAPTURE = screenCaptureEvent;
        ScreenCaptureEvent screenCaptureEvent2 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_FULLSCREEN_SCREENSHOT_REQUESTED", 1, 2490);
        SCREEN_CAPTURE_LARGE_SCREEN_FULLSCREEN_SCREENSHOT_REQUESTED = screenCaptureEvent2;
        ScreenCaptureEvent screenCaptureEvent3 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_PARTIAL_SCREENSHOT_REQUESTED", 2, 2491);
        SCREEN_CAPTURE_LARGE_SCREEN_PARTIAL_SCREENSHOT_REQUESTED = screenCaptureEvent3;
        ScreenCaptureEvent screenCaptureEvent4 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_PARTIAL_SCREENSHOT_KEYBOARD_SHORTCUT", 3, 2495);
        SCREEN_CAPTURE_LARGE_SCREEN_PARTIAL_SCREENSHOT_KEYBOARD_SHORTCUT = screenCaptureEvent4;
        ScreenCaptureEvent screenCaptureEvent5 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_FULLSCREEN_SCREENSHOT", 4, 2501);
        SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_FULLSCREEN_SCREENSHOT = screenCaptureEvent5;
        ScreenCaptureEvent screenCaptureEvent6 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_FULLSCREEN_RECORDING", 5, 2502);
        SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_FULLSCREEN_RECORDING = screenCaptureEvent6;
        ScreenCaptureEvent screenCaptureEvent7 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_PARTIAL_SCREENSHOT", 6, 2503);
        SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_PARTIAL_SCREENSHOT = screenCaptureEvent7;
        ScreenCaptureEvent screenCaptureEvent8 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_PARTIAL_RECORDING", 7, 2504);
        SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_PARTIAL_RECORDING = screenCaptureEvent8;
        ScreenCaptureEvent screenCaptureEvent9 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_APP_WINDOW_SCREENSHOT", 8, 2505);
        SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_APP_WINDOW_SCREENSHOT = screenCaptureEvent9;
        ScreenCaptureEvent screenCaptureEvent10 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_APP_WINDOW_RECORDING", 9, 2506);
        SCREEN_CAPTURE_LARGE_SCREEN_SELECTED_APP_WINDOW_RECORDING = screenCaptureEvent10;
        ScreenCaptureEvent screenCaptureEvent11 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_APP_WINDOW_SCREENSHOT_KEYBOARD_SHORTCUT", 10, 2529);
        SCREEN_CAPTURE_LARGE_SCREEN_APP_WINDOW_SCREENSHOT_KEYBOARD_SHORTCUT = screenCaptureEvent11;
        ScreenCaptureEvent screenCaptureEvent12 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_APP_WINDOW_SCREENSHOT_REQUESTED", 11, 2569);
        SCREEN_CAPTURE_LARGE_SCREEN_APP_WINDOW_SCREENSHOT_REQUESTED = screenCaptureEvent12;
        ScreenCaptureEvent screenCaptureEvent13 = new ScreenCaptureEvent("SCREEN_CAPTURE_UI_SOURCE_QUICK_SETTINGS", 12, 2593);
        SCREEN_CAPTURE_UI_SOURCE_QUICK_SETTINGS = screenCaptureEvent13;
        ScreenCaptureEvent screenCaptureEvent14 = new ScreenCaptureEvent("SCREEN_CAPTURE_UI_SOURCE_NOTIFICATION", 13, 2662);
        SCREEN_CAPTURE_UI_SOURCE_NOTIFICATION = screenCaptureEvent14;
        ScreenCaptureEvent screenCaptureEvent15 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_TOOK_FULLSCREEN_RECORDING", 14, 2624);
        SCREEN_CAPTURE_LARGE_SCREEN_TOOK_FULLSCREEN_RECORDING = screenCaptureEvent15;
        ScreenCaptureEvent screenCaptureEvent16 = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_TOOK_APP_WINDOW_RECORDING", 15, 2625);
        SCREEN_CAPTURE_LARGE_SCREEN_TOOK_APP_WINDOW_RECORDING = screenCaptureEvent16;
        ScreenCaptureEvent[] screenCaptureEventArr = {screenCaptureEvent, screenCaptureEvent2, screenCaptureEvent3, screenCaptureEvent4, screenCaptureEvent5, screenCaptureEvent6, screenCaptureEvent7, screenCaptureEvent8, screenCaptureEvent9, screenCaptureEvent10, screenCaptureEvent11, screenCaptureEvent12, screenCaptureEvent13, screenCaptureEvent14, screenCaptureEvent15, screenCaptureEvent16};
        $VALUES = screenCaptureEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenCaptureEventArr);
        Companion = new Companion();
    }

    public ScreenCaptureEvent(String str, int i, int i2) {
        this.id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ScreenCaptureEvent valueOf(String str) {
        return (ScreenCaptureEvent) Enum.valueOf(ScreenCaptureEvent.class, str);
    }

    public static ScreenCaptureEvent[] values() {
        return (ScreenCaptureEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this.id;
    }
}
