package com.oplus.systemui.keyguard.customize;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.customize.logic.PasswordPolicyManager;
import com.oplus.systemui.keyguard.customize.provider.CustomizeFeatureProvider;
import com.oplus.systemui.keyguard.customize.provider.CustomizeResourceProvider;
import com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardCustomizeManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardCustomizeManager";
    private static final String USE_CHROME_PKG_COUNTRY = "com.android.systemui.use_chrome_country";
    private static final String USE_CHROME_PKG_OPERATOR = "com.android.systemui.use_chrome_opreator";
    private Context mContext;
    private CustomizeFeatureProvider mCustomizeFeatureProvider;
    private CustomizeResourceProvider mCustomizeResourceProvider;
    private CustomizeSettingsProvider mCustomizeSettingsProvider;
    private DevicePolicyManager mDevicePolicyManager;
    public boolean mNeedUseChromePackage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final KeyguardCustomizeManager getInstance() {
            return InstanceHolder.INSTANCE.getHolder();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InstanceHolder {
        public static final InstanceHolder INSTANCE = new InstanceHolder();
        private static final KeyguardCustomizeManager holder = new KeyguardCustomizeManager();

        public final KeyguardCustomizeManager getHolder() {
            return holder;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface OnAllowPukInputCallBack {
        void isAllowPukInput(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnChangeListener {
        void onChange();
    }

    public final void addOnDisableCameraChangeListener(OnChangeListener onChangeListener) {
        CustomizeSettingsProvider customizeSettingsProvider = this.mCustomizeSettingsProvider;
        if (customizeSettingsProvider != null) {
            customizeSettingsProvider.addOnChangeListener(CustomizeSettingsProvider.KEY_DISABLE_KEYGUARD_CAMERA, onChangeListener);
        }
    }

    public final void addOnDisableFlashlightPictorialChangeListener(OnChangeListener onChangeListener) {
        CustomizeSettingsProvider customizeSettingsProvider = this.mCustomizeSettingsProvider;
        if (customizeSettingsProvider != null) {
            customizeSettingsProvider.addOnChangeListener(CustomizeSettingsProvider.KEY_DISABLE_KEYGUARD_FLASHLIGHT_PICTORIAL, onChangeListener);
        }
    }

    public final void addOnDisablePictorialChangeListener(OnChangeListener onChangeListener) {
        CustomizeSettingsProvider customizeSettingsProvider = this.mCustomizeSettingsProvider;
        if (customizeSettingsProvider != null) {
            customizeSettingsProvider.addOnChangeListener(CustomizeSettingsProvider.KEY_PICTORIAL_CHANGE_DISABLE, onChangeListener);
        }
    }

    public final void addOnHideKeyguardChangeListener(OnChangeListener onChangeListener) {
        CustomizeSettingsProvider customizeSettingsProvider = this.mCustomizeSettingsProvider;
        if (customizeSettingsProvider != null) {
            customizeSettingsProvider.addOnChangeListener(CustomizeSettingsProvider.KEY_HIDE_KEYGUARD_BY_MDM, onChangeListener);
        }
    }

    public final void addOnPasswordChangeChangeListener(OnChangeListener onChangeListener) {
        CustomizeSettingsProvider customizeSettingsProvider = this.mCustomizeSettingsProvider;
        if (customizeSettingsProvider != null) {
            Context context = this.mContext;
            customizeSettingsProvider.addOnChangeListener(context != null ? context.getString(R.string.key_user_password_policy) : null, onChangeListener);
        }
    }

    public final void checkPasswordChangePolicy(boolean z) {
        PasswordPolicyManager companion = PasswordPolicyManager.Companion.getInstance(this.mContext);
        if (companion != null) {
            companion.checkNeedShow(z);
        }
    }

    public final String getOperatorPinMessage(String str, String str2, int i) {
        if (!CustomizeFeatureOption.sIsSupportShowPinpukRemains || i == 3) {
            return str;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("getOperatorPinMessage = ", str2, "KeyguardCustomizeManager-->", "SystemUi--Keyguard");
        }
        return str2;
    }

    public final String getOperatorPukMessage(String str, String str2, int i, int i2, int i3, boolean z, OnAllowPukInputCallBack onAllowPukInputCallBack) {
        if (CustomizeFeatureOption.sIsSupportShowPinpukRemains && i != i2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("getOperatorPukMessage: ", str2, "KeyguardCustomizeManager-->", "SystemUi--Keyguard");
            }
            str = str2;
        }
        if (CustomizeFeatureOption.sIsSupportShowOperatorNotice) {
            if (i == i2) {
                Context context = this.mContext;
                if (z) {
                    str = KeyguardLogger$$ExternalSyntheticOutline0.m(OplusKeyguardSimInputViewController.SIM, i3 + 1, " : ", context != null ? context.getString(R.string.kgd_puk_operator_notice) : null);
                } else if (context != null) {
                    str = context.getString(R.string.kgd_puk_operator_notice);
                }
            } else if (i == 0) {
                str = getPukBlockedMessage(i3, z);
            }
        }
        if (CustomizeFeatureOption.sIsSupportHidePukInput) {
            if (i == 0) {
                onAllowPukInputCallBack.isAllowPukInput(false);
                return str;
            }
            onAllowPukInputCallBack.isAllowPukInput(true);
        }
        return str;
    }

    public final String getOperatorPukMessageAfterCheck(String str, int i, boolean z, int i2, OnAllowPukInputCallBack onAllowPukInputCallBack) {
        if (CustomizeFeatureOption.sIsSupportShowOperatorNotice && i == 0) {
            str = getPukBlockedMessage(i2, z);
        }
        if (CustomizeFeatureOption.sIsSupportHidePukInput) {
            if (i == 0) {
                onAllowPukInputCallBack.isAllowPukInput(false);
                return str;
            }
            onAllowPukInputCallBack.isAllowPukInput(true);
        }
        return str;
    }

    public final String getPukBlockedMessage(int i, boolean z) {
        Context context = this.mContext;
        if (z) {
            return KeyguardLogger$$ExternalSyntheticOutline0.m(OplusKeyguardSimInputViewController.SIM, i + 1, " : ", context != null ? context.getString(R.string.kg_password_wrong_puk_code_dead) : null);
        }
        if (context != null) {
            return context.getString(R.string.kg_password_wrong_puk_code_dead);
        }
        return null;
    }

    public final void init(Context context) {
        Log.d(TAG, "KeyguardCustomizeManager init start");
        this.mContext = context;
        this.mDevicePolicyManager = (DevicePolicyManager) (context != null ? context.getSystemService("device_policy") : null);
        CustomizeSettingsProvider customizeSettingsProvider = new CustomizeSettingsProvider();
        this.mCustomizeSettingsProvider = customizeSettingsProvider;
        this.mCustomizeFeatureProvider = new CustomizeFeatureProvider();
        this.mCustomizeResourceProvider = new CustomizeResourceProvider();
        customizeSettingsProvider.init(this.mContext);
        CustomizeFeatureProvider customizeFeatureProvider = this.mCustomizeFeatureProvider;
        if (customizeFeatureProvider != null) {
            customizeFeatureProvider.init(this.mContext);
        }
        CustomizeResourceProvider customizeResourceProvider = this.mCustomizeResourceProvider;
        if (customizeResourceProvider != null) {
            customizeResourceProvider.init(this.mContext);
        }
        FeatureOption featureOption = FeatureOption.INSTANCE;
        this.mNeedUseChromePackage = featureOption.hasAppFeature(context, USE_CHROME_PKG_COUNTRY) && featureOption.hasAppFeature(context, USE_CHROME_PKG_OPERATOR);
        Log.d(TAG, "KeyguardCustomizeManager init end");
    }

    public final boolean needDisableCamera() {
        CustomizeSettingsProvider customizeSettingsProvider = this.mCustomizeSettingsProvider;
        if (customizeSettingsProvider == null || customizeSettingsProvider.mNeedDisableNone) {
            return false;
        }
        return customizeSettingsProvider.mNeedDisableCamera;
    }

    public final boolean needDisableFlashlightPictorial() {
        CustomizeSettingsProvider customizeSettingsProvider = this.mCustomizeSettingsProvider;
        if (customizeSettingsProvider == null || customizeSettingsProvider.mNeedDisableNone) {
            return false;
        }
        return customizeSettingsProvider.mNeedDisableFlashlightPictorial;
    }

    public final boolean needDisableForgetPassword() {
        CustomizeSettingsProvider customizeSettingsProvider = this.mCustomizeSettingsProvider;
        if (customizeSettingsProvider != null) {
            return customizeSettingsProvider.mNeedDisableForgetPassword;
        }
        return false;
    }

    public final boolean needDisableNotification() {
        CustomizeSettingsProvider customizeSettingsProvider = this.mCustomizeSettingsProvider;
        if (customizeSettingsProvider != null) {
            return customizeSettingsProvider.mNeedDisableNotification;
        }
        return false;
    }

    public final boolean needDisablePictorial() {
        CustomizeSettingsProvider customizeSettingsProvider = this.mCustomizeSettingsProvider;
        if (customizeSettingsProvider != null) {
            return customizeSettingsProvider.mNeedDisablePictorial || CustomizeFeatureOption.sIsHidePictorial;
        }
        return false;
    }
}
