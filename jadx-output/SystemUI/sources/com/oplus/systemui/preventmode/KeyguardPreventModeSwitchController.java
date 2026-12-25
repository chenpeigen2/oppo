package com.oplus.systemui.preventmode;

import android.content.Context;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.drawer.SwitchController;
import com.oplus.keyguard.settings.KeyguardSettingUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardPreventModeSwitchController extends SwitchController {
    public static final Companion Companion = new Companion();
    public static final String DEFAULT_SETTINGS_SWITCH_FALSE = "false";
    public static final String DEFAULT_SETTINGS_SWITCH_TRUE = "true";
    public static final String PREVENT_MODE_KEYHIN = "key_prevent_mode_strengthen_service";
    public static final String STRENGTHEN_SERVICE = "com.oplus.settings.category.ia.special_function";
    public static final String TAG = "KeyguardPreventModeSwitchController";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public KeyguardPreventModeSwitchController(Context context) {
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    public String getErrorMessage(boolean z) {
        return "";
    }

    @Override // com.android.settingslib.drawer.EntryController
    public SwitchController.MetaData getMetaData() {
        SwitchController.MetaData metaData = new SwitchController.MetaData();
        metaData.mCategory = STRENGTHEN_SERVICE;
        return metaData;
    }

    @Override // com.android.settingslib.drawer.SwitchController
    public String getSwitchKey() {
        return PREVENT_MODE_KEYHIN;
    }

    @Override // com.android.settingslib.drawer.SwitchController
    public final boolean isChecked() {
        boolean preventModeSettings = KeyguardSettingUtil.Companion.getPreventModeSettings(this.context);
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("isChecked ", TAG, preventModeSettings);
        return preventModeSettings;
    }

    @Override // com.android.settingslib.drawer.SwitchController
    public final void onCheckedChanged(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("checkStatus ", TAG, z);
        KeyguardSettingUtil.Companion.setPreventModeSettings(this.context, z ? "true" : "false");
    }
}
