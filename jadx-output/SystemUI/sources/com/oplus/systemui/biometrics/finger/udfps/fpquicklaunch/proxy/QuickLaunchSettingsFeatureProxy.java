package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.proxy;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QuickLaunchSettingsFeatureProxy extends AbsSettingsFeatureProxy {
    public static final String ACTION = "com.oplus.intent.action.FINGERPRINT_QUICK_LAUNCH_SETTINGS";
    public static final Companion Companion = new Companion();
    public static final String ENTRANCE_PATH = "smart_convenient";
    public static final String MODULE_RES_NAME = "fingerprint_ql_title";
    public static final String MSG_ID = "quick_launch";
    public static final String TITLE_RES_NAME = "fingerprint_ql_setting_top_recommend_sub_title";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy
    public int getDisplayOrder() {
        return 8000;
    }

    @Override // com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy
    public String getEntrancePath() {
        return ENTRANCE_PATH;
    }

    @Override // com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy
    public String getModule(Context context) {
        return context.getString(R.string.fingerprint_ql_title);
    }

    @Override // com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy
    public String getModuleResName(Context context) {
        return MODULE_RES_NAME;
    }

    @Override // com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy
    public String getMsgId() {
        return MSG_ID;
    }

    @Override // com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy
    public String getPkgName(Context context) {
        return context.getPackageName();
    }

    @Override // com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy
    public String getTargetAction() {
        return ACTION;
    }

    @Override // com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy
    public String getTargetPkgName(Context context) {
        return context.getPackageName();
    }

    @Override // com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy
    public String getTitle(Context context) {
        return context.getString(R.string.fingerprint_ql_setting_top_recommend_sub_title);
    }

    @Override // com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy
    public String getTitleResName() {
        return TITLE_RES_NAME;
    }

    @Override // com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy
    public boolean isAvailable(Context context) {
        return false;
    }
}
