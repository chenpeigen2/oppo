package com.oplus.systemui.statusbar;

import android.content.Context;
import android.util.ArrayMap;
import com.android.systemui.LogWindowBase;
import com.android.systemui.OplusExpandHelperEx;
import com.android.systemui.media.NotificationPlayerEx;
import com.android.systemui.media.controls.models.player.MediaViewHolderExt;
import com.android.systemui.notification.stackednotification.NotificationGroupSplitEx;
import com.android.systemui.panelanimation.LevelPositionAlgorithm;
import com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx;
import com.android.systemui.scrim.ScrimViewEx;
import com.android.systemui.separate.OplusSimpleQSManager;
import com.android.systemui.statusbar.EmptyShadeViewEx;
import com.android.systemui.statusbar.LockScreenNotificationDispatcher;
import com.android.systemui.statusbar.NotificationGroupingUtilEx;
import com.android.systemui.statusbar.NotificationRemoteInputManagerEx;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.OplusNotificationMediaManagerExt;
import com.android.systemui.statusbar.OplusStatusBarIconViewEx;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.animation.RowAppearAnimationEx;
import com.android.systemui.statusbar.notification.collection.NotificationCenterManagerEx;
import com.android.systemui.statusbar.notification.collection.NotificationChannelsEx;
import com.android.systemui.statusbar.notification.collection.NotificationResolverEx;
import com.android.systemui.statusbar.notification.collection.OplusGroupEntryEx;
import com.android.systemui.statusbar.notification.collection.OplusListEntryEx;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;
import com.android.systemui.statusbar.notification.collection.VisualStabilityCoordinatorEx;
import com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinatorEx;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflateDelayStrategy;
import com.android.systemui.statusbar.notification.collection.render.OplusNodeSpecBuilderEx;
import com.android.systemui.statusbar.notification.collection.render.ShadeViewDifferEx;
import com.android.systemui.statusbar.notification.helper.NotificationApplyDelayHelper;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.android.systemui.statusbar.notification.helper.PrivacyHelper;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.statusbar.notification.row.NotificationContentViewExt;
import com.android.systemui.statusbar.notification.row.NotificationMenuRowExt;
import com.android.systemui.statusbar.notification.row.NotificationSnoozeExt;
import com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx;
import com.android.systemui.statusbar.notification.row.OplusExpandableViewEx;
import com.android.systemui.statusbar.notification.row.OplusNotifRemoteViewsFactoryContainerEx;
import com.android.systemui.statusbar.notification.row.OplusNotificationContentInflaterEx;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationBigPictureTemplateViewWrapperEx;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationBigTextTemplateViewWrapperEx;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationCallTemplateViewWrapperEx;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationMediaTemplateViewWrapperEx;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationMessagingTemplateViewWrapperEx;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerExt;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx;
import com.android.systemui.statusbar.notification.stack.NotificationHeadsUpAnimationEx;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelperEx;
import com.android.systemui.statusbar.notification.stack.OplusAmbientStateEx;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx;
import com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx;
import com.android.systemui.statusbar.notification.stack.OplusStackStateAnimatorEx;
import com.android.systemui.statusbar.notification.stack.OplusViewStateEx;
import com.android.systemui.statusbar.notification.stack.SectionHeaderViewEx;
import com.android.systemui.statusbar.notification.usb.UsbConfirmActivityEx;
import com.android.systemui.statusbar.notification.usb.UsbResolverActivityEx;
import com.android.systemui.statusbar.phone.ScrimStateEx;
import com.android.systemui.statusbar.phone.StatusBarRemoteInputCallbackEx;
import com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisablerEx;
import com.android.systemui.statusbar.policy.RemoteInputViewExt;
import com.oplus.systemui.OplusDependencyImpl;
import com.oplus.systemui.capsule.FlavorOneCapsuleController;
import com.oplus.systemui.media.controls.model.OplusMediaViewHolderExt;
import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import com.oplus.systemui.notification.aon.AonAuthManager;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplus.systemui.notification.dagger.OplusNotificationDependexcyExAdder;
import com.oplus.systemui.notification.framerate.BoostFrameRateManager;
import com.oplus.systemui.notification.icon.SharedIconManager;
import com.oplus.systemui.notification.lockscreen.immersive.ImmersiveCardControl;
import com.oplus.systemui.notification.row.NotificationMenuRowExtImpl;
import com.oplus.systemui.notification.row.OplusNotificationRowUi;
import com.oplus.systemui.notification.row.OplusShelfEx;
import com.oplus.systemui.notification.row.click.NotificationClickEffectController;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController;
import com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayInteractor;
import com.oplus.systemui.scrim.ScrimViewExImp;
import com.oplus.systemui.statusbar.notification.OplusCloseAllController;
import com.oplus.systemui.statusbar.notification.collection.render.OplusNodeSpecBuilderExImpl;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRowControllerManager;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon;
import com.oplus.systemui.statusbar.notification.helper.AfterSaleModeAlertHelper;
import com.oplus.systemui.statusbar.notification.helper.DeleteSoundHelper;
import com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper;
import com.oplus.systemui.statusbar.notification.helper.NotificationKeyguardHelper;
import com.oplus.systemui.statusbar.notification.helper.SmallAppHelper;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyDndController;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyFlashlightController;
import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import com.oplus.systemui.statusbar.notification.row.NotificationContentViewExtImp;
import com.oplus.systemui.statusbar.phone.ScrimStateExImp;
import com.oplus.systemui.statusbar.policy.RemoteInputQuickSettingsDisablerExImpl;
import com.oplus.systemui.statusbar.policy.RemoteInputViewExtImpl;
import com.oplus.systemui.util.LogWindowUtils;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusNotificationDependencyEx {
    Provider StatusBarRemoteInputCallbackEx;
    Lazy boostRefreshRateManagerLazy;
    Provider mActivatableNotificationViewEx;
    Lazy mAfterSaleModeAlertHelper;
    Lazy mAonAuthManager;
    Provider mBigPictureTemplateViewWrapperEx;
    Provider mBigTextTemplateViewWrapperEx;
    Provider mCallTemplateViewWrapperEx;
    Lazy mClickEffectEx;
    Lazy mDeleteSoundHelper;
    Provider mEmptyShadeViewEx;
    Lazy mExpandHelperEx;
    Provider mExpandableNotificationRowEx;
    Provider mExpandableOutlineViewEx;
    Provider mExpandableViewEx;
    Provider mExpandableViewStateEx;
    Lazy mFlavorOneCapsuleController;
    Provider mGroupEntryEx;
    Provider mHeaderViewWrapperEx;
    Lazy mImmersiveCardControl;
    Lazy mKeyBaseController;
    Lazy mKeyDndController;
    Lazy mKeyFlashlightController;
    Lazy mLevelPositionAlgorithm;
    Provider mListEntryEx;
    Lazy mLockScreenNotificationDispatcherLazy;
    Lazy mLockscreenNotificationTransitionControllerExLazy;
    Lazy mLogWindow;
    Lazy mMaterialColorManagerLazy;
    Provider mMediaTemplateViewWrapperEx;
    Provider mMessagingTemplateViewWrapperEx;
    Lazy mNotifInflateDelayStrategyLazy;
    Lazy mNotifRemoteViewsFactoryContainerEx;
    Lazy mNotificationApplyDelayHelper;
    Lazy mNotificationCenterHelper;
    Lazy mNotificationCenterManagerEx;
    Lazy mNotificationChannelsEx;
    Provider mNotificationChildrenContainerExt;
    Provider mNotificationChildrenContainerOverlayEx;
    Lazy mNotificationContentInflaterEx;
    Provider mNotificationDependOnCommon;
    Provider mNotificationEntryEx;
    Lazy mNotificationGroupSplitEx;
    Provider mNotificationGroupingUtilExt;
    Provider mNotificationHeadsupAnimationEx;
    Lazy mNotificationKeyguardHelper;
    Lazy mNotificationMaterialColorController;
    Lazy mNotificationMaterialColorEx;
    Lazy mNotificationMediaManagerExt;
    Lazy mNotificationPlayerEx;
    Lazy mNotificationPullDownAnimationEx;
    Provider mNotificationRemoteInputManagerEX;
    Lazy mNotificationResolverEx;
    Provider mNotificationSnoozeEx;
    Lazy mNotificationStackScrollLayoutExtImpl;
    Lazy mNotificationSwipeHelperEx;
    Lazy mOplusAmbientStateEx;
    Lazy mOplusCloseAllControllerLazy;
    Lazy mOplusCustomRowControllerManager;
    Lazy mOplusNotificationDependexcyExAdder;
    Lazy mOplusNotificationOverlayInteractor;
    Lazy mOplusNotificationRowUi;
    Lazy mOplusPanoramicAodCoreStartable;
    Lazy mOplusSimpleQSManagerImpl;
    Provider mOplusStatusBarIconViewEx;
    Lazy mOsenseHelper;
    Lazy mPrivacyHelper;
    Lazy mRowAppearAnimationExLazy;
    Lazy mRowAppearanceCoordinatorEx;
    Provider mSectionHeaderViewEx;
    Lazy mShadeListBuilderLazy;
    Lazy mShadeViewDifferEx;
    Lazy mSharedIconManager;
    Provider mShelfEx;
    Lazy mSmallAppHelper;
    Lazy mStackScrollAlgorithmEx;
    Lazy mStackStateAnimatorEx;
    Lazy mStatusBarStateControllerImpl;
    Provider mTemplateViewWrapperEx;
    Lazy mUsbConfirmActivityEx;
    Lazy mUsbResolverActivityEx;
    Provider mViewStateEx;
    Provider mViewWrapperEx;
    Lazy mVisualStabilityCoordinatorEx;
    Lazy viewBlurManagerLazy;

    public final void startOplus(ArrayMap arrayMap) {
        ((OplusNotificationDependexcyExAdder) this.mOplusNotificationDependexcyExAdder.get()).start(arrayMap);
        final int i = 0;
        arrayMap.put(ScrimViewEx.class, new OplusDependencyImpl.LazyDependencyCreator() { // from class: com.oplus.systemui.statusbar.OplusNotificationDependencyEx$$ExternalSyntheticLambda0
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i) {
                    case 0:
                        return new ScrimViewExImp(context);
                    case 1:
                        return new ScrimStateExImp(context);
                    case 2:
                        return new NotificationBackgroundViewExtImp(context);
                    case 3:
                        return new OplusNodeSpecBuilderExImpl(context);
                    case 4:
                        return new LogWindowUtils(context);
                    case 5:
                        return new NotificationContentViewExtImp(context);
                    case 6:
                        return new RemoteInputViewExtImpl(context);
                    case 7:
                        return new OplusMediaViewHolderExt(context);
                    case 8:
                        return new RemoteInputQuickSettingsDisablerExImpl(context);
                    default:
                        return new NotificationMenuRowExtImpl(context);
                }
            }
        });
        final int i2 = 1;
        arrayMap.put(ScrimStateEx.class, new OplusDependencyImpl.LazyDependencyCreator() { // from class: com.oplus.systemui.statusbar.OplusNotificationDependencyEx$$ExternalSyntheticLambda0
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i2) {
                    case 0:
                        return new ScrimViewExImp(context);
                    case 1:
                        return new ScrimStateExImp(context);
                    case 2:
                        return new NotificationBackgroundViewExtImp(context);
                    case 3:
                        return new OplusNodeSpecBuilderExImpl(context);
                    case 4:
                        return new LogWindowUtils(context);
                    case 5:
                        return new NotificationContentViewExtImp(context);
                    case 6:
                        return new RemoteInputViewExtImpl(context);
                    case 7:
                        return new OplusMediaViewHolderExt(context);
                    case 8:
                        return new RemoteInputQuickSettingsDisablerExImpl(context);
                    default:
                        return new NotificationMenuRowExtImpl(context);
                }
            }
        });
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda1 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(12);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationMediaManagerExt.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda1);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda12 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(20);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(SmallAppHelper.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda12);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda4 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(1);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationCenterHelper.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda4);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda42 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(12);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(DeleteSoundHelper.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda42);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda43 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(23);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda43.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationStackScrollLayoutExt.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda43);
        final int i3 = 9;
        arrayMap.put(NotificationMenuRowExt.class, new OplusDependencyImpl.LazyDependencyCreator() { // from class: com.oplus.systemui.statusbar.OplusNotificationDependencyEx$$ExternalSyntheticLambda0
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i3) {
                    case 0:
                        return new ScrimViewExImp(context);
                    case 1:
                        return new ScrimStateExImp(context);
                    case 2:
                        return new NotificationBackgroundViewExtImp(context);
                    case 3:
                        return new OplusNodeSpecBuilderExImpl(context);
                    case 4:
                        return new LogWindowUtils(context);
                    case 5:
                        return new NotificationContentViewExtImp(context);
                    case 6:
                        return new RemoteInputViewExtImpl(context);
                    case 7:
                        return new OplusMediaViewHolderExt(context);
                    case 8:
                        return new RemoteInputQuickSettingsDisablerExImpl(context);
                    default:
                        return new NotificationMenuRowExtImpl(context);
                }
            }
        });
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda7 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(16);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusExpandableViewEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda7);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda72 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(21);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda72.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusExpandableOutlineViewEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda72);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda13 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(i);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusActivatableNotificationViewEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda13);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda14 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(17);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusExpandableNotificationRowEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda14);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda15 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(27);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda15.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusShelfEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda15);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda44 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(0);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda44.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationEntryEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda44);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda45 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(16);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda45.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusListEntryEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda45);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda46 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(27);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda46.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusGroupEntryEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda46);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda73 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(0);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda73.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationViewWrapperEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda73);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda74 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(18);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda74.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationTemplateViewWrapperEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda74);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda75 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(22);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda75.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationHeaderViewWrapperEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda75);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda16 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(i2);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda16.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationCallTemplateViewWrapperEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda16);
        final int i4 = 2;
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda17 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(i4);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda17.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationBigPictureTemplateViewWrapperEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda17);
        final int i5 = 3;
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda18 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(i5);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationBigTextTemplateViewWrapperEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda18);
        final int i6 = 4;
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda19 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(i6);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda19.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationMediaTemplateViewWrapperEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda19);
        final int i7 = 5;
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda110 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(i7);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda110.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationMessagingTemplateViewWrapperEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda110);
        final int i8 = 6;
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda111 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(i8);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda111.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusExpandableViewStateEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda111);
        final int i9 = 7;
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda112 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(i9);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda112.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusViewStateEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda112);
        final int i10 = 8;
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda113 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(i10);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda113.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationSnoozeExt.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda113);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda114 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(i3);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda114.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OsenseHelper.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda114);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda115 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(10);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda115.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(AfterSaleModeAlertHelper.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda115);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda116 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(11);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda116.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationCenterManagerEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda116);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda117 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(13);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda117.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationChannelsEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda117);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda118 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(14);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda118.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationKeyguardHelper.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda118);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda119 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(15);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda119.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(PrivacyHelper.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda119);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda120 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(16);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda120.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(AonAuthManager.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda120);
        arrayMap.put(NotificationBackgroundViewExt.class, new OplusDependencyImpl.LazyDependencyCreator() { // from class: com.oplus.systemui.statusbar.OplusNotificationDependencyEx$$ExternalSyntheticLambda0
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i4) {
                    case 0:
                        return new ScrimViewExImp(context);
                    case 1:
                        return new ScrimStateExImp(context);
                    case 2:
                        return new NotificationBackgroundViewExtImp(context);
                    case 3:
                        return new OplusNodeSpecBuilderExImpl(context);
                    case 4:
                        return new LogWindowUtils(context);
                    case 5:
                        return new NotificationContentViewExtImp(context);
                    case 6:
                        return new RemoteInputViewExtImpl(context);
                    case 7:
                        return new OplusMediaViewHolderExt(context);
                    case 8:
                        return new RemoteInputQuickSettingsDisablerExImpl(context);
                    default:
                        return new NotificationMenuRowExtImpl(context);
                }
            }
        });
        arrayMap.put(OplusNodeSpecBuilderEx.class, new OplusDependencyImpl.LazyDependencyCreator() { // from class: com.oplus.systemui.statusbar.OplusNotificationDependencyEx$$ExternalSyntheticLambda0
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i5) {
                    case 0:
                        return new ScrimViewExImp(context);
                    case 1:
                        return new ScrimStateExImp(context);
                    case 2:
                        return new NotificationBackgroundViewExtImp(context);
                    case 3:
                        return new OplusNodeSpecBuilderExImpl(context);
                    case 4:
                        return new LogWindowUtils(context);
                    case 5:
                        return new NotificationContentViewExtImp(context);
                    case 6:
                        return new RemoteInputViewExtImpl(context);
                    case 7:
                        return new OplusMediaViewHolderExt(context);
                    case 8:
                        return new RemoteInputQuickSettingsDisablerExImpl(context);
                    default:
                        return new NotificationMenuRowExtImpl(context);
                }
            }
        });
        arrayMap.put(LogWindowBase.class, new OplusDependencyImpl.LazyDependencyCreator() { // from class: com.oplus.systemui.statusbar.OplusNotificationDependencyEx$$ExternalSyntheticLambda0
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i6) {
                    case 0:
                        return new ScrimViewExImp(context);
                    case 1:
                        return new ScrimStateExImp(context);
                    case 2:
                        return new NotificationBackgroundViewExtImp(context);
                    case 3:
                        return new OplusNodeSpecBuilderExImpl(context);
                    case 4:
                        return new LogWindowUtils(context);
                    case 5:
                        return new NotificationContentViewExtImp(context);
                    case 6:
                        return new RemoteInputViewExtImpl(context);
                    case 7:
                        return new OplusMediaViewHolderExt(context);
                    case 8:
                        return new RemoteInputQuickSettingsDisablerExImpl(context);
                    default:
                        return new NotificationMenuRowExtImpl(context);
                }
            }
        });
        arrayMap.put(NotificationContentViewExt.class, new OplusDependencyImpl.LazyDependencyCreator() { // from class: com.oplus.systemui.statusbar.OplusNotificationDependencyEx$$ExternalSyntheticLambda0
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i7) {
                    case 0:
                        return new ScrimViewExImp(context);
                    case 1:
                        return new ScrimStateExImp(context);
                    case 2:
                        return new NotificationBackgroundViewExtImp(context);
                    case 3:
                        return new OplusNodeSpecBuilderExImpl(context);
                    case 4:
                        return new LogWindowUtils(context);
                    case 5:
                        return new NotificationContentViewExtImp(context);
                    case 6:
                        return new RemoteInputViewExtImpl(context);
                    case 7:
                        return new OplusMediaViewHolderExt(context);
                    case 8:
                        return new RemoteInputQuickSettingsDisablerExImpl(context);
                    default:
                        return new NotificationMenuRowExtImpl(context);
                }
            }
        });
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda121 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(18);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda121.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationRowUi.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda121);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda122 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(19);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda122.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(LockScreenNotificationDispatcher.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda122);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda123 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(21);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda123.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationChildrenContainerExt.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda123);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda124 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(22);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda124.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationGroupingUtilEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda124);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda125 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(23);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda125.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(SectionHeaderViewEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda125);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda126 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(24);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda126.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(EmptyShadeViewEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda126);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda127 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(25);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda127.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationContentInflaterEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda127);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda128 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(26);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda128.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusStatusBarIconViewEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda128);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda129 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(28);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda129.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationSwipeHelperEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda129);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda1 oplusNotificationDependencyEx$$ExternalSyntheticLambda130 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda1(29);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda130.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationClickEffectController.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda130);
        arrayMap.put(RemoteInputViewExt.class, new OplusDependencyImpl.LazyDependencyCreator() { // from class: com.oplus.systemui.statusbar.OplusNotificationDependencyEx$$ExternalSyntheticLambda0
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i8) {
                    case 0:
                        return new ScrimViewExImp(context);
                    case 1:
                        return new ScrimStateExImp(context);
                    case 2:
                        return new NotificationBackgroundViewExtImp(context);
                    case 3:
                        return new OplusNodeSpecBuilderExImpl(context);
                    case 4:
                        return new LogWindowUtils(context);
                    case 5:
                        return new NotificationContentViewExtImp(context);
                    case 6:
                        return new RemoteInputViewExtImpl(context);
                    case 7:
                        return new OplusMediaViewHolderExt(context);
                    case 8:
                        return new RemoteInputQuickSettingsDisablerExImpl(context);
                    default:
                        return new NotificationMenuRowExtImpl(context);
                }
            }
        });
        arrayMap.put(MediaViewHolderExt.class, new OplusDependencyImpl.LazyDependencyCreator() { // from class: com.oplus.systemui.statusbar.OplusNotificationDependencyEx$$ExternalSyntheticLambda0
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i9) {
                    case 0:
                        return new ScrimViewExImp(context);
                    case 1:
                        return new ScrimStateExImp(context);
                    case 2:
                        return new NotificationBackgroundViewExtImp(context);
                    case 3:
                        return new OplusNodeSpecBuilderExImpl(context);
                    case 4:
                        return new LogWindowUtils(context);
                    case 5:
                        return new NotificationContentViewExtImp(context);
                    case 6:
                        return new RemoteInputViewExtImpl(context);
                    case 7:
                        return new OplusMediaViewHolderExt(context);
                    case 8:
                        return new RemoteInputQuickSettingsDisablerExImpl(context);
                    default:
                        return new NotificationMenuRowExtImpl(context);
                }
            }
        });
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda47 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(2);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda47.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusStackScrollAlgorithmEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda47);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda48 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(3);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda48.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusStackStateAnimatorEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda48);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda49 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(4);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda49.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusExpandHelperEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda49);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda410 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(5);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda410.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusCustomRowControllerManager.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda410);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda411 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(6);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda411.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(UsbResolverActivityEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda411);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda412 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(7);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda412.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(UsbConfirmActivityEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda412);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda413 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(8);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda413.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(RowAppearanceCoordinatorEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda413);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda414 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(9);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda414.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(ShadeViewDifferEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda414);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda415 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(10);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda415.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(VisualStabilityCoordinatorEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda415);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda416 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(11);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda416.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationPlayerEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda416);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda417 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(13);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda417.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationResolverEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda417);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda418 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(14);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda418.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(SharedIconManager.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda418);
        arrayMap.put(RemoteInputQuickSettingsDisablerEx.class, new OplusDependencyImpl.LazyDependencyCreator() { // from class: com.oplus.systemui.statusbar.OplusNotificationDependencyEx$$ExternalSyntheticLambda0
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i10) {
                    case 0:
                        return new ScrimViewExImp(context);
                    case 1:
                        return new ScrimStateExImp(context);
                    case 2:
                        return new NotificationBackgroundViewExtImp(context);
                    case 3:
                        return new OplusNodeSpecBuilderExImpl(context);
                    case 4:
                        return new LogWindowUtils(context);
                    case 5:
                        return new NotificationContentViewExtImp(context);
                    case 6:
                        return new RemoteInputViewExtImpl(context);
                    case 7:
                        return new OplusMediaViewHolderExt(context);
                    case 8:
                        return new RemoteInputQuickSettingsDisablerExImpl(context);
                    default:
                        return new NotificationMenuRowExtImpl(context);
                }
            }
        });
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda419 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(15);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda419.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationApplyDelayHelper.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda419);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda420 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(17);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda420.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationHeadsUpAnimationEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda420);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda421 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(18);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda421.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationDependOnCommon.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda421);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda422 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(19);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda422.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusAmbientStateEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda422);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda423 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(20);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda423.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(ShadeListBuilder.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda423);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda424 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(21);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda424.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(StatusBarRemoteInputCallbackEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda424);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda425 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(22);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda425.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(LevelPositionAlgorithm.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda425);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda426 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(24);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda426.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationRowShowAnimationEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda426);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda427 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(25);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda427.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(SysuiStatusBarStateController.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda427);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda428 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(26);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda428.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationMaterialColorModeController.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda428);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda429 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(28);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda429.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusSimpleQSManager.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda429);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda4 oplusNotificationDependencyEx$$ExternalSyntheticLambda430 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda4(29);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda430.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(ViewBlurManager.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda430);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda76 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(1);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda76.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(MaterialColorManager.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda76);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda77 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(2);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda77.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(ImmersiveCardControl.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda77);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda78 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(3);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda78.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusPanoramicAodRepository.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda78);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda79 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(4);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda79.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(RowAppearAnimationEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda79);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda710 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(5);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda710.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(BoostFrameRateManager.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda710);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda711 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(6);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda711.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusLockscreenShadeTransitionControllerEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda711);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda712 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(7);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda712.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusCloseAllController.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda712);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda713 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(8);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda713.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotifInflateDelayStrategy.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda713);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda714 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(9);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda714.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationRemoteInputManagerEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda714);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda715 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(10);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda715.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(KeyFlashlightController.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda715);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda716 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(11);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda716.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(KeyDndController.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda716);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda717 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(12);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda717.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(KeyBaseController.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda717);
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isSupportMiniCapsule()) {
            OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda718 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(13);
            oplusNotificationDependencyEx$$ExternalSyntheticLambda718.f$0 = this;
            VarHandle.storeStoreFence();
            arrayMap.put(FlavorOneCapsuleController.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda718);
        }
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda719 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(14);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda719.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotifRemoteViewsFactoryContainerEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda719);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda720 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(15);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda720.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationGroupSplitEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda720);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda721 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(17);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda721.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationChildrenContainerOverlayEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda721);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda722 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(19);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda722.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusNotificationOverlayInteractor.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda722);
        OplusNotificationDependencyEx$$ExternalSyntheticLambda7 oplusNotificationDependencyEx$$ExternalSyntheticLambda723 = new OplusNotificationDependencyEx$$ExternalSyntheticLambda7(20);
        oplusNotificationDependencyEx$$ExternalSyntheticLambda723.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(NotificationMaterialColorEx.class, oplusNotificationDependencyEx$$ExternalSyntheticLambda723);
    }
}
