package com.android.systemui.volume.panel.ui;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelUiEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VolumePanelUiEvent[] $VALUES;
    public static final Companion Companion;
    public static final VolumePanelUiEvent VOLUME_PANEL_ACCESSIBILITY_SLIDER_TOUCHED;
    public static final VolumePanelUiEvent VOLUME_PANEL_ALARM_SLIDER_TOUCHED;
    public static final VolumePanelUiEvent VOLUME_PANEL_AUDIO_MODE_CHANGE_TO_CALLING;
    public static final VolumePanelUiEvent VOLUME_PANEL_AUDIO_MODE_CHANGE_TO_NORMAL;
    public static final VolumePanelUiEvent VOLUME_PANEL_AUDIO_SHARING_SLIDER_TOUCHED;
    public static final VolumePanelUiEvent VOLUME_PANEL_GONE;
    public static final VolumePanelUiEvent VOLUME_PANEL_LIVE_CAPTION_TOGGLE_CLICKED;
    public static final VolumePanelUiEvent VOLUME_PANEL_LIVE_CAPTION_TOGGLE_GONE;
    public static final VolumePanelUiEvent VOLUME_PANEL_LIVE_CAPTION_TOGGLE_SHOWN;
    public static final VolumePanelUiEvent VOLUME_PANEL_MEDIA_INPUT_CLICKED;
    public static final VolumePanelUiEvent VOLUME_PANEL_MEDIA_OUTPUT_CLICKED;
    public static final VolumePanelUiEvent VOLUME_PANEL_MUSIC_SLIDER_TOUCHED;
    public static final VolumePanelUiEvent VOLUME_PANEL_NOTIFICATION_SLIDER_TOUCHED;
    public static final VolumePanelUiEvent VOLUME_PANEL_RING_SLIDER_TOUCHED;
    public static final VolumePanelUiEvent VOLUME_PANEL_SHOWN;
    public static final VolumePanelUiEvent VOLUME_PANEL_SOUND_SETTINGS_CLICKED;
    public static final VolumePanelUiEvent VOLUME_PANEL_SPATIAL_AUDIO_POP_UP_SHOWN;
    public static final VolumePanelUiEvent VOLUME_PANEL_SPATIAL_AUDIO_TOGGLE_CLICKED;
    public static final VolumePanelUiEvent VOLUME_PANEL_VOICE_CALL_SLIDER_TOUCHED;
    private final int metricId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        VolumePanelUiEvent volumePanelUiEvent = new VolumePanelUiEvent("VOLUME_PANEL_SHOWN", 0, 1634);
        VOLUME_PANEL_SHOWN = volumePanelUiEvent;
        VolumePanelUiEvent volumePanelUiEvent2 = new VolumePanelUiEvent("VOLUME_PANEL_GONE", 1, 1635);
        VOLUME_PANEL_GONE = volumePanelUiEvent2;
        VolumePanelUiEvent volumePanelUiEvent3 = new VolumePanelUiEvent("VOLUME_PANEL_MEDIA_OUTPUT_CLICKED", 2, 1636);
        VOLUME_PANEL_MEDIA_OUTPUT_CLICKED = volumePanelUiEvent3;
        VolumePanelUiEvent volumePanelUiEvent4 = new VolumePanelUiEvent("VOLUME_PANEL_MEDIA_INPUT_CLICKED", 3, 2507);
        VOLUME_PANEL_MEDIA_INPUT_CLICKED = volumePanelUiEvent4;
        VolumePanelUiEvent volumePanelUiEvent5 = new VolumePanelUiEvent("VOLUME_PANEL_AUDIO_MODE_CHANGE_TO_NORMAL", 4, 1680);
        VOLUME_PANEL_AUDIO_MODE_CHANGE_TO_NORMAL = volumePanelUiEvent5;
        VolumePanelUiEvent volumePanelUiEvent6 = new VolumePanelUiEvent("VOLUME_PANEL_AUDIO_MODE_CHANGE_TO_CALLING", 5, 1681);
        VOLUME_PANEL_AUDIO_MODE_CHANGE_TO_CALLING = volumePanelUiEvent6;
        VolumePanelUiEvent volumePanelUiEvent7 = new VolumePanelUiEvent("VOLUME_PANEL_SOUND_SETTINGS_CLICKED", 6, 1638);
        VOLUME_PANEL_SOUND_SETTINGS_CLICKED = volumePanelUiEvent7;
        VolumePanelUiEvent volumePanelUiEvent8 = new VolumePanelUiEvent("VOLUME_PANEL_MUSIC_SLIDER_TOUCHED", 7, 1639);
        VOLUME_PANEL_MUSIC_SLIDER_TOUCHED = volumePanelUiEvent8;
        VolumePanelUiEvent volumePanelUiEvent9 = new VolumePanelUiEvent("VOLUME_PANEL_VOICE_CALL_SLIDER_TOUCHED", 8, 1640);
        VOLUME_PANEL_VOICE_CALL_SLIDER_TOUCHED = volumePanelUiEvent9;
        VolumePanelUiEvent volumePanelUiEvent10 = new VolumePanelUiEvent("VOLUME_PANEL_RING_SLIDER_TOUCHED", 9, 1641);
        VOLUME_PANEL_RING_SLIDER_TOUCHED = volumePanelUiEvent10;
        VolumePanelUiEvent volumePanelUiEvent11 = new VolumePanelUiEvent("VOLUME_PANEL_NOTIFICATION_SLIDER_TOUCHED", 10, 1642);
        VOLUME_PANEL_NOTIFICATION_SLIDER_TOUCHED = volumePanelUiEvent11;
        VolumePanelUiEvent volumePanelUiEvent12 = new VolumePanelUiEvent("VOLUME_PANEL_ALARM_SLIDER_TOUCHED", 11, 1643);
        VOLUME_PANEL_ALARM_SLIDER_TOUCHED = volumePanelUiEvent12;
        VolumePanelUiEvent volumePanelUiEvent13 = new VolumePanelUiEvent("VOLUME_PANEL_AUDIO_SHARING_SLIDER_TOUCHED", 12, 2068);
        VOLUME_PANEL_AUDIO_SHARING_SLIDER_TOUCHED = volumePanelUiEvent13;
        VolumePanelUiEvent volumePanelUiEvent14 = new VolumePanelUiEvent("VOLUME_PANEL_ACCESSIBILITY_SLIDER_TOUCHED", 13, 2528);
        VOLUME_PANEL_ACCESSIBILITY_SLIDER_TOUCHED = volumePanelUiEvent14;
        VolumePanelUiEvent volumePanelUiEvent15 = new VolumePanelUiEvent("VOLUME_PANEL_LIVE_CAPTION_TOGGLE_SHOWN", 14, 1644);
        VOLUME_PANEL_LIVE_CAPTION_TOGGLE_SHOWN = volumePanelUiEvent15;
        VolumePanelUiEvent volumePanelUiEvent16 = new VolumePanelUiEvent("VOLUME_PANEL_LIVE_CAPTION_TOGGLE_GONE", 15, 1645);
        VOLUME_PANEL_LIVE_CAPTION_TOGGLE_GONE = volumePanelUiEvent16;
        VolumePanelUiEvent volumePanelUiEvent17 = new VolumePanelUiEvent("VOLUME_PANEL_LIVE_CAPTION_TOGGLE_CLICKED", 16, 1646);
        VOLUME_PANEL_LIVE_CAPTION_TOGGLE_CLICKED = volumePanelUiEvent17;
        VolumePanelUiEvent volumePanelUiEvent18 = new VolumePanelUiEvent("VOLUME_PANEL_SPATIAL_AUDIO_BUTTON_SHOWN", 17, 1647);
        VolumePanelUiEvent volumePanelUiEvent19 = new VolumePanelUiEvent("VOLUME_PANEL_SPATIAL_AUDIO_BUTTON_GONE", 18, 1648);
        VolumePanelUiEvent volumePanelUiEvent20 = new VolumePanelUiEvent("VOLUME_PANEL_SPATIAL_AUDIO_POP_UP_SHOWN", 19, 1649);
        VOLUME_PANEL_SPATIAL_AUDIO_POP_UP_SHOWN = volumePanelUiEvent20;
        VolumePanelUiEvent volumePanelUiEvent21 = new VolumePanelUiEvent("VOLUME_PANEL_SPATIAL_AUDIO_TOGGLE_CLICKED", 20, 1650);
        VOLUME_PANEL_SPATIAL_AUDIO_TOGGLE_CLICKED = volumePanelUiEvent21;
        VolumePanelUiEvent[] volumePanelUiEventArr = {volumePanelUiEvent, volumePanelUiEvent2, volumePanelUiEvent3, volumePanelUiEvent4, volumePanelUiEvent5, volumePanelUiEvent6, volumePanelUiEvent7, volumePanelUiEvent8, volumePanelUiEvent9, volumePanelUiEvent10, volumePanelUiEvent11, volumePanelUiEvent12, volumePanelUiEvent13, volumePanelUiEvent14, volumePanelUiEvent15, volumePanelUiEvent16, volumePanelUiEvent17, volumePanelUiEvent18, volumePanelUiEvent19, volumePanelUiEvent20, volumePanelUiEvent21, new VolumePanelUiEvent("VOLUME_PANEL_ANC_BUTTON_SHOWN", 21, 1651), new VolumePanelUiEvent("VOLUME_PANEL_ANC_BUTTON_GONE", 22, 1652), new VolumePanelUiEvent("VOLUME_PANEL_ANC_POPUP_SHOWN", 23, 1653), new VolumePanelUiEvent("VOLUME_PANEL_ANC_TOGGLE_CLICKED", 24, 1654)};
        $VALUES = volumePanelUiEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(volumePanelUiEventArr);
        Companion = new Companion();
    }

    public VolumePanelUiEvent(String str, int i, int i2) {
        this.metricId = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static VolumePanelUiEvent valueOf(String str) {
        return (VolumePanelUiEvent) Enum.valueOf(VolumePanelUiEvent.class, str);
    }

    public static VolumePanelUiEvent[] values() {
        return (VolumePanelUiEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this.metricId;
    }

    public final int getMetricId() {
        return this.metricId;
    }
}
