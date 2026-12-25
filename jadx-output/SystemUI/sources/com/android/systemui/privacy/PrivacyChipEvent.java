package com.android.systemui.privacy;

import com.android.internal.logging.UiEventLogger;
import com.oplus.flexibletask.utils.FlexibleUtils;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyChipEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrivacyChipEvent[] $VALUES;
    public static final PrivacyChipEvent ONGOING_INDICATORS_CHIP_CLICK;
    public static final PrivacyChipEvent ONGOING_INDICATORS_CHIP_VIEW;
    private final int _id;

    static {
        PrivacyChipEvent privacyChipEvent = new PrivacyChipEvent("ONGOING_INDICATORS_CHIP_VIEW", 0, FlexibleUtils.ZOOM_TO_CANVAS_STATE_CANVAS_TWO_VERTICAL);
        ONGOING_INDICATORS_CHIP_VIEW = privacyChipEvent;
        PrivacyChipEvent privacyChipEvent2 = new PrivacyChipEvent("ONGOING_INDICATORS_CHIP_CLICK", 1, FlexibleUtils.ZOOM_TO_CANVAS_STATE_CANVAS_TWO_HORIZONTAL);
        ONGOING_INDICATORS_CHIP_CLICK = privacyChipEvent2;
        PrivacyChipEvent[] privacyChipEventArr = {privacyChipEvent, privacyChipEvent2};
        $VALUES = privacyChipEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(privacyChipEventArr);
    }

    public PrivacyChipEvent(String str, int i, int i2) {
        this._id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PrivacyChipEvent valueOf(String str) {
        return (PrivacyChipEvent) Enum.valueOf(PrivacyChipEvent.class, str);
    }

    public static PrivacyChipEvent[] values() {
        return (PrivacyChipEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this._id;
    }
}
