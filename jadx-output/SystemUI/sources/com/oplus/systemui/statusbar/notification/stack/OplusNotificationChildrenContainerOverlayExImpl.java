package com.oplus.systemui.statusbar.notification.stack;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.util.MathUtils;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.NotificationHeaderView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.core.view.ViewGroupKt;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.tracing.Trace;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.notification.stackednotification.NotificationGroupSplitEx;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.OplusPhysicsProperty;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.OplusPropertyData;
import com.android.systemui.statusbar.notification.animation.ScaleState;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.collection.OplusResetContextFontScaleAndDensity;
import com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.HybridConversationNotificationView;
import com.android.systemui.statusbar.notification.row.HybridMetricNotificationView;
import com.android.systemui.statusbar.notification.row.HybridNotificationView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.android.systemui.statusbar.notification.row.SingleLineViewInflater;
import com.android.systemui.statusbar.notification.row.ui.viewbinder.SingleLineViewBinder;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewModel;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewPayload;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.oplus.posteffect.params.GradientStrokeLineParams;
import com.oplus.posteffect.params.InnerShadowParams;
import com.oplus.systemui.notification.aod.OplusPanoramicAodCoreStartable;
import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import com.oplus.systemui.notification.aod.notification.NotificationAodTransition;
import com.oplus.systemui.notification.blur.NotificationPlatFormBlurParamsManager;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.color.MaterialColorManager;
import com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView;
import com.oplus.systemui.notification.lockscreen.stack.OplusLockscreenShadeTransitionControllerExImpl;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.notification.row.stacking.KeyguardStackingBackgroundControl;
import com.oplus.systemui.notification.stackednotification.olive.GroupExpansionAnimParams;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.separate.animation.OplusSlidSwitchAnimation;
import com.oplus.systemui.statusbar.notification.animation.RowAnimationStateExImpl;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import com.oplus.systemui.statusbar.notification.view.GroupOverlayContainerView;
import com.oplusos.systemui.common.blurability.DebugToolKt;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.blurability.platformblur.PlatformBlurDrawable;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationChildrenContainerOverlayExImpl extends NotificationChildrenContainerOverlayEx {
    private static final String TAG = "OplusNCCOverlayEx";
    private Drawable aodDrawable;
    public int baseClipBottom;
    public int cachedFirstChildHeight;
    public boolean collapsedFooterStrokeRecoveryPending;
    private final Context context;
    private ViewGroup expandGroupHeader;
    public int expandGroupHeaderTranslationWhenCollapsed;
    private NotificationGroupSplitEx.ExpansionFinishedState expansionFinishedState;
    public int groupCollapsedTopPadding;
    private final OplusNotificationChildrenContainerOverlayExImpl$groupExpandAnimListener$1 groupExpandAnimListener;
    public boolean hasPendingRefreshTask;
    public boolean hasSelfHealedEmptyOverlay;
    private ViewGroup iconContainer;
    public boolean isGroupExpandAnimating;
    public boolean isProgressiveContainerRegistered;
    public boolean isUserLocked;
    private String lastExtButtonStrokeDebugSignature;
    public int lastInnerShadowHeight;
    private Float lastLoggedGroupOverlayAlpha;
    private Float lastLoggedOverlayClipProgress;
    public int lastWidth;
    private final Lazy lockscreenShadeTransitionController;
    private final kotlin.Lazy materialColorChangeCallback$delegate;
    private final Lazy materialColorManager;
    public float maxCornerRadius;
    public int normalColor;
    private final Lazy nsslController;
    private final Lazy nsslExt;
    private final OplusPanoramicAodRepository oplusPanoramicAodRepository;
    private final Lazy oplusResetContextFontScaleAndDensity;
    private ViewGroup opusCollapsedGroupHeader;
    public int overlayActualHeight;
    private GroupOverlayContainerView overlayContainer;
    public int overlayExtButtonLayoutHeight;
    private View overlayExtButtonView;
    public int overlayExtButtonVisibleHeight;
    private final Lazy panelAnimationEx;
    private final Lazy panelViewPagerController;
    private final Runnable pendingRefreshRunnable;
    private ViewTreeObserver.OnPreDrawListener preDrawListener;
    private Boolean savedClipChildren;
    private Boolean savedClipToPadding;
    private final OplusSeparateNotificationAndQSState separateNotificationAndQSState;
    private final Lazy slidSwitchAnimation;
    private final Rect stackMaskSavedBounds;
    private final Lazy statusBarStateController;
    private final Lazy viewBlurManager;
    private final VisualStabilityCoordinator visualStabilityCoordinator;
    public static final Companion Companion = new Companion();
    private static final OplusPhysicsProperty[] needForceSetFinalAnimatableProperties = {OplusPhysicsPropertyAnimator.HEIGHT_PROPERTY, OplusPhysicsPropertyAnimator.Y_TRANSLATION};
    private final kotlin.Lazy notificationMaterialColorEx$delegate = LazyKt__LazyJVMKt.lazy(new OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda0());
    private final HybridNotificationView[] viewCache = new HybridNotificationView[3];
    private String pendingRefreshReason = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final OplusPhysicsProperty[] getNeedForceSetFinalAnimatableProperties() {
            return OplusNotificationChildrenContainerOverlayExImpl.needForceSetFinalAnimatableProperties;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl$onChildRemove$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NotificationEntry entry;
            OplusNotificationEntryEx ex;
            NotificationEntry entry2;
            OplusNotificationEntryEx ex2;
            switch (this.$r8$classId) {
                case 0:
                    OplusNotificationChildrenContainerOverlayExImpl.access$requestRebuildIfSingleChild((OplusNotificationChildrenContainerOverlayExImpl) this.this$0);
                    return;
                case 1:
                    Trace.beginSection("OplusNCCOverlayEx pendingRefreshRunnable");
                    try {
                        OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl = (OplusNotificationChildrenContainerOverlayExImpl) this.this$0;
                        if (oplusNotificationChildrenContainerOverlayExImpl.hasPendingRefreshTask) {
                            oplusNotificationChildrenContainerOverlayExImpl.hasPendingRefreshTask = false;
                            ExpandableNotificationRow containingNotification = oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getContainingNotification();
                            if (containingNotification != null && containingNotification.isAttachedToWindow()) {
                                OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl2 = (OplusNotificationChildrenContainerOverlayExImpl) this.this$0;
                                oplusNotificationChildrenContainerOverlayExImpl2.refreshOverlayContent(containingNotification, "batched-" + oplusNotificationChildrenContainerOverlayExImpl2.pendingRefreshReason);
                            }
                        }
                        return;
                    } finally {
                        android.os.Trace.endSection();
                    }
                case 2:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "OplusNCCOverlayEx-->".concat("request notification list rebuild, reason=onChildRemove"));
                    }
                    OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl3 = (OplusNotificationChildrenContainerOverlayExImpl) this.this$0;
                    Companion companion = OplusNotificationChildrenContainerOverlayExImpl.Companion;
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) CollectionsKt___CollectionsKt.firstOrNull((List) oplusNotificationChildrenContainerOverlayExImpl3.getChildrenContainer().getAttachedChildren());
                    if (expandableNotificationRow != null && (entry2 = expandableNotificationRow.getEntry()) != null && (ex2 = entry2.getEx()) != null) {
                        ex2.setSuppressPromotionAnimations(true);
                    }
                    ExpandableNotificationRow containingNotification2 = ((OplusNotificationChildrenContainerOverlayExImpl) this.this$0).getChildrenContainer().getContainingNotification();
                    if (containingNotification2 != null && (entry = containingNotification2.getEntry()) != null && (ex = entry.getEx()) != null) {
                        ex.setSuppressPromotionAnimations(true);
                    }
                    ((OplusNotificationChildrenContainerOverlayExImpl) this.this$0).visualStabilityCoordinator.setGroupNeedsPrune(true);
                    ((NotificationStackScrollLayoutController) ((OplusNotificationChildrenContainerOverlayExImpl) this.this$0).nsslController.get()).mNotifPipeline.requestListRebuild("onChildRemove");
                    return;
                default:
                    ((GroupOverlayContainerView) this.this$0).requestLayout();
                    return;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl$onFinishedExpansionChange$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Choreographer.FrameCallback {
        public /* synthetic */ OplusNotificationChildrenContainerOverlayExImpl this$0;

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            NotificationAodTransition notificationAodTransition = (NotificationAodTransition) DependencyEx.sDependency.getDependency(NotificationAodTransition.class);
            if (notificationAodTransition != null) {
                OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl = this.this$0;
                Companion companion = OplusNotificationChildrenContainerOverlayExImpl.Companion;
                notificationAodTransition.notifyDataChanged(oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getContainingNotification(), "onFinishedExpansionChange");
            }
            if (this.this$0.overlayContainer != null) {
                this.this$0.setOverlayVisibility("onFinishedExpansion");
            }
        }
    }

    public static Unit $r8$lambda$TkVlzmF6ko9wHQNMkPxiPgUh1AY(OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl, Canvas canvas) {
        ExpandableNotificationRow containingNotification;
        if (!ScrimUtil.isLowGaussianLevel(oplusNotificationChildrenContainerOverlayExImpl.context, false) || (containingNotification = oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getContainingNotification()) == null || !containingNotification.mIsSummaryWithChildren) {
            return Unit.INSTANCE;
        }
        if (oplusNotificationChildrenContainerOverlayExImpl.overlayContainer != null) {
            GroupOverlayContainerView groupOverlayContainerView = oplusNotificationChildrenContainerOverlayExImpl.overlayContainer;
            groupOverlayContainerView.getClass();
            int width = groupOverlayContainerView.getWidth();
            GroupOverlayContainerView groupOverlayContainerView2 = oplusNotificationChildrenContainerOverlayExImpl.overlayContainer;
            groupOverlayContainerView2.getClass();
            Rect rect = new Rect(0, 0, width, groupOverlayContainerView2.getHeight());
            rect.inset(-1, -1);
            try {
                Drawable drawable = oplusNotificationChildrenContainerOverlayExImpl.aodDrawable;
                if (drawable != null) {
                    drawable.copyBounds(oplusNotificationChildrenContainerOverlayExImpl.stackMaskSavedBounds);
                }
                Drawable drawable2 = oplusNotificationChildrenContainerOverlayExImpl.aodDrawable;
                if (drawable2 != null) {
                    drawable2.setBounds(rect);
                }
                Drawable drawable3 = oplusNotificationChildrenContainerOverlayExImpl.aodDrawable;
                if (drawable3 != null) {
                    drawable3.draw(canvas);
                }
                Drawable drawable4 = oplusNotificationChildrenContainerOverlayExImpl.aodDrawable;
                if (drawable4 != null) {
                    drawable4.setBounds(oplusNotificationChildrenContainerOverlayExImpl.stackMaskSavedBounds);
                }
            } catch (Throwable th) {
                Drawable drawable5 = oplusNotificationChildrenContainerOverlayExImpl.aodDrawable;
                if (drawable5 != null) {
                    drawable5.setBounds(oplusNotificationChildrenContainerOverlayExImpl.stackMaskSavedBounds);
                }
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$X1RwVDBVCobMLsDK28S6eWKo6ps(OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl, Canvas canvas) {
        ExpandableNotificationRow containingNotification;
        if (!ScrimUtil.isLowGaussianLevel(oplusNotificationChildrenContainerOverlayExImpl.context, false) || (containingNotification = oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getContainingNotification()) == null || !containingNotification.mIsSummaryWithChildren) {
            return Unit.INSTANCE;
        }
        GroupOverlayContainerView groupOverlayContainerView = oplusNotificationChildrenContainerOverlayExImpl.overlayContainer;
        if (groupOverlayContainerView != null) {
            int currentMaterialColor = ((MaterialColorManager) oplusNotificationChildrenContainerOverlayExImpl.materialColorManager.get()).getCurrentMaterialColor();
            int overlayTint = oplusNotificationChildrenContainerOverlayExImpl.getOverlayTint();
            if (Build.isDebuggable() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("updateColorTint=", Integer.toHexString(currentMaterialColor), " overlayTint = ", Integer.toHexString(overlayTint), "OplusNCCOverlayEx-->"));
            }
            Drawable background = groupOverlayContainerView.getBackground();
            if (background instanceof AutoBlurDrawable) {
                AutoBlurDrawable autoBlurDrawable = (AutoBlurDrawable) background;
                autoBlurDrawable.setBounds(0, 0, groupOverlayContainerView.getWidth(), oplusNotificationChildrenContainerOverlayExImpl.hasExtButtonEntryForOverlay() ? oplusNotificationChildrenContainerOverlayExImpl.resolveOverlayStrokeHeight(groupOverlayContainerView.getClipBottomAmount()) : groupOverlayContainerView.getHeight());
                Drawable defaultDrawable = autoBlurDrawable.getDefaultDrawable();
                if (defaultDrawable != null) {
                    defaultDrawable.setTint(overlayTint);
                }
                Drawable defaultDrawable2 = autoBlurDrawable.getDefaultDrawable();
                if (defaultDrawable2 != null) {
                    defaultDrawable2.setBounds(autoBlurDrawable.getBounds());
                }
                Drawable defaultDrawable3 = autoBlurDrawable.getDefaultDrawable();
                if (defaultDrawable3 != null) {
                    defaultDrawable3.draw(canvas);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$o_-_Z-4oa7no93D342QhkgCzScI, reason: not valid java name */
    public static Unit m10591$r8$lambda$o__Z4oa7no93D342QhkgCzScI(OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl, Canvas canvas) {
        ExpandableNotificationRow containingNotification;
        Drawable keyguardStackingBlurDrawableForOverlay;
        if (oplusNotificationChildrenContainerOverlayExImpl.shouldDrawStackMask() && (containingNotification = oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getContainingNotification()) != null && (keyguardStackingBlurDrawableForOverlay = containingNotification.mRowEx.getKeyguardStackingBlurDrawableForOverlay()) != null) {
            int keyguardStackingMaskCurrentAlpha = containingNotification.mRowEx.getKeyguardStackingMaskCurrentAlpha();
            GroupOverlayContainerView groupOverlayContainerView = oplusNotificationChildrenContainerOverlayExImpl.overlayContainer;
            if (groupOverlayContainerView == null) {
                return Unit.INSTANCE;
            }
            keyguardStackingBlurDrawableForOverlay.copyBounds(oplusNotificationChildrenContainerOverlayExImpl.stackMaskSavedBounds);
            GroupOverlayContainerView groupOverlayContainerView2 = oplusNotificationChildrenContainerOverlayExImpl.overlayContainer;
            int clipBottomAmount = groupOverlayContainerView2 != null ? groupOverlayContainerView2.getClipBottomAmount() : 0;
            int alpha = keyguardStackingBlurDrawableForOverlay.getAlpha();
            try {
                keyguardStackingBlurDrawableForOverlay.setBounds(0, 0, groupOverlayContainerView.getWidth(), groupOverlayContainerView.getHeight() - clipBottomAmount);
                keyguardStackingBlurDrawableForOverlay.setAlpha(keyguardStackingMaskCurrentAlpha);
                keyguardStackingBlurDrawableForOverlay.draw(canvas);
                keyguardStackingBlurDrawableForOverlay.setBounds(oplusNotificationChildrenContainerOverlayExImpl.stackMaskSavedBounds);
                keyguardStackingBlurDrawableForOverlay.setAlpha(alpha);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                keyguardStackingBlurDrawableForOverlay.setBounds(oplusNotificationChildrenContainerOverlayExImpl.stackMaskSavedBounds);
                keyguardStackingBlurDrawableForOverlay.setAlpha(alpha);
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    public OplusNotificationChildrenContainerOverlayExImpl(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, VisualStabilityCoordinator visualStabilityCoordinator, OplusPanoramicAodRepository oplusPanoramicAodRepository, Lazy lazy7, Lazy lazy8, Lazy lazy9, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, Lazy lazy10) {
        this.context = context;
        this.statusBarStateController = lazy;
        this.viewBlurManager = lazy2;
        this.materialColorManager = lazy3;
        this.nsslController = lazy4;
        this.nsslExt = lazy5;
        this.lockscreenShadeTransitionController = lazy6;
        this.visualStabilityCoordinator = visualStabilityCoordinator;
        this.oplusPanoramicAodRepository = oplusPanoramicAodRepository;
        this.panelAnimationEx = lazy7;
        this.oplusResetContextFontScaleAndDensity = lazy8;
        this.slidSwitchAnimation = lazy9;
        this.separateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        this.panelViewPagerController = lazy10;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.pendingRefreshRunnable = anonymousClass1;
        this.stackMaskSavedBounds = new Rect();
        this.normalColor = context.getColor(R.color.notification_material_background_color_compass);
        OplusNotificationChildrenContainerOverlayExImpl$groupExpandAnimListener$1 oplusNotificationChildrenContainerOverlayExImpl$groupExpandAnimListener$1 = new OplusNotificationChildrenContainerOverlayExImpl$groupExpandAnimListener$1();
        oplusNotificationChildrenContainerOverlayExImpl$groupExpandAnimListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.groupExpandAnimListener = oplusNotificationChildrenContainerOverlayExImpl$groupExpandAnimListener$1;
        OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda1 oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda1 = new OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda1(0);
        oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.materialColorChangeCallback$delegate = LazyKt__LazyJVMKt.lazy(oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda1);
    }

    public static final void access$addPreDrawListener(OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl, View view) {
        NotificationEntry entry;
        StatusBarNotification sbn;
        if (view == null || !view.isAttachedToWindow()) {
            return;
        }
        if (oplusNotificationChildrenContainerOverlayExImpl.preDrawListener == null) {
            OplusNotificationChildrenContainerOverlayExImpl$createPreDrawListener$1 oplusNotificationChildrenContainerOverlayExImpl$createPreDrawListener$1 = new OplusNotificationChildrenContainerOverlayExImpl$createPreDrawListener$1();
            oplusNotificationChildrenContainerOverlayExImpl$createPreDrawListener$1.this$0 = oplusNotificationChildrenContainerOverlayExImpl;
            VarHandle.storeStoreFence();
            oplusNotificationChildrenContainerOverlayExImpl.preDrawListener = oplusNotificationChildrenContainerOverlayExImpl$createPreDrawListener$1;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = oplusNotificationChildrenContainerOverlayExImpl.preDrawListener;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            ExpandableNotificationRow containingNotification = oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getContainingNotification();
            String key = (containingNotification == null || (entry = containingNotification.getEntry()) == null || (sbn = entry.getSbn()) == null) ? null : sbn.getKey();
            StringBuilder sb = new StringBuilder("addPreDrawListener=");
            sb.append(onPreDrawListener);
            sb.append(",viewTreeObserver=");
            sb.append(viewTreeObserver);
            sb.append(",key=");
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(key, "OplusNCCOverlayEx-->", "SystemUi--Notification", sb);
        }
        view.getViewTreeObserver().removeOnPreDrawListener(oplusNotificationChildrenContainerOverlayExImpl.preDrawListener);
        view.getViewTreeObserver().addOnPreDrawListener(oplusNotificationChildrenContainerOverlayExImpl.preDrawListener);
    }

    public static final void access$releaseRes(OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl) {
        NotificationEntry entry;
        StatusBarNotification sbn;
        NotificationEntry entry2;
        StatusBarNotification sbn2;
        GroupOverlayContainerView groupOverlayContainerView = oplusNotificationChildrenContainerOverlayExImpl.overlayContainer;
        if (groupOverlayContainerView != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                ExpandableNotificationRow containingNotification = oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getContainingNotification();
                String key = (containingNotification == null || (entry2 = containingNotification.getEntry()) == null || (sbn2 = entry2.getSbn()) == null) ? null : sbn2.getKey();
                Log.d("SystemUi--Notification", "OplusNCCOverlayEx-->".concat("release res for row " + key + ",viewTreeObserver=" + groupOverlayContainerView.getViewTreeObserver() + ",reason=view detach"));
            }
            ((ViewBlurManager) oplusNotificationChildrenContainerOverlayExImpl.viewBlurManager.get()).releaseBlurProxyForView(groupOverlayContainerView, true, "view detach");
            GroupOverlayContainerView groupOverlayContainerView2 = oplusNotificationChildrenContainerOverlayExImpl.overlayContainer;
            if (groupOverlayContainerView2 != null && groupOverlayContainerView2.isAttachedToWindow()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    ViewTreeObserver.OnPreDrawListener onPreDrawListener = oplusNotificationChildrenContainerOverlayExImpl.preDrawListener;
                    ViewTreeObserver viewTreeObserver = groupOverlayContainerView2.getViewTreeObserver();
                    ExpandableNotificationRow containingNotification2 = oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getContainingNotification();
                    String key2 = (containingNotification2 == null || (entry = containingNotification2.getEntry()) == null || (sbn = entry.getSbn()) == null) ? null : sbn.getKey();
                    StringBuilder sb = new StringBuilder("removePreDrawListener=");
                    sb.append(onPreDrawListener);
                    sb.append(",viewTreeObserver=");
                    sb.append(viewTreeObserver);
                    sb.append(",reason=view detach,key=");
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(key2, "OplusNCCOverlayEx-->", "SystemUi--Notification", sb);
                }
                if (oplusNotificationChildrenContainerOverlayExImpl.preDrawListener != null) {
                    groupOverlayContainerView2.getViewTreeObserver().removeOnPreDrawListener(oplusNotificationChildrenContainerOverlayExImpl.preDrawListener);
                    oplusNotificationChildrenContainerOverlayExImpl.preDrawListener = null;
                }
            }
            oplusNotificationChildrenContainerOverlayExImpl.clearViewCache();
            if (ScrimUtil.isLowGaussianLevel(groupOverlayContainerView.getContext(), false)) {
                ((MaterialColorManager) oplusNotificationChildrenContainerOverlayExImpl.materialColorManager.get()).removeMaterialColorCallback(oplusNotificationChildrenContainerOverlayExImpl.getMaterialColorChangeCallback());
            }
            oplusNotificationChildrenContainerOverlayExImpl.visualStabilityCoordinator.setGroupNeedsPrune(false);
            oplusNotificationChildrenContainerOverlayExImpl.cancelPendingOverlayRefresh();
        }
    }

    public static final void access$requestRebuildIfSingleChild(OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl) {
        if (oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getAttachedChildren().isEmpty() || oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getAttachedChildren().size() != 1) {
            oplusNotificationChildrenContainerOverlayExImpl.visualStabilityCoordinator.setGroupNeedsPrune(false);
            return;
        }
        NotificationChildrenContainer childrenContainer = oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = oplusNotificationChildrenContainerOverlayExImpl;
        VarHandle.storeStoreFence();
        childrenContainer.post(anonymousClass1);
    }

    public static final boolean access$shouldSkipCacheClearOnPositionChange(OplusNotificationChildrenContainerOverlayExImpl oplusNotificationChildrenContainerOverlayExImpl) {
        ExpandableNotificationRow containingNotification = oplusNotificationChildrenContainerOverlayExImpl.getChildrenContainer().getContainingNotification();
        if (containingNotification == null || !containingNotification.mIsSummaryWithChildren || oplusNotificationChildrenContainerOverlayExImpl.isUserLocked || oplusNotificationChildrenContainerOverlayExImpl.isGroupExpandAnimating || oplusNotificationChildrenContainerOverlayExImpl.hasPendingRefreshTask) {
            return false;
        }
        return ((NotificationStackScrollLayoutExtImpl) oplusNotificationChildrenContainerOverlayExImpl.nsslExt.get()).isPositionChangingView(containingNotification);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OplusNotificationChildrenContainerOverlayExImpl$materialColorChangeCallback$2$1 getMaterialColorChangeCallback() {
        return (OplusNotificationChildrenContainerOverlayExImpl$materialColorChangeCallback$2$1) this.materialColorChangeCallback$delegate.getValue();
    }

    private final NotificationMaterialColorEx getNotificationMaterialColorEx() {
        return (NotificationMaterialColorEx) this.notificationMaterialColorEx$delegate.getValue();
    }

    private final int getOverlayTint() {
        int currentMaterialColor = ((MaterialColorManager) this.materialColorManager.get()).getCurrentMaterialColor();
        if (!SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
            ScrimControllerEx.Companion.getClass();
            if (!ScrimControllerEx.isThirdTheme && (!ScrimUtil.isWallpaperBlurDisable() || !ScrimUtil.isLowGaussianLevel(this.context, false) || currentMaterialColor != 0)) {
                return currentMaterialColor;
            }
        }
        return this.normalColor;
    }

    private final void setExpansionFinishedState(NotificationGroupSplitEx.ExpansionFinishedState expansionFinishedState) {
        if (Intrinsics.areEqual(this.expansionFinishedState, expansionFinishedState)) {
            return;
        }
        this.expansionFinishedState = expansionFinishedState;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
            Log.d("SystemUi--Notification", "OplusNCCOverlayEx-->".concat("recordExpansionAnimState " + expansionFinishedState + ", key=" + (containingNotification != null ? containingNotification.getKey() : null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOverlayVisibility(String str) {
        int i = (this.isUserLocked || this.isGroupExpandAnimating) ? 0 : 4;
        GroupOverlayContainerView groupOverlayContainerView = this.overlayContainer;
        if (groupOverlayContainerView == null || groupOverlayContainerView.getVisibility() == i) {
            return;
        }
        groupOverlayContainerView.setVisibility(i);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "setOverlayVisibility to " + i + " for reason: " + str, null, 8);
    }

    private final void setupForceSetFinalValue(View view) {
        OplusPropertyData oplusPropertyData;
        OplusPhysicsProperty[] oplusPhysicsPropertyArr = needForceSetFinalAnimatableProperties;
        int length = oplusPhysicsPropertyArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Object tag = view.getTag(oplusPhysicsPropertyArr[i].getTag());
            oplusPropertyData = tag instanceof OplusPropertyData ? (OplusPropertyData) tag : null;
            if (oplusPropertyData != null) {
                oplusPropertyData.setForceSetFinalValue(true);
            }
            i++;
        }
        Object tag2 = view.getTag(OplusExpandableViewStateExImpl.Companion.getGROUP_EXPAND_CONTENT_ALPHA_PROPERTY().getAnimatorTag());
        oplusPropertyData = tag2 instanceof OplusPropertyData ? (OplusPropertyData) tag2 : null;
        if (oplusPropertyData != null) {
            oplusPropertyData.setForceSetFinalValue(true);
        }
    }

    public static void updateSingleLinePadding(HybridNotificationView hybridNotificationView, HybridNotificationView hybridNotificationView2, ExpandableNotificationRow expandableNotificationRow) {
        if (hybridNotificationView != null) {
            hybridNotificationView.setPaddingRelative(hybridNotificationView2.getPaddingStart(), hybridNotificationView2.getPaddingTop(), hybridNotificationView2.getPaddingEnd(), hybridNotificationView2.getPaddingBottom());
            if (hybridNotificationView2.getMeasuredWidth() > 0) {
                hybridNotificationView.measure(View.MeasureSpec.makeMeasureSpec(hybridNotificationView2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(hybridNotificationView2.getMeasuredHeight(), 1073741824));
                hybridNotificationView.requestLayout();
            }
            if (Build.isDebuggable() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                StringBuilder sb = new StringBuilder("OplusNCCOverlayEx-->");
                NotificationEntry entry = expandableNotificationRow.getEntry();
                String key = entry != null ? entry.getKey() : null;
                int paddingStart = hybridNotificationView.getPaddingStart();
                int paddingEnd = hybridNotificationView.getPaddingEnd();
                int width = hybridNotificationView2.getWidth();
                int width2 = hybridNotificationView.getWidth();
                TextView textView = hybridNotificationView2.getTextView();
                Integer numValueOf = textView != null ? Integer.valueOf(textView.getMeasuredWidth()) : null;
                TextView textView2 = hybridNotificationView2.getTextView();
                Integer numValueOf2 = textView2 != null ? Integer.valueOf(textView2.getMeasuredHeight()) : null;
                TextView textView3 = hybridNotificationView.getTextView();
                Integer numValueOf3 = textView3 != null ? Integer.valueOf(textView3.getMeasuredWidth()) : null;
                TextView textView4 = hybridNotificationView.getTextView();
                Integer numValueOf4 = textView4 != null ? Integer.valueOf(textView4.getMeasuredHeight()) : null;
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(paddingStart, "updateSingleLinePadding for child ", key, " paddingStart ", ", paddingEnd ");
                RectList$$ExternalSyntheticOutline0.m(paddingEnd, width, " originalSingleLineView width ", " mirrorSingleLine width ", sbM4621m);
                sbM4621m.append(width2);
                sbM4621m.append(" originalTextView width ");
                sbM4621m.append(numValueOf);
                sbM4621m.append(" +height ");
                sbM4621m.append(numValueOf2);
                sbM4621m.append(" mirrorTextView width ");
                sbM4621m.append(numValueOf3);
                sbM4621m.append(" height ");
                sbM4621m.append(numValueOf4);
                sbM4621m.append(" ");
                sb.append(sbM4621m.toString());
                Log.d("SystemUi--Notification", sb.toString());
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public void addHiddenOverlayExtButton(View view, int i) {
        GroupOverlayContainerView groupOverlayContainerView = this.overlayContainer;
        if (groupOverlayContainerView == null) {
            return;
        }
        View view2 = this.overlayExtButtonView;
        boolean z = view2 == view;
        this.overlayExtButtonView = view;
        this.overlayExtButtonLayoutHeight = i;
        view.setClickable(false);
        view.setFocusable(false);
        if (z) {
            if (this.isGroupExpandAnimating) {
                return;
            }
            view.setVisibility(4);
            this.overlayExtButtonVisibleHeight = 0;
            return;
        }
        if (view2 != null) {
            groupOverlayContainerView.removeView(view2);
        }
        this.overlayExtButtonVisibleHeight = 0;
        view.setVisibility(4);
        groupOverlayContainerView.addView(view, new ViewGroup.LayoutParams(-1, -2));
    }

    public final void applyOverlayStrokeBounds() {
        GroupOverlayContainerView groupOverlayContainerView = this.overlayContainer;
        if (groupOverlayContainerView == null) {
            return;
        }
        if (!hasExtButtonEntryForOverlay()) {
            groupOverlayContainerView.setLockedVisibleHeight(0);
        } else {
            if (groupOverlayContainerView.getWidth() <= 0 || this.overlayActualHeight <= 0) {
                return;
            }
            int iResolveOverlayStrokeHeight = resolveOverlayStrokeHeight(groupOverlayContainerView.getClipBottomAmount());
            groupOverlayContainerView.setLockedVisibleHeight(iResolveOverlayStrokeHeight);
            updateInnerShadowParamsForExtButton(groupOverlayContainerView, iResolveOverlayStrokeHeight);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public void attachOverlayExtButton(View view, int i, int i2) {
        NotificationEntry entry;
        StatusBarNotification sbn;
        this.overlayExtButtonView = view;
        this.overlayExtButtonLayoutHeight = i;
        if (i2 < 0) {
            i2 = 0;
        }
        this.overlayExtButtonVisibleHeight = i2;
        view.setClickable(false);
        view.setFocusable(false);
        view.setVisibility(0);
        applyOverlayStrokeBounds();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sb = new StringBuilder("OplusNCCOverlayEx-->");
            int i3 = this.overlayExtButtonLayoutHeight;
            int i4 = this.overlayExtButtonVisibleHeight;
            ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
            String key = (containingNotification == null || (entry = containingNotification.getEntry()) == null || (sbn = entry.getSbn()) == null) ? null : sbn.getKey();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("attachOverlayExtButton layoutHeight=", i3, i4, " visibleHeight=", "  key=");
            sbM.append(key);
            sb.append(sbM.toString());
            Log.d("SystemUi--Notification", sb.toString());
        }
    }

    public final void cancelPendingOverlayRefresh() {
        if (this.hasPendingRefreshTask) {
            this.hasPendingRefreshTask = false;
            getChildrenContainer().removeCallbacks(this.pendingRefreshRunnable);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusNCCOverlayEx-->cancelPendingOverlayRefresh");
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public void changeAodDrawable(Drawable drawable) {
        this.aodDrawable = drawable;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public void clearAndRefreshOverlayContent(String str) {
        clearViewCache();
        refreshOverlayContent(getChildrenContainer().getContainingNotification(), str);
    }

    public final void clearViewCache() {
        ViewParent parent;
        HybridNotificationView[] hybridNotificationViewArr = this.viewCache;
        int length = hybridNotificationViewArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            HybridNotificationView hybridNotificationView = hybridNotificationViewArr[i];
            int i3 = i2 + 1;
            if (hybridNotificationView != null && (parent = hybridNotificationView.getParent()) != null) {
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(hybridNotificationView);
                }
            }
            this.viewCache[i2] = null;
            i++;
            i2 = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, android.view.ViewTreeObserver$OnPreDrawListener, com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl$scheduleCollapsedFooterStrokeRecovery$1, java.lang.Object] */
    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public final void detachOverlayExtButton() {
        NotificationEntry entry;
        StatusBarNotification sbn;
        View view = this.overlayExtButtonView;
        if (view == null) {
            return;
        }
        String key = null;
        this.overlayExtButtonView = null;
        this.overlayExtButtonLayoutHeight = 0;
        this.overlayExtButtonVisibleHeight = 0;
        GroupOverlayContainerView groupOverlayContainerView = this.overlayContainer;
        if (groupOverlayContainerView != null) {
            groupOverlayContainerView.removeView(view);
        }
        getChildrenContainer().requestLayout();
        applyOverlayStrokeBounds();
        ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
        if (containingNotification != null && !containingNotification.mChildrenExpanded && !this.collapsedFooterStrokeRecoveryPending && getChildrenContainer().isAttachedToWindow()) {
            ViewTreeObserver viewTreeObserver = getChildrenContainer().getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                this.collapsedFooterStrokeRecoveryPending = true;
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ?? oplusNotificationChildrenContainerOverlayExImpl$scheduleCollapsedFooterStrokeRecovery$1 = new OplusNotificationChildrenContainerOverlayExImpl$scheduleCollapsedFooterStrokeRecovery$1();
                oplusNotificationChildrenContainerOverlayExImpl$scheduleCollapsedFooterStrokeRecovery$1.this$0 = this;
                oplusNotificationChildrenContainerOverlayExImpl$scheduleCollapsedFooterStrokeRecovery$1.$observer = viewTreeObserver;
                oplusNotificationChildrenContainerOverlayExImpl$scheduleCollapsedFooterStrokeRecovery$1.$listener = ref$ObjectRef;
                VarHandle.storeStoreFence();
                ref$ObjectRef.element = oplusNotificationChildrenContainerOverlayExImpl$scheduleCollapsedFooterStrokeRecovery$1;
                viewTreeObserver.addOnPreDrawListener(oplusNotificationChildrenContainerOverlayExImpl$scheduleCollapsedFooterStrokeRecovery$1);
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            ExpandableNotificationRow containingNotification2 = getChildrenContainer().getContainingNotification();
            if (containingNotification2 != null && (entry = containingNotification2.getEntry()) != null && (sbn = entry.getSbn()) != null) {
                key = sbn.getKey();
            }
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("detachOverlayExtButton key=", key, "OplusNCCOverlayEx-->", "SystemUi--Notification");
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public void finishRunningGroupExpansionAnimationsForPanelTransition(boolean z, ExpandableNotificationRow expandableNotificationRow) {
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        PanelAnimationEx.ExpandedFraction panelExpandFraction;
        if (z && expandableNotificationRow.mIsSummaryWithChildren && (oplusExpandableNotificationRowEx = expandableNotificationRow.mRowEx) != null && ((OplusExpandableNotificationRowExImpl) oplusExpandableNotificationRowEx).isChildrenExpandedAnimating()) {
            PanelAnimationEx panelAnimationEx = (PanelAnimationEx) this.panelAnimationEx.get();
            float rawFraction = (panelAnimationEx == null || (panelExpandFraction = panelAnimationEx.getPanelExpandFraction()) == null) ? 0.0f : panelExpandFraction.getRawFraction();
            if (rawFraction <= 0.0f || rawFraction >= 1.0f) {
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("finishRunningGroupExpansionAnimationsForPanelTransition key=", expandableNotificationRow.getKey(), "OplusNCCOverlayEx-->", "SystemUi--Notification");
            }
            List<ExpandableNotificationRow> attachedChildren = expandableNotificationRow.getAttachedChildren();
            if (attachedChildren != null) {
                for (ExpandableNotificationRow expandableNotificationRow2 : attachedChildren) {
                    expandableNotificationRow2.getClass();
                    setupForceSetFinalValue(expandableNotificationRow2);
                    expandableNotificationRow2.getViewState().cancelAnimations(expandableNotificationRow2);
                }
            }
            setupForceSetFinalValue(expandableNotificationRow);
            expandableNotificationRow.getViewState().cancelAnimations(expandableNotificationRow);
            expandableNotificationRow.applyViewState();
            expandableNotificationRow.onFinishedExpansionChange();
            NotificationStackScrollLayout view = ((NotificationStackScrollLayoutController) this.nsslController.get()).getView();
            if (view != null) {
                view.requestChildrenUpdate$1();
            }
        }
    }

    public final void flushBackground(View view, ExpandableNotificationRow expandableNotificationRow, String str) {
        Drawable drawableMutate;
        StatusBarNotification sbn;
        Drawable drawableNewDrawable;
        if (view != null) {
            ViewBlurProxy viewBlurProxyRequireBlurProxyForView = ((ViewBlurManager) this.viewBlurManager.get()).requireBlurProxyForView(view, ViewBlurManager.CardType.MENU);
            ((ViewBlurManager) this.viewBlurManager.get()).refreshBlurType(view);
            viewBlurProxyRequireBlurProxyForView.applyBlurConfig();
            NotificationBackgroundView notificationBackgroundView = expandableNotificationRow.mBackgroundNormal;
            String key = null;
            Drawable baseBackgroundLayer = notificationBackgroundView != null ? notificationBackgroundView.getBaseBackgroundLayer() : null;
            if (baseBackgroundLayer != null) {
                Drawable.ConstantState constantState = baseBackgroundLayer.getConstantState();
                if (constantState == null || (drawableNewDrawable = constantState.newDrawable(view.getContext().getResources())) == null || (drawableMutate = drawableNewDrawable.mutate()) == null) {
                    drawableMutate = baseBackgroundLayer.mutate();
                }
            } else {
                drawableMutate = null;
            }
            if (ScrimUtil.isLowGaussianLevel(view.getContext(), false) && drawableMutate != null) {
                drawableMutate.setTint(getOverlayTint());
            }
            view.setBackground(new AutoBlurDrawable(viewBlurProxyRequireBlurProxyForView, drawableMutate));
            view.invalidate();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                NotificationEntry entry = expandableNotificationRow.getEntry();
                if (entry != null && (sbn = entry.getSbn()) != null) {
                    key = sbn.getKey();
                }
                ViewBlurProxy.BlurType blurType = viewBlurProxyRequireBlurProxyForView.getBlurType();
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("flushBackground for row ", key, ", reason ", str, ", blur type ");
                sbM.append(blurType);
                sbM.append(",originDrawable=");
                sbM.append(baseBackgroundLayer);
                sbM.append(", defaultDrawable=");
                sbM.append(drawableMutate);
                Log.d("SystemUi--Notification", "OplusNCCOverlayEx-->".concat(sbM.toString()));
            }
        }
    }

    public final void flushSingleLineView(ExpandableNotificationRow expandableNotificationRow, ViewGroup viewGroup, int i) {
        NotificationEntry entry;
        StatusBarNotification sbn;
        NotificationContentView showingLayout;
        NotificationViewWrapper visibleWrapper;
        SingleLineViewModel singleLineViewModelInflateSingleLineViewModel;
        if (expandableNotificationRow.getSingleLineView() == null || (entry = expandableNotificationRow.getEntry()) == null || (sbn = entry.getSbn()) == null || (showingLayout = expandableNotificationRow.getShowingLayout()) == null || (visibleWrapper = showingLayout.getVisibleWrapper(0)) == null || visibleWrapper.mView == null) {
            return;
        }
        Context oplusContext = ((OplusResetContextFontScaleAndDensity) this.oplusResetContextFontScaleAndDensity.get()).getOplusContext(expandableNotificationRow.getContext());
        Notification notification = sbn.getNotification();
        if (notification == null) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "build singleLine viewModel, notification is null", null, 8);
            singleLineViewModelInflateSingleLineViewModel = null;
        } else {
            Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(oplusContext, notification);
            Notification.Style style = builderRecoverBuilder.getStyle();
            Notification.MessagingStyle messagingStyle = style instanceof Notification.MessagingStyle ? (Notification.MessagingStyle) style : null;
            Notification.MetricStyle style2 = builderRecoverBuilder.getStyle();
            singleLineViewModelInflateSingleLineViewModel = SingleLineViewInflater.inflateSingleLineViewModel(notification, messagingStyle, style2 instanceof Notification.MetricStyle ? style2 : null, builderRecoverBuilder, oplusContext, false, notification.extras.getCharSequence("android.summarization"));
        }
        if (singleLineViewModelInflateSingleLineViewModel == null) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "flush singleLine , viewModel is null", null, 8);
            return;
        }
        int i2 = i % 3;
        HybridNotificationView hybridNotificationView = this.viewCache[i2];
        if (hybridNotificationView != null) {
            SingleLineViewPayload payload = singleLineViewModelInflateSingleLineViewModel.getPayload();
            if (!(hybridNotificationView instanceof HybridMetricNotificationView ? payload instanceof SingleLineViewPayload.MetricPayload : hybridNotificationView instanceof HybridConversationNotificationView ? payload instanceof SingleLineViewPayload.ConversationData : payload instanceof SingleLineViewPayload.StandardPayload)) {
                ViewParent parent = hybridNotificationView.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(hybridNotificationView);
                }
                this.viewCache[i2] = null;
                hybridNotificationView = null;
            }
        }
        if (hybridNotificationView != null) {
            ViewParent parent2 = hybridNotificationView.getParent();
            ViewGroup viewGroup3 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(hybridNotificationView);
            }
            viewGroup.addView(hybridNotificationView);
        } else {
            View viewInflate = LayoutInflater.from(oplusContext).inflate(HybridNotificationView.getLayoutResource(singleLineViewModelInflateSingleLineViewModel.getPayload()), viewGroup, false);
            hybridNotificationView = viewInflate instanceof HybridNotificationView ? (HybridNotificationView) viewInflate : null;
            if (hybridNotificationView == null) {
                LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "HybridNotificationView inflate error actual type=null", null, 8);
                hybridNotificationView = null;
            } else {
                viewGroup.addView(hybridNotificationView);
                this.viewCache[i2] = hybridNotificationView;
            }
        }
        if (hybridNotificationView == null) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, "flush singleLine , mirror view is null", null, 8);
        } else {
            SingleLineViewBinder.bind(singleLineViewModelInflateSingleLineViewModel, hybridNotificationView);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public View getOverlay() {
        return this.overlayContainer;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public PlatformBlurDrawable getOverlayBlurDrawable() {
        GroupOverlayContainerView groupOverlayContainerView = this.overlayContainer;
        if (groupOverlayContainerView != null) {
            ViewBlurProxy viewBlurProxyRequireBlurProxyForView = ((ViewBlurManager) this.viewBlurManager.get()).requireBlurProxyForView(groupOverlayContainerView, ViewBlurManager.CardType.MENU);
            ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
            Drawable blurDrawable = viewBlurProxyRequireBlurProxyForView.getBlurDrawable(null);
            if (blurDrawable instanceof PlatformBlurDrawable) {
                return (PlatformBlurDrawable) blurDrawable;
            }
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public View getOverlayExtButtonView() {
        return this.overlayExtButtonView;
    }

    public final boolean hasExtButtonEntryForOverlay() {
        NotificationEntry entry;
        ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
        OplusNotificationEntryEx ex = (containingNotification == null || (entry = containingNotification.getEntry()) == null) ? null : entry.getEx();
        OplusNotificationEntryExImpl oplusNotificationEntryExImpl = ex instanceof OplusNotificationEntryExImpl ? (OplusNotificationEntryExImpl) ex : null;
        return (oplusNotificationEntryExImpl != null ? oplusNotificationEntryExImpl.getNotificationExtButtonEntry() : null) != null;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public final void hideOverlayExtButton() {
        View view = this.overlayExtButtonView;
        if (view == null) {
            return;
        }
        view.setVisibility(4);
        this.overlayExtButtonVisibleHeight = 0;
        applyOverlayStrokeBounds();
        GroupOverlayContainerView groupOverlayContainerView = this.overlayContainer;
        if (groupOverlayContainerView != null) {
            groupOverlayContainerView.invalidateOutline();
        }
        GroupOverlayContainerView groupOverlayContainerView2 = this.overlayContainer;
        if (groupOverlayContainerView2 != null) {
            groupOverlayContainerView2.invalidate();
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public void initDimens(Resources resources) {
        this.expandGroupHeaderTranslationWhenCollapsed = resources.getDimensionPixelOffset(R.dimen.notification_group_expand_header_margin_top_when_collapsed);
        this.maxCornerRadius = resources.getDimensionPixelSize(R.dimen.notification_corner_radius);
        this.groupCollapsedTopPadding = resources.getDimensionPixelOffset(R.dimen.notification_group_collapsed_top_padding);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public final void layoutGroupOverlay() {
        int iResolveSteadyExtButtonExtraForOverlay;
        GroupOverlayContainerView groupOverlayContainerView = this.overlayContainer;
        if (groupOverlayContainerView != null) {
            int groupTopPaddingWhenCollapsed = getChildrenContainer().mExt.getGroupTopPaddingWhenCollapsed(this.groupCollapsedTopPadding, getChildrenContainer().getAttachedChildren().size() == 1, getChildrenContainer());
            int i = this.cachedFirstChildHeight;
            int collapsedHeight = getChildrenContainer().getCollapsedHeight();
            View view = this.overlayExtButtonView;
            if (view != null) {
                iResolveSteadyExtButtonExtraForOverlay = this.overlayExtButtonLayoutHeight;
                if (iResolveSteadyExtButtonExtraForOverlay < 0) {
                    iResolveSteadyExtButtonExtraForOverlay = 0;
                }
            } else {
                iResolveSteadyExtButtonExtraForOverlay = resolveSteadyExtButtonExtraForOverlay();
            }
            int iMax = Math.max(collapsedHeight + iResolveSteadyExtButtonExtraForOverlay, i);
            if (Build.isDebuggable() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("layoutGroupOverlay collapsedTopMargin ", groupTopPaddingWhenCollapsed, groupOverlayContainerView.getMeasuredHeight(), " measuredHeight ", " expectedHeightWithExtButton ");
                RectList$$ExternalSyntheticOutline0.m(iMax, iResolveSteadyExtButtonExtraForOverlay, " extButtonExtra ", " collapsedHeight ", sbM);
                Log.d("SystemUi--Notification", NotificationPanelViewController$$ExternalSyntheticOutline0.m(collapsedHeight, i, " firstChildHeight ", "OplusNCCOverlayEx-->", sbM));
            }
            if (groupOverlayContainerView.getMeasuredHeight() != iMax) {
                StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("layoutGroupOverlay: height mismatch, remeasuring. measuredHeight=", groupOverlayContainerView.getMeasuredHeight(), iMax, ", expectedHeightWithExtButton=", " extButtonExtra=");
                RectList$$ExternalSyntheticOutline0.m(iResolveSteadyExtButtonExtraForOverlay, collapsedHeight, "  collapsedHeight=", ", firstChildHeight=", sbM2);
                sbM2.append(i);
                LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, sbM2.toString(), null, 8);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3);
                anonymousClass1.this$0 = groupOverlayContainerView;
                VarHandle.storeStoreFence();
                groupOverlayContainerView.post(anonymousClass1);
            }
            groupOverlayContainerView.layout(0, 0, groupOverlayContainerView.getMeasuredWidth(), iMax);
            int i2 = 0;
            int measuredHeight = 0;
            for (View view2 : ViewGroupKt.getChildren(groupOverlayContainerView)) {
                if (view2 != view) {
                    int i3 = i2 == 0 ? measuredHeight + groupTopPaddingWhenCollapsed : measuredHeight + getChildrenContainer().mChildPadding;
                    view2.layout(0, i3, groupOverlayContainerView.getMeasuredWidth(), view2.getMeasuredHeight() + i3);
                    measuredHeight = i3 + view2.getMeasuredHeight();
                    i2++;
                }
            }
            if (view != null) {
                int i4 = this.overlayActualHeight;
                int i5 = this.overlayExtButtonLayoutHeight;
                if (i5 < 0) {
                    i5 = 0;
                }
                view.layout(0, i4, groupOverlayContainerView.getMeasuredWidth(), i5 + i4);
            }
            applyOverlayStrokeBounds();
            groupOverlayContainerView.invalidateOutline();
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public final void measureGroupOverlay(int i, int i2) {
        int iResolveSteadyExtButtonExtraForOverlay;
        List listEmptyList;
        Object objM10817constructorimpl;
        NotificationEntry entry;
        StatusBarNotification sbn;
        NotificationEntry entry2;
        StatusBarNotification sbn2;
        Sequence children;
        Sequence sequenceFilter;
        NotificationEntry entry3;
        StatusBarNotification sbn3;
        ExpandableNotificationRow expandableNotificationRow;
        GroupOverlayContainerView groupOverlayContainerView = this.overlayContainer;
        if (groupOverlayContainerView != null) {
            this.overlayActualHeight = i2;
            if (this.overlayExtButtonView != null) {
                iResolveSteadyExtButtonExtraForOverlay = this.overlayExtButtonLayoutHeight;
                if (iResolveSteadyExtButtonExtraForOverlay < 0) {
                    iResolveSteadyExtButtonExtraForOverlay = 0;
                }
            } else {
                iResolveSteadyExtButtonExtraForOverlay = resolveSteadyExtButtonExtraForOverlay();
            }
            int i3 = i2 + iResolveSteadyExtButtonExtraForOverlay;
            List<ExpandableNotificationRow> attachedChildren = getChildrenContainer().getAttachedChildren();
            attachedChildren.getClass();
            int expandHeight = (attachedChildren.isEmpty() || (expandableNotificationRow = (ExpandableNotificationRow) CollectionsKt___CollectionsKt.firstOrNull((List) attachedChildren)) == null) ? 0 : expandableNotificationRow.getShowingLayout().getExpandHeight();
            this.cachedFirstChildHeight = expandHeight;
            int iMax = Math.max(i3, expandHeight);
            if (iMax > i3) {
                this.baseClipBottom = (iMax - i2) - iResolveSteadyExtButtonExtraForOverlay;
            } else {
                this.baseClipBottom = 0;
            }
            if (Build.isDebuggable() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                int i4 = this.overlayExtButtonLayoutHeight;
                int i5 = this.baseClipBottom;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("measureGroupOverlay width ", i, i2, ", height ", ", targetHeight ");
                RectList$$ExternalSyntheticOutline0.m(iMax, iResolveSteadyExtButtonExtraForOverlay, ", extButtonExtra ", " overlayExtButtonLayoutHeight ", sbM);
                Log.d("SystemUi--Notification", NotificationPanelViewController$$ExternalSyntheticOutline0.m(i4, i5, " baseClipBottom ", "OplusNCCOverlayEx-->", sbM));
            }
            groupOverlayContainerView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(iMax, 1073741824));
            ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
            List<ExpandableNotificationRow> attachedChildren2 = getChildrenContainer().getAttachedChildren();
            if (attachedChildren2.isEmpty()) {
                LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, FileProvider$$ExternalSyntheticOutline0.m("updatePadding: no attached children in row ", (containingNotification == null || (entry3 = containingNotification.getEntry()) == null || (sbn3 = entry3.getSbn()) == null) ? null : sbn3.getKey()), null, 8);
                return;
            }
            int iMin = Math.min(attachedChildren2.size(), getChildrenContainer().getMaxAllowedVisibleChildren(true));
            GroupOverlayContainerView groupOverlayContainerView2 = this.overlayContainer;
            if (groupOverlayContainerView2 == null || (children = ViewGroupKt.getChildren(groupOverlayContainerView2)) == null || (sequenceFilter = SequencesKt___SequencesKt.filter(children, OplusNotificationChildrenContainerOverlayExImpl$updateOverlayPadding$$inlined$filterIsInstance$1.INSTANCE)) == null || (listEmptyList = SequencesKt___SequencesKt.toList(sequenceFilter)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (listEmptyList.isEmpty()) {
                if (this.overlayContainer != null && !this.hasSelfHealedEmptyOverlay) {
                    this.hasSelfHealedEmptyOverlay = true;
                    LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, FileProvider$$ExternalSyntheticOutline0.m("selfHealEmptyOverlay: schedule refresh, row ", (containingNotification == null || (entry2 = containingNotification.getEntry()) == null || (sbn2 = entry2.getSbn()) == null) ? null : sbn2.getKey()), null, 8);
                    scheduleOverlayRefresh("selfHeal-empty-overlay");
                }
                LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, FileProvider$$ExternalSyntheticOutline0.m("updatePadding: no mirror single view in row ", (containingNotification == null || (entry = containingNotification.getEntry()) == null || (sbn = entry.getSbn()) == null) ? null : sbn.getKey()), null, 8);
                return;
            }
            for (int i6 = 0; i6 < iMin; i6++) {
                try {
                    ExpandableNotificationRow expandableNotificationRow2 = attachedChildren2.get(i6);
                    HybridNotificationView singleLineView = expandableNotificationRow2.getSingleLineView();
                    if (singleLineView != null) {
                        updateSingleLinePadding((HybridNotificationView) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, i6), singleLineView, expandableNotificationRow2);
                    }
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, FileProvider$$ExternalSyntheticOutline0.m("updatePadding got error ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
            }
        }
    }

    public final void onAttachedChildrenCountChanged(int i, String str) {
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        StatusBarNotification sbn;
        NotificationEntry entry;
        StatusBarNotification sbn2;
        int i2 = 0;
        if (Build.isDebuggable() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sb = new StringBuilder("OplusNCCOverlayEx-->");
            ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
            Boolean boolValueOf = containingNotification != null ? Boolean.valueOf(containingNotification.isAttachedToWindow()) : null;
            GroupOverlayContainerView groupOverlayContainerView = this.overlayContainer;
            String name = groupOverlayContainerView != null ? DebugToolKt.getName(groupOverlayContainerView, false) : null;
            ExpandableNotificationRow containingNotification2 = getChildrenContainer().getContainingNotification();
            String key = (containingNotification2 == null || (entry = containingNotification2.getEntry()) == null || (sbn2 = entry.getSbn()) == null) ? null : sbn2.getKey();
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "onAttachedChildrenCountChanged: ", " from:", str, ",attach state=");
            sbM.append(boolValueOf);
            sbM.append(",overlayContainer=");
            sbM.append(name);
            sbM.append(",key=");
            sbM.append(key);
            sb.append(sbM.toString());
            Log.d("SystemUi--Notification", sb.toString());
        }
        ExpandableNotificationRow containingNotification3 = getChildrenContainer().getContainingNotification();
        if (containingNotification3 != null) {
            int i3 = 1;
            if (containingNotification3.isAttachedToWindow()) {
                ExpandableNotificationRow containingNotification4 = getChildrenContainer().getContainingNotification();
                if (containingNotification4 != null && containingNotification4.mIsSummaryWithChildren && this.overlayContainer == null) {
                    GroupOverlayContainerView groupOverlayContainerView2 = new GroupOverlayContainerView(((OplusResetContextFontScaleAndDensity) this.oplusResetContextFontScaleAndDensity.get()).getOplusContext(containingNotification4.getContext()));
                    groupOverlayContainerView2.setId(View.generateViewId());
                    groupOverlayContainerView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    groupOverlayContainerView2.setClickable(false);
                    groupOverlayContainerView2.setFocusable(false);
                    groupOverlayContainerView2.setTopCornerRadius(this.maxCornerRadius);
                    groupOverlayContainerView2.setBottomCornerRadius(this.maxCornerRadius);
                    OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda1 oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda1 = new OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda1(i3);
                    oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda1.f$0 = this;
                    VarHandle.storeStoreFence();
                    groupOverlayContainerView2.setStrokeBoundsApplier(oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda1);
                    this.overlayContainer = groupOverlayContainerView2;
                    OplusNotificationChildrenContainerOverlayExImpl$createOverlayContainer$2$1 oplusNotificationChildrenContainerOverlayExImpl$createOverlayContainer$2$1 = new OplusNotificationChildrenContainerOverlayExImpl$createOverlayContainer$2$1();
                    oplusNotificationChildrenContainerOverlayExImpl$createOverlayContainer$2$1.this$0 = this;
                    oplusNotificationChildrenContainerOverlayExImpl$createOverlayContainer$2$1.$this_apply = groupOverlayContainerView2;
                    VarHandle.storeStoreFence();
                    groupOverlayContainerView2.addOnAttachStateChangeListener(oplusNotificationChildrenContainerOverlayExImpl$createOverlayContainer$2$1);
                    getChildrenContainer().addView(groupOverlayContainerView2);
                    groupOverlayContainerView2.setAlpha(1.0f);
                    setOverlayVisibility("init");
                    NotificationEntry entry2 = containingNotification4.getEntry();
                    String key2 = (entry2 == null || (sbn = entry2.getSbn()) == null) ? null : sbn.getKey();
                    GroupOverlayContainerView groupOverlayContainerView3 = this.overlayContainer;
                    Float fValueOf = groupOverlayContainerView3 != null ? Float.valueOf(groupOverlayContainerView3.getTopCornerRadius()) : null;
                    GroupOverlayContainerView groupOverlayContainerView4 = this.overlayContainer;
                    LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "createOverlayContainer finish for row: " + key2 + ", radius " + fValueOf + "-" + (groupOverlayContainerView4 != null ? Float.valueOf(groupOverlayContainerView4.getBottomCornerRadius()) : null), null, 8);
                    GroupOverlayContainerView groupOverlayContainerView5 = this.overlayContainer;
                    if (groupOverlayContainerView5 != null) {
                        OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda3 oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda3 = new OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda3(i2);
                        oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda3.f$0 = this;
                        VarHandle.storeStoreFence();
                        groupOverlayContainerView5.setOverlayMaskDrawer(oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda3);
                    }
                    GroupOverlayContainerView groupOverlayContainerView6 = this.overlayContainer;
                    if (groupOverlayContainerView6 != null) {
                        OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda3 oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda32 = new OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda3(i3);
                        oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda32.f$0 = this;
                        VarHandle.storeStoreFence();
                        groupOverlayContainerView6.setStackMaskDrawer(oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda32);
                    }
                    GroupOverlayContainerView groupOverlayContainerView7 = this.overlayContainer;
                    if (groupOverlayContainerView7 != null) {
                        OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda3 oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda33 = new OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda3(2);
                        oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda33.f$0 = this;
                        VarHandle.storeStoreFence();
                        groupOverlayContainerView7.setAodMaskDrawer(oplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda33);
                    }
                    ExpandableNotificationRow containingNotification5 = getChildrenContainer().getContainingNotification();
                    if (containingNotification5 != null && (oplusExpandableNotificationRowEx = containingNotification5.mRowEx) != null) {
                        oplusExpandableNotificationRowEx.addGroupExpandAnimationListener(this.groupExpandAnimListener);
                    }
                }
                scheduleOverlayRefresh(str);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public final void onChildAdd() {
        onAttachedChildrenCountChanged(getChildrenContainer().getAttachedChildren().size(), "onChildAdd");
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public final void onChildRemove() {
        onAttachedChildrenCountChanged(getChildrenContainer().getAttachedChildren().size(), "onChildRemove");
        ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
        if (containingNotification == null || !containingNotification.isAttachedToWindow()) {
            return;
        }
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = (NotificationStackScrollLayoutController) this.nsslController.get();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        notificationStackScrollLayoutController.runAfterAnimationFinished$1(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public final void onChildUpdated() {
        onAttachedChildrenCountChanged(getChildrenContainer().getAttachedChildren().size(), "onChildUpdated");
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public final void onChildrenExpanded() {
        setExpansionFinishedState(null);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public final void onDensityOrFontScaleChanged() {
        initDimens(this.context.getResources());
        clearAndRefreshOverlayContent("density or font scale change");
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public void onFinishedExpansionChange(Runnable runnable) {
        List<ExpandableNotificationRow> attachedChildren;
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        ExpandableNotificationRow expandableNotificationRow;
        NotificationGroupSplitEx.ExpansionFinishedState expansionFinishedState = this.expansionFinishedState;
        if (expansionFinishedState != null) {
            boolean z = getChildrenContainer().getContainingNotification().mChildrenExpanded;
            if (expansionFinishedState.getHasGroupExpansionAnim() && expansionFinishedState.getExpectedFinishExpansionState() != z) {
                LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("onFinishedExpansion expectExpansionState not match, ignore. current ", " != ", z, expansionFinishedState.getExpectedFinishExpansionState()), null, 8);
                setExpansionFinishedState(null);
                NotificationStackScrollLayout view = ((NotificationStackScrollLayoutController) this.nsslController.get()).getView();
                OplusNotificationChildrenContainerOverlayExImpl$onFinishedExpansionChange$1$1 oplusNotificationChildrenContainerOverlayExImpl$onFinishedExpansionChange$1$1 = new OplusNotificationChildrenContainerOverlayExImpl$onFinishedExpansionChange$1$1();
                oplusNotificationChildrenContainerOverlayExImpl$onFinishedExpansionChange$1$1.this$0 = this;
                oplusNotificationChildrenContainerOverlayExImpl$onFinishedExpansionChange$1$1.$finishRunner = runnable;
                VarHandle.storeStoreFence();
                view.runAfterAnimationFinished$1(oplusNotificationChildrenContainerOverlayExImpl$onFinishedExpansionChange$1$1);
                return;
            }
        }
        runnable.run();
        setExpansionFinishedState(null);
        if (!getChildrenContainer().getContainingNotification().mChildrenExpanded) {
            List<ExpandableNotificationRow> attachedChildren2 = getChildrenContainer().getAttachedChildren();
            if (attachedChildren2 != null) {
                for (ExpandableNotificationRow expandableNotificationRow2 : attachedChildren2) {
                    expandableNotificationRow2.resetUserExpansion();
                    expandableNotificationRow2.reset();
                }
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusNCCOverlayEx-->".concat("resetAllUserOperationState for reason onFinishedExpansion"));
            }
        }
        ViewGroup viewGroup = this.iconContainer;
        if (viewGroup != null) {
            viewGroup.setTranslationY(0.0f);
        }
        NotificationStackScrollLayout view2 = ((NotificationStackScrollLayoutController) this.nsslController.get()).getView();
        if (view2 != null) {
            view2.requestChildrenUpdate$1();
        }
        if (((OplusPanoramicAodCoreStartable) this.oplusPanoramicAodRepository).isPanoramicAod) {
            Choreographer choreographer = Choreographer.getInstance();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            choreographer.postFrameCallback(anonymousClass2);
        } else if (this.overlayContainer != null) {
            setOverlayVisibility("onFinishedExpansion");
        }
        ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
        if (containingNotification == null || containingNotification.mChildrenExpanded || (attachedChildren = getChildrenContainer().getAttachedChildren()) == null) {
            return;
        }
        for (ExpandableNotificationRow expandableNotificationRow3 : attachedChildren) {
            if (expandableNotificationRow3 != null && (oplusExpandableNotificationRowEx = expandableNotificationRow3.mRowEx) != null && (expandableNotificationRow = (ExpandableNotificationRow) ((OplusExpandableNotificationRowExImpl) oplusExpandableNotificationRowEx).getView()) != null) {
                NotificationMenuRowPlugin provider = expandableNotificationRow.getProvider();
                if (provider != null && provider.isMenuVisible()) {
                    LogUtil.w$default(LogUtil.TAG_NOTIFICATION, "OplusExpandableNotificationRowExImpl", "resetCollapsedChildSwipeState: the menu of " + expandableNotificationRow.getKey() + " is visible, translation: " + expandableNotificationRow.getTranslation() + ", reset it", null, 8);
                    NotificationMenuRowPlugin provider2 = expandableNotificationRow.getProvider();
                    if (provider2 != null) {
                        provider2.resetMenu();
                    }
                }
                if (expandableNotificationRow.getTranslation() != 0.0f) {
                    LogUtil.w$default(LogUtil.TAG_NOTIFICATION, "OplusExpandableNotificationRowExImpl", "resetCollapsedChildSwipeState: translation of " + expandableNotificationRow.getKey() + " is " + expandableNotificationRow.getTranslation() + ", set to 0f", null, 8);
                    expandableNotificationRow.setTranslation(0.0f);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public final void onGroupExpandChanged(boolean z) {
        if (z) {
            if (((Boolean) this.separateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue() && !this.isProgressiveContainerRegistered) {
                OplusSlidSwitchAnimation.HorizontalTranslationValue horizontalTranslationValue = ((OplusSlidSwitchAnimation) this.slidSwitchAnimation.get()).getHorizontalTranslationValue();
                NotificationChildrenContainer childrenContainer = getChildrenContainer();
                ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
                if (containingNotification == null) {
                    return;
                }
                NotificationHeaderView notificationHeaderView = getChildrenContainer().mGroupHeader;
                this.savedClipChildren = Boolean.valueOf(childrenContainer.getClipChildren());
                this.savedClipToPadding = Boolean.valueOf(childrenContainer.getClipToPadding());
                childrenContainer.setClipChildren(false);
                childrenContainer.setClipToPadding(false);
                horizontalTranslationValue.registerContainer(childrenContainer, containingNotification);
                horizontalTranslationValue.register((View) notificationHeaderView);
                this.isProgressiveContainerRegistered = true;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("registerProgressiveContainer reason=onChildrenExpanded, key=", containingNotification.getKey(), "OplusNCCOverlayEx-->", "SystemUi--Notification");
                    return;
                }
                return;
            }
            return;
        }
        if (this.isProgressiveContainerRegistered) {
            NotificationChildrenContainer childrenContainer2 = getChildrenContainer();
            View view = getChildrenContainer().mGroupHeader;
            ((OplusSlidSwitchAnimation) this.slidSwitchAnimation.get()).getHorizontalTranslationValue().unRegisterContainer(childrenContainer2);
            ((OplusSlidSwitchAnimation) this.slidSwitchAnimation.get()).getHorizontalTranslationValue().unRegister(view);
            NotificationHeaderView notificationHeaderView2 = getChildrenContainer().mGroupHeader;
            if (notificationHeaderView2 != null) {
                if (notificationHeaderView2.getTranslationX() == 0.0f) {
                    notificationHeaderView2 = null;
                }
                if (notificationHeaderView2 != null) {
                    notificationHeaderView2.setTranslationX(0.0f);
                }
            }
            List<ExpandableNotificationRow> attachedChildren = getChildrenContainer().getAttachedChildren();
            if (attachedChildren != null) {
                for (ExpandableNotificationRow expandableNotificationRow : attachedChildren) {
                    if (expandableNotificationRow.getTranslationX() != 0.0f) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            Log.d("SystemUi--Notification", "OplusNCCOverlayEx-->".concat("resetGroupHorizontalTranslation reason=onChildrenExpanded key=" + expandableNotificationRow.getKey() + " translationX=" + expandableNotificationRow.getTranslationX()));
                        }
                        expandableNotificationRow.setTranslationX(0.0f);
                    }
                    OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = expandableNotificationRow.mRowEx;
                    if (oplusExpandableNotificationRowEx != null) {
                        oplusExpandableNotificationRowEx.resetXTranslation(expandableNotificationRow);
                    }
                }
            }
            Boolean bool = this.savedClipChildren;
            if (bool != null) {
                childrenContainer2.setClipChildren(bool.booleanValue());
            }
            Boolean bool2 = this.savedClipToPadding;
            if (bool2 != null) {
                childrenContainer2.setClipToPadding(bool2.booleanValue());
            }
            this.savedClipChildren = null;
            this.savedClipToPadding = null;
            this.isProgressiveContainerRegistered = false;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                ExpandableNotificationRow containingNotification2 = getChildrenContainer().getContainingNotification();
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("unregisterProgressiveContainer reason=onChildrenExpanded, key=", containingNotification2 != null ? containingNotification2.getKey() : null, "OplusNCCOverlayEx-->", "SystemUi--Notification");
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public final void onGroupExpansionProgressChange(float f) {
        float fFloatValue;
        if (this.overlayExtButtonView != null) {
            float fCoerceIn = 1.0f - RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
            int i = (int) (this.overlayExtButtonLayoutHeight * fCoerceIn);
            if (i < 0) {
                i = 0;
            }
            if (i < 0) {
                i = 0;
            }
            if (this.overlayExtButtonView != null && this.overlayExtButtonVisibleHeight != i) {
                this.overlayExtButtonVisibleHeight = i;
                ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
                View view = this.overlayExtButtonView;
                NotificationExtButtonView notificationExtButtonView = view instanceof NotificationExtButtonView ? (NotificationExtButtonView) view : null;
                if (containingNotification != null && notificationExtButtonView != null) {
                    float bottomCornerRadius = containingNotification.getBottomCornerRadius();
                    Float fValueOf = Float.valueOf(bottomCornerRadius);
                    if (bottomCornerRadius <= 0.0f) {
                        fValueOf = null;
                    }
                    if (fValueOf != null) {
                        fFloatValue = fValueOf.floatValue();
                    } else {
                        float maxRadius = containingNotification.getMaxRadius();
                        Float fValueOf2 = maxRadius > 0.0f ? Float.valueOf(maxRadius) : null;
                        fFloatValue = fValueOf2 != null ? fValueOf2.floatValue() : 0.0f;
                    }
                    notificationExtButtonView.updateSwipeGeometry(0.0f, fFloatValue);
                }
                applyOverlayStrokeBounds();
                GroupOverlayContainerView groupOverlayContainerView = this.overlayContainer;
                if (groupOverlayContainerView != null) {
                    groupOverlayContainerView.invalidateOutline();
                }
                GroupOverlayContainerView groupOverlayContainerView2 = this.overlayContainer;
                if (groupOverlayContainerView2 != null) {
                    groupOverlayContainerView2.invalidate();
                }
            }
            View view2 = this.overlayExtButtonView;
            if (view2 != null) {
                view2.setAlpha(fCoerceIn);
            }
        }
        ViewGroup viewGroup = this.expandGroupHeader;
        if (viewGroup != null) {
            viewGroup.setTranslationY(((0 - r4) * f) + this.expandGroupHeaderTranslationWhenCollapsed);
        }
        GroupExpansionAnimParams groupExpansionAnimParams = GroupExpansionAnimParams.INSTANCE;
        boolean z = getChildrenContainer().mChildrenExpanded;
        groupExpansionAnimParams.getClass();
        float splitPoint = GroupExpansionAnimParams.getSplitPoint(z);
        if (f <= splitPoint) {
            updateOverlayClipping((MathUtils.constrain(f, 0.0f, splitPoint) - 0.0f) / (splitPoint - 0.0f));
            onGroupOverlayAlphaChange(1.0f);
        } else {
            updateOverlayClipping(1.0f);
            onGroupOverlayAlphaChange(1.0f - ((MathUtils.constrain(f, splitPoint, 1.0f) - splitPoint) / (1.0f - splitPoint)));
        }
    }

    public final void onGroupOverlayAlphaChange(float f) {
        if (f != 0.0f && f != 1.0f) {
            this.lastLoggedGroupOverlayAlpha = null;
        } else if (!Intrinsics.areEqual(this.lastLoggedGroupOverlayAlpha, f)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
                Log.d("SystemUi--Notification", "OplusNCCOverlayEx-->".concat("onGroupOverlayAlphaChange alpha " + f + ",key=" + (containingNotification != null ? containingNotification.getKey() : null)));
            }
            this.lastLoggedGroupOverlayAlpha = Float.valueOf(f);
        }
        GroupOverlayContainerView groupOverlayContainerView = this.overlayContainer;
        if (groupOverlayContainerView != null) {
            groupOverlayContainerView.setAlpha(f);
        }
        ViewGroup viewGroup = this.opusCollapsedGroupHeader;
        if (viewGroup != null) {
            viewGroup.setAlpha(f);
            if (f == 1.0f || f == 0.0f) {
                getChildrenContainer().setCollapsedHeaderVisibleAmount(f);
            }
            int i = f > 0.1f ? 0 : 4;
            if (viewGroup.getVisibility() != i) {
                viewGroup.setVisibility(i);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public void onOplusNotificationHeaderCreated(NotificationHeaderView notificationHeaderView, ViewGroup viewGroup) {
        this.opusCollapsedGroupHeader = notificationHeaderView;
        this.expandGroupHeader = viewGroup;
        this.iconContainer = notificationHeaderView != null ? (ViewGroup) notificationHeaderView.findViewById(R.id.icon_container) : null;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public final void onUiModeChanged() {
        this.context.getResources().getConfiguration().isNightModeActive();
        this.normalColor = this.context.getResources().getColor(R.color.notification_material_background_color_compass);
        flushBackground(this.overlayContainer, getChildrenContainer().getContainingNotification(), "uiMode change");
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public void recordExpansionAnimState(NotificationGroupSplitEx.ExpansionFinishedState expansionFinishedState) {
        setExpansionFinishedState(expansionFinishedState);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refreshOverlayContent(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl.refreshOverlayContent(com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int resolveOverlayStrokeHeight(int r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 >= 0) goto L4
            r5 = r0
        L4:
            int r1 = r4.baseClipBottom
            if (r1 >= 0) goto L9
            r1 = r0
        L9:
            int r5 = r5 - r1
            if (r5 >= 0) goto Ld
            r5 = r0
        Ld:
            int r1 = r4.overlayActualHeight
            int r1 = r1 - r5
            if (r1 >= 0) goto L13
            r1 = r0
        L13:
            android.view.View r5 = r4.overlayExtButtonView
            if (r5 == 0) goto L23
            int r5 = r4.overlayExtButtonVisibleHeight
            int r2 = r4.overlayExtButtonLayoutHeight
            if (r2 >= 0) goto L1e
            r2 = r0
        L1e:
            int r5 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r5, r0, r2)
            goto L27
        L23:
            int r5 = r4.resolveSteadyExtButtonExtraForOverlay()
        L27:
            int r1 = r1 + r5
            com.oplus.systemui.statusbar.notification.view.GroupOverlayContainerView r5 = r4.overlayContainer
            r2 = 0
            if (r5 == 0) goto L42
            int r5 = r5.getHeight()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r3 = r5.intValue()
            if (r3 <= 0) goto L3c
            goto L3d
        L3c:
            r5 = r2
        L3d:
            if (r5 != 0) goto L40
            goto L42
        L40:
            r2 = r5
            goto L55
        L42:
            com.oplus.systemui.statusbar.notification.view.GroupOverlayContainerView r4 = r4.overlayContainer
            if (r4 == 0) goto L55
            int r4 = r4.getMeasuredHeight()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r5 = r4.intValue()
            if (r5 <= 0) goto L55
            r2 = r4
        L55:
            if (r2 == 0) goto L60
            int r4 = r2.intValue()
            int r4 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r1, r0, r4)
            return r4
        L60:
            if (r1 >= 0) goto L63
            return r0
        L63:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl.resolveOverlayStrokeHeight(int):int");
    }

    public final int resolveSteadyExtButtonExtraForOverlay() {
        int extButtonExtraHeight;
        ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
        if (containingNotification == null || !containingNotification.mIsSummaryWithChildren || containingNotification.mChildrenExpanded || containingNotification.isGroupExpanded() || containingNotification.isGroupExpansionChanging() || ((OplusExpandableNotificationRowExImpl) containingNotification.mRowEx).isChildrenExpandedAnimating() || (extButtonExtraHeight = containingNotification.mRowEx.getExtButtonExtraHeight(containingNotification)) < 0) {
            return 0;
        }
        return extButtonExtraHeight;
    }

    public final void scheduleOverlayRefresh(String str) {
        Trace.beginSection("OplusNCCOverlayEx scheduleOverlayRefresh");
        try {
            if (!this.isUserLocked && !this.isGroupExpandAnimating) {
                if (!this.hasPendingRefreshTask) {
                    this.hasPendingRefreshTask = true;
                    this.pendingRefreshReason = str;
                    getChildrenContainer().post(this.pendingRefreshRunnable);
                }
                return;
            }
            refreshOverlayContent(getChildrenContainer().getContainingNotification(), str);
        } finally {
            android.os.Trace.endSection();
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public void setUserLocked(boolean z) {
        this.isUserLocked = z;
        setOverlayVisibility(KeyguardLogger$$ExternalSyntheticOutline0.m("userLocked change to ", z));
    }

    public final boolean shouldDrawStackMask() {
        ExpandableNotificationRow containingNotification;
        KeyguardStackingBackgroundControl keyguardStackingBackgroundControl;
        if (((OplusLockscreenShadeTransitionControllerExImpl) this.lockscreenShadeTransitionController.get()).isOnOrGoingKeyguard(((SysuiStatusBarStateController) this.statusBarStateController.get()).getState() == 1) && (containingNotification = getChildrenContainer().getContainingNotification()) != null && containingNotification.mIsSummaryWithChildren && (this.isUserLocked || this.isGroupExpandAnimating)) {
            NotificationBackgroundView notificationBackgroundView = containingNotification.mBackgroundNormal;
            NotificationBackgroundViewExt ext = notificationBackgroundView != null ? notificationBackgroundView.getExt() : null;
            NotificationBackgroundViewExtImp notificationBackgroundViewExtImp = ext instanceof NotificationBackgroundViewExtImp ? (NotificationBackgroundViewExtImp) ext : null;
            if (notificationBackgroundViewExtImp != null && (keyguardStackingBackgroundControl = notificationBackgroundViewExtImp.getKeyguardStackingBackgroundControl()) != null && keyguardStackingBackgroundControl.getTargetType() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public void updateGroupChildStateEx(ExpandableNotificationRow expandableNotificationRow, ExpandableViewState expandableViewState, int i, boolean z, float f, int i2) {
        if (expandableNotificationRow.isChildInGroup()) {
            ExpandableViewState viewState = expandableNotificationRow.getViewState();
            ExpandableNotificationRow notificationParent = expandableNotificationRow.getNotificationParent();
            boolean z2 = false;
            if (notificationParent != null && notificationParent.isGroupExpanded()) {
                z2 = true;
            }
            if (z) {
                float f2 = 1.0f - (i * 0.05f);
                ((RowAnimationStateExImpl) viewState.mExpandableViewStateEx.getRowAnimationStateEx()).requestRowScale(NotificationGroupSplitEx.KEY_GROUPED_NOTIFICATION_EXPANDING, ScaleState.Companion.invoke(DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f2, f, f2)));
            } else if (z2 || !((OplusExpandableNotificationRowExImpl) expandableNotificationRow.mRowEx).isChildrenExpandedAnimating()) {
                ((RowAnimationStateExImpl) viewState.mExpandableViewStateEx.getRowAnimationStateEx()).requestRowScale(NotificationGroupSplitEx.KEY_GROUPED_NOTIFICATION_EXPANDING, ScaleState.Companion.getINVALID());
                viewState.mExpandableViewStateEx.setGroupExpandContentAlpha(1.0f);
            } else {
                float f3 = 1.0f - (i * 0.05f);
                if (f3 < 0.1f) {
                    f3 = 0.1f;
                }
                ((RowAnimationStateExImpl) viewState.mExpandableViewStateEx.getRowAnimationStateEx()).requestRowScale(NotificationGroupSplitEx.KEY_GROUPED_NOTIFICATION_EXPANDING, ScaleState.Companion.invoke(f3));
                viewState.mExpandableViewStateEx.setGroupExpandContentAlpha(0.0f);
            }
            if (Build.isDebuggable() && z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                ScaleState rowScale = ((RowAnimationStateExImpl) viewState.mExpandableViewStateEx.getRowAnimationStateEx()).getRowScale("expanding");
                float groupExpandContentAlpha = viewState.mExpandableViewStateEx.getGroupExpandContentAlpha();
                String key = expandableNotificationRow.getKey();
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updateGroupChildStateEx groupExpanded ", ", expandingToExpandedGroup ", ", scaleX ", z2, z);
                sbM.append(rowScale);
                sbM.append(", groupExpandContentAlpha ");
                sbM.append(groupExpandContentAlpha);
                sbM.append(", expandFactor ");
                ChildHelper$$ExternalSyntheticOutline0.m(f, i, ", index ", ", topMargin ", sbM);
                sbM.append(i2);
                sbM.append(", key ");
                sbM.append(key);
                Log.d("SystemUi--Notification", "OplusNCCOverlayEx-->".concat(sbM.toString()));
            }
        }
    }

    public final void updateInnerShadowParamsForExtButton(GroupOverlayContainerView groupOverlayContainerView, int i) {
        if (i < 0) {
            i = 0;
        }
        Drawable background = groupOverlayContainerView.getBackground();
        AutoBlurDrawable autoBlurDrawable = background instanceof AutoBlurDrawable ? (AutoBlurDrawable) background : null;
        if (autoBlurDrawable != null) {
            int width = groupOverlayContainerView.getWidth();
            if (width < 0) {
                width = 0;
            }
            autoBlurDrawable.setBounds(0, 0, width, i);
        }
        if (this.lastInnerShadowHeight == i && this.lastWidth == groupOverlayContainerView.getWidth()) {
            return;
        }
        this.lastInnerShadowHeight = i;
        this.lastWidth = groupOverlayContainerView.getWidth();
        updateParams(groupOverlayContainerView.getWidth(), i, ((ViewBlurManager) this.viewBlurManager.get()).requireBlurProxyForView(groupOverlayContainerView, ViewBlurManager.CardType.MENU), groupOverlayContainerView.getBackground());
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx
    public void updateNotifParentStateEx(ExpandableViewState expandableViewState, boolean z, float f) {
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
        if (containingNotification != null) {
            boolean zIsGroupExpanded = containingNotification.isGroupExpanded();
            if (z) {
                expandableViewState.mExpandableViewStateEx.setGroupExpansionProgress(f);
                expandableViewState.mExpandableViewStateEx.setGroupExpandHeaderAlpha(f);
                expandableViewState.mExpandableViewStateEx.setGroupExpandContentAlpha(f);
            } else if (zIsGroupExpanded) {
                expandableViewState.mExpandableViewStateEx.setGroupExpansionProgress(1.0f);
                if (getChildrenContainer().getAttachedChildren().size() == 1 && (((SysuiStatusBarStateController) this.statusBarStateController.get()).getState() == 1 || ((OplusLockscreenShadeTransitionControllerExImpl) this.lockscreenShadeTransitionController.get()).isAnimRunning())) {
                    expandableViewState.mExpandableViewStateEx.setGroupExpandHeaderAlpha(0.0f);
                } else {
                    expandableViewState.mExpandableViewStateEx.setGroupExpandHeaderAlpha(1.0f);
                }
            } else {
                expandableViewState.mExpandableViewStateEx.setGroupExpansionProgress(0.0f);
                expandableViewState.mExpandableViewStateEx.setGroupExpandHeaderAlpha(0.0f);
            }
            if (Build.isDebuggable() && z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                float groupExpansionProgress = expandableViewState.mExpandableViewStateEx.getGroupExpansionProgress();
                float groupExpandHeaderAlpha = expandableViewState.mExpandableViewStateEx.getGroupExpandHeaderAlpha();
                float groupExpandContentAlpha = expandableViewState.mExpandableViewStateEx.getGroupExpandContentAlpha();
                String key = containingNotification.getKey();
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updateNotifParentStateEx groupExpanded ", ", expandingToExpandedGroup ", ", expandFactor ", zIsGroupExpanded, z);
                VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f, ", groupExpansionProgress ", groupExpansionProgress, ", groupExpandHeaderAlpha ");
                VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, groupExpandHeaderAlpha, ", groupExpandContentAlpha ", groupExpandContentAlpha, ", key ");
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(key, "OplusNCCOverlayEx-->", "SystemUi--Notification", sbM);
            }
        }
        boolean zIsAnimating = ViewState.isAnimating(getChildrenContainer().getContainingNotification(), OplusExpandableViewStateExImpl.Companion.getGROUP_EXPANSION_PROGRESS_PROPERTY());
        ExpandableNotificationRow containingNotification2 = getChildrenContainer().getContainingNotification();
        boolean z2 = ((containingNotification2 == null || (oplusExpandableNotificationRowEx = containingNotification2.mRowEx) == null) ? 0.0f : oplusExpandableNotificationRowEx.getGroupExpansionProgress()) > 0.0f && getChildrenContainer().isUserSwipingToExpandRow();
        if (zIsAnimating || z2) {
            return;
        }
        updateOverlayTranslation("update state");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateOverlayClipping(float r20) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl.updateOverlayClipping(float):void");
    }

    public final void updateOverlayTranslation(String str) {
        GroupOverlayContainerView groupOverlayContainerView;
        ExpandableNotificationRow expandableNotificationRow;
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        if (getChildrenContainer().getAttachedChildren().isEmpty() || (groupOverlayContainerView = this.overlayContainer) == null || (expandableNotificationRow = (ExpandableNotificationRow) CollectionsKt___CollectionsKt.firstOrNull((List) getChildrenContainer().getAttachedChildren())) == null) {
            return;
        }
        boolean z = false;
        int groupTopPaddingWhenCollapsed = getChildrenContainer().mExt.getGroupTopPaddingWhenCollapsed(this.groupCollapsedTopPadding, getChildrenContainer().getAttachedChildren().size() == 1, getChildrenContainer());
        boolean zIsAnimating = ViewState.isAnimating(getChildrenContainer().getContainingNotification(), OplusExpandableViewStateExImpl.Companion.getGROUP_EXPANSION_PROGRESS_PROPERTY());
        ExpandableNotificationRow containingNotification = getChildrenContainer().getContainingNotification();
        float groupExpansionProgress = (containingNotification == null || (oplusExpandableNotificationRowEx = containingNotification.mRowEx) == null) ? 0.0f : oplusExpandableNotificationRowEx.getGroupExpansionProgress();
        if (groupExpansionProgress > 0.0f && getChildrenContainer().isUserSwipingToExpandRow()) {
            z = true;
        }
        float translationY = (zIsAnimating || z) ? expandableNotificationRow.getTranslationY() : expandableNotificationRow.getTranslationY() - groupTopPaddingWhenCollapsed;
        float f = translationY >= 0.0f ? translationY : 0.0f;
        if (f == groupOverlayContainerView.getTranslationY()) {
            ViewGroup viewGroup = this.opusCollapsedGroupHeader;
            if (Intrinsics.areEqual(f, viewGroup != null ? Float.valueOf(viewGroup.getTranslationY()) : null)) {
                return;
            }
        }
        groupOverlayContainerView.setTranslationY(f);
        ViewGroup viewGroup2 = this.opusCollapsedGroupHeader;
        if (viewGroup2 != null) {
            viewGroup2.setTranslationY(f);
        }
        if (Build.isDebuggable() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            boolean zIsUserSwipingToExpandRow = getChildrenContainer().isUserSwipingToExpandRow();
            String key = expandableNotificationRow.getKey();
            StringBuilder sbM = KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0.m(f, groupTopPaddingWhenCollapsed, "updateOverlayTranslation translationY ", ", topMargin ", ", isAnimating ");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isUserLocked ", " groupExpansionProgress ", sbM, zIsAnimating, zIsUserSwipingToExpandRow);
            sbM.append(groupExpansionProgress);
            sbM.append(" reason ");
            sbM.append(str);
            sbM.append(", child key ");
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(key, "OplusNCCOverlayEx-->", "SystemUi--Notification", sbM);
        }
    }

    public final void updateParams(int i, int i2, ViewBlurProxy viewBlurProxy, Drawable drawable) {
        NotificationBlurMode notificationBlurMode;
        NotificationBlurMode notificationBlurMode2;
        NotificationPlatFormBlurParamsManager notificationPlatFormBlurParamsManager = NotificationPlatFormBlurParamsManager.INSTANCE;
        Context context = this.context;
        GradientStrokeLineParams gradientStrokeLineParam = viewBlurProxy.getBlurConfig().getGradientStrokeLineParam();
        float f = i;
        float f2 = i2;
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = getChildrenContainer().getContainingNotification().mRowEx;
        if (oplusExpandableNotificationRowEx == null || (notificationBlurMode = oplusExpandableNotificationRowEx.getNotificationBlurMode()) == null) {
            notificationBlurMode = (NotificationBlurMode) getNotificationMaterialColorEx().getBlurMode().getValue();
        }
        notificationPlatFormBlurParamsManager.updateGradientStrokeLineParamsForNotificationSize(context, gradientStrokeLineParam, f, f2, notificationBlurMode);
        Context context2 = this.context;
        InnerShadowParams innerShadowParams = viewBlurProxy.getBlurConfig().getInnerShadowParams();
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx2 = getChildrenContainer().getContainingNotification().mRowEx;
        if (oplusExpandableNotificationRowEx2 == null || (notificationBlurMode2 = oplusExpandableNotificationRowEx2.getNotificationBlurMode()) == null) {
            notificationBlurMode2 = (NotificationBlurMode) getNotificationMaterialColorEx().getBlurMode().getValue();
        }
        notificationPlatFormBlurParamsManager.updateInnerShadowParamsForNotificationSize(context2, innerShadowParams, f, f2, notificationBlurMode2);
        AutoBlurDrawable autoBlurDrawable = drawable instanceof AutoBlurDrawable ? (AutoBlurDrawable) drawable : null;
        if (autoBlurDrawable != null) {
            autoBlurDrawable.setBounds(0, 0, i, i2);
            Drawable blurDrawable = viewBlurProxy.getBlurDrawable(autoBlurDrawable.getDefaultDrawable());
            PlatformBlurDrawable platformBlurDrawable = blurDrawable instanceof PlatformBlurDrawable ? (PlatformBlurDrawable) blurDrawable : null;
            if (platformBlurDrawable != null) {
                platformBlurDrawable.getBlurDrawable().setInnerShadowParams(viewBlurProxy.getBlurConfig().getInnerShadowParams());
                platformBlurDrawable.getBlurDrawable().setGradientStrokeLineParams(viewBlurProxy.getBlurConfig().getGradientStrokeLineParam());
            }
        }
    }
}
