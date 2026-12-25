package com.oplus.systemui.statusbar.notification.row;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.INotificationManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.DateTimeView;
import android.widget.ImageView;
import android.widget.OplusNotificationDateTimeView;
import android.widget.TextView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.recordissue.IssueRecordingService;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.notification.LaunchAnimationParameters;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.OplusPropertyData;
import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.android.systemui.statusbar.notification.RoundableState;
import com.android.systemui.statusbar.notification.animation.RowAnimationStateEx;
import com.android.systemui.statusbar.notification.animation.ScaleState;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.helper.PrivacyHelper;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifier;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.NotificationContentViewExt;
import com.android.systemui.statusbar.notification.row.NotificationMenuRow;
import com.android.systemui.statusbar.notification.row.NotificationMenuRowExt;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerExt;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateExKt;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.HeadsUpToZoomUtils;
import com.android.systemui.util.JankUtils;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.extbutton.ExtButtonController;
import com.oplus.systemui.notification.extbutton.ExtButtonRowData;
import com.oplus.systemui.notification.extbutton.ExtButtonRowDataKt;
import com.oplus.systemui.notification.extbutton.debug.ExtButtonDebug;
import com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView;
import com.oplus.systemui.notification.framerate.BoostFrameRateManager;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpAnimator;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpContainerWindow;
import com.oplus.systemui.notification.headsup.windowframe.OplusHeadsUpAnimator;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.log.OplusNotifiEventLog;
import com.oplus.systemui.notification.mcs.OplusNotificationCommercializeControl;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl;
import com.oplus.systemui.notification.row.stacking.KeyguardStackingBackgroundControl;
import com.oplus.systemui.shade.NotificationPanelViewControllerExImp;
import com.oplus.systemui.statusbar.notification.animation.RowAnimationStateExImpl;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon;
import com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper;
import com.oplus.systemui.statusbar.notification.helper.PanelPullHelper;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl$groupExpandAnimListener$1;
import com.oplus.systemui.statusbar.notification.util.OpNotificationUtils;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplus.systemui.statusbar.util.NotificationTrackHelper;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusExpandableNotificationRowExImpl extends OplusActivatableNotificationViewExImpl implements OplusExpandableNotificationRowEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusExpandableNotificationRowExImpl";
    private Boolean _shouldEncrypted;
    private final AmbientState ambientState;
    public float colorTransitionProgress;
    private final Context context;
    private Animator dismissAlphaAnim;
    private final Lazy extButtonController;
    private final ExtButtonRowData extButtonRowData;
    private final View.OnClickListener fakeClicker;
    public float groupExpandContentAlpha;
    public float groupExpandHeaderAlpha;
    private final Set<OplusExpandableNotificationRowEx.ExpandedAnimationStateListener> groupExpandedAnimationStateListeners;
    public float groupExpansionProgress;
    public boolean hasHandleDownEventAnim;
    private final Lazy headsUpAnimator;
    private final Lazy headsUpContainerWindow;
    private final HeadsUpManager headsUpManagerPhone;
    public boolean isBoostFrameRate;
    public boolean isChildrenExpandedAnimating;
    public boolean isKeepGone;
    public boolean isZoomAnimating;
    public boolean isZoomBackUpHeadsUp;
    public boolean isZoomDragable;
    private final Lazy lockScreenExtStateController;
    private final Lazy lockscreenShadeTransitionControllerEx;
    private final Lazy mNotificationClickEffectController;
    private final Lazy mainHandler;
    private MaterialColorMode materialColorMode;
    private final kotlin.Lazy maxExpandedHeightCustom$delegate;
    private final kotlin.Lazy maxSmallHeightCustom$delegate;
    private final NotificationMediaManager mediaManager;
    private NotificationBlurMode notificationBlurMode;
    private final NotificationCenterHelper notificationCenterHelper;
    private final Lazy notificationDependOnCommon;
    private final INotificationManager notificationManager;
    private final Lazy notificationMaterialColorEx;
    private final NotificationPanelViewController notificationPanelViewController;
    private final Lazy nsslControllerExt;
    public float paramsProgress;
    private final PeopleNotificationIdentifier peopleNotificationIdentifier;
    private final PrivacyHelper privacyHelper;
    private final Lazy pullHelper;
    private Pair<Float, Float> roundnessState;
    private final Lazy separateNotificationAndQSEx;
    private Typeface titleTypeface;
    public boolean useZoomRadius;
    private final ViewBlurManager viewBlurManager;
    public long willLaunchTimestamp;
    public float zoomBeginBottomRadius;
    public float zoomBeginTopRadius;
    public float zoomBottomRadius;
    private Bundle zoomBundle;
    private ImageView zoomDragView;
    public float zoomTopRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean isRenderExpensiveView(View view) {
            return (view instanceof TextView) || (view instanceof NotificationContentView);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl$overlayChildContainerInflateFactory$1, reason: invalid class name and case insensitive filesystem */
    public final class LayoutInflaterFactoryC22661 implements LayoutInflater.Factory {
        public static final LayoutInflaterFactoryC22661 INSTANCE = new LayoutInflaterFactoryC22661();

        @Override // android.view.LayoutInflater.Factory
        public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
            if (Intrinsics.areEqual(str, DateTimeView.class.getName()) || Intrinsics.areEqual(str, "DateTimeView") || Intrinsics.areEqual(str, OplusNotificationDateTimeView.class.getName()) || Intrinsics.areEqual(str, "OplusNotificationDateTimeView")) {
                return new com.oplus.systemui.notification.row.widget.OplusNotificationDateTimeView(context, attributeSet, 4, 0);
            }
            return null;
        }
    }

    public OplusExpandableNotificationRowExImpl(Context context, PeopleNotificationIdentifier peopleNotificationIdentifier, PrivacyHelper privacyHelper, NotificationMediaManager notificationMediaManager, NotificationCenterHelper notificationCenterHelper, Lazy lazy, Lazy lazy2, Lazy lazy3, INotificationManager iNotificationManager, AmbientState ambientState, ViewBlurManager viewBlurManager, Lazy lazy4, HeadsUpManager headsUpManager, NotificationPanelViewController notificationPanelViewController, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10, Lazy lazy11, Lazy lazy12) {
        super(context);
        this.context = context;
        this.peopleNotificationIdentifier = peopleNotificationIdentifier;
        this.privacyHelper = privacyHelper;
        this.mediaManager = notificationMediaManager;
        this.notificationCenterHelper = notificationCenterHelper;
        this.pullHelper = lazy;
        this.mNotificationClickEffectController = lazy2;
        this.notificationDependOnCommon = lazy3;
        this.notificationManager = iNotificationManager;
        this.ambientState = ambientState;
        this.viewBlurManager = viewBlurManager;
        this.separateNotificationAndQSEx = lazy4;
        this.headsUpManagerPhone = headsUpManager;
        this.notificationPanelViewController = notificationPanelViewController;
        this.headsUpContainerWindow = lazy5;
        this.lockscreenShadeTransitionControllerEx = lazy6;
        this.lockScreenExtStateController = lazy7;
        this.headsUpAnimator = lazy8;
        this.mainHandler = lazy9;
        this.nsslControllerExt = lazy10;
        this.notificationMaterialColorEx = lazy11;
        this.extButtonController = lazy12;
        OplusExpandableNotificationRowExImpl$fakeClicker$1 oplusExpandableNotificationRowExImpl$fakeClicker$1 = new OplusExpandableNotificationRowExImpl$fakeClicker$1();
        oplusExpandableNotificationRowExImpl$fakeClicker$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.fakeClicker = oplusExpandableNotificationRowExImpl$fakeClicker$1;
        this.paramsProgress = -1.0f;
        OplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda0 oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda0 = new OplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda0(0);
        oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.maxSmallHeightCustom$delegate = LazyKt__LazyJVMKt.lazy(oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda0);
        OplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda0 oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda02 = new OplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda0(1);
        oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.maxExpandedHeightCustom$delegate = LazyKt__LazyJVMKt.lazy(oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda02);
        this.groupExpandedAnimationStateListeners = new LinkedHashSet();
        this.extButtonRowData = new ExtButtonRowData();
        this.groupExpandContentAlpha = 1.0f;
        this.materialColorMode = MaterialColorMode.UNINITIATED;
        this.notificationBlurMode = NotificationBlurMode.UNINITIATED;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void addGroupExpandAnimationListener(OplusExpandableNotificationRowEx.ExpandedAnimationStateListener expandedAnimationStateListener) {
        synchronized (this.groupExpandedAnimationStateListeners) {
            this.groupExpandedAnimationStateListeners.add(expandedAnimationStateListener);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void applyZoomLaunchAnimationParams(LaunchAnimationParameters launchAnimationParameters, ExpandableNotificationRow expandableNotificationRow) {
        float f;
        float f2;
        Bundle bundle;
        int i;
        Bundle bundle2;
        int i2;
        if (this.isZoomAnimating) {
            float linearProgress = launchAnimationParameters.getLinearProgress();
            if (linearProgress > 1.0f || linearProgress < 0.0f || !this.isZoomAnimating || (bundle2 = this.zoomBundle) == null || (i2 = bundle2.getInt("androidx.activity.LaunchCornerRadius", 0)) == 0) {
                f = this.zoomBeginTopRadius;
            } else {
                Bundle bundle3 = this.zoomBundle;
                bundle3.getClass();
                float f3 = bundle3.getFloat(FlexibleUtils.KEY_LAUNCH_TASK_SCALE, 1.0f);
                float f4 = this.zoomBeginTopRadius;
                f = f3 == 0.0f ? f4 : (((i2 * f3) - f4) * linearProgress) + f4;
            }
            this.zoomTopRadius = f;
            float linearProgress2 = launchAnimationParameters.getLinearProgress();
            if (linearProgress2 > 1.0f || linearProgress2 < 0.0f || !this.isZoomAnimating || (bundle = this.zoomBundle) == null || (i = bundle.getInt("androidx.activity.LaunchCornerRadius", 0)) == 0) {
                f2 = this.zoomBeginBottomRadius;
            } else {
                Bundle bundle4 = this.zoomBundle;
                bundle4.getClass();
                float f5 = bundle4.getFloat(FlexibleUtils.KEY_LAUNCH_TASK_SCALE, 1.0f);
                float f6 = this.zoomBeginBottomRadius;
                f2 = f5 == 0.0f ? f6 : (((i * f5) - f6) * linearProgress2) + f6;
            }
            this.zoomBottomRadius = f2;
            expandableNotificationRow.setContentAlpha(launchAnimationParameters.getContentAlpha());
            float linearProgress3 = launchAnimationParameters.getContentAlpha() == 0.0f ? 1.0f : (launchAnimationParameters.getLinearProgress() * 0.050000012f) + 0.95f;
            expandableNotificationRow.setScaleX(linearProgress3);
            expandableNotificationRow.setScaleY(1.0f);
            RowAnimationStateEx rowAnimationStateEx = OplusExpandableViewStateExKt.getRowAnimationStateEx(expandableNotificationRow);
            if (rowAnimationStateEx != null) {
                ((RowAnimationStateExImpl) rowAnimationStateEx).requestRowScale(HeadsUpToZoomUtils.TAG_HEADSUP_ZOOM, ScaleState.Companion.invoke(linearProgress3));
            }
            expandableNotificationRow.setAlpha(launchAnimationParameters.getAlpha());
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusActivatableNotificationViewExImpl, com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl, com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    public /* bridge */ /* synthetic */ void bind(View view) {
        super.bind(view);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void boostFrameRate(Animator animator) {
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl.boostFrameRate.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                OplusExpandableNotificationRowExImpl.this.setBoostFrameRate(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                OplusExpandableNotificationRowExImpl.this.setBoostFrameRate(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                OplusExpandableNotificationRowExImpl.this.setBoostFrameRate(true);
            }
        });
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public Bundle calculateFlexibleWindowBounds(ExpandableNotificationRow expandableNotificationRow, boolean z, boolean z2) {
        Bundle zoomBundle;
        if (expandableNotificationRow.getEntry() == null || expandableNotificationRow.getEntry().getSbn() == null || expandableNotificationRow.getEntry().getSbn().getNotification() == null) {
            OplusNotificationLogger.logNotificationZOOM(TAG, "calculateFlexibleWindowBounds null expandableNotificationRow:" + expandableNotificationRow);
            return null;
        }
        Notification notification = expandableNotificationRow.getEntry().getSbn().getNotification();
        PendingIntent pendingIntent = notification.contentIntent;
        if (pendingIntent == null) {
            pendingIntent = notification.fullScreenIntent;
        }
        if (pendingIntent == null || pendingIntent.getIntent() == null) {
            OplusNotificationLogger.logNotificationZOOM(TAG, "calculateFlexibleWindowBounds null pendingIntent:" + pendingIntent);
            return null;
        }
        if (!z && expandableNotificationRow.mRowEx.getZoomBundle() != null && ((zoomBundle = expandableNotificationRow.mRowEx.getZoomBundle()) == null || zoomBundle.getInt("androidx.flexible.ResizeMode", 0) != 4)) {
            if (z2) {
                updateZoomViewVisible(expandableNotificationRow, false);
            }
            return expandableNotificationRow.mRowEx.getZoomBundle();
        }
        Bundle bundleCalculateFlexibleWindowBounds = HeadsUpToZoomUtils.calculateFlexibleWindowBounds(pendingIntent.getIntent(), this.context, expandableNotificationRow.getEntry().getSbn().getUserId());
        expandableNotificationRow.mRowEx.setZoomBundle(bundleCalculateFlexibleWindowBounds);
        if (!z2 || (bundleCalculateFlexibleWindowBounds != null && bundleCalculateFlexibleWindowBounds.getInt("androidx.flexible.ResizeMode", 0) == 4)) {
            return bundleCalculateFlexibleWindowBounds;
        }
        updateZoomViewVisible(expandableNotificationRow, false);
        return bundleCalculateFlexibleWindowBounds;
    }

    public final void cancelDismissAlphaAnimation() {
        Animator animator = this.dismissAlphaAnim;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void endDismissAlphaAnimation() {
        Animator animator = this.dismissAlphaAnim;
        if (animator != null) {
            animator.end();
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getColorTransitionProgress() {
        return this.colorTransitionProgress;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public Animator getDismissAlphaViewAnimator(Animator animator) {
        TimeInterpolator interpolator;
        final ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow == null) {
            return null;
        }
        Animator animator2 = this.dismissAlphaAnim;
        if (animator2 != null) {
            animator2.cancel();
        }
        long duration = animator.getDuration();
        if (duration < 1) {
            duration = 1;
        }
        long j = (long) (duration * 0.5f);
        long j2 = j >= 1 ? j : 1L;
        ValueAnimator valueAnimator = animator instanceof ValueAnimator ? (ValueAnimator) animator : null;
        if (valueAnimator == null || (interpolator = valueAnimator.getInterpolator()) == null) {
            interpolator = Interpolators.FAST_OUT_LINEAR_IN;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(expandableNotificationRow, (Property<ExpandableNotificationRow, Float>) View.ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(j2);
        objectAnimatorOfFloat.setInterpolator(interpolator);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl$getDismissAlphaViewAnimator$alphaAnim$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator3) {
                expandableNotificationRow.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator3) {
                if (this.dismissAlphaAnim == animator3) {
                    this.dismissAlphaAnim = null;
                }
            }
        });
        this.dismissAlphaAnim = objectAnimatorOfFloat;
        return objectAnimatorOfFloat;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public ImageView getDragView() {
        return this.zoomDragView;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public int getExtButtonExtraHeight(ExpandableNotificationRow expandableNotificationRow) {
        return ((ExtButtonController) this.extButtonController.get()).getExtraHeight(expandableNotificationRow);
    }

    public final ExtButtonRowData getExtButtonRowData() {
        return this.extButtonRowData;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getGroupExpandContentAlpha() {
        return this.groupExpandContentAlpha;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getGroupExpandHeaderAlpha() {
        return this.groupExpandHeaderAlpha;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public float getGroupExpansionProgress() {
        return this.groupExpansionProgress;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean getHasHandleDownEventAnim() {
        return this.hasHandleDownEventAnim;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean getIsNonblockableCustom() {
        NotificationEntry entry;
        EntryAdapter entryAdapter;
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow != null && (entry = expandableNotificationRow.getEntry()) != null) {
            ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) getView();
            boolean z = (expandableNotificationRow2 == null || (entryAdapter = expandableNotificationRow2.getEntryAdapter()) == null || entryAdapter.isBlockable()) ? false : true;
            NotificationChannel channel = entry.getChannel();
            boolean zIsImportanceLockedByCriticalDeviceFunction = channel != null ? channel.isImportanceLockedByCriticalDeviceFunction() : false;
            if (!OplusNotificationCommercializeControl.isChannelInWhiteList(this.context, entry)) {
                if (!z && zIsImportanceLockedByCriticalDeviceFunction) {
                    try {
                        List list = this.notificationManager.getNotificationChannelsForPackage(entry.getSbn().getPackageName(), entry.getSbn().getUid(), false).getList();
                        if (list != null) {
                            int size = list.size();
                            for (int i = 0; i < size; i++) {
                                Object obj = list.get(i);
                                NotificationChannel notificationChannel = obj instanceof NotificationChannel ? (NotificationChannel) obj : null;
                                if (notificationChannel != null && notificationChannel.isBlockable()) {
                                    return true;
                                }
                            }
                        }
                    } catch (RemoteException e) {
                        LogUtil.w$default(LogUtil.TAG_NOTIFICATION, "ExpandableNotificationRowExtImpl", e.getMessage(), null, 8);
                    }
                }
                return z;
            }
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean getIsZoomAnimating() {
        return this.isZoomAnimating;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean getIsZoomBackUpHeadsUp() {
        return this.isZoomBackUpHeadsUp;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public Drawable getKeyguardStackingBlurDrawableForOverlay() {
        NotificationBackgroundView notificationBackgroundView;
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        NotificationBackgroundViewExt ext = (expandableNotificationRow == null || (notificationBackgroundView = expandableNotificationRow.mBackgroundNormal) == null) ? null : notificationBackgroundView.getExt();
        NotificationBackgroundViewExtImp notificationBackgroundViewExtImp = ext instanceof NotificationBackgroundViewExtImp ? (NotificationBackgroundViewExtImp) ext : null;
        if (notificationBackgroundViewExtImp == null) {
            return null;
        }
        KeyguardStackingBackgroundControl keyguardStackingBackgroundControl = notificationBackgroundViewExtImp.getKeyguardStackingBackgroundControl();
        if (keyguardStackingBackgroundControl.getTargetType() == 0) {
            return null;
        }
        Drawable tagStackBlurDrawable = keyguardStackingBackgroundControl.getTagStackBlurDrawable();
        return tagStackBlurDrawable == null ? notificationBackgroundViewExtImp.getOplusColorBg() : tagStackBlurDrawable;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public int getKeyguardStackingMaskCurrentAlpha() {
        KeyguardStackingBackgroundControl keyguardStackingBackgroundControl;
        NotificationBackgroundView notificationBackgroundView;
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        Object ext = (expandableNotificationRow == null || (notificationBackgroundView = expandableNotificationRow.mBackgroundNormal) == null) ? null : notificationBackgroundView.getExt();
        NotificationBackgroundViewExtImp notificationBackgroundViewExtImp = ext instanceof NotificationBackgroundViewExtImp ? (NotificationBackgroundViewExtImp) ext : null;
        if (notificationBackgroundViewExtImp == null || (keyguardStackingBackgroundControl = notificationBackgroundViewExtImp.getKeyguardStackingBackgroundControl()) == null || keyguardStackingBackgroundControl.getTargetType() == 0) {
            return 0;
        }
        return keyguardStackingBackgroundControl.getCurrentStackMaskAlpha();
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public MaterialColorMode getMaterialColorMode() {
        return this.materialColorMode;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public int getMaxExpandedHeightCustom() {
        return ((Number) this.maxExpandedHeightCustom$delegate.getValue()).intValue();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public int getMaxSmallHeightCustom() {
        return ((Number) this.maxSmallHeightCustom$delegate.getValue()).intValue();
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusActivatableNotificationViewExImpl, com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl, com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public NotificationBackgroundView getNotificationBackgroundView() {
        NotificationBackgroundView notificationBackgroundView;
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow != null && (notificationBackgroundView = expandableNotificationRow.mBackgroundNormal) != null) {
            return notificationBackgroundView;
        }
        ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow2 != null) {
            return (NotificationBackgroundView) expandableNotificationRow2.findViewById(R.id.backgroundNormal);
        }
        return null;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public NotificationBlurMode getNotificationBlurMode() {
        return this.notificationBlurMode;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public View.OnClickListener getOnClickListener() {
        return this.fakeClicker;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public String getPackageFromPendingIntent(ExpandableNotificationRow expandableNotificationRow) {
        ComponentName component;
        if (expandableNotificationRow == null || expandableNotificationRow.getEntry() == null || expandableNotificationRow.getEntry().getSbn() == null || expandableNotificationRow.getEntry().getSbn().getNotification() == null) {
            OplusNotificationLogger.logNotificationZOOM(TAG, "getPackageFromPendingIntent row null:" + expandableNotificationRow);
            return null;
        }
        PendingIntent defaultIntent = OpNotificationUtils.getDefaultIntent(expandableNotificationRow.getEntry().getSbn().getNotification());
        if (defaultIntent == null || defaultIntent.getIntent() == null || defaultIntent.getIntent().getComponent() == null) {
            OplusNotificationLogger.logNotificationZOOM(TAG, "getPackageFromPendingIntent pendingIntent null:" + defaultIntent);
            return null;
        }
        Intent intent = defaultIntent.getIntent();
        if (intent == null || (component = intent.getComponent()) == null) {
            return null;
        }
        return component.getPackageName();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean getShouldEncrypted() {
        Boolean bool = this._shouldEncrypted;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean getUseZoomRadius() {
        return this.useZoomRadius;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public long getWillLaunchTimestamp() {
        return this.willLaunchTimestamp;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public float getZoomBottomRadius() {
        return this.zoomBottomRadius;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public Bundle getZoomBundle() {
        return this.zoomBundle;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public TransitionAnimator.Interpolators getZoomInterpolators(ExpandableNotificationRow expandableNotificationRow) {
        double d = (expandableNotificationRow.getEntry() == null || expandableNotificationRow.getEntry().getSbn() == null || expandableNotificationRow.getEntry().getSbn().getNotification() == null) ? 0.0d : expandableNotificationRow.getEntry().getSbn().getNotification().extras.getFloat(HeadsUpToZoomUtils.KEY_ZOOM_CURRENT_SPEED_Y, 0.0f);
        double d2 = d > 6000.0d ? 0.8d : 1.0d;
        return new TransitionAnimator.Interpolators(new COUISpringInterpolator(157.91d, d2, d, 1.0f, 6666.0f), new COUISpringInterpolator(157.91d, d2, d, 1.0f, 6666.0f), new COUISpringInterpolator(438.65d, 1.0d, 0.0d, 1.0f, 6666.0f), new COUISpringInterpolator(438.65d, 1.0d, 0.0d, 1.0f, 6666.0f));
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public float getZoomTopRadius() {
        return this.zoomTopRadius;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean isAllowResetTranslation(NotificationMenuRowPlugin notificationMenuRowPlugin) {
        return ((notificationMenuRowPlugin instanceof NotificationMenuRow) && ((NotificationMenuRow) notificationMenuRowPlugin).mIsUserTouching) ? false : true;
    }

    public final boolean isChildrenExpandedAnimating() {
        ExpandableNotificationRow expandableNotificationRow;
        ExpandableNotificationRow notificationParent;
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow2 != null && expandableNotificationRow2.mIsSummaryWithChildren) {
            return this.isChildrenExpandedAnimating;
        }
        ExpandableNotificationRow expandableNotificationRow3 = (ExpandableNotificationRow) getView();
        return (expandableNotificationRow3 == null || !expandableNotificationRow3.isChildInGroup() || (expandableNotificationRow = (ExpandableNotificationRow) getView()) == null || (notificationParent = expandableNotificationRow.getNotificationParent()) == null || (oplusExpandableNotificationRowEx = notificationParent.mRowEx) == null || !((OplusExpandableNotificationRowExImpl) oplusExpandableNotificationRowEx).isChildrenExpandedAnimating()) ? false : true;
    }

    public final boolean isDragDownFromHeadsUpDisabled() {
        NotificationPanelViewControllerEx ext = this.notificationPanelViewController.getExt();
        ext.getClass();
        return ext instanceof NotificationPanelViewControllerExImp;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean isExpandAnimatorRunning(ExpandableNotificationRow expandableNotificationRow) {
        PhysicsProperty physicsProperty = ExpandableView.HEIGHT_PROPERTY;
        Object tag = expandableNotificationRow.getTag(R.id.height_animator_tag);
        if (tag == null) {
            return false;
        }
        ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            OplusPropertyData oplusPropertyData = tag instanceof OplusPropertyData ? (OplusPropertyData) tag : null;
            if (oplusPropertyData == null || !oplusPropertyData.isRunning()) {
                return false;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(expandableNotificationRow.getMaxExpandHeight(), "Expand animator is running , maxExpandHeight = ", "OplusExpandableNotificationRowExImpl-->", "SystemUi--Notification");
        }
        return true;
    }

    public final boolean isHeadsUpView() {
        return ((HeadsUpContainerWindow) this.headsUpContainerWindow.get()).isHeadsUpView(getView());
    }

    public final boolean isOriginConversation() {
        NotificationEntry entry;
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        return (expandableNotificationRow == null || (entry = expandableNotificationRow.getEntry()) == null || this.peopleNotificationIdentifier.getPeopleNotificationType(entry) < 2) ? false : true;
    }

    public final boolean isSplitShadeEnabled() {
        return this.notificationPanelViewController.mSplitShadeEnabled;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void logLaunchAnimationState(LaunchAnimationParameters launchAnimationParameters, int i, ExpandableNotificationRow expandableNotificationRow) {
        if (!(launchAnimationParameters.getProgress() == 1.0f || launchAnimationParameters.getProgress() == 0.0f) || this.paramsProgress == launchAnimationParameters.getProgress()) {
            return;
        }
        float translationY = expandableNotificationRow != null ? expandableNotificationRow.getTranslationY() : 0.0f;
        this.paramsProgress = launchAnimationParameters.getProgress();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            int top = launchAnimationParameters.getTop();
            int notificationParentTop = launchAnimationParameters.getNotificationParentTop();
            float f = this.paramsProgress;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("top: ", i, top, "  paramsTop: ", " notificationStackTop: ");
            IconProvider$$ExternalSyntheticOutline0.m(translationY, notificationParentTop, " parentTranslationY: ", "  paramsProgress: ", sbM);
            KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM, f, "OplusExpandableNotificationRowExImpl-->", "SystemUi--Notification");
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void onExtButtonActualHeightChanged(ExpandableNotificationRow expandableNotificationRow) {
        ((ExtButtonController) this.extButtonController.get()).onActualHeightChanged(expandableNotificationRow);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void onFinishInflate(ExpandableNotificationRow expandableNotificationRow) {
        this.zoomDragView = (ImageView) expandableNotificationRow.findViewById(R.id.drag_view);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void onKeyguardChanged(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        ((ExtButtonController) this.extButtonController.get()).onKeyguardChanged(expandableNotificationRow, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void onNotificationUnfold(NotificationEntry notificationEntry, boolean z) {
        Context applicationContext = ((NotificationDependOnCommon) this.notificationDependOnCommon.get()).getApplicationContext();
        Lock lock = NotificationStatisticUtil.NOTIFICATION_LOCK;
        if (notificationEntry != null && notificationEntry.getSbn() != null) {
            if (!NotificationTrackHelper.getInstance().isFilterTrackEvent(applicationContext, notificationEntry.getSbn())) {
                StatusBarNotification sbn = notificationEntry.getSbn();
                String string = sbn.getNotification().extras.getString("PushGlobalId", "");
                HashMap map = new HashMap();
                NotificationChannel channel = notificationEntry.getChannel();
                if (channel != null) {
                    String notificationType = NotificationStatisticUtil.getNotificationType(sbn);
                    String opushNotificationType = NotificationStatisticUtil.getOpushNotificationType(sbn);
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationStatisticUtil", "collectNotificationUnfoldType --> \n packageName : " + sbn.getPackageName() + "\n channelName : " + ((Object) channel.getName()) + "\n channleID : " + channel.getId() + "\n notificationID : " + sbn.getId() + "\n strPushGlobalId : " + string + "\n isGroupSummary: " + z + "\n notificationType: " + notificationType + "\n oPushNotificationType: " + opushNotificationType);
                    }
                    map.put("user_id", String.valueOf(sbn.getUser().getIdentifier()));
                    map.put("pkg", sbn.getPackageName());
                    map.put("channel_name", String.valueOf(channel.getName()));
                    map.put("channel_id", String.valueOf(channel.getId()));
                    map.put(IssueRecordingService.EXTRA_NOTIFICATION_ID, String.valueOf(sbn.getId()));
                    map.put("push_id", string);
                    map.put("label_status", "-1");
                    if (z) {
                        map.put("type", OplusNotifiEventLog.TYPE_GROUP);
                    } else {
                        map.put("type", "single");
                        map.put("notification_type", notificationType);
                        map.put("push_notification_type", opushNotificationType);
                    }
                    OplusTrackProxyUtil.onCommon(applicationContext, "20082", "notification_unfold", map);
                } else if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationStatisticUtil", "collectNotificationUnfoldType notificationChannel is null --> " + LogUtil.encryptionNotificationKey(sbn));
                }
            } else if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationStatisticUtil", "isFilterTrackEvent isFilter is true");
            }
        }
        notificationEntry.getRow();
    }

    public final void onNotificationUpdated(boolean z) {
        OplusExpandableViewStateEx oplusExpandableViewStateEx;
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusExpandableNotificationRowExImpl-->".concat("onNotificationUpdated: key:" + expandableNotificationRow.getKey() + ", materialColorMode=" + expandableNotificationRow.mExpandableViewEx.getMaterialColorMode() + ", notificationBlurMode=" + expandableNotificationRow.mExpandableViewEx.getNotificationBlurMode() + ", isInflate=" + z));
            }
            expandableNotificationRow.mExpandableViewEx.setMaterialColorMode(MaterialColorMode.UNINITIATED);
            if (expandableNotificationRow.isChildInGroup() && (oplusExpandableViewStateEx = expandableNotificationRow.getViewState().mExpandableViewStateEx) != null) {
                expandableNotificationRow.mExpandableViewEx.setMaterialColorMode(oplusExpandableViewStateEx.getMaterialColorMode());
            }
            if (z) {
                expandableNotificationRow.mExpandableViewEx.setNotificationBlurMode(NotificationBlurMode.UNINITIATED);
            }
            int i = 0;
            if (expandableNotificationRow.mPinnedStatus.isPinned() && expandableNotificationRow.mIsHeadsUp) {
                ((NotificationMaterialColorEx) this.notificationMaterialColorEx.get()).applyColorModeForHeadsUp(expandableNotificationRow, true, false);
            }
            OplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3 oplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3 = new OplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3(i);
            oplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3.$it = expandableNotificationRow;
            oplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3.this$0 = this;
            VarHandle.storeStoreFence();
            expandableNotificationRow.post(oplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3);
        }
    }

    public final void onRemoveNotification() {
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        Boolean boolValueOf = expandableNotificationRow != null ? Boolean.valueOf(expandableNotificationRow.isChildInGroup()) : null;
        Context applicationContext = ((NotificationDependOnCommon) this.notificationDependOnCommon.get()).getApplicationContext();
        ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) getView();
        NotificationStatisticUtil.onNotificationRemoved(applicationContext, expandableNotificationRow2 != null ? expandableNotificationRow2.getEntry() : null, 2, 1000, Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void onZoomTransitionAnimationStart(ExpandableNotificationRow expandableNotificationRow) {
        ImageView dragView;
        if (this.isZoomAnimating) {
            OplusNotificationLogger.logNotificationZOOM(TAG, "onZoomTransitionAnimationStart row:" + expandableNotificationRow.mPinnedStatus.isPinned());
            OplusExpandableNotificationRowExImpl$onZoomTransitionAnimationStart$jankTask$1 oplusExpandableNotificationRowExImpl$onZoomTransitionAnimationStart$jankTask$1 = new OplusExpandableNotificationRowExImpl$onZoomTransitionAnimationStart$jankTask$1();
            oplusExpandableNotificationRowExImpl$onZoomTransitionAnimationStart$jankTask$1.$notification = expandableNotificationRow;
            VarHandle.storeStoreFence();
            ((Handler) this.mainHandler.get()).postDelayed(oplusExpandableNotificationRowExImpl$onZoomTransitionAnimationStart$jankTask$1, 64L);
            CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class);
            if (centralSurfacesImpl != null && (centralSurfacesImpl.getShadeViewController() instanceof NotificationPanelViewController)) {
                ((NotificationPanelViewController) centralSurfacesImpl.getShadeViewController()).instantCollapse();
            }
            if (expandableNotificationRow.mIsSummaryWithChildren && expandableNotificationRow.isGroupExpanded()) {
                OplusNotificationLogger.logNotificationZOOM(TAG, "onZoomTransitionAnimationStart collapsed when group is expanded");
                expandableNotificationRow.mExpandClickListener.onClick(expandableNotificationRow);
            }
            ViewBlurProxy blurProxyForView = this.viewBlurManager.getBlurProxyForView(expandableNotificationRow.mBackgroundNormal);
            if (blurProxyForView != null) {
                blurProxyForView.setBlurType(ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE);
            }
            OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = expandableNotificationRow.mRowEx;
            if (oplusExpandableNotificationRowEx != null && (dragView = oplusExpandableNotificationRowEx.getDragView()) != null) {
                dragView.setVisibility(4);
            }
            int i = 1;
            this.useZoomRadius = true;
            OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx2 = expandableNotificationRow.mRowEx;
            String packageFromPendingIntent = oplusExpandableNotificationRowEx2 != null ? oplusExpandableNotificationRowEx2.getPackageFromPendingIntent(expandableNotificationRow) : null;
            if (!TextUtils.isEmpty(packageFromPendingIntent)) {
                OplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3 oplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3 = new OplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3(i);
                oplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3.$it = expandableNotificationRow;
                oplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3.this$0 = packageFromPendingIntent;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnWorkThread(oplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3);
            }
            setUseZoomRadius(expandableNotificationRow, true);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void overlayChildContainerInflateFactory(ViewStub viewStub) {
        viewStub.getLayoutInflater().setFactory(LayoutInflaterFactoryC22661.INSTANCE);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean post(Runnable runnable) {
        return ((Handler) this.mainHandler.get()).post(runnable);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void prepareExtButtonForGroupExpansion(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        ((ExtButtonController) this.extButtonController.get()).prepareGroupExpansion(expandableNotificationRow, z);
    }

    public final void reInflateViews() {
        ImageView imageView = this.zoomDragView;
        if (imageView != null) {
            imageView.setBackground(null);
            ImageView imageView2 = this.zoomDragView;
            if (imageView2 != null) {
                imageView2.setBackgroundResource(R.drawable.dragview_bg);
            }
        }
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow != null) {
            ((ExtButtonController) this.extButtonController.get()).reinflateForConfigurationChange(expandableNotificationRow);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void removeGroupExpandAnimationListener(OplusExpandableNotificationRowEx.ExpandedAnimationStateListener expandedAnimationStateListener) {
        synchronized (this.groupExpandedAnimationStateListeners) {
            this.groupExpandedAnimationStateListeners.remove(expandedAnimationStateListener);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void resetNotificationForZoom(ExpandableNotificationRow expandableNotificationRow) {
        NotificationBackgroundViewExt ext;
        NotificationBackgroundView notificationBackgroundView = expandableNotificationRow.mBackgroundNormal;
        if (notificationBackgroundView != null && (ext = notificationBackgroundView.getExt()) != null) {
            ext.setIcon(null);
        }
        if (this.isZoomAnimating) {
            try {
                JankUtils.gfxSceneEnd(expandableNotificationRow.getContext(), 47);
                this.ambientState.getExt().setHeadTrackingHeight(0.0f);
                this.isZoomBackUpHeadsUp = false;
                this.zoomBundle = null;
                this.useZoomRadius = false;
                expandableNotificationRow.setScaleX(1.0f);
                RowAnimationStateEx rowAnimationStateEx = OplusExpandableViewStateExKt.getRowAnimationStateEx(expandableNotificationRow);
                if (rowAnimationStateEx != null) {
                    ((RowAnimationStateExImpl) rowAnimationStateEx).requestRowScale(HeadsUpToZoomUtils.TAG_HEADSUP_ZOOM, ScaleState.Companion.getINVALID());
                }
                expandableNotificationRow.setContentAlpha(1.0f);
                expandableNotificationRow.setAlpha(1.0f);
                setUseZoomRadius(expandableNotificationRow, false);
                CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class);
                if (centralSurfacesImpl != null && (centralSurfacesImpl.getShadeViewController() instanceof NotificationPanelViewController)) {
                    NotificationPanelViewController notificationPanelViewController = (NotificationPanelViewController) centralSurfacesImpl.getShadeViewController();
                    if (notificationPanelViewController.isTracking()) {
                        notificationPanelViewController.onTrackingStopped("resetNotificationForZoom", false);
                    }
                    KeyguardStateController keyguardStateController = (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
                    if (keyguardStateController != null && !((KeyguardStateControllerImpl) keyguardStateController).mShowing) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            Log.d("SystemUi--Notification", "OplusExpandableNotificationRowExImpl-->".concat("resetNotificationForZoom ---> keyguardStateController.isShowing:" + ((KeyguardStateControllerImpl) keyguardStateController).mShowing));
                        }
                        notificationPanelViewController.instantCollapse();
                    }
                    notificationPanelViewController.getExt().resetZoomAnimationParams();
                }
                this.isZoomAnimating = false;
            } catch (Throwable th) {
                this.isZoomAnimating = false;
                throw th;
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void resetXTranslation(ExpandableNotificationRow expandableNotificationRow) {
        ExpandableViewState viewState;
        if (expandableNotificationRow == null || (viewState = expandableNotificationRow.getViewState()) == null) {
            return;
        }
        viewState.setXTranslation(0.0f);
    }

    public final void restoreRoundness() {
        if (((ExpandableNotificationRow) getView()) != null) {
            Pair<Float, Float> pair = this.roundnessState;
            if (pair != null) {
                setRoundness(pair.getFirst().floatValue(), pair.getSecond().floatValue());
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "OplusExpandableNotificationRowExImpl-->".concat("restoreRoundness topRoundness = " + pair.getFirst() + " , bottomRoundness = " + pair.getSecond()));
                }
            }
            this.roundnessState = null;
        }
    }

    public final void saveRoundness() {
        restoreRoundness();
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow != null) {
            this.roundnessState = new Pair<>(Float.valueOf(expandableNotificationRow.getTopRoundness()), Float.valueOf(expandableNotificationRow.getBottomRoundness()));
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setBoostFrameRate(boolean z) {
        if (this.isBoostFrameRate != z) {
            this.isBoostFrameRate = z;
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
            if (expandableNotificationRow != null) {
                ((BoostFrameRateManager) DependencyEx.sDependency.getDependency(BoostFrameRateManager.class)).boostFrameRate(expandableNotificationRow, this.isBoostFrameRate);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setChildrenExpandedAnimating(boolean z) {
        ExpandableNotificationRow expandableNotificationRow;
        boolean z2 = this.isChildrenExpandedAnimating != z;
        if (z2) {
            this.isChildrenExpandedAnimating = z;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("isChildrenExpandedAnimating: ", "OplusExpandableNotificationRowExImpl-->", "SystemUi--Notification", z);
            }
        }
        synchronized (this.groupExpandedAnimationStateListeners) {
            Iterator<T> it = this.groupExpandedAnimationStateListeners.iterator();
            while (it.hasNext()) {
                ((OplusNotificationChildrenContainerOverlayExImpl$groupExpandAnimListener$1) ((OplusExpandableNotificationRowEx.ExpandedAnimationStateListener) it.next())).onAnimationStateChanged(z);
            }
        }
        if (!z2 || z || (expandableNotificationRow = (ExpandableNotificationRow) getView()) == null) {
            return;
        }
        if (!expandableNotificationRow.mIsSummaryWithChildren) {
            expandableNotificationRow = null;
        }
        if (expandableNotificationRow != null) {
            ((ExtButtonController) this.extButtonController.get()).finishGroupExpansion(expandableNotificationRow);
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setColorTransitionProgress(float f) {
        float f2 = this.colorTransitionProgress;
        if (f2 == f) {
            return;
        }
        this.colorTransitionProgress = f;
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow == null) {
            return;
        }
        ((NotificationMaterialColorEx) this.notificationMaterialColorEx.get()).applyColorTransition(expandableNotificationRow, f2, f);
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setGroupExpandContentAlpha(float f) {
        if (this.groupExpandContentAlpha == f) {
            return;
        }
        this.groupExpandContentAlpha = f;
        if ((f == 0.0f || f == 1.0f) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("set groupExpandContentAlpha to ", f, "OplusExpandableNotificationRowExImpl-->", "SystemUi--Notification");
        }
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow == null || expandableNotificationRow.mIsSummaryWithChildren) {
            return;
        }
        expandableNotificationRow.getShowingLayout().setAlpha(f);
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setGroupExpandHeaderAlpha(float f) {
        NotificationChildrenContainer childrenContainer;
        NotificationChildrenContainerExt ext;
        if (this.groupExpandHeaderAlpha == f) {
            return;
        }
        this.groupExpandHeaderAlpha = f;
        if ((f == 0.0f || f == 1.0f) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("set groupExpandHeaderAlpha to ", f, "OplusExpandableNotificationRowExImpl-->", "SystemUi--Notification");
        }
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow == null || !expandableNotificationRow.mIsSummaryWithChildren || (childrenContainer = expandableNotificationRow.getChildrenContainer()) == null || (ext = childrenContainer.getExt()) == null) {
            return;
        }
        ext.updateSummaryHeaderBlurRadius(f);
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setGroupExpansionProgress(float f) {
        NotificationChildrenContainer childrenContainer;
        if (this.groupExpansionProgress == f) {
            return;
        }
        this.groupExpansionProgress = f;
        if ((f == 0.0f || f == 1.0f) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("set groupExpansionProgress to ", f, "OplusExpandableNotificationRowExImpl-->", "SystemUi--Notification");
        }
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow == null || !expandableNotificationRow.mIsSummaryWithChildren || (childrenContainer = expandableNotificationRow.getChildrenContainer()) == null) {
            return;
        }
        childrenContainer.mOverlayEx.onGroupExpansionProgressChange(f);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setHasHandleDownEventAnim(boolean z) {
        this.hasHandleDownEventAnim = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setIsZoomAnimating(boolean z) {
        this.isZoomAnimating = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setIsZoomBackUpHeadsUp(boolean z) {
        this.isZoomBackUpHeadsUp = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setJustClicked(boolean z) {
        ExpandableNotificationRow expandableNotificationRow;
        ExpandableNotificationRow notificationParent;
        ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow2 == null || !expandableNotificationRow2.isChildInGroup() || (expandableNotificationRow = (ExpandableNotificationRow) getView()) == null || (notificationParent = expandableNotificationRow.getNotificationParent()) == null) {
            return;
        }
        notificationParent.setJustClicked(z);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setKeepGone(boolean z) {
        this.isKeepGone = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setLabelKey(String str, NotificationChildrenContainer notificationChildrenContainer, ViewStub viewStub) {
        NotificationChildrenContainerExt ext;
        if (notificationChildrenContainer == null) {
            viewStub.inflate();
        }
        if (notificationChildrenContainer == null || (ext = notificationChildrenContainer.getExt()) == null) {
            return;
        }
        ext.setLabelKey(str);
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setMaterialColorMode(MaterialColorMode materialColorMode) {
        if (this.materialColorMode != materialColorMode) {
            this.materialColorMode = materialColorMode;
            ExpandableView view = getView();
            ExpandableNotificationRow expandableNotificationRow = view instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) view : null;
            if (expandableNotificationRow == null) {
                return;
            }
            ((NotificationMaterialColorEx) this.notificationMaterialColorEx.get()).applyColorModeForRow(expandableNotificationRow, materialColorMode);
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    public void setNotificationBlurMode(NotificationBlurMode notificationBlurMode) {
        NotificationChildrenContainerOverlayEx notificationChildrenContainerOverlayEx;
        NotificationBackgroundViewExt ext;
        NotificationBackgroundViewExt ext2;
        if (this.notificationBlurMode != notificationBlurMode) {
            this.notificationBlurMode = notificationBlurMode;
            ExpandableView view = getView();
            ExpandableNotificationRow expandableNotificationRow = view instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) view : null;
            if (expandableNotificationRow == null) {
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusExpandableNotificationRowExImpl-->".concat("set notificationBlurMode to " + notificationBlurMode + " for key=" + expandableNotificationRow.getKey()));
            }
            if (notificationBlurMode.getNoBlur()) {
                expandableNotificationRow.updateBackgroundColorsOfSelf();
            }
            NotificationBackgroundView notificationBackgroundView = expandableNotificationRow.mBackgroundNormal;
            if (notificationBackgroundView != null && (ext2 = notificationBackgroundView.getExt()) != null) {
                ext2.notifyBlurParamChanged(getNotificationBlurMode());
            }
            ((NotificationMaterialColorEx) this.notificationMaterialColorEx.get()).updateColorOnModeChanged(expandableNotificationRow);
            if (expandableNotificationRow.mIsSummaryWithChildren) {
                for (ExpandableNotificationRow expandableNotificationRow2 : expandableNotificationRow.getAttachedChildren()) {
                    NotificationBackgroundView notificationBackgroundView2 = expandableNotificationRow2.mBackgroundNormal;
                    if (notificationBackgroundView2 != null && (ext = notificationBackgroundView2.getExt()) != null) {
                        ext.notifyBlurParamChanged(getNotificationBlurMode());
                    }
                    ((NotificationMaterialColorEx) this.notificationMaterialColorEx.get()).updateColorOnModeChanged(expandableNotificationRow2);
                }
                NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
                if (childrenContainer == null || (notificationChildrenContainerOverlayEx = childrenContainer.mOverlayEx) == null) {
                    return;
                }
                notificationChildrenContainerOverlayEx.onUiModeChanged();
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setNotificationTime(NotificationContentView notificationContentView, NotificationEntry notificationEntry) {
        StatusBarNotification sbn;
        Notification notification;
        OplusNotificationEntryEx oplusNotificationEntryEx;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            if (notificationEntry == null || (sbn = notificationEntry.getSbn()) == null || (notification = sbn.getNotification()) == null || notificationContentView == null) {
                return;
            }
            notificationContentView.setNotificationWhen(notification.getWhen());
            return;
        }
        if (notificationEntry == null || (oplusNotificationEntryEx = notificationEntry.mNotificationEntryEx) == null) {
            return;
        }
        long updateTime = oplusNotificationEntryEx.getUpdateTime();
        if (notificationContentView != null) {
            notificationContentView.setNotificationWhen(updateTime);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setOplusMcsBg(NotificationEntry notificationEntry, NotificationBackgroundView notificationBackgroundView) {
        NotificationBackgroundViewExt ext;
        if (notificationBackgroundView == null || (ext = notificationBackgroundView.getExt()) == null) {
            return;
        }
        ext.setOplusMcsBg(notificationEntry);
    }

    public final void setRoundness(float f, float f2) {
        RoundableState roundableState;
        RoundableState roundableState2;
        RoundableState roundableState3;
        if (f == f2) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
            if (expandableNotificationRow == null || (roundableState3 = expandableNotificationRow.getRoundableState()) == null) {
                return;
            }
            roundableState3.setRoundness(f, false);
            return;
        }
        ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow2 != null && (roundableState2 = expandableNotificationRow2.getRoundableState()) != null) {
            roundableState2.setTopRoundness(f, false);
        }
        ExpandableNotificationRow expandableNotificationRow3 = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow3 == null || (roundableState = expandableNotificationRow3.getRoundableState()) == null) {
            return;
        }
        roundableState.setBottomRoundness(f2, false);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setTransitionAlpha(float f) {
        ExpandableNotificationRow expandableNotificationRow;
        NotificationChildrenContainerExt ext;
        if (!NotificationMaterialColorExImpl.Companion.isSupported(this.context) || (expandableNotificationRow = (ExpandableNotificationRow) getView()) == null || expandableNotificationRow.mPinnedStatus.isPinned() || expandableNotificationRow.mIsHeadsUp || expandableNotificationRow.getVisibility() != 0 || !expandableNotificationRow.mIsSummaryWithChildren) {
            return;
        }
        float alpha = expandableNotificationRow.getAlpha() * expandableNotificationRow.getTransitionAlpha();
        NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
        if (childrenContainer == null || (ext = childrenContainer.getExt()) == null) {
            return;
        }
        ext.updateSummaryGroupBadgeShadow(alpha);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setTranslationX(float f, ExpandableNotificationRow expandableNotificationRow) {
        NotificationExtButtonView attachedNotificationExtButtonView;
        float fFloatValue;
        if (expandableNotificationRow == null || (attachedNotificationExtButtonView = ExtButtonRowDataKt.getAttachedNotificationExtButtonView(expandableNotificationRow)) == null || attachedNotificationExtButtonView.getVisibility() != 0) {
            return;
        }
        float f2 = Math.abs(expandableNotificationRow.getTranslationX() - f) < 0.5f ? 0.0f : f;
        attachedNotificationExtButtonView.setTranslationX(0.0f);
        float bottomCornerRadius = expandableNotificationRow.getBottomCornerRadius();
        Float fValueOf = Float.valueOf(bottomCornerRadius);
        if (bottomCornerRadius <= 0.0f) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            fFloatValue = fValueOf.floatValue();
        } else {
            float maxRadius = expandableNotificationRow.getMaxRadius();
            Float fValueOf2 = maxRadius > 0.0f ? Float.valueOf(maxRadius) : null;
            fFloatValue = fValueOf2 != null ? fValueOf2.floatValue() : 0.0f;
        }
        attachedNotificationExtButtonView.updateSwipeGeometry(f2, fFloatValue);
        View viewFindViewById = attachedNotificationExtButtonView.findViewById(R.id.notification_ext_button_content);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setPivotX(((expandableNotificationRow.getWidth() / 2.0f) - attachedNotificationExtButtonView.getTranslationX()) - viewFindViewById.getTranslationX());
        viewFindViewById.setPivotY(0.0f);
        if (Math.abs(f2) >= 80.0f) {
            ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
            OplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda2 oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda2 = new OplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda2();
            oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda2.f$0 = expandableNotificationRow;
            oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda2.f$1 = f2;
            oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda2.f$2 = f;
            oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda2.f$3 = fFloatValue;
            oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda2.f$4 = viewFindViewById;
            oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda2.f$5 = attachedNotificationExtButtonView;
            VarHandle.storeStoreFence();
            extButtonDebug.logSwipeFlash(oplusExpandableNotificationRowExImpl$$ExternalSyntheticLambda2);
        }
        expandableNotificationRow.invalidate();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public /* bridge */ /* synthetic */ void setTranslationY(float f, ExpandableNotificationRow expandableNotificationRow) {
        super.setTranslationY(f, expandableNotificationRow);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setUseZoomRadius(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        if (this.useZoomRadius) {
            this.zoomBeginTopRadius = expandableNotificationRow.getTopCornerRadius();
            float bottomCornerRadius = expandableNotificationRow.getBottomCornerRadius();
            this.zoomBeginBottomRadius = bottomCornerRadius;
            if (bottomCornerRadius == 0.0f || this.zoomBeginTopRadius == 0.0f || ScrimUtil.isHighGaussianLevel(expandableNotificationRow.getContext())) {
                float dimensionPixelSize = expandableNotificationRow.getContext().getResources().getDimensionPixelSize(R.dimen.notification_corner_radius);
                this.zoomBeginTopRadius = dimensionPixelSize;
                this.zoomBeginBottomRadius = dimensionPixelSize;
            }
            this.zoomBottomRadius = (int) this.zoomBeginBottomRadius;
            this.zoomTopRadius = (int) this.zoomBeginTopRadius;
        }
        this.useZoomRadius = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setWillLaunchActivity(boolean z) {
        NotificationContentView privateLayout;
        NotificationContentViewExt notificationContentViewExt;
        if (z) {
            setWillLaunchTimestamp(SystemClock.elapsedRealtime());
        }
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        if (expandableNotificationRow == null || (privateLayout = expandableNotificationRow.getPrivateLayout()) == null || (notificationContentViewExt = privateLayout.mExt) == null) {
            return;
        }
        notificationContentViewExt.setWillLaunchActivity(z);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setWillLaunchTimestamp(long j) {
        this.willLaunchTimestamp = j;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void setZoomBundle(Bundle bundle) {
        this.zoomBundle = bundle;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean setZoomExtraWidthForClipping(ExpandableNotificationRow expandableNotificationRow, int i, int i2) {
        if (!this.isZoomAnimating) {
            return false;
        }
        expandableNotificationRow.setExtraWidthForClipping(i - (expandableNotificationRow.getScaleX() * expandableNotificationRow.getWidth()));
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean setZoomTranslationX(ExpandableNotificationRow expandableNotificationRow, float f, float f2) {
        if (!this.isZoomAnimating) {
            return false;
        }
        float scaleX = (((1.0f - expandableNotificationRow.getScaleX()) * expandableNotificationRow.getWidth()) / 2.0f) + (f2 - f);
        if (Math.abs(scaleX) < 1.0f) {
            return true;
        }
        expandableNotificationRow.setTranslationX(scaleX);
        return true;
    }

    public final boolean shouldSkipExpandBtnOnClick() {
        ExpandableNotificationRow expandableNotificationRow;
        View.OnClickListener clickerListener;
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        List<ExpandableNotificationRow> attachedChildren;
        boolean zIsAnimatingToCollapse = ((OplusLockscreenShadeTransitionControllerEx) this.lockscreenShadeTransitionControllerEx.get()).isAnimatingToCollapse();
        boolean zIsCapsuleState = ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).isCapsuleState();
        boolean zIsHeadsUpAnimatorRunning = ((OplusHeadsUpAnimator) ((HeadsUpAnimator) this.headsUpAnimator.get())).isHeadsUpAnimatorRunning();
        ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) getView();
        boolean z = false;
        if (expandableNotificationRow2 != null) {
            if (expandableNotificationRow2.mIsSummaryWithChildren && (attachedChildren = expandableNotificationRow2.getAttachedChildren()) != null && attachedChildren.size() == 1) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "OplusExpandableNotificationRowExImpl-->AttachedChildren is 1, skipExpandBtnOnClick");
                }
            } else if (expandableNotificationRow2.isChildInGroup()) {
                ExpandableNotificationRow notificationParent = expandableNotificationRow2.getNotificationParent();
                float groupExpansionProgress = (notificationParent == null || (oplusExpandableNotificationRowEx = notificationParent.mRowEx) == null) ? 0.0f : oplusExpandableNotificationRowEx.getGroupExpansionProgress();
                boolean zIsChildrenExpandedAnimating = ((OplusExpandableNotificationRowExImpl) expandableNotificationRow2.mRowEx).isChildrenExpandedAnimating();
                if (!expandableNotificationRow2.isGroupExpanded() ? !(!zIsChildrenExpandedAnimating || groupExpansionProgress <= 0.0f || groupExpansionProgress >= 1.0f) : !(!zIsChildrenExpandedAnimating || groupExpansionProgress <= 0.0f || groupExpansionProgress >= 0.8f)) {
                }
            }
            z = true;
        }
        if ((this.ambientState.mStatusBarState != 0 && (zIsAnimatingToCollapse || zIsCapsuleState)) || zIsHeadsUpAnimatorRunning || z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(",isGroupExpandingSkip=", "OplusExpandableNotificationRowExImpl-->", TextFieldImplKt$$ExternalSyntheticOutline0.m("shouldSkipExpandBtnOnClick isAnimatingToCollapse = ", ",isCapsuleState = ", "  isHeadsUpAnimatorRunning = ", zIsAnimatingToCollapse, zIsCapsuleState), zIsHeadsUpAnimatorRunning, z));
            }
            return true;
        }
        boolean disablePullStatusBar = ((PanelPullHelper) this.pullHelper.get()).getDisablePullStatusBar(Boolean.valueOf(((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS()));
        if (disablePullStatusBar && (expandableNotificationRow = (ExpandableNotificationRow) getView()) != null && (clickerListener = expandableNotificationRow.getClickerListener()) != null) {
            clickerListener.onClick(getView());
        }
        return disablePullStatusBar;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean shouldUpdateBackgroundWhenRemove(NotificationChildrenContainer notificationChildrenContainer) {
        if (notificationChildrenContainer.getNotificationChildCount() != 1) {
            return false;
        }
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = (NotificationStackScrollLayoutExt) DependencyEx.sDependency.getDependency(NotificationStackScrollLayoutExt.class);
        return notificationStackScrollLayoutExt == null || !((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayoutExt).isClearAll;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public boolean snapBackIfNeeded(ExpandableNotificationRow expandableNotificationRow) {
        if (!expandableNotificationRow.mIsSummaryWithChildren) {
            return false;
        }
        NotificationMenuRowPlugin provider = expandableNotificationRow.getProvider();
        NotificationMenuRow notificationMenuRow = provider instanceof NotificationMenuRow ? (NotificationMenuRow) provider : null;
        if (notificationMenuRow == null || !notificationMenuRow.isMenuVisible() || expandableNotificationRow.getTranslation() == 0.0f) {
            return false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("Snap child, because menu visible, translation=", expandableNotificationRow.getTranslation(), "OplusExpandableNotificationRowExImpl-->", "SystemUi--Notification");
        }
        ((NotificationStackScrollLayoutControllerExt) this.nsslControllerExt.get()).snapChildIfNeeded(expandableNotificationRow, true, 0.0f);
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void updateContentHeight(NotificationContentView notificationContentView, int i, int i2) {
        if (i != 0 || i2 <= 0) {
            return;
        }
        notificationContentView.setContentHeight(i2);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void updateDragViewLocation(ImageView imageView, int i, ExpandableNotificationRow expandableNotificationRow) throws Resources.NotFoundException {
        if (imageView != null) {
            imageView.setTranslationY((i - imageView.getMeasuredHeight()) - imageView.getContext().getResources().getDimensionPixelSize(R.dimen.notification_headsup_bottom));
            getView();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void updateDragViewState(ExpandableNotificationRow expandableNotificationRow) {
        if (expandableNotificationRow == null || expandableNotificationRow.getEntry() == null) {
            return;
        }
        if (expandableNotificationRow.mRowEx.getDragView() == null) {
            OplusNotificationLogger.logNotificationZOOM(TAG, "updateDragViewState dragView null");
            return;
        }
        StatusBarNotification sbn = expandableNotificationRow.getEntry().getSbn();
        boolean zIsPinned = expandableNotificationRow.mPinnedStatus.isPinned();
        PendingIntent defaultIntent = OpNotificationUtils.getDefaultIntent(sbn.getNotification());
        Bundle supportZoomBundle = zIsPinned ? OpNotificationUtils.getSupportZoomBundle(this.context, expandableNotificationRow.getEntry(), defaultIntent, true, false) : null;
        boolean z = supportZoomBundle != null;
        expandableNotificationRow.mRowEx.setZoomBundle(supportZoomBundle);
        Intent intent = defaultIntent != null ? defaultIntent.getIntent() : null;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updateDragViewState showZoom=", " isPinned=", " pendingIntent=", z, zIsPinned);
        sbM.append(intent);
        OplusNotificationLogger.logNotificationZOOM(TAG, sbM.toString());
        updateZoomViewVisible(expandableNotificationRow, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateEncryptPublicContentView() {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl.updateEncryptPublicContentView():boolean");
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void updateExpandButtons(NotificationContentView notificationContentView, boolean z) {
        if (notificationContentView != null) {
            notificationContentView.updateExpandButtonsDuringLayout(z, false);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void updateExtButton(ExpandableNotificationRow expandableNotificationRow) {
        ((ExtButtonController) this.extButtonController.get()).update(expandableNotificationRow);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void updateLayoutExpanded(boolean z, boolean z2, GroupExpansionManager groupExpansionManager, NotificationEntry notificationEntry) {
        if (z && z2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusExpandableNotificationRowExImpl-->updateLayoutExpanded");
            }
            ((GroupExpansionManagerImpl) groupExpansionManager).setGroupExpanded(notificationEntry.getRow().getEntryAdapter(), false);
            ExpandableNotificationRow row = notificationEntry.getRow();
            if (row != null) {
                this.headsUpManagerPhone.setExpanded(notificationEntry.getKey(), row, false);
            }
        }
    }

    public final void updateShouldEncrypted() {
        NotificationEntry entry;
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        this._shouldEncrypted = (expandableNotificationRow == null || (entry = expandableNotificationRow.getEntry()) == null) ? null : Boolean.valueOf(PrivacyHelper.needEncrypted$default(this.privacyHelper, entry.getSbn().getPackageName(), entry.getSbn().getUid(), entry.getKey(), entry, 16));
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void updateSnoozeItem(NotificationMenuRowPlugin notificationMenuRowPlugin) {
        if (notificationMenuRowPlugin instanceof NotificationMenuRow) {
            NotificationMenuRowExt notificationMenuRowExt = ((NotificationMenuRow) notificationMenuRowPlugin).mNotificationMenuRowExt;
            boolean z = this.notificationCenterHelper.isShowNotificationSnooze;
            notificationMenuRowExt.getClass();
        }
    }

    public final void updateZoomViewVisible(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        if (!z) {
            resetNotificationForZoom(expandableNotificationRow);
        }
        if (z == this.isZoomDragable) {
            return;
        }
        this.isZoomDragable = z;
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = expandableNotificationRow.mRowEx;
        if (z) {
            ImageView dragView = oplusExpandableNotificationRowEx.getDragView();
            if (dragView != null) {
                dragView.setVisibility(0);
                return;
            }
            return;
        }
        ImageView dragView2 = oplusExpandableNotificationRowEx.getDragView();
        if (dragView2 != null) {
            dragView2.setVisibility(8);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx
    public void updateLayoutExpanded(boolean z, boolean z2, GroupExpansionManager groupExpansionManager, EntryAdapter entryAdapter) {
        if (z && z2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusExpandableNotificationRowExImpl-->updateLayoutExpanded");
            }
            ((GroupExpansionManagerImpl) groupExpansionManager).setGroupExpanded(entryAdapter, false);
            ExpandableNotificationRow row = entryAdapter.getRow();
            if (row != null) {
                this.headsUpManagerPhone.setExpanded(entryAdapter.getKey(), row, false);
            }
        }
    }
}
