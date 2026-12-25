package com.android.systemui.screencapture.common.shared.model;

import com.android.systemui.screencapture.ScreenCaptureEvent;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureUiSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenCaptureUiSource[] $VALUES;
    public static final ScreenCaptureUiSource APP_WINDOW_SCREENSHOT_KEYBOARD_SHORTCUT;
    public static final ScreenCaptureUiSource PARTIAL_SCREENSHOT_KEYBOARD_SHORTCUT;
    public static final ScreenCaptureUiSource QUICK_SETTINGS_TILE;
    private final ScreenCaptureEvent event;

    static {
        ScreenCaptureUiSource screenCaptureUiSource = new ScreenCaptureUiSource("QUICK_SETTINGS_TILE", 0, ScreenCaptureEvent.SCREEN_CAPTURE_UI_SOURCE_QUICK_SETTINGS);
        QUICK_SETTINGS_TILE = screenCaptureUiSource;
        ScreenCaptureUiSource screenCaptureUiSource2 = new ScreenCaptureUiSource("NOTIFICATION", 1, ScreenCaptureEvent.SCREEN_CAPTURE_UI_SOURCE_NOTIFICATION);
        ScreenCaptureUiSource screenCaptureUiSource3 = new ScreenCaptureUiSource("PARTIAL_SCREENSHOT_KEYBOARD_SHORTCUT", 2, ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_PARTIAL_SCREENSHOT_KEYBOARD_SHORTCUT);
        PARTIAL_SCREENSHOT_KEYBOARD_SHORTCUT = screenCaptureUiSource3;
        ScreenCaptureUiSource screenCaptureUiSource4 = new ScreenCaptureUiSource("APP_WINDOW_SCREENSHOT_KEYBOARD_SHORTCUT", 3, ScreenCaptureEvent.SCREEN_CAPTURE_LARGE_SCREEN_APP_WINDOW_SCREENSHOT_KEYBOARD_SHORTCUT);
        APP_WINDOW_SCREENSHOT_KEYBOARD_SHORTCUT = screenCaptureUiSource4;
        ScreenCaptureUiSource[] screenCaptureUiSourceArr = {screenCaptureUiSource, screenCaptureUiSource2, screenCaptureUiSource3, screenCaptureUiSource4};
        $VALUES = screenCaptureUiSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenCaptureUiSourceArr);
    }

    public ScreenCaptureUiSource(String str, int i, ScreenCaptureEvent screenCaptureEvent) {
        this.event = screenCaptureEvent;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ScreenCaptureUiSource valueOf(String str) {
        return (ScreenCaptureUiSource) Enum.valueOf(ScreenCaptureUiSource.class, str);
    }

    public static ScreenCaptureUiSource[] values() {
        return (ScreenCaptureUiSource[]) $VALUES.clone();
    }

    public final ScreenCaptureEvent getEvent() {
        return this.event;
    }
}
