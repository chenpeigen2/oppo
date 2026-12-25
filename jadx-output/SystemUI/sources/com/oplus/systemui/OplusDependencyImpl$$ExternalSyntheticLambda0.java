package com.oplus.systemui;

import android.content.Context;
import com.oplus.systemui.OplusDependencyImpl;
import com.oplus.systemui.clipboardoverlay.ClipboardOverlayControllerExImpl;
import com.oplus.systemui.common.manager.OplusSystemUiManagerExImpl;
import com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper;
import com.oplus.systemui.keyguard.underagemode.UnderageModeHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.qs.impl.OplusQuickSettingsExImpl;
import com.oplus.systemui.shutdown.eximpl.ShutDownDependencyExImpl;
import com.oplus.systemui.statusbar.OplusStatusBarDependencyExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusDependencyImpl$$ExternalSyntheticLambda0 implements OplusDependencyImpl.LazyDependencyCreator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusDependencyImpl f$0;

    public /* synthetic */ OplusDependencyImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
    public final Object createDependency(Context context) {
        int i = this.$r8$classId;
        OplusDependencyImpl oplusDependencyImpl = this.f$0;
        switch (i) {
            case 0:
                return oplusDependencyImpl.mOplusKeyguardDependencyEx.get();
            case 1:
                return oplusDependencyImpl.mSysUiCustom.get();
            case 2:
                return oplusDependencyImpl.mOplusSystemUiCrashAvoidDependencyExImpl.get();
            case 3:
                return oplusDependencyImpl.mDisplayMetrics.get();
            case 4:
                return oplusDependencyImpl.mSecurityController.get();
            case 5:
                return oplusDependencyImpl.mActivityStarter.get();
            case 6:
                return oplusDependencyImpl.mMainDispatcher.get();
            case 7:
                return oplusDependencyImpl.mBackgroundDispatcher.get();
            case 8:
                return oplusDependencyImpl.mBroadcastDispatcher.get();
            case 9:
                return (OplusStatusBarDependencyExImpl) oplusDependencyImpl.mOplusStatusBarDependencyEx.get();
            case 10:
                return oplusDependencyImpl.mReceiveLauncherNotifyEx.get();
            case 11:
                return (ClipboardOverlayControllerExImpl) oplusDependencyImpl.mClipboardOverlayControllerEx.get();
            case 12:
                return oplusDependencyImpl.mSeedingSecureInitByWizardEx.get();
            case 13:
                return (ShutDownDependencyExImpl) oplusDependencyImpl.mShutDownDependencyEx.get();
            case 14:
                return (OplusQuickSettingsExImpl) oplusDependencyImpl.mOplusQuickSettingExImpl.get();
            case 15:
                return oplusDependencyImpl.mOplusSeparateNotificationAndQSState.get();
            case 16:
                return oplusDependencyImpl.mOplusSeparateQSManager.get();
            case 17:
                return oplusDependencyImpl.mOplusSeparateNotificationAndQSEx.get();
            case 18:
                return oplusDependencyImpl.mUserInfoController.get();
            case 19:
                return oplusDependencyImpl.mOplusQSCarrierTextController.get();
            case 20:
                return oplusDependencyImpl.mMediaOutputDialogFactory.get();
            case 21:
                return (OplusFamilyModeHelper) oplusDependencyImpl.mOplusFamilyModeHelper.get();
            case 22:
                return (UnderageModeHelper) oplusDependencyImpl.mUnderageModeHelper.get();
            case 23:
                return (PictorialMediator) oplusDependencyImpl.mPictorialMediator.get();
            case 24:
                return oplusDependencyImpl.mOplusMediaDataManagerEx.get();
            case 25:
                return oplusDependencyImpl.mOplusMediaDataFilterEx.get();
            case 26:
                return oplusDependencyImpl.mOplusMediaSwitchingDialog.get();
            case 27:
                return oplusDependencyImpl.mOplusCentralSurfacesEx.get();
            case 28:
                return (OplusSystemUiManagerExImpl) oplusDependencyImpl.mOplusSystemUiManagerExImpl.get();
            default:
                return oplusDependencyImpl.mNotificationSectionsManagerExLazy.get();
        }
    }
}
