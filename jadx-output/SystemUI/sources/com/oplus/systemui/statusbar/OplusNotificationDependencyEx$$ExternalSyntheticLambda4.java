package com.oplus.systemui.statusbar;

import android.content.Context;
import com.oplus.systemui.OplusDependencyImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusNotificationDependencyEx$$ExternalSyntheticLambda4 implements OplusDependencyImpl.LazyDependencyCreator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusNotificationDependencyEx f$0;

    @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
    public final Object createDependency(Context context) {
        int i = this.$r8$classId;
        OplusNotificationDependencyEx oplusNotificationDependencyEx = this.f$0;
        switch (i) {
            case 0:
                return oplusNotificationDependencyEx.mNotificationEntryEx.get();
            case 1:
                return oplusNotificationDependencyEx.mNotificationCenterHelper.get();
            case 2:
                return oplusNotificationDependencyEx.mStackScrollAlgorithmEx.get();
            case 3:
                return oplusNotificationDependencyEx.mStackStateAnimatorEx.get();
            case 4:
                return oplusNotificationDependencyEx.mExpandHelperEx.get();
            case 5:
                return oplusNotificationDependencyEx.mOplusCustomRowControllerManager.get();
            case 6:
                return oplusNotificationDependencyEx.mUsbResolverActivityEx.get();
            case 7:
                return oplusNotificationDependencyEx.mUsbConfirmActivityEx.get();
            case 8:
                return oplusNotificationDependencyEx.mRowAppearanceCoordinatorEx.get();
            case 9:
                return oplusNotificationDependencyEx.mShadeViewDifferEx.get();
            case 10:
                return oplusNotificationDependencyEx.mVisualStabilityCoordinatorEx.get();
            case 11:
                return oplusNotificationDependencyEx.mNotificationPlayerEx.get();
            case 12:
                return oplusNotificationDependencyEx.mDeleteSoundHelper.get();
            case 13:
                return oplusNotificationDependencyEx.mNotificationResolverEx.get();
            case 14:
                return oplusNotificationDependencyEx.mSharedIconManager.get();
            case 15:
                return oplusNotificationDependencyEx.mNotificationApplyDelayHelper.get();
            case 16:
                return oplusNotificationDependencyEx.mListEntryEx.get();
            case 17:
                return oplusNotificationDependencyEx.mNotificationHeadsupAnimationEx.get();
            case 18:
                return oplusNotificationDependencyEx.mNotificationDependOnCommon.get();
            case 19:
                return oplusNotificationDependencyEx.mOplusAmbientStateEx.get();
            case 20:
                return oplusNotificationDependencyEx.mShadeListBuilderLazy.get();
            case 21:
                return oplusNotificationDependencyEx.StatusBarRemoteInputCallbackEx.get();
            case 22:
                return oplusNotificationDependencyEx.mLevelPositionAlgorithm.get();
            case 23:
                return oplusNotificationDependencyEx.mNotificationStackScrollLayoutExtImpl.get();
            case 24:
                return oplusNotificationDependencyEx.mNotificationPullDownAnimationEx.get();
            case 25:
                return oplusNotificationDependencyEx.mStatusBarStateControllerImpl.get();
            case 26:
                return oplusNotificationDependencyEx.mNotificationMaterialColorController.get();
            case 27:
                return oplusNotificationDependencyEx.mGroupEntryEx.get();
            case 28:
                return oplusNotificationDependencyEx.mOplusSimpleQSManagerImpl.get();
            default:
                return oplusNotificationDependencyEx.viewBlurManagerLazy.get();
        }
    }
}
