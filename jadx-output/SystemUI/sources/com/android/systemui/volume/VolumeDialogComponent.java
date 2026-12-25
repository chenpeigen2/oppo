package com.android.systemui.volume;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.media.VolumePolicy;
import android.os.Bundle;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.PluginDependencyProvider;
import com.android.systemui.plugins.VolumeDialog;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.statusbar.policy.ExtensionController;
import com.android.systemui.statusbar.policy.ExtensionControllerImpl;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.volume.VolumeDialogControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class VolumeDialogComponent implements VolumeComponent, TunerService.Tunable, VolumeDialogControllerImpl.UserActivityListener {
    public final ActivityStarter mActivityStarter;
    public final InterestingConfigChanges mConfigChanges = new InterestingConfigChanges(-1073741308);
    public final Context mContext;
    public final VolumeDialogControllerImpl mController;
    public final boolean mDefaultVolumeDownToEnterSilent;
    public final boolean mDefaultVolumeUpToExitSilent;
    public VolumeDialog mDialog;
    public final KeyguardViewMediator mKeyguardViewMediator;
    public final AnonymousClass1 mVolumeDialogCallback;
    public VolumePolicy mVolumePolicy;
    public static final Intent ZEN_SETTINGS = new Intent("android.settings.ZEN_MODE_SETTINGS");
    public static final Intent ZEN_PRIORITY_SETTINGS = new Intent("android.settings.ZEN_MODE_PRIORITY_SETTINGS");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.VolumeDialogComponent$1, reason: invalid class name */
    public final class AnonymousClass1 implements VolumeDialog.Callback {
        public /* synthetic */ VolumeDialogComponent this$0;

        @Override // com.android.systemui.plugins.VolumeDialog.Callback
        public final void onZenPrioritySettingsClicked() {
            VolumeDialogComponent volumeDialogComponent = this.this$0;
            volumeDialogComponent.mActivityStarter.startActivity(VolumeDialogComponent.ZEN_PRIORITY_SETTINGS, true, true);
        }

        @Override // com.android.systemui.plugins.VolumeDialog.Callback
        public final void onZenSettingsClicked() {
            VolumeDialogComponent volumeDialogComponent = this.this$0;
            volumeDialogComponent.mActivityStarter.startActivity(VolumeDialogComponent.ZEN_SETTINGS, true, true);
        }
    }

    public VolumeDialogComponent(Context context, KeyguardViewMediator keyguardViewMediator, ActivityStarter activityStarter, VolumeDialogControllerImpl volumeDialogControllerImpl, DemoModeController demoModeController, PluginDependencyProvider pluginDependencyProvider, ExtensionController extensionController, TunerService tunerService, VolumeDialog volumeDialog) throws Resources.NotFoundException {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mVolumeDialogCallback = anonymousClass1;
        this.mContext = context;
        this.mKeyguardViewMediator = keyguardViewMediator;
        this.mActivityStarter = activityStarter;
        this.mController = volumeDialogControllerImpl;
        volumeDialogControllerImpl.setUserActivityListener(this);
        pluginDependencyProvider.allowPluginDependency(VolumeDialogController.class);
        ExtensionControllerImpl.ExtensionBuilder extensionBuilderNewExtension = ((ExtensionControllerImpl) extensionController).newExtension();
        extensionBuilderNewExtension.withPlugin(VolumeDialog.class);
        VolumeDialogComponent$$ExternalSyntheticLambda0 volumeDialogComponent$$ExternalSyntheticLambda0 = new VolumeDialogComponent$$ExternalSyntheticLambda0();
        volumeDialogComponent$$ExternalSyntheticLambda0.f$0 = volumeDialog;
        VarHandle.storeStoreFence();
        extensionBuilderNewExtension.withDefault(volumeDialogComponent$$ExternalSyntheticLambda0);
        VolumeDialogComponent$$ExternalSyntheticLambda1 volumeDialogComponent$$ExternalSyntheticLambda1 = new VolumeDialogComponent$$ExternalSyntheticLambda1();
        volumeDialogComponent$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        extensionBuilderNewExtension.mExtension.mCallbacks.add(volumeDialogComponent$$ExternalSyntheticLambda1);
        extensionBuilderNewExtension.build();
        boolean z = context.getResources().getBoolean(17892081);
        this.mDefaultVolumeDownToEnterSilent = z;
        boolean z2 = context.getResources().getBoolean(17892082);
        this.mDefaultVolumeUpToExitSilent = z2;
        VolumePolicy volumePolicy = new VolumePolicy(z, z2, false, 400);
        this.mVolumePolicy = volumePolicy;
        volumeDialogControllerImpl.setVolumePolicy(volumePolicy);
        tunerService.addTunable(this, "sysui_volume_down_silent", "sysui_volume_up_silent", "sysui_do_not_disturb");
        demoModeController.addCallback((DemoMode) this);
    }

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("volume");
        return arrayList;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(String str, Bundle bundle) {
    }

    public VolumeDialogController getVolumeDialogController() {
        return this.mController;
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        VolumePolicy volumePolicy = this.mVolumePolicy;
        boolean integerSwitch = volumePolicy.volumeDownToEnterSilent;
        boolean integerSwitch2 = volumePolicy.volumeUpToExitSilent;
        boolean integerSwitch3 = volumePolicy.doNotDisturbWhenSilent;
        if ("sysui_volume_down_silent".equals(str)) {
            integerSwitch = TunerService.parseIntegerSwitch(str2, this.mDefaultVolumeDownToEnterSilent);
        } else if ("sysui_volume_up_silent".equals(str)) {
            integerSwitch2 = TunerService.parseIntegerSwitch(str2, this.mDefaultVolumeUpToExitSilent);
        } else if ("sysui_do_not_disturb".equals(str)) {
            integerSwitch3 = TunerService.parseIntegerSwitch(str2, false);
        }
        VolumePolicy volumePolicy2 = new VolumePolicy(integerSwitch, integerSwitch2, integerSwitch3, this.mVolumePolicy.vibrateToSilentDebounce);
        this.mVolumePolicy = volumePolicy2;
        this.mController.setVolumePolicy(volumePolicy2);
    }
}
