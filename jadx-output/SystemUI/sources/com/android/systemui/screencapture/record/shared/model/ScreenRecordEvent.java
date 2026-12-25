package com.android.systemui.screencapture.record.shared.model;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenRecordEvent[] $VALUES;
    public static final ScreenRecordEvent SCREEN_RECORD_AUDIO_DEVICE_DISABLED;
    public static final ScreenRecordEvent SCREEN_RECORD_AUDIO_DEVICE_ENABLED;
    public static final ScreenRecordEvent SCREEN_RECORD_AUDIO_MIC_DISABLED;
    public static final ScreenRecordEvent SCREEN_RECORD_AUDIO_MIC_ENABLED;
    public static final ScreenRecordEvent SCREEN_RECORD_CAMERA_DISABLED_MID_RECORDING;
    public static final ScreenRecordEvent SCREEN_RECORD_CAMERA_DISABLED_PRE_RECORDING;
    public static final ScreenRecordEvent SCREEN_RECORD_CAMERA_ENABLED_MID_RECORDING;
    public static final ScreenRecordEvent SCREEN_RECORD_CAMERA_ENABLED_PRE_RECORDING;
    public static final ScreenRecordEvent SCREEN_RECORD_POST_RECORDING_DELETE;
    public static final ScreenRecordEvent SCREEN_RECORD_POST_RECORDING_EDIT;
    public static final ScreenRecordEvent SCREEN_RECORD_POST_RECORDING_NEW;
    public static final ScreenRecordEvent SCREEN_RECORD_POST_RECORDING_SHARE;
    public static final ScreenRecordEvent SCREEN_RECORD_RECORDING_STARTED;
    public static final ScreenRecordEvent SCREEN_RECORD_RECORDING_STOPPED_TOOLBAR;
    public static final ScreenRecordEvent SCREEN_RECORD_SHOW_TOUCHES_DISABLED_MID_RECORDING;
    public static final ScreenRecordEvent SCREEN_RECORD_SHOW_TOUCHES_DISABLED_PRE_RECORDING;
    public static final ScreenRecordEvent SCREEN_RECORD_SHOW_TOUCHES_ENABLED_MID_RECORDING;
    public static final ScreenRecordEvent SCREEN_RECORD_SHOW_TOUCHES_ENABLED_PRE_RECORDING;
    public static final ScreenRecordEvent SCREEN_RECORD_SURFACE_ADJUSTED_MID_RECORDING;
    public static final ScreenRecordEvent SCREEN_RECORD_SURFACE_ADJUSTED_PRE_RECORDING;
    private final int id;

    static {
        ScreenRecordEvent screenRecordEvent = new ScreenRecordEvent("SCREEN_RECORD_RECORDING_STARTED", 0, 2636);
        SCREEN_RECORD_RECORDING_STARTED = screenRecordEvent;
        ScreenRecordEvent screenRecordEvent2 = new ScreenRecordEvent("SCREEN_RECORD_RECORDING_STOPPED_NOTIFICATION", 1, 2637);
        ScreenRecordEvent screenRecordEvent3 = new ScreenRecordEvent("SCREEN_RECORD_RECORDING_STOPPED_QS_TILE", 2, 2638);
        ScreenRecordEvent screenRecordEvent4 = new ScreenRecordEvent("SCREEN_RECORD_RECORDING_STOPPED_TOOLBAR", 3, 2639);
        SCREEN_RECORD_RECORDING_STOPPED_TOOLBAR = screenRecordEvent4;
        ScreenRecordEvent screenRecordEvent5 = new ScreenRecordEvent("SCREEN_RECORD_AUDIO_MIC_ENABLED", 4, 2640);
        SCREEN_RECORD_AUDIO_MIC_ENABLED = screenRecordEvent5;
        ScreenRecordEvent screenRecordEvent6 = new ScreenRecordEvent("SCREEN_RECORD_AUDIO_MIC_DISABLED", 5, 2641);
        SCREEN_RECORD_AUDIO_MIC_DISABLED = screenRecordEvent6;
        ScreenRecordEvent screenRecordEvent7 = new ScreenRecordEvent("SCREEN_RECORD_AUDIO_DEVICE_ENABLED", 6, 2642);
        SCREEN_RECORD_AUDIO_DEVICE_ENABLED = screenRecordEvent7;
        ScreenRecordEvent screenRecordEvent8 = new ScreenRecordEvent("SCREEN_RECORD_AUDIO_DEVICE_DISABLED", 7, 2643);
        SCREEN_RECORD_AUDIO_DEVICE_DISABLED = screenRecordEvent8;
        ScreenRecordEvent screenRecordEvent9 = new ScreenRecordEvent("SCREEN_RECORD_SHOW_TOUCHES_ENABLED_PRE_RECORDING", 8, 2644);
        SCREEN_RECORD_SHOW_TOUCHES_ENABLED_PRE_RECORDING = screenRecordEvent9;
        ScreenRecordEvent screenRecordEvent10 = new ScreenRecordEvent("SCREEN_RECORD_SHOW_TOUCHES_DISABLED_PRE_RECORDING", 9, 2645);
        SCREEN_RECORD_SHOW_TOUCHES_DISABLED_PRE_RECORDING = screenRecordEvent10;
        ScreenRecordEvent screenRecordEvent11 = new ScreenRecordEvent("SCREEN_RECORD_SHOW_TOUCHES_ENABLED_MID_RECORDING", 10, 2646);
        SCREEN_RECORD_SHOW_TOUCHES_ENABLED_MID_RECORDING = screenRecordEvent11;
        ScreenRecordEvent screenRecordEvent12 = new ScreenRecordEvent("SCREEN_RECORD_SHOW_TOUCHES_DISABLED_MID_RECORDING", 11, 2647);
        SCREEN_RECORD_SHOW_TOUCHES_DISABLED_MID_RECORDING = screenRecordEvent12;
        ScreenRecordEvent screenRecordEvent13 = new ScreenRecordEvent("SCREEN_RECORD_TARGET_ENTIRE_SCREEN", 12, 2648);
        ScreenRecordEvent screenRecordEvent14 = new ScreenRecordEvent("SCREEN_RECORD_TARGET_SINGLE_APP", 13, 2649);
        ScreenRecordEvent screenRecordEvent15 = new ScreenRecordEvent("SCREEN_RECORD_CAMERA_ENABLED_PRE_RECORDING", 14, 2650);
        SCREEN_RECORD_CAMERA_ENABLED_PRE_RECORDING = screenRecordEvent15;
        ScreenRecordEvent screenRecordEvent16 = new ScreenRecordEvent("SCREEN_RECORD_CAMERA_DISABLED_PRE_RECORDING", 15, 2651);
        SCREEN_RECORD_CAMERA_DISABLED_PRE_RECORDING = screenRecordEvent16;
        ScreenRecordEvent screenRecordEvent17 = new ScreenRecordEvent("SCREEN_RECORD_CAMERA_ENABLED_MID_RECORDING", 16, 2652);
        SCREEN_RECORD_CAMERA_ENABLED_MID_RECORDING = screenRecordEvent17;
        ScreenRecordEvent screenRecordEvent18 = new ScreenRecordEvent("SCREEN_RECORD_CAMERA_DISABLED_MID_RECORDING", 17, 2653);
        SCREEN_RECORD_CAMERA_DISABLED_MID_RECORDING = screenRecordEvent18;
        ScreenRecordEvent screenRecordEvent19 = new ScreenRecordEvent("SCREEN_RECORD_SURFACE_ADJUSTED_PRE_RECORDING", 18, 2654);
        SCREEN_RECORD_SURFACE_ADJUSTED_PRE_RECORDING = screenRecordEvent19;
        ScreenRecordEvent screenRecordEvent20 = new ScreenRecordEvent("SCREEN_RECORD_SURFACE_ADJUSTED_MID_RECORDING", 19, 2655);
        SCREEN_RECORD_SURFACE_ADJUSTED_MID_RECORDING = screenRecordEvent20;
        ScreenRecordEvent screenRecordEvent21 = new ScreenRecordEvent("SCREEN_RECORD_POST_RECORDING_SHARE", 20, 2656);
        SCREEN_RECORD_POST_RECORDING_SHARE = screenRecordEvent21;
        ScreenRecordEvent screenRecordEvent22 = new ScreenRecordEvent("SCREEN_RECORD_POST_RECORDING_EDIT", 21, 2657);
        SCREEN_RECORD_POST_RECORDING_EDIT = screenRecordEvent22;
        ScreenRecordEvent screenRecordEvent23 = new ScreenRecordEvent("SCREEN_RECORD_POST_RECORDING_DELETE", 22, 2658);
        SCREEN_RECORD_POST_RECORDING_DELETE = screenRecordEvent23;
        ScreenRecordEvent screenRecordEvent24 = new ScreenRecordEvent("SCREEN_RECORD_POST_RECORDING_NEW", 23, 2659);
        SCREEN_RECORD_POST_RECORDING_NEW = screenRecordEvent24;
        ScreenRecordEvent[] screenRecordEventArr = {screenRecordEvent, screenRecordEvent2, screenRecordEvent3, screenRecordEvent4, screenRecordEvent5, screenRecordEvent6, screenRecordEvent7, screenRecordEvent8, screenRecordEvent9, screenRecordEvent10, screenRecordEvent11, screenRecordEvent12, screenRecordEvent13, screenRecordEvent14, screenRecordEvent15, screenRecordEvent16, screenRecordEvent17, screenRecordEvent18, screenRecordEvent19, screenRecordEvent20, screenRecordEvent21, screenRecordEvent22, screenRecordEvent23, screenRecordEvent24};
        $VALUES = screenRecordEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenRecordEventArr);
    }

    public ScreenRecordEvent(String str, int i, int i2) {
        this.id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ScreenRecordEvent valueOf(String str) {
        return (ScreenRecordEvent) Enum.valueOf(ScreenRecordEvent.class, str);
    }

    public static ScreenRecordEvent[] values() {
        return (ScreenRecordEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this.id;
    }
}
