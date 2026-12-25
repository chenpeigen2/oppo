package com.oplus.systemui.statusbar;

import android.content.Context;
import com.oplus.systemui.OplusDependencyImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusNotificationDependencyEx$$ExternalSyntheticLambda7 implements OplusDependencyImpl.LazyDependencyCreator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusNotificationDependencyEx f$0;

    @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
    public final Object createDependency(Context context) {
        int i = this.$r8$classId;
        OplusNotificationDependencyEx oplusNotificationDependencyEx = this.f$0;
        switch (i) {
            case 0:
                return oplusNotificationDependencyEx.mViewWrapperEx.get();
            case 1:
                return oplusNotificationDependencyEx.mMaterialColorManagerLazy.get();
            case 2:
                return oplusNotificationDependencyEx.mImmersiveCardControl.get();
            case 3:
                return oplusNotificationDependencyEx.mOplusPanoramicAodCoreStartable.get();
            case 4:
                return oplusNotificationDependencyEx.mRowAppearAnimationExLazy.get();
            case 5:
                return oplusNotificationDependencyEx.boostRefreshRateManagerLazy.get();
            case 6:
                return oplusNotificationDependencyEx.mLockscreenNotificationTransitionControllerExLazy.get();
            case 7:
                return oplusNotificationDependencyEx.mOplusCloseAllControllerLazy.get();
            case 8:
                return oplusNotificationDependencyEx.mNotifInflateDelayStrategyLazy.get();
            case 9:
                return oplusNotificationDependencyEx.mNotificationRemoteInputManagerEX.get();
            case 10:
                return oplusNotificationDependencyEx.mKeyFlashlightController.get();
            case 11:
                return oplusNotificationDependencyEx.mKeyDndController.get();
            case 12:
                return oplusNotificationDependencyEx.mKeyBaseController.get();
            case 13:
                return oplusNotificationDependencyEx.mFlavorOneCapsuleController.get();
            case 14:
                return oplusNotificationDependencyEx.mNotifRemoteViewsFactoryContainerEx.get();
            case 15:
                return oplusNotificationDependencyEx.mNotificationGroupSplitEx.get();
            case 16:
                return oplusNotificationDependencyEx.mExpandableViewEx.get();
            case 17:
                return oplusNotificationDependencyEx.mNotificationChildrenContainerOverlayEx.get();
            case 18:
                return oplusNotificationDependencyEx.mTemplateViewWrapperEx.get();
            case 19:
                return oplusNotificationDependencyEx.mOplusNotificationOverlayInteractor.get();
            case 20:
                return oplusNotificationDependencyEx.mNotificationMaterialColorEx.get();
            case 21:
                return oplusNotificationDependencyEx.mExpandableOutlineViewEx.get();
            default:
                return oplusNotificationDependencyEx.mHeaderViewWrapperEx.get();
        }
    }
}
