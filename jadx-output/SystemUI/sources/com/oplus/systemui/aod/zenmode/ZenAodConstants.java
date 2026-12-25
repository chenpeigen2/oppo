package com.oplus.systemui.aod.zenmode;

import com.oplusos.systemui.common.feature.AodFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ZenAodConstants {
    public static final String AOD_ZEN_REST_FINISH_ACTION = "com.android.systemui.aod.zen.REST_FINISH";
    public static final ZenAodConstants INSTANCE = new ZenAodConstants();
    public static final String SETTINGS_KEY_ZEN_AOD_REST = "display_zen_aod_rest";
    public static final String SETTINGS_KEY_ZEN_AOD_SWITCH = "display_zen_aod";
    public static final String SETTINGS_KEY_ZEN_DURATION = "zen_breath_duration";
    public static final String SETTINGS_KEY_ZEN_START_TIME = "zen_breath_start_time";

    public static final int getPositionStayMinutes() {
        AodFeatureOption.INSTANCE.getClass();
        return AodFeatureOption.isPreventBurnNewMech() ? 1 : 2;
    }

    public static /* synthetic */ void getPositionStayMinutes$annotations() {
    }
}
