package com.android.systemui.screencapture.record.smallscreen.shared.model;

import com.android.systemui.R;
import com.oplus.systemui.scenario.host.impl.data.util.ScenarioDataTransformUtil;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordDetailsPopupType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordDetailsPopupType[] $VALUES;
    public static final RecordDetailsPopupType AppSelector;
    public static final RecordDetailsPopupType ColorSelector;
    public static final RecordDetailsPopupType Invisible;
    public static final RecordDetailsPopupType Settings;
    private final Integer contentDescriptionRes;

    static {
        RecordDetailsPopupType recordDetailsPopupType = new RecordDetailsPopupType("Invisible", 0, null);
        Invisible = recordDetailsPopupType;
        RecordDetailsPopupType recordDetailsPopupType2 = new RecordDetailsPopupType(ScenarioDataTransformUtil.SETTINGS, 1, Integer.valueOf(R.string.screen_record_settings));
        Settings = recordDetailsPopupType2;
        RecordDetailsPopupType recordDetailsPopupType3 = new RecordDetailsPopupType("AppSelector", 2, Integer.valueOf(R.string.screen_record_capture_target_choose_app));
        AppSelector = recordDetailsPopupType3;
        RecordDetailsPopupType recordDetailsPopupType4 = new RecordDetailsPopupType("ColorSelector", 3, null);
        ColorSelector = recordDetailsPopupType4;
        RecordDetailsPopupType[] recordDetailsPopupTypeArr = {recordDetailsPopupType, recordDetailsPopupType2, recordDetailsPopupType3, recordDetailsPopupType4};
        $VALUES = recordDetailsPopupTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordDetailsPopupTypeArr);
    }

    public RecordDetailsPopupType(String str, int i, Integer num) {
        this.contentDescriptionRes = num;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RecordDetailsPopupType valueOf(String str) {
        return (RecordDetailsPopupType) Enum.valueOf(RecordDetailsPopupType.class, str);
    }

    public static RecordDetailsPopupType[] values() {
        return (RecordDetailsPopupType[]) $VALUES.clone();
    }

    public final Integer getContentDescriptionRes() {
        return this.contentDescriptionRes;
    }
}
