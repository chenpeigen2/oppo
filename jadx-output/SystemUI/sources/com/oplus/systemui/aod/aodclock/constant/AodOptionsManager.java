package com.oplus.systemui.aod.aodclock.constant;

import android.content.Context;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.proxy.AodSettingsValueProxy;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodOptionsManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AodOptionsManager";
    private Context mContext;
    private AodOptions mDisplayOptions = new AodOptions();
    private AodOptions mSubDisplayOptions = new AodOptions();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public AodOptionsManager(Context context) {
        this.mContext = context;
        initDisplayOptions();
        if (OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSupportSubDisplay()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isFactoryMode() && !FeatureOption.isHighTempAgingMode() && MultiUserContentHelper.Companion.getCurrentUserId() == 0 && CustomizeFeatureOption.sIsSupportMiniApp) {
                AbsSettingsValueProxy.Companion companion = AbsSettingsValueProxy.Companion;
                if (companion.getSecureStringValue(this.mContext, "Setting_Sub_AodSwitchEnable") == null) {
                    AbsSettingsValueProxy.setSecureIntValue(this.mContext, "Setting_Sub_AodUserEnergySavingSet", 2);
                    AbsSettingsValueProxy.setSecureIntValue(this.mContext, "Setting_Sub_AodFullScreen", 1);
                    AbsSettingsValueProxy.setSecureIntValue(this.mContext, "Setting_AodEnable", 1);
                    AbsSettingsValueProxy.setSecureIntValue(this.mContext, "Setting_Sub_AodSwitchEnable", 1);
                    LogUtil.i$default(LogUtil.TAG_AOD, TAG, "open sub display aod enable", null, 8);
                }
                if (companion.getSecureStringValue(this.mContext, "Setting_Sub_AodFullScreen") == null) {
                    AbsSettingsValueProxy.setSecureIntValue(this.mContext, "Setting_Sub_AodFullScreen", 1);
                    LogUtil.i$default(LogUtil.TAG_AOD, TAG, "open sub display fullscreen aod", null, 8);
                }
                if (AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_Sub_AodSwitchEnable", 0) == 1 && AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_Sub_AodFullScreen", 0) == 1) {
                    if (companion.getSecureStringValue(this.mContext, "sub_display_aod_on_to_doze_switch") == null) {
                        AbsSettingsValueProxy.setSecureIntValue(this.mContext, "sub_display_aod_on_to_doze_switch", 1);
                        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "open sub display aod on to doze", null, 8);
                    }
                    OplusOSAodManager.getInstance().setSubDisplayFullscreenAodToSF(true);
                    LogUtil.i$default(LogUtil.TAG_AOD, TAG, "Set sub display aod fullscreen to sf", null, 8);
                }
            }
            initSubDisplayOptions();
        }
    }

    public final int getCurrentBeginHour() {
        return (OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow() && CustomizeFeatureOption.sIsSupportMiniApp) ? this.mSubDisplayOptions.getMBeginHour() : this.mDisplayOptions.getMBeginHour();
    }

    public final int getCurrentBeginMin() {
        return (OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow() && CustomizeFeatureOption.sIsSupportMiniApp) ? this.mSubDisplayOptions.getMBeginMin() : this.mDisplayOptions.getMBeginMin();
    }

    public final int getCurrentEndHour() {
        return (OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow() && CustomizeFeatureOption.sIsSupportMiniApp) ? this.mSubDisplayOptions.getMEndHour() : this.mDisplayOptions.getMEndHour();
    }

    public final int getCurrentEndMin() {
        return (OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow() && CustomizeFeatureOption.sIsSupportMiniApp) ? this.mSubDisplayOptions.getMEndMin() : this.mDisplayOptions.getMEndMin();
    }

    public final int getCurrentEnergySavingOpen() {
        if (AODDisplayUtil.getInstance(this.mContext).isPanoramicProcessTypeInEnergySaveSituation()) {
            return 2;
        }
        return (OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow() && CustomizeFeatureOption.sIsSupportMiniApp) ? this.mSubDisplayOptions.getMAodEnableEnergySaving() : this.mDisplayOptions.getMAodEnableEnergySaving();
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final void initDisplayOptions() {
        this.mDisplayOptions.setMAodSwitchEnable(AodSettingsValueProxy.getAodSwitchEnable(this.mContext));
        this.mDisplayOptions.setMAodEnableTime(AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_AodUserSetTime", 0));
        this.mDisplayOptions.setMAodEnableImmediate(AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_AodEnableImmediate", 0));
        this.mDisplayOptions.setMAodEnableEnergySaving(AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_AodUserEnergySavingSet", AodConstants.getDefaultAodUserEnergySavingSet()));
        AodOptions aodOptions = this.mDisplayOptions;
        Context context = this.mContext;
        AodFeatureOption aodFeatureOption = AodFeatureOption.INSTANCE;
        aodFeatureOption.getClass();
        aodOptions.setMBeginHour(AbsSettingsValueProxy.getSecureIntValue(context, "Setting_AodSetTimeBeginHour", AodFeatureOption.isPreventedScreenBurnDevices ? 8 : 6));
        this.mDisplayOptions.setMBeginMin(AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_AodSetTimeBeginMin", 0));
        AodOptions aodOptions2 = this.mDisplayOptions;
        Context context2 = this.mContext;
        aodFeatureOption.getClass();
        aodOptions2.setMEndHour(AbsSettingsValueProxy.getSecureIntValue(context2, "Setting_AodSetTimeEndHour", AodFeatureOption.isPreventedScreenBurnDevices ? 23 : 0));
        this.mDisplayOptions.setMEndMin(AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_AodSetTimeEndMin", 0));
    }

    public final void initSubDisplayOptions() {
        this.mSubDisplayOptions.setMAodSwitchEnable(AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_Sub_AodSwitchEnable", 0));
        this.mSubDisplayOptions.setMAodEnableTime(AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_Sub_AodUserSetTime", 0));
        this.mSubDisplayOptions.setMAodEnableImmediate(AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_Sub_AodEnableImmediate", 0));
        this.mSubDisplayOptions.setMAodEnableEnergySaving(AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_Sub_AodUserEnergySavingSet", AodConstants.getDefaultAodUserEnergySavingSet()));
        AodOptions aodOptions = this.mSubDisplayOptions;
        Context context = this.mContext;
        AodFeatureOption aodFeatureOption = AodFeatureOption.INSTANCE;
        aodFeatureOption.getClass();
        aodOptions.setMBeginHour(AbsSettingsValueProxy.getSecureIntValue(context, "Setting_Sub_AodSetTimeBeginHour", AodFeatureOption.isPreventedScreenBurnDevices ? 8 : 6));
        this.mSubDisplayOptions.setMBeginMin(AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_Sub_AodSetTimeBeginMin", 0));
        AodOptions aodOptions2 = this.mSubDisplayOptions;
        Context context2 = this.mContext;
        aodFeatureOption.getClass();
        aodOptions2.setMEndHour(AbsSettingsValueProxy.getSecureIntValue(context2, "Setting_Sub_AodSetTimeEndHour", AodFeatureOption.isPreventedScreenBurnDevices ? 23 : 0));
        this.mSubDisplayOptions.setMEndMin(AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_Sub_AodSetTimeEndMin", 0));
        this.mSubDisplayOptions.setMFullScreen(AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_Sub_AodFullScreen", 0));
    }

    public final boolean isCurrentAodEnableImmediateOpen() {
        return (OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow() && CustomizeFeatureOption.sIsSupportMiniApp) ? this.mSubDisplayOptions.getMAodEnableImmediate() == 1 : this.mDisplayOptions.getMAodEnableImmediate() == 1;
    }

    public final boolean isCurrentAodEnableTimeOpen() {
        return (OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow() && CustomizeFeatureOption.sIsSupportMiniApp) ? this.mSubDisplayOptions.getMAodEnableTime() == 1 : this.mDisplayOptions.getMAodEnableTime() == 1;
    }

    public final boolean isCurrentAodSwitchEnable() {
        return (OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow() && CustomizeFeatureOption.sIsSupportMiniApp) ? this.mSubDisplayOptions.getMAodSwitchEnable() == 1 : this.mDisplayOptions.getMAodSwitchEnable() == 1;
    }

    public final boolean isCurrentEnergySavingOpen() {
        return (OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow() && CustomizeFeatureOption.sIsSupportMiniApp) ? this.mSubDisplayOptions.getMAodEnableEnergySaving() != 0 : this.mDisplayOptions.getMAodEnableEnergySaving() != 0;
    }

    public final boolean isCurrentFullScreen() {
        return (DeviceStateController.getInstance().isFolding() || DeviceStateController.getInstance().mFoldState == 101) && this.mSubDisplayOptions.getMFullScreen() == 1 && this.mSubDisplayOptions.getMAodSwitchEnable() == 1;
    }

    public final boolean isFullScreenEnable() {
        return this.mSubDisplayOptions.getMFullScreen() == 1;
    }

    public final boolean isMainAodSwitchEnable() {
        return this.mDisplayOptions.getMAodSwitchEnable() == 1;
    }

    public final boolean isSubAodSwitchEnable() {
        return this.mSubDisplayOptions.getMAodSwitchEnable() == 1;
    }

    public final void reloadOptions() {
        initDisplayOptions();
        if (OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSupportSubDisplay()) {
            initSubDisplayOptions();
        }
    }

    public final void setAodEnableEnergySaving(int i, boolean z) {
        if (z) {
            this.mSubDisplayOptions.setMAodEnableEnergySaving(i);
        } else {
            this.mDisplayOptions.setMAodEnableEnergySaving(i);
        }
    }

    public final void setAodEnableImmediate(int i, boolean z) {
        if (z) {
            this.mSubDisplayOptions.setMAodEnableImmediate(i);
        } else {
            this.mDisplayOptions.setMAodEnableImmediate(i);
        }
    }

    public final void setAodEnableTime(int i, boolean z) {
        if (z) {
            this.mSubDisplayOptions.setMAodEnableTime(i);
        } else {
            this.mDisplayOptions.setMAodEnableTime(i);
        }
    }

    public final void setAodSwitchEnable(int i, boolean z) {
        if (z) {
            this.mSubDisplayOptions.setMAodSwitchEnable(i);
        } else {
            this.mDisplayOptions.setMAodSwitchEnable(i);
        }
    }

    public final void setBeginHour(int i, boolean z) {
        if (z) {
            this.mSubDisplayOptions.setMBeginHour(i);
        } else {
            this.mDisplayOptions.setMBeginHour(i);
        }
    }

    public final void setBeginMin(int i, boolean z) {
        if (z) {
            this.mSubDisplayOptions.setMBeginMin(i);
        } else {
            this.mDisplayOptions.setMBeginMin(i);
        }
    }

    public final void setEndHour(int i, boolean z) {
        if (z) {
            this.mSubDisplayOptions.setMEndHour(i);
        } else {
            this.mDisplayOptions.setMEndHour(i);
        }
    }

    public final void setEndMin(int i, boolean z) {
        if (z) {
            this.mSubDisplayOptions.setMEndMin(i);
        } else {
            this.mDisplayOptions.setMEndMin(i);
        }
    }

    public final void setFullScreenEnable(int i) {
        this.mSubDisplayOptions.setMFullScreen(i);
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }
}
