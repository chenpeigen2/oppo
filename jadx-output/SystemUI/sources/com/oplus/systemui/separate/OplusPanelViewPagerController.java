package com.oplus.systemui.separate;

import android.content.res.Configuration;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.internal.policy.SystemBarUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.panelanimation.LevelPositionAlgorithm;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.separate.OplusSimpleQSManager;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.shade.PanelType;
import com.android.systemui.shade.QuickSettingsControllerEx;
import com.android.systemui.shade.QuickSettingsControllerImpl;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.JankUtils;
import com.android.systemui.util.ViewController;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplus.systemui.qs.base.util.SeparateStaticInfo;
import com.oplus.systemui.separate.animation.OplusSlidSwitchAnimation;
import com.oplus.systemui.separate.data.repository.OplusPanelModeRepository;
import com.oplus.systemui.separate.event.OplusAxisSwipeDetector;
import com.oplus.systemui.separate.event.OplusSwipeDetector;
import com.oplus.systemui.separate.event.QueueEventProcesser;
import com.oplus.systemui.statusbar.SysUiStateControllerImpl;
import com.oplus.systemui.statusbar.notification.helper.PanelPullHelper;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplusos.systemui.common.util.GlobalUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPanelViewPagerController extends ViewController implements OplusAxisSwipeDetector.ScrollListener {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusPanelViewPagerController";
    private CentralSurfaces centralSurfaces;
    public float currentNotifyFraction;
    public float currentQsFraction;
    private OplusAxisSwipeDetector detector;
    private SeparateQSStatisicUtil.EXPANDED downExpanded;
    public boolean downOnRight;
    public boolean downOnYHotArea;
    public boolean forceIntercept;
    private final Set<OplusSlidSwitchAnimation.FractionChangeListener> fractionListeners;
    public boolean hasCalledDownEvent;
    public boolean hasDispatchedEventToChild;
    private SeparateQSStatisicUtil.EXPANDED horizontalSwitchFrom;
    public float initTranslationX;
    public boolean isLastUpToExpand;
    public boolean isOverScroll;
    public boolean isScrollYTracking;
    public boolean isTargetPageUpdate;
    private final KeyguardBypassController keyguardBypassController;
    private final KeyguardStateController keyguardStateController;
    private SeparateQSStatisicUtil.EXPANDED lastDownExpanded;
    public boolean lastHorizontalScrollNext;
    private final Lazy levelPositionAlgorithm;
    private final QsCenterModeSelectDialogController modeSelectGuideDialog;
    private OplusSlidSwitchAnimation.FractionChangeListener notificationFractionListener;
    private NotificationHotAreaHelper notificationHotAreaHelper;
    private NotificationPanelView notificationPanelView;
    private final NotificationPanelViewController notificationPanelViewController;
    private final NotificationStackScrollLayoutController notificationStackScrollLayoutController;
    private final OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionController;
    private final PanelAnimationEx panelAnimationEx;
    private final OplusPanelViewPagerController$panelAnimationFractionListener$1 panelAnimationFractionListener;
    private final int[] panelHitTestLoc;
    private final OplusPanelModeRepository panelModeRepository;
    private final Lazy pullHelper;
    private OplusSlidSwitchAnimation.FractionChangeListener qsFractionListener;
    private View qsPanelView;
    private QueueEventProcesser.OplusQueueMotionEvent queueDownEvent;
    private final QuickSettingsControllerEx quickSettingsControllerEx;
    private final QuickSettingsControllerImpl quickSettingsControllerImpl;
    public float screenWidth;
    private final OplusSeparateQSManager separateQSManager;
    private final OplusPanelViewPagerController$separateQSPluginListener$1 separateQSPluginListener;
    public boolean skipHorizontalScrollResetFromShadeLocked;
    public boolean skipQsToNotifyScrollForVerticalHandoff;
    private final OplusSlidSwitchAnimation slidSwitchAnimation;
    private SeparateStaticInfo staticInfo;
    public int statusBarHeight;
    private final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    public int statusBarLocationOnScreenY;
    private final StatusBarStateController statusBarStateController;
    private final OplusPanelViewPagerController$statusBarStateListener$1 statusBarStateListener;
    private final OplusPanelViewPagerController$sysStateControllerListener$1 sysStateControllerListener;
    private final SysUiStateControllerImpl sysUiStateController;
    private PageType targetPage;
    private final Function2 translationChangedCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class PageType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PageType[] $VALUES;
        public static final PageType NOTIFICATION;
        public static final PageType QS;

        static {
            PageType pageType = new PageType("NOTIFICATION", 0);
            NOTIFICATION = pageType;
            PageType pageType2 = new PageType("QS", 1);
            QS = pageType2;
            PageType[] pageTypeArr = {pageType, pageType2};
            $VALUES = pageTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pageTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static PageType valueOf(String str) {
            return (PageType) Enum.valueOf(PageType.class, str);
        }

        public static PageType[] values() {
            return (PageType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class TouchHandler implements Gefingerpoken {
        public boolean ignoringOccludeGesture;
        public long lastTouchDownTime;
        public /* synthetic */ OplusPanelViewPagerController this$0;

        public final boolean ignoreTouchEventInOcclude(MotionEvent motionEvent) {
            if (this.ignoringOccludeGesture) {
                if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                    return true;
                }
                this.ignoringOccludeGesture = false;
                return true;
            }
            OplusPanelViewPagerController oplusPanelViewPagerController = this.this$0;
            if (motionEvent.getActionMasked() == 0) {
                boolean zIsFullyCollapsed = ((Boolean) oplusPanelViewPagerController.panelModeRepository.getEnableSeparateNotificationAndQS().getValue()).booleanValue() ? oplusPanelViewPagerController.notificationPanelViewController.isFullyCollapsed() && oplusPanelViewPagerController.separateQSManager.isFullyCollapsed() : oplusPanelViewPagerController.notificationPanelViewController.isFullyCollapsed();
                if (((KeyguardStateControllerImpl) oplusPanelViewPagerController.keyguardStateController).mOccluded && motionEvent.getRawY() > oplusPanelViewPagerController.statusBarHeight && (oplusPanelViewPagerController.notificationPanelViewController.isOnKeyguard() || zIsFullyCollapsed)) {
                    this.ignoringOccludeGesture = true;
                    return true;
                }
            }
            return false;
        }

        public final boolean isDisablePullQS() {
            OplusPanelViewPagerController oplusPanelViewPagerController = this.this$0;
            CentralSurfaces centralSurfaces = oplusPanelViewPagerController.centralSurfaces;
            return centralSurfaces != null && ((CentralSurfacesImpl) centralSurfaces).isKeyguardShowing() && ((PanelPullHelper) oplusPanelViewPagerController.pullHelper.get()).getDisablePullStatusBar(Boolean.FALSE);
        }

        /* JADX WARN: Removed duplicated region for block: B:145:0x02ad  */
        /* JADX WARN: Removed duplicated region for block: B:147:0x02b8  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01c1  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x01f7  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x01fd  */
        @Override // com.android.systemui.Gefingerpoken
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onInterceptTouchEvent(android.view.MotionEvent r20) {
            /*
                Method dump skipped, instructions count: 770
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.OplusPanelViewPagerController.TouchHandler.onInterceptTouchEvent(android.view.MotionEvent):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:107:0x01bf  */
        /* JADX WARN: Removed duplicated region for block: B:128:0x025b  */
        @Override // com.android.systemui.Gefingerpoken
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onTouchEvent(android.view.MotionEvent r20) {
            /*
                Method dump skipped, instructions count: 625
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.OplusPanelViewPagerController.TouchHandler.onTouchEvent(android.view.MotionEvent):boolean");
        }

        public final void reset$6() {
            OplusPanelViewPagerController oplusPanelViewPagerController = this.this$0;
            oplusPanelViewPagerController.isLastUpToExpand = false;
            oplusPanelViewPagerController.forceIntercept = false;
            oplusPanelViewPagerController.hasCalledDownEvent = false;
            oplusPanelViewPagerController.hasDispatchedEventToChild = false;
            this.ignoringOccludeGesture = false;
            QueueEventProcesser.OplusQueueMotionEvent oplusQueueMotionEvent = oplusPanelViewPagerController.queueDownEvent;
            oplusQueueMotionEvent.isValid = false;
            oplusQueueMotionEvent.dispatchDownEvent = false;
            oplusQueueMotionEvent.pointerIndex = -1;
            oplusPanelViewPagerController.clearProgressiveDownEvent();
            LogUtil.i$default(LogUtil.TAG_QS, OplusPanelViewPagerController.TAG, "reset", null, 8);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.separate.OplusPanelViewPagerController$onInit$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements OplusSlidSwitchAnimation.FractionChangeListener, ViewController.OnConfigurationChangedListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusPanelViewPagerController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.util.ViewController.OnConfigurationChangedListener
        public void onConfigurationChange(Configuration configuration) {
            OplusPanelViewPagerController oplusPanelViewPagerController = this.this$0;
            oplusPanelViewPagerController.finishAndResetHorizontalScroll("onConfigurationChange", true);
            oplusPanelViewPagerController.slidSwitchAnimation.getHorizontalTranslationValue().updateConfig(oplusPanelViewPagerController.getContext());
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusPanelViewPagerController-->onConfigurationChange");
            }
        }

        @Override // com.oplus.systemui.separate.animation.OplusSlidSwitchAnimation.FractionChangeListener
        public void onFractionChangeFinished(boolean z) {
            int i = 0;
            int i2 = 1;
            switch (this.$r8$classId) {
                case 1:
                    OplusPanelViewPagerController oplusPanelViewPagerController = this.this$0;
                    LogUtil.i$default(LogUtil.TAG_QS, OplusPanelViewPagerController.TAG, "qsFractionListener onScrollYEnd onFractionChangeFinished shouldScrollToNext=" + z + " downExpanded=" + oplusPanelViewPagerController.downExpanded + "}", null, 8);
                    if (!z) {
                        OplusSeparateQSManager oplusSeparateQSManager = oplusPanelViewPagerController.separateQSManager;
                        OplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda0 oplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda0 = new OplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda0(i);
                        oplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda0.f$0 = oplusPanelViewPagerController;
                        oplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda0.f$1 = this;
                        VarHandle.storeStoreFence();
                        OplusSeparateQSManager.collapseQSPanel$default(oplusSeparateQSManager, true, true, false, oplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda0, 4);
                        oplusPanelViewPagerController.targetPage = PageType.NOTIFICATION;
                        break;
                    } else {
                        oplusPanelViewPagerController.fractionListeners.clear();
                        oplusPanelViewPagerController.notificationPanelViewController.collapseNotifPanelWithoutAnimate();
                        oplusPanelViewPagerController.separateQSManager.forceSyncBlurFraction(1.0f);
                        resetView();
                        oplusPanelViewPagerController.targetPage = PageType.QS;
                        TemporarilyInfoManager.Companion.getInstance().setStarted(true);
                        oplusPanelViewPagerController.slidSwitchAnimation.getHorizontalTranslationValue().getProgressiveController().skipToEnd();
                        if (!oplusPanelViewPagerController.staticInfo.getDisuse() && oplusPanelViewPagerController.staticInfo.getFrom() == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION) {
                            oplusPanelViewPagerController.staticInfo.setOpType(SeparateQSStatisicUtil.OPTYPE_SCROLL_TOPTOBOTTOM);
                            oplusPanelViewPagerController.onTrackComm(SeparateQSStatisicUtil.EXPANDED.QS);
                            break;
                        }
                    }
                    break;
                default:
                    OplusPanelViewPagerController oplusPanelViewPagerController2 = this.this$0;
                    LogUtil.i$default(LogUtil.TAG_QS, OplusPanelViewPagerController.TAG, "notificationFractionListener onScrollYEnd onFractionChangeFinished shouldScrollToNext=" + z + " downExpanded=" + oplusPanelViewPagerController2.downExpanded + "}", null, 8);
                    if (!z) {
                        oplusPanelViewPagerController2.notificationPanelViewController.collapse(false, 1.0f, "onScrollYEnd");
                        break;
                    } else {
                        oplusPanelViewPagerController2.fractionListeners.clear();
                        OplusSeparateQSManager oplusSeparateQSManager2 = oplusPanelViewPagerController2.separateQSManager;
                        OplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda0 oplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda02 = new OplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda0(i2);
                        oplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda02.f$1 = this;
                        oplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda02.f$0 = oplusPanelViewPagerController2;
                        VarHandle.storeStoreFence();
                        OplusSeparateQSManager.collapseQSPanel$default(oplusSeparateQSManager2, false, true, false, oplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda02, 4);
                        oplusPanelViewPagerController2.panelAnimationEx.getPanelExpandFraction().forceSyncBlurFraction(1.0f);
                        oplusPanelViewPagerController2.targetPage = PageType.NOTIFICATION;
                        if (!oplusPanelViewPagerController2.staticInfo.getDisuse() && oplusPanelViewPagerController2.staticInfo.getFrom() == SeparateQSStatisicUtil.EXPANDED.QS) {
                            oplusPanelViewPagerController2.staticInfo.setOpType(SeparateQSStatisicUtil.OPTYPE_SCROLL_TOPTOBOTTOM);
                            oplusPanelViewPagerController2.onTrackComm(SeparateQSStatisicUtil.EXPANDED.NOTIFICATION);
                            break;
                        }
                    }
                    break;
            }
        }

        @Override // com.oplus.systemui.separate.animation.OplusSlidSwitchAnimation.FractionChangeListener
        public void onFractionChanged(float f) {
            switch (this.$r8$classId) {
                case 1:
                    OplusPanelViewPagerController oplusPanelViewPagerController = this.this$0;
                    NotificationPanelView notificationPanelView = oplusPanelViewPagerController.notificationPanelView;
                    if (notificationPanelView != null) {
                        OplusPanelViewPagerController.access$setAlphaForScrollYByFraction(oplusPanelViewPagerController, notificationPanelView, f);
                        break;
                    }
                    break;
                default:
                    OplusPanelViewPagerController oplusPanelViewPagerController2 = this.this$0;
                    View view = oplusPanelViewPagerController2.qsPanelView;
                    if (view != null) {
                        OplusPanelViewPagerController.access$setAlphaForScrollYByFraction(oplusPanelViewPagerController2, view, f);
                        break;
                    }
                    break;
            }
        }

        public void resetView() {
            OplusPanelViewPagerController oplusPanelViewPagerController = this.this$0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusPanelViewPagerController-->resetView notificationPanelView");
            }
            NotificationPanelView notificationPanelView = oplusPanelViewPagerController.notificationPanelView;
            if (notificationPanelView != null) {
                notificationPanelView.setAlpha(1.0f);
            }
            NotificationPanelView notificationPanelView2 = oplusPanelViewPagerController.notificationPanelView;
            if (notificationPanelView2 != null) {
                notificationPanelView2.setScaleX(1.0f);
            }
            NotificationPanelView notificationPanelView3 = oplusPanelViewPagerController.notificationPanelView;
            if (notificationPanelView3 != null) {
                notificationPanelView3.setScaleY(1.0f);
            }
            oplusPanelViewPagerController.fractionListeners.clear();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.separate.OplusPanelViewPagerController$onViewAttached$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C22451 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.separate.OplusPanelViewPagerController$onViewAttached$1$1, reason: invalid class name and collision with other inner class name */
        final class C08851 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ OplusPanelViewPagerController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.separate.OplusPanelViewPagerController$onViewAttached$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C08861 implements FlowCollector {
                public /* synthetic */ OplusPanelViewPagerController this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    LogUtil.i$default(LogUtil.TAG_QS, OplusPanelViewPagerController.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("separate mode change: ", zBooleanValue), null, 8);
                    OplusPanelViewPagerController oplusPanelViewPagerController = this.this$0;
                    oplusPanelViewPagerController.loadQSPanelView(zBooleanValue);
                    CentralSurfaces centralSurfaces = oplusPanelViewPagerController.centralSurfaces;
                    if (centralSurfaces != null) {
                        ((CentralSurfacesImpl) centralSurfaces).reloadQSFragment(false);
                    }
                    if (zBooleanValue) {
                        oplusPanelViewPagerController.quickSettingsControllerImpl.setExpansionEnabledPolicy(false);
                    }
                    oplusPanelViewPagerController.separateQSManager.onSeparateModeChange(zBooleanValue);
                    SeparateQSStatisicUtil.qsEnabled = zBooleanValue;
                    QsStatisticUtil.qsEnabled = zBooleanValue;
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08851(OplusPanelViewPagerController oplusPanelViewPagerController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusPanelViewPagerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C08851(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08851) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow enableSeparateNotificationAndQS = this.this$0.panelModeRepository.getEnableSeparateNotificationAndQS();
                    OplusPanelViewPagerController oplusPanelViewPagerController = this.this$0;
                    C08861 c08861 = new C08861();
                    c08861.this$0 = oplusPanelViewPagerController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (enableSeparateNotificationAndQS.collect(c08861, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        public C22451(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C22451 c22451 = OplusPanelViewPagerController.this.new C22451((Continuation) obj3);
            c22451.L$0 = (LifecycleOwner) obj;
            return c22451.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C08851 c08851 = new C08851(OplusPanelViewPagerController.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c08851, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static Unit $r8$lambda$AwoXKvl40h4fYsMvvtf4l4Q42nQ(OplusPanelViewPagerController oplusPanelViewPagerController, float f, boolean z, SeparateQSStatisicUtil.EXPANDED expanded, boolean z2, boolean z3) {
        if (z3) {
            oplusPanelViewPagerController.skipQsToNotifyScrollForVerticalHandoff = false;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusPanelViewPagerController-->flingHorizontalTranslationToState onEnd as cancel");
            }
        } else {
            oplusPanelViewPagerController.notificationStackScrollLayoutController.getView().mExt.setHorizontalSwitchState(false);
            oplusPanelViewPagerController.skipQsToNotifyScrollForVerticalHandoff = false;
            boolean z4 = oplusPanelViewPagerController.currentNotifyFraction > 0.0f && oplusPanelViewPagerController.currentQsFraction > 0.0f;
            SeparateQSStatisicUtil.EXPANDED expanded2 = oplusPanelViewPagerController.downExpanded;
            SeparateQSStatisicUtil.EXPANDED expanded3 = oplusPanelViewPagerController.lastDownExpanded;
            String qSAndNPVCTranslationX = oplusPanelViewPagerController.getQSAndNPVCTranslationX();
            PageType pageType = oplusPanelViewPagerController.targetPage;
            StringBuilder sb = new StringBuilder("handleHorizontalTranslationFinished downExpanded=");
            sb.append(expanded2);
            sb.append(" ");
            sb.append(expanded3);
            sb.append(" isBothShowing=");
            sb.append(z4);
            sb.append(" downExpandedAtFlingStart=");
            sb.append(expanded);
            sb.append(" isPanelExpanded=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(" scrollToNext=", " displacement=", sb, z2, z);
            sb.append(f);
            sb.append(" ");
            sb.append(qSAndNPVCTranslationX);
            sb.append(" targetPage=");
            sb.append(pageType);
            LogUtil.i$default(LogUtil.TAG_QS, TAG, sb.toString(), null, 8);
            int iOrdinal = expanded.ordinal();
            if (iOrdinal == 1) {
                boolean z5 = z4 && !oplusPanelViewPagerController.isScrollYing();
                JankUtils.gfxSceneEnd(oplusPanelViewPagerController.getContext(), 22);
                if (!z || oplusPanelViewPagerController.isKeyguardVisible$1()) {
                    oplusPanelViewPagerController.targetPage = PageType.NOTIFICATION;
                    oplusPanelViewPagerController.downExpanded = SeparateQSStatisicUtil.EXPANDED.NOTIFICATION;
                    if (z2 && z5) {
                        OplusSeparateQSManager oplusSeparateQSManager = oplusPanelViewPagerController.separateQSManager;
                        OplusPanelViewPagerController$$ExternalSyntheticLambda2 oplusPanelViewPagerController$$ExternalSyntheticLambda2 = new OplusPanelViewPagerController$$ExternalSyntheticLambda2(0);
                        oplusPanelViewPagerController$$ExternalSyntheticLambda2.f$0 = oplusPanelViewPagerController;
                        VarHandle.storeStoreFence();
                        OplusSeparateQSManager.collapseQSPanel$default(oplusSeparateQSManager, false, true, false, oplusPanelViewPagerController$$ExternalSyntheticLambda2, 4);
                    } else {
                        oplusPanelViewPagerController.resetHorizontalTranslationView();
                    }
                    if (!z) {
                        ((LevelPositionAlgorithm) oplusPanelViewPagerController.levelPositionAlgorithm.get()).releaseAlgorithm(0.0f);
                    }
                } else {
                    oplusPanelViewPagerController.targetPage = PageType.QS;
                    if (z2 && z5) {
                        oplusPanelViewPagerController.notificationPanelViewController.collapseNotifPanelWithoutAnimate();
                    }
                    oplusPanelViewPagerController.resetHorizontalTranslationView();
                    SeparateQSStatisicUtil.EXPANDED expanded4 = SeparateQSStatisicUtil.EXPANDED.QS;
                    oplusPanelViewPagerController.downExpanded = expanded4;
                    if (!oplusPanelViewPagerController.staticInfo.getDisuse() && oplusPanelViewPagerController.staticInfo.getFrom() == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION) {
                        oplusPanelViewPagerController.staticInfo.setOpType(SeparateQSStatisicUtil.OPTYPE_SCROLL_RIGHTTOLEFT);
                        oplusPanelViewPagerController.onTrackComm(expanded4);
                    }
                    TemporarilyInfoManager.Companion.getInstance().setStarted(true);
                }
                OplusAxisSwipeDetector oplusAxisSwipeDetector = oplusPanelViewPagerController.detector;
                if (oplusAxisSwipeDetector != null) {
                    oplusAxisSwipeDetector.updateInXOverScrollHotAreaIfNeeded();
                }
            } else if (iOrdinal == 2) {
                boolean z6 = z4 && !oplusPanelViewPagerController.isScrollYing();
                JankUtils.gfxSceneEnd(oplusPanelViewPagerController.getContext(), 23);
                if (z || oplusPanelViewPagerController.isKeyguardVisible$1()) {
                    oplusPanelViewPagerController.targetPage = PageType.NOTIFICATION;
                    if (z2 && z6) {
                        OplusSeparateQSManager oplusSeparateQSManager2 = oplusPanelViewPagerController.separateQSManager;
                        OplusPanelViewPagerController$$ExternalSyntheticLambda2 oplusPanelViewPagerController$$ExternalSyntheticLambda22 = new OplusPanelViewPagerController$$ExternalSyntheticLambda2(1);
                        oplusPanelViewPagerController$$ExternalSyntheticLambda22.f$0 = oplusPanelViewPagerController;
                        VarHandle.storeStoreFence();
                        OplusSeparateQSManager.collapseQSPanel$default(oplusSeparateQSManager2, false, true, false, oplusPanelViewPagerController$$ExternalSyntheticLambda22, 4);
                    } else {
                        oplusPanelViewPagerController.resetHorizontalTranslationView();
                    }
                    SeparateQSStatisicUtil.EXPANDED expanded5 = SeparateQSStatisicUtil.EXPANDED.NOTIFICATION;
                    oplusPanelViewPagerController.downExpanded = expanded5;
                    if (!oplusPanelViewPagerController.staticInfo.getDisuse() && oplusPanelViewPagerController.staticInfo.getFrom() == SeparateQSStatisicUtil.EXPANDED.QS) {
                        oplusPanelViewPagerController.staticInfo.setOpType(SeparateQSStatisicUtil.OPTYPE_SCROLL_LEFTTORIGHT);
                        oplusPanelViewPagerController.onTrackComm(expanded5);
                    }
                } else {
                    oplusPanelViewPagerController.targetPage = PageType.QS;
                    oplusPanelViewPagerController.downExpanded = SeparateQSStatisicUtil.EXPANDED.QS;
                    if (z2 && z6) {
                        oplusPanelViewPagerController.notificationPanelViewController.collapseNotifPanelWithoutAnimate();
                    }
                    oplusPanelViewPagerController.resetHorizontalTranslationView();
                    TemporarilyInfoManager.Companion.getInstance().setStarted(true);
                }
                OplusAxisSwipeDetector oplusAxisSwipeDetector2 = oplusPanelViewPagerController.detector;
                if (oplusAxisSwipeDetector2 != null) {
                    oplusAxisSwipeDetector2.updateInXOverScrollHotAreaIfNeeded();
                }
            }
            OplusSlidSwitchAnimation.HorizontalTranslationValue horizontalTranslationValue = oplusPanelViewPagerController.slidSwitchAnimation.getHorizontalTranslationValue();
            horizontalTranslationValue.getClass();
            LogUtil.i$default(LogUtil.TAG_QS, "ScrollTranslationValue", "reset", null, 8);
            horizontalTranslationValue.waitForBlocking = false;
            horizontalTranslationValue.scrollingToMax = false;
            horizontalTranslationValue.scrollingToMin = false;
            boolean zIsRunning = oplusPanelViewPagerController.slidSwitchAnimation.getHorizontalTranslationValue().isRunning();
            if (!zIsRunning) {
                oplusPanelViewPagerController.lastDownExpanded = SeparateQSStatisicUtil.EXPANDED.NONE;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("flingHorizontalTranslationToState onEnd isRunning=", "OplusPanelViewPagerController-->", "SystemUi--QuickSettings", zIsRunning);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public OplusPanelViewPagerController(OplusPanelViewPager oplusPanelViewPager, OplusSeparateQSManager oplusSeparateQSManager, NotificationPanelViewController notificationPanelViewController, OplusPanelModeRepository oplusPanelModeRepository, QuickSettingsControllerEx quickSettingsControllerEx, QuickSettingsControllerImpl quickSettingsControllerImpl, OplusSlidSwitchAnimation oplusSlidSwitchAnimation, KeyguardBypassController keyguardBypassController, Lazy lazy, StatusBarKeyguardViewManager statusBarKeyguardViewManager, StatusBarStateController statusBarStateController, NotificationStackScrollLayoutController notificationStackScrollLayoutController, QsCenterModeSelectDialogController qsCenterModeSelectDialogController, KeyguardStateController keyguardStateController, OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx, PanelAnimationEx panelAnimationEx, SysUiStateControllerImpl sysUiStateControllerImpl, Lazy lazy2) {
        super(oplusPanelViewPager);
        this.separateQSManager = oplusSeparateQSManager;
        this.notificationPanelViewController = notificationPanelViewController;
        this.panelModeRepository = oplusPanelModeRepository;
        this.quickSettingsControllerEx = quickSettingsControllerEx;
        this.quickSettingsControllerImpl = quickSettingsControllerImpl;
        this.slidSwitchAnimation = oplusSlidSwitchAnimation;
        this.keyguardBypassController = keyguardBypassController;
        this.pullHelper = lazy;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.statusBarStateController = statusBarStateController;
        this.notificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.modeSelectGuideDialog = qsCenterModeSelectDialogController;
        this.keyguardStateController = keyguardStateController;
        this.oplusLockscreenShadeTransitionController = oplusLockscreenShadeTransitionControllerEx;
        this.panelAnimationEx = panelAnimationEx;
        this.sysUiStateController = sysUiStateControllerImpl;
        this.levelPositionAlgorithm = lazy2;
        qsCenterModeSelectDialogController.init();
        this.targetPage = PageType.NOTIFICATION;
        SeparateQSStatisicUtil.EXPANDED expanded = SeparateQSStatisicUtil.EXPANDED.NONE;
        this.downExpanded = expanded;
        this.lastDownExpanded = expanded;
        this.horizontalSwitchFrom = expanded;
        this.screenWidth = 1.0f;
        this.staticInfo = new SeparateStaticInfo();
        this.fractionListeners = new LinkedHashSet();
        this.queueDownEvent = new QueueEventProcesser.OplusQueueMotionEvent();
        this.panelHitTestLoc = new int[2];
        this.translationChangedCallback = new OplusPanelViewPagerController$$ExternalSyntheticLambda0();
        OplusPanelViewPagerController$separateQSPluginListener$1 oplusPanelViewPagerController$separateQSPluginListener$1 = new OplusPanelViewPagerController$separateQSPluginListener$1();
        oplusPanelViewPagerController$separateQSPluginListener$1.this$0 = this;
        oplusPanelViewPagerController$separateQSPluginListener$1.$panelViewPager = oplusPanelViewPager;
        VarHandle.storeStoreFence();
        this.separateQSPluginListener = oplusPanelViewPagerController$separateQSPluginListener$1;
        OplusPanelViewPagerController$statusBarStateListener$1 oplusPanelViewPagerController$statusBarStateListener$1 = new OplusPanelViewPagerController$statusBarStateListener$1();
        oplusPanelViewPagerController$statusBarStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateListener = oplusPanelViewPagerController$statusBarStateListener$1;
        OplusPanelViewPagerController$sysStateControllerListener$1 oplusPanelViewPagerController$sysStateControllerListener$1 = new OplusPanelViewPagerController$sysStateControllerListener$1();
        oplusPanelViewPagerController$sysStateControllerListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sysStateControllerListener = oplusPanelViewPagerController$sysStateControllerListener$1;
        OplusPanelViewPagerController$panelAnimationFractionListener$1 oplusPanelViewPagerController$panelAnimationFractionListener$1 = new OplusPanelViewPagerController$panelAnimationFractionListener$1();
        oplusPanelViewPagerController$panelAnimationFractionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.panelAnimationFractionListener = oplusPanelViewPagerController$panelAnimationFractionListener$1;
    }

    public static final boolean access$canScrollToQSOnKeyguard(OplusPanelViewPagerController oplusPanelViewPagerController) {
        if (oplusPanelViewPagerController.isKeyGuardVisibleAndNotPassEnabled()) {
            return (!oplusPanelViewPagerController.isKeyguardVisible$1() || oplusPanelViewPagerController.notificationPanelViewController.isOnKeyguard()) && oplusPanelViewPagerController.downExpanded == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION && !oplusPanelViewPagerController.separateQSManager.isFullyExpanded() && !((PanelPullHelper) oplusPanelViewPagerController.pullHelper.get()).getDisablePullStatusBar(Boolean.FALSE) && oplusPanelViewPagerController.getDownOnQsArea() && oplusPanelViewPagerController.downOnYHotArea;
        }
        return false;
    }

    public static final boolean access$isMultipleFingersEventFromShade(OplusPanelViewPagerController oplusPanelViewPagerController, MotionEvent motionEvent) {
        Long statusBarEventDownTime = oplusPanelViewPagerController.notificationPanelViewController.getExt().getStatusBarEventDownTime();
        if (statusBarEventDownTime != null) {
            return motionEvent.getPointerId(motionEvent.getActionIndex()) > 0 && statusBarEventDownTime.longValue() != motionEvent.getDownTime();
        }
        return false;
    }

    public static final void access$onActionDown(OplusPanelViewPagerController oplusPanelViewPagerController, MotionEvent motionEvent) {
        oplusPanelViewPagerController.skipQsToNotifyScrollForVerticalHandoff = false;
        oplusPanelViewPagerController.slidSwitchAnimation.getHorizontalTranslationValue().onDown(motionEvent);
    }

    public static final void access$resetQsView(OplusPanelViewPagerController oplusPanelViewPagerController) {
        View view;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("resetQsView qsPanelView hasDialogShowing():", "OplusPanelViewPagerController-->", "SystemUi--QuickSettings", GlobalUtils.hasDialogShowing());
        }
        if (!GlobalUtils.hasDialogShowing() && (view = oplusPanelViewPagerController.qsPanelView) != null) {
            view.setAlpha(1.0f);
        }
        View view2 = oplusPanelViewPagerController.qsPanelView;
        if (view2 != null) {
            view2.setScaleX(1.0f);
        }
        View view3 = oplusPanelViewPagerController.qsPanelView;
        if (view3 != null) {
            view3.setScaleY(1.0f);
        }
        oplusPanelViewPagerController.fractionListeners.clear();
    }

    public static final void access$resetStateForKg(OplusPanelViewPagerController oplusPanelViewPagerController) {
        if (oplusPanelViewPagerController.separateQSManager.isFullyCollapsed()) {
            NotificationPanelView notificationPanelView = oplusPanelViewPagerController.notificationPanelView;
            if (notificationPanelView != null && notificationPanelView.getTransitionAlpha() == 0.0f) {
                notificationPanelView.setTransitionAlpha(1.0f);
            }
            oplusPanelViewPagerController.statusBarKeyguardViewManager.setQsExpansion(0.0f);
            NotificationPanelView notificationPanelView2 = oplusPanelViewPagerController.notificationPanelView;
            if (notificationPanelView2 != null) {
                notificationPanelView2.setScaleX(1.0f);
                notificationPanelView2.setScaleY(1.0f);
            }
        }
    }

    public static final void access$resetStateForShade(OplusPanelViewPagerController oplusPanelViewPagerController) {
        NotificationPanelView notificationPanelView = oplusPanelViewPagerController.notificationPanelView;
        if (notificationPanelView != null && notificationPanelView.getTransitionAlpha() == 0.0f) {
            notificationPanelView.setTransitionAlpha(1.0f);
        }
        oplusPanelViewPagerController.statusBarKeyguardViewManager.setQsExpansion(0.0f);
        OplusAxisSwipeDetector oplusAxisSwipeDetector = oplusPanelViewPagerController.detector;
        if (oplusAxisSwipeDetector != null) {
            oplusAxisSwipeDetector.reset();
        }
    }

    public static final void access$setAlphaForScrollYByFraction(OplusPanelViewPagerController oplusPanelViewPagerController, View view, float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(1.0f - RangesKt___RangesKt.coerceIn(f / 0.86f, 0.0f, 1.0f), 0.0f, 1.0f);
        float f2 = (0.14999998f * fCoerceIn) + 0.85f;
        view.setAlpha(fCoerceIn);
        if (oplusPanelViewPagerController.getScaleDisable(view)) {
            return;
        }
        view.setScaleX(f2);
        view.setScaleY(f2);
    }

    public static final boolean access$shouldInterceptWhileQSExpandedOnKeyguard(OplusPanelViewPagerController oplusPanelViewPagerController) {
        return oplusPanelViewPagerController.isKeyGuardVisibleAndNotPassEnabled() && !oplusPanelViewPagerController.separateQSManager.isFullyCollapsed();
    }

    public static final boolean access$shouldOpenNotification(OplusPanelViewPagerController oplusPanelViewPagerController, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 && oplusPanelViewPagerController.notificationPanelViewController.isFullyCollapsed() && !oplusPanelViewPagerController.downOnYHotArea && !oplusPanelViewPagerController.getDownOnQsArea() && !oplusPanelViewPagerController.isKeyguardVisible$1()) {
            float f = oplusPanelViewPagerController.currentQsFraction;
            if (f > 0.0f && f < 0.1f) {
                OplusSeparateQSManager.collapseQSPanel$default(oplusPanelViewPagerController.separateQSManager, false, true, false, null, 12);
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "qs is not full collapsed,scroll top to bottom on left,force collapseQSPanel!", null, 8);
                oplusPanelViewPagerController.targetPage = PageType.NOTIFICATION;
                return true;
            }
        }
        if (!oplusPanelViewPagerController.hasCalledDownEvent && motionEvent.getActionMasked() == 2) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "shouldOpenNotification  hasCalledDownEvent is false,call initExpanded", null, 8);
            oplusPanelViewPagerController.hasCalledDownEvent = true;
            oplusPanelViewPagerController.initExpanded(motionEvent);
        }
        if (oplusPanelViewPagerController.downExpanded == SeparateQSStatisicUtil.EXPANDED.NONE) {
            boolean z = oplusPanelViewPagerController.separateQSManager.isFullyCollapsed() && (!oplusPanelViewPagerController.isKeyguardVisible$1() || (oplusPanelViewPagerController.isKeyguardVisible$1() && oplusPanelViewPagerController.separateQSManager.isFullyCollapsed() && (motionEvent.getRawY() > ((float) oplusPanelViewPagerController.statusBarHeight) ? 1 : (motionEvent.getRawY() == ((float) oplusPanelViewPagerController.statusBarHeight) ? 0 : -1)) <= 0));
            if (oplusPanelViewPagerController.notificationPanelViewController.isFullyCollapsed() && z && !oplusPanelViewPagerController.getDownOnQsArea()) {
                oplusPanelViewPagerController.targetPage = PageType.NOTIFICATION;
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "shouldOpenNotification  set targetPage=NOTIFICATION", null, 8);
                return true;
            }
        }
        return false;
    }

    public static final boolean access$shouldOpenQS(OplusPanelViewPagerController oplusPanelViewPagerController, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 && oplusPanelViewPagerController.separateQSManager.isFullyCollapsed() && !oplusPanelViewPagerController.downOnYHotArea && oplusPanelViewPagerController.getDownOnQsArea() && !oplusPanelViewPagerController.isKeyguardVisible$1()) {
            float f = oplusPanelViewPagerController.currentNotifyFraction;
            if (f > 0.0f && f < 0.1f) {
                oplusPanelViewPagerController.notificationPanelViewController.collapseNotifPanelWithoutAnimate();
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "notify is not full collapsed,scroll top to bottom on right,force collapseNotifPanelWithoutAnimate!", null, 8);
                oplusPanelViewPagerController.targetPage = PageType.QS;
                return true;
            }
        }
        if (!oplusPanelViewPagerController.hasCalledDownEvent && motionEvent.getActionMasked() == 2) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "shouldOpenQS  hasCalledDownEvent is false,call initExpanded", null, 8);
            oplusPanelViewPagerController.hasCalledDownEvent = true;
            oplusPanelViewPagerController.initExpanded(motionEvent);
        }
        boolean z = oplusPanelViewPagerController.notificationPanelViewController.isFullyCollapsed() && (!oplusPanelViewPagerController.isKeyguardVisible$1() || (oplusPanelViewPagerController.isKeyguardVisible$1() && oplusPanelViewPagerController.downExpanded == SeparateQSStatisicUtil.EXPANDED.NONE && !oplusPanelViewPagerController.notificationPanelViewController.isOnKeyguard() && (motionEvent.getRawY() > ((float) oplusPanelViewPagerController.statusBarHeight) ? 1 : (motionEvent.getRawY() == ((float) oplusPanelViewPagerController.statusBarHeight) ? 0 : -1)) <= 0));
        if (!oplusPanelViewPagerController.separateQSManager.isFullyCollapsed() || !z || !oplusPanelViewPagerController.getDownOnQsArea()) {
            return false;
        }
        oplusPanelViewPagerController.targetPage = PageType.QS;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "shouldOpenQS  set targetPage=QS", null, 8);
        return true;
    }

    public static final void access$showTargetPage(OplusPanelViewPagerController oplusPanelViewPagerController) {
        if (oplusPanelViewPagerController.targetPage == PageType.QS && ((OplusPanelViewPager) oplusPanelViewPagerController.mView).indexOfChild(oplusPanelViewPagerController.qsPanelView) != ((OplusPanelViewPager) oplusPanelViewPagerController.mView).getChildCount() - 1) {
            View view = oplusPanelViewPagerController.qsPanelView;
            if (view != null) {
                view.bringToFront();
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusPanelViewPagerController-->".concat("showTargetPage " + oplusPanelViewPagerController.targetPage));
                return;
            }
            return;
        }
        if (oplusPanelViewPagerController.targetPage != PageType.NOTIFICATION || ((OplusPanelViewPager) oplusPanelViewPagerController.mView).indexOfChild(oplusPanelViewPagerController.notificationPanelView) == ((OplusPanelViewPager) oplusPanelViewPagerController.mView).getChildCount() - 1) {
            return;
        }
        NotificationPanelView notificationPanelView = oplusPanelViewPagerController.notificationPanelView;
        if (notificationPanelView != null) {
            notificationPanelView.bringToFront();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusPanelViewPagerController-->".concat("showTargetPage " + oplusPanelViewPagerController.targetPage));
        }
    }

    public static final boolean computeDownExpandedFromPanelLayoutHit$isScreenPointInsideLayout(View view, OplusPanelViewPagerController oplusPanelViewPagerController, float f, float f2) {
        if (view.getVisibility() == 0 && view.getWidth() > 0 && view.getHeight() > 0 && view.isAttachedToWindow()) {
            view.getLocationOnScreen(oplusPanelViewPagerController.panelHitTestLoc);
            int[] iArr = oplusPanelViewPagerController.panelHitTestLoc;
            float f3 = iArr[0];
            float f4 = iArr[1];
            float fAbs = Math.abs(view.getScaleX()) * view.getWidth();
            float fAbs2 = Math.abs(view.getScaleY()) * view.getHeight();
            if (f >= f3 && f < f3 + fAbs && f2 >= f4 && f2 < f4 + fAbs2) {
                return true;
            }
        }
        return false;
    }

    public static final SeparateQSStatisicUtil.EXPANDED computeDownExpandedFromPanelLayoutHit$resolveOverlappingPanels(OplusPanelViewPagerController oplusPanelViewPagerController, int i, int i2) {
        float f = oplusPanelViewPagerController.currentNotifyFraction;
        if (f >= 1.0f) {
            return SeparateQSStatisicUtil.EXPANDED.NOTIFICATION;
        }
        float f2 = oplusPanelViewPagerController.currentQsFraction;
        return f2 >= 1.0f ? SeparateQSStatisicUtil.EXPANDED.QS : (i <= i2 || f <= 0.0f) ? (i2 <= i || f2 <= 0.0f) ? SeparateQSStatisicUtil.EXPANDED.QS : SeparateQSStatisicUtil.EXPANDED.QS : SeparateQSStatisicUtil.EXPANDED.NOTIFICATION;
    }

    private final String getClearButtonTranslationX() {
        View viewFindViewById;
        NotificationPanelView notificationPanelView = this.notificationPanelView;
        if (notificationPanelView == null || (viewFindViewById = notificationPanelView.findViewById(R.id.clear_all)) == null) {
            return "clearButton tx=0f";
        }
        return "clearButton tx=" + Float.valueOf(viewFindViewById.getTranslationX());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getDownOnQsArea() {
        boolean zIsQsOnLeft = isQsOnLeft();
        boolean z = this.downOnRight;
        return zIsQsOnLeft ? !z : z;
    }

    private final Float getLastDownExpandedTranslationX() {
        int iOrdinal = resolveReadablePanelForTranslationX().ordinal();
        if (iOrdinal == 1) {
            NotificationPanelView notificationPanelView = this.notificationPanelView;
            return Float.valueOf(-(notificationPanelView != null ? notificationPanelView.getX() : 0.0f));
        }
        if (iOrdinal != 2) {
            return null;
        }
        boolean zIsQsOnLeft = isQsOnLeft();
        float f = this.screenWidth;
        if (zIsQsOnLeft) {
            f = -f;
        }
        View view = this.qsPanelView;
        return Float.valueOf(f - (view != null ? view.getX() : 0.0f));
    }

    private final boolean getLastScrollToNext() {
        NotificationPanelView notificationPanelView = this.notificationPanelView;
        boolean zAreEqual = Intrinsics.areEqual(notificationPanelView != null ? Float.valueOf(notificationPanelView.getTranslationX()) : null, 0.0f);
        View view = this.qsPanelView;
        boolean zAreEqual2 = Intrinsics.areEqual(view != null ? Float.valueOf(view.getTranslationX()) : null, 0.0f);
        if (zAreEqual && zAreEqual2) {
            return false;
        }
        SeparateQSStatisicUtil.EXPANDED expanded = this.downExpanded;
        if (expanded == SeparateQSStatisicUtil.EXPANDED.QS) {
            return zAreEqual;
        }
        if (expanded == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION) {
            return zAreEqual2;
        }
        return false;
    }

    private final Rect getNotificationXScrollHotArea() {
        ViewGroup qSContainer = ((OplusSimpleQSManager) DependencyEx.sDependency.getDependency(OplusSimpleQSManager.class)).getQSContainer();
        CentralSurfaces centralSurfaces = this.centralSurfaces;
        Number numberValueOf = centralSurfaces != null ? Float.valueOf(centralSurfaces.getDisplayWidth()) : Integer.valueOf(getScreenWidth());
        int[] iArr = new int[2];
        if (qSContainer == null) {
            return new Rect(0, 0, numberValueOf.intValue(), this.quickSettingsControllerEx.getNotificationSettingAreaHeight() + this.statusBarLocationOnScreenY);
        }
        qSContainer.getLocationInWindow(iArr);
        this.statusBarLocationOnScreenY = iArr[1];
        return new Rect(0, 0, numberValueOf.intValue(), qSContainer.getHeight() + iArr[1]);
    }

    private final Rect getNotificationYScrollHotArea() {
        if (!isKeyguardVisible$1()) {
            return getYScrollHotArea(((OplusSimpleQSManager) DependencyEx.sDependency.getDependency(OplusSimpleQSManager.class)).getStatusBarContainer());
        }
        CentralSurfaces centralSurfaces = this.centralSurfaces;
        return new Rect(0, 0, (centralSurfaces != null ? Float.valueOf(centralSurfaces.getDisplayWidth()) : Integer.valueOf(getScreenWidth())).intValue(), this.statusBarHeight);
    }

    private final String getQSAndNPVCTranslationX() {
        View view = this.qsPanelView;
        Float fValueOf = view != null ? Float.valueOf(view.getTranslationX()) : null;
        NotificationPanelView notificationPanelView = this.notificationPanelView;
        return "qTx=" + fValueOf + " nTx=" + (notificationPanelView != null ? Float.valueOf(notificationPanelView.getTranslationX()) : null);
    }

    private final List<Rect> getQsXScrollHotArea() {
        return CollectionsKt__CollectionsJVMKt.listOf(getNotificationXScrollHotArea());
    }

    private final Rect getQsYScrollHotArea() {
        if (!isKeyguardVisible$1()) {
            return getYScrollHotArea(this.separateQSManager.getStatusBarContainer());
        }
        CentralSurfaces centralSurfaces = this.centralSurfaces;
        return new Rect(0, 0, (centralSurfaces != null ? Float.valueOf(centralSurfaces.getDisplayWidth()) : Integer.valueOf(getScreenWidth())).intValue(), this.statusBarHeight);
    }

    private final int getScreenHeight() {
        Rect bounds = getContext().getResources().getConfiguration().windowConfiguration.getBounds();
        return bounds.bottom - bounds.top;
    }

    private final int getScreenWidth() {
        Rect bounds = getContext().getResources().getConfiguration().windowConfiguration.getBounds();
        return bounds.right - bounds.left;
    }

    private final Pair<List<Rect>, List<Rect>> getScrollXHotZone() {
        Pair<List<Rect>, List<Rect>> notificationScrollXHotZone;
        Pair<List<Rect>, List<Rect>> pair = TuplesKt.to(getQsXScrollHotArea(), CollectionsKt__CollectionsKt.emptyList());
        if (this.downExpanded == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION) {
            NotificationHotAreaHelper notificationHotAreaHelper = this.notificationHotAreaHelper;
            if (notificationHotAreaHelper != null && (notificationScrollXHotZone = notificationHotAreaHelper.getNotificationScrollXHotZone()) != null) {
                return notificationScrollXHotZone;
            }
        } else {
            Pair<List<Rect>, List<Rect>> qSScrollXHotZone = this.separateQSManager.getQSScrollXHotZone();
            if (qSScrollXHotZone != null) {
                return qSScrollXHotZone;
            }
        }
        return pair;
    }

    private final Rect getScrollYHotZone() {
        return this.downExpanded == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION ? getNotificationYScrollHotArea() : getQsYScrollHotArea();
    }

    public static /* synthetic */ void loadQSPanelView$default(OplusPanelViewPagerController oplusPanelViewPagerController) {
        oplusPanelViewPagerController.loadQSPanelView(((Boolean) oplusPanelViewPagerController.panelModeRepository.getEnableSeparateNotificationAndQS().getValue()).booleanValue());
    }

    private final void setTranslationXForScrollX(float f) {
        NotificationPanelView notificationPanelView;
        View view;
        View view2;
        NotificationPanelView notificationPanelView2;
        if (this.downExpanded == SeparateQSStatisicUtil.EXPANDED.QS && (view2 = this.qsPanelView) != null && (notificationPanelView2 = this.notificationPanelView) != null) {
            notificationPanelView2.setTranslationX(this.initTranslationX + f);
            view2.setTranslationX(f);
        }
        if (this.downExpanded != SeparateQSStatisicUtil.EXPANDED.NOTIFICATION || (notificationPanelView = this.notificationPanelView) == null || (view = this.qsPanelView) == null) {
            return;
        }
        view.setTranslationX(this.initTranslationX + f);
        notificationPanelView.setTranslationX(f);
    }

    public static void updateNotificationPanelAlpha(View view, float f, String str) {
        if ((f == 0.0f || f == 1.0f) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusPanelViewPagerController-->".concat("updateNotificationPanelAlpha, alpha: " + f + ", reason: " + str));
        }
        view.setTransitionAlpha(f);
    }

    public final void addAnimationGroups(List list, List list2) {
        if (!list.isEmpty()) {
            this.slidSwitchAnimation.getHorizontalTranslationValue().addGroup((View) list.get(0), list);
        }
        if (list2.isEmpty()) {
            return;
        }
        this.slidSwitchAnimation.getHorizontalTranslationValue().addGroup((View) list2.get(0), list2);
    }

    public final void adjustLastDownExpanded() {
        if (this.lastDownExpanded == SeparateQSStatisicUtil.EXPANDED.NONE) {
            this.lastDownExpanded = resolveReadablePanelForTranslationX();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusPanelViewPagerController-->".concat("lastDownExpanded=NONE adjusted to=" + this.lastDownExpanded));
            }
        }
    }

    public final boolean canSlideHToQSOnStatusBar(PointF pointF) {
        if (this.downExpanded != SeparateQSStatisicUtil.EXPANDED.NONE) {
            return false;
        }
        CentralSurfaces centralSurfaces = this.centralSurfaces;
        return new Rect(0, 0, (centralSurfaces != null ? Float.valueOf(centralSurfaces.getDisplayWidth()) : Integer.valueOf(getScreenWidth())).intValue(), this.statusBarHeight).contains((int) pointF.x, (int) pointF.y);
    }

    public final void clearProgressiveDownEvent() {
        this.slidSwitchAnimation.getHorizontalTranslationValue().clearDownEvent();
    }

    public final void ensureProgressiveHelperReady() {
        NotificationPanelView notificationPanelView;
        if (!((Boolean) this.panelModeRepository.getEnableSeparateNotificationAndQS().getValue()).booleanValue() || (notificationPanelView = this.notificationPanelView) == null || this.qsPanelView == null) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "ensureProgressiveHelperReady progressive ", null, 8);
        Triple<List<View>, List<View>, List<View>> extraAnimationViews = this.separateQSManager.getExtraAnimationViews();
        if (extraAnimationViews == null) {
            extraAnimationViews = new Triple<>(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }
        List<? extends View> list = (List) extraAnimationViews.component1();
        List list2 = (List) extraAnimationViews.component2();
        List list3 = (List) extraAnimationViews.component3();
        OplusSlidSwitchAnimation.HorizontalTranslationValue horizontalTranslationValue = this.slidSwitchAnimation.getHorizontalTranslationValue();
        ViewGroup qSContainer = ((OplusSimpleQSManager) DependencyEx.sDependency.getDependency(OplusSimpleQSManager.class)).getQSContainer();
        if (horizontalTranslationValue.hasProgressiveHelper()) {
            horizontalTranslationValue.register(qSContainer);
            if (horizontalTranslationValue.isDynamicChildViewsEqual(list)) {
                return;
            }
            horizontalTranslationValue.removeGroup();
            horizontalTranslationValue.unRegisterDynamicView();
            horizontalTranslationValue.registerDynamicView(list);
            addAnimationGroups(list2, list3);
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "ensureProgressiveHelperReady progressive refresh", null, 8);
            return;
        }
        List<ViewGroup> qSContainers = this.separateQSManager.getQSContainers();
        if (qSContainers == null) {
            qSContainers = CollectionsKt__CollectionsKt.emptyList();
        }
        if (qSContainers.size() < 2) {
            return;
        }
        ViewGroup viewGroup = qSContainers.get(0);
        ViewGroup viewGroup2 = qSContainers.get(1);
        NotificationStackScrollLayout view = this.notificationStackScrollLayoutController.getView();
        if (view == null) {
            view = null;
        }
        View viewFindViewById = notificationPanelView.findViewById(R.id.clear_all);
        View viewFindViewById2 = notificationPanelView.findViewById(R.id.tilt_shift_blur_container);
        if (view == null || viewGroup == null || viewGroup2 == null) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, "ensureProgressiveHelperReady progressive helper disabled: qs containers not ready", null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "ensureProgressiveHelperReady progressive renew", null, 8);
        horizontalTranslationValue.resetHelper();
        horizontalTranslationValue.ensureReady(CollectionsKt__CollectionsKt.listOf((Object[]) new ViewGroup[]{view, viewGroup, viewGroup2}), getContext());
        horizontalTranslationValue.registerDynamicView(list);
        addAnimationGroups(list2, list3);
        horizontalTranslationValue.register(viewFindViewById);
        horizontalTranslationValue.register(qSContainer);
        horizontalTranslationValue.register(viewFindViewById2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void finishAndResetHorizontalScroll(java.lang.String r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.OplusPanelViewPagerController.finishAndResetHorizontalScroll(java.lang.String, boolean):void");
    }

    public final void flingHorizontalTranslationToState(float f, boolean z, boolean z2) {
        SeparateQSStatisicUtil.EXPANDED expanded = this.downExpanded;
        float f2 = z ? -this.initTranslationX : 0.0f;
        this.separateQSManager.endPagerFlingAnimation();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            float f3 = this.initTranslationX;
            String qSAndNPVCTranslationX = getQSAndNPVCTranslationX();
            StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("flingHorizontalTranslationToState scrollToNext:", z, " initTranslationX:", f3, "  start ");
            sbM.append(expanded);
            sbM.append(" ");
            sbM.append(qSAndNPVCTranslationX);
            Log.d("SystemUi--QuickSettings", "OplusPanelViewPagerController-->".concat(sbM.toString()));
        }
        OplusPanelViewPagerController$$ExternalSyntheticLambda1 oplusPanelViewPagerController$$ExternalSyntheticLambda1 = new OplusPanelViewPagerController$$ExternalSyntheticLambda1();
        oplusPanelViewPagerController$$ExternalSyntheticLambda1.f$0 = this;
        oplusPanelViewPagerController$$ExternalSyntheticLambda1.f$1 = f;
        oplusPanelViewPagerController$$ExternalSyntheticLambda1.f$2 = z;
        oplusPanelViewPagerController$$ExternalSyntheticLambda1.f$3 = expanded;
        oplusPanelViewPagerController$$ExternalSyntheticLambda1.f$4 = z2;
        VarHandle.storeStoreFence();
        if (this.isOverScroll) {
            this.isOverScroll = false;
            this.slidSwitchAnimation.getOverScrollTranslationValue().flingToRubberband(oplusPanelViewPagerController$$ExternalSyntheticLambda1);
        } else {
            setTranslationXForScrollX(f2);
            Float lastDownExpandedTranslationX = getLastDownExpandedTranslationX();
            this.slidSwitchAnimation.getHorizontalTranslationValue().flingTo(lastDownExpandedTranslationX != null ? lastDownExpandedTranslationX.floatValue() : 0.0f, oplusPanelViewPagerController$$ExternalSyntheticLambda1);
        }
    }

    public final View getNotificationPanelView() {
        return this.notificationPanelView;
    }

    public final View getQSPanelView() {
        return this.qsPanelView;
    }

    public final boolean getScaleDisable(View view) {
        Object tag = view.getTag(R.id.scale_disable_tag);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final Rect getYScrollHotArea(View view) {
        CentralSurfaces centralSurfaces = this.centralSurfaces;
        Number numberValueOf = centralSurfaces != null ? Float.valueOf(centralSurfaces.getDisplayWidth()) : Integer.valueOf(getScreenWidth());
        int[] iArr = new int[2];
        if (view == null) {
            return new Rect(0, 0, numberValueOf.intValue(), this.statusBarLocationOnScreenY + this.statusBarHeight);
        }
        view.getLocationInWindow(iArr);
        this.statusBarLocationOnScreenY = iArr[1];
        return new Rect(0, 0, numberValueOf.intValue(), view.getHeight() + iArr[1]);
    }

    public final void initExpanded(MotionEvent motionEvent) {
        SeparateQSStatisicUtil.EXPANDED expanded;
        OplusAxisSwipeDetector.ScrollCondition yScroll;
        this.downOnRight = isRightArea(motionEvent.getRawX());
        OplusAxisSwipeDetector oplusAxisSwipeDetector = this.detector;
        this.downOnYHotArea = (oplusAxisSwipeDetector == null || (yScroll = oplusAxisSwipeDetector.getYScroll()) == null) ? false : yScroll.isHotArea(new PointF(motionEvent.getX(), motionEvent.getY()));
        this.screenWidth = getScreenWidth();
        getScreenHeight();
        SeparateQSStatisicUtil.EXPANDED expanded2 = SeparateQSStatisicUtil.EXPANDED.NONE;
        this.downExpanded = expanded2;
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        NotificationPanelView notificationPanelView = this.notificationPanelView;
        View view = this.qsPanelView;
        boolean z = true;
        boolean z2 = notificationPanelView != null && computeDownExpandedFromPanelLayoutHit$isScreenPointInsideLayout(notificationPanelView, this, rawX, rawY);
        boolean z3 = view != null && computeDownExpandedFromPanelLayoutHit$isScreenPointInsideLayout(view, this, rawX, rawY);
        if ((notificationPanelView == null || (notificationPanelView.getScaleX() >= 1.0f && notificationPanelView.getScaleY() >= 1.0f)) && (view == null || (view.getScaleX() >= 1.0f && view.getScaleY() >= 1.0f))) {
            z = false;
        }
        int iIndexOfChild = notificationPanelView != null ? ((OplusPanelViewPager) this.mView).indexOfChild(notificationPanelView) : -1;
        int iIndexOfChild2 = view != null ? ((OplusPanelViewPager) this.mView).indexOfChild(view) : -1;
        this.downExpanded = z ? computeDownExpandedFromPanelLayoutHit$resolveOverlappingPanels(this, iIndexOfChild2, iIndexOfChild) : (!z2 || z3) ? (z2 || !z3) ? (z2 || z3) ? computeDownExpandedFromPanelLayoutHit$resolveOverlappingPanels(this, iIndexOfChild2, iIndexOfChild) : expanded2 : SeparateQSStatisicUtil.EXPANDED.QS : SeparateQSStatisicUtil.EXPANDED.NOTIFICATION;
        boolean zIsRunning = this.slidSwitchAnimation.getHorizontalTranslationValue().isRunning();
        if (!zIsRunning) {
            this.lastDownExpanded = this.downExpanded;
        } else if (this.horizontalSwitchFrom == expanded2 && (expanded = this.lastDownExpanded) != expanded2) {
            this.horizontalSwitchFrom = expanded;
        }
        this.staticInfo.reset();
        this.staticInfo.setDownEvent(MotionEvent.obtain(motionEvent));
        this.staticInfo.setKeyGuardShow(isKeyguardVisible$1());
        this.staticInfo.setSeparateQSEnabled(((Boolean) this.panelModeRepository.getEnableSeparateNotificationAndQS().getValue()).booleanValue());
        this.staticInfo.setFrom(this.downExpanded);
        this.staticInfo.setDownOnHotArea(this.downOnYHotArea);
        this.staticInfo.setDisuse(false);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            SeparateQSStatisicUtil.EXPANDED expanded3 = this.downExpanded;
            boolean z4 = this.downOnRight;
            PageType pageType = this.targetPage;
            boolean z5 = this.downOnYHotArea;
            boolean zIsKeyGuardShowing = isKeyGuardShowing();
            boolean zIsOnKeyguard = this.notificationPanelViewController.isOnKeyguard();
            int size = this.fractionListeners.size();
            float f = this.currentQsFraction;
            float f2 = this.currentNotifyFraction;
            boolean z6 = this.hasCalledDownEvent;
            Pair<List<Rect>, List<Rect>> scrollXHotZone = getScrollXHotZone();
            Rect scrollYHotZone = getScrollYHotZone();
            float expandedFraction = this.notificationPanelViewController.getExpandedFraction();
            boolean z7 = this.isLastUpToExpand;
            SeparateQSStatisicUtil.EXPANDED expanded4 = this.lastDownExpanded;
            SeparateQSStatisicUtil.EXPANDED expanded5 = this.horizontalSwitchFrom;
            String qSAndNPVCTranslationX = getQSAndNPVCTranslationX();
            String clearButtonTranslationX = getClearButtonTranslationX();
            StringBuilder sb = new StringBuilder("initExpanded downExpanded=");
            sb.append(expanded3);
            sb.append(" downOnRight=");
            sb.append(z4);
            sb.append(" targetPage=");
            sb.append(pageType);
            sb.append(" downOnYHotArea=");
            sb.append(z5);
            sb.append(" isKeyguardShowing=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(" isOnKeyguard=", " fractionListeners.size=", sb, zIsKeyGuardShowing, zIsOnKeyguard);
            IconProvider$$ExternalSyntheticOutline0.m(f, size, " currentQsFraction=", " currentNotifyFraction=", sb);
            sb.append(f2);
            sb.append(" hasCalledDownEvent=");
            sb.append(z6);
            sb.append(" getScrollXHotZone=");
            sb.append(scrollXHotZone);
            sb.append(" getScrollYHotZone=");
            sb.append(scrollYHotZone);
            sb.append(" notifyExpandedFraction=");
            sb.append(expandedFraction);
            sb.append(" isLastUpToExpand=");
            sb.append(z7);
            sb.append(" isHTRunning=");
            sb.append(zIsRunning);
            sb.append(" lastDownExpanded=");
            sb.append(expanded4);
            sb.append(" horizontalSwitchFrom=");
            sb.append(expanded5);
            sb.append(" ");
            sb.append(qSAndNPVCTranslationX);
            sb.append(" ");
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(clearButtonTranslationX, "OplusPanelViewPagerController-->", "SystemUi--QuickSettings", sb);
        }
    }

    public final boolean isAnimationBlocking() {
        return this.slidSwitchAnimation.getHorizontalTranslationValue().getBlocking();
    }

    public final boolean isAnimationRunningInSeqEvent() {
        return this.separateQSManager.isAnimationRunningInSeqEvent();
    }

    public final boolean isDownNotificationArea() {
        return (getDownOnQsArea() && this.downOnYHotArea) ? false : true;
    }

    public final boolean isDraggingX() {
        OplusAxisSwipeDetector oplusAxisSwipeDetector = this.detector;
        if (oplusAxisSwipeDetector != null) {
            return oplusAxisSwipeDetector.isDraggingX();
        }
        return false;
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    public boolean isInScrollXHotZone(PointF pointF) {
        List<Rect> first = getScrollXHotZone().getFirst();
        List<Rect> second = getScrollXHotZone().getSecond();
        Iterator<T> it = first.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((Rect) it.next()).contains((int) pointF.x, (int) pointF.y)) {
                z = true;
            }
        }
        if (z) {
            Iterator<T> it2 = second.iterator();
            while (it2.hasNext()) {
                if (((Rect) it2.next()).contains((int) pointF.x, (int) pointF.y)) {
                    z = false;
                }
            }
        }
        return z && !isScrollYing();
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    public boolean isInScrollXOverHotArea(PointF pointF) {
        boolean z = isInScrollXHotZone(pointF) && !isScrollYing();
        if (this.downExpanded == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION) {
            return z;
        }
        Rect qSPageViewArea = this.separateQSManager.getQSPageViewArea();
        if (qSPageViewArea == null) {
            qSPageViewArea = new Rect(-1, -1, -1, -1);
        }
        return z && !qSPageViewArea.contains((int) pointF.x, (int) pointF.y);
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    public boolean isInScrollYHotZone(PointF pointF) {
        Rect scrollYHotZone = getScrollYHotZone();
        int i = scrollYHotZone.top;
        int i2 = scrollYHotZone.bottom;
        int i3 = (int) pointF.y;
        return i <= i3 && i3 < i2;
    }

    public final boolean isInXOverScroll() {
        OplusAxisSwipeDetector oplusAxisSwipeDetector = this.detector;
        return oplusAxisSwipeDetector != null && oplusAxisSwipeDetector.isXOverScroll();
    }

    public final boolean isKeyGuardShowing() {
        CentralSurfaces centralSurfaces = this.centralSurfaces;
        return centralSurfaces != null && ((CentralSurfacesImpl) centralSurfaces).isKeyguardShowing();
    }

    public final boolean isKeyGuardVisibleAndNotPassEnabled() {
        CentralSurfaces centralSurfaces = this.centralSurfaces;
        if (centralSurfaces == null || !((CentralSurfacesImpl) centralSurfaces).isKeyguardShowing() || this.keyguardBypassController.getBypassEnabled()) {
            return false;
        }
        return !((KeyguardStateControllerImpl) this.keyguardStateController).mOccluded;
    }

    public final boolean isKeyguardVisible$1() {
        CentralSurfaces centralSurfaces = this.centralSurfaces;
        return (centralSurfaces == null || !((CentralSurfacesImpl) centralSurfaces).isKeyguardShowing() || ((KeyguardStateControllerImpl) this.keyguardStateController).mOccluded) ? false : true;
    }

    public final boolean isNotificationListBeDrag() {
        return this.downExpanded == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION && this.notificationPanelViewController.mTouchSlopExceeded;
    }

    public final boolean isQsOnLeft() {
        return getContext().getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public final boolean isQsToNotificationScroll() {
        return !this.skipQsToNotifyScrollForVerticalHandoff && this.downExpanded == SeparateQSStatisicUtil.EXPANDED.QS && ((NotificationStackScrollLayoutExtImpl) this.notificationStackScrollLayoutController.getView().mExt).isHorizontalSwitch;
    }

    public final boolean isRightArea(float f) {
        CentralSurfaces centralSurfaces = this.centralSurfaces;
        return f >= (centralSurfaces != null ? centralSurfaces.getDisplayWidth() : 1080.0f) * 0.5f;
    }

    public final boolean isRightDownExpanded() {
        return this.downExpanded == (isQsOnLeft() ? SeparateQSStatisicUtil.EXPANDED.NOTIFICATION : SeparateQSStatisicUtil.EXPANDED.QS);
    }

    public final boolean isScrollYing() {
        View view;
        NotificationPanelView notificationPanelView = this.notificationPanelView;
        return ((notificationPanelView != null && notificationPanelView.getAlpha() < 1.0f) || ((view = this.qsPanelView) != null && view.getAlpha() < 1.0f)) && !GlobalUtils.hasDialogShowing();
    }

    public final void loadQSPanelView(boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("loadQSPanelView enableSeparateQS: ", z), null, 8);
        View view = this.qsPanelView;
        if (view != null) {
            OplusSeparateQSManager.collapseQSPanel$default(this.separateQSManager, false, true, false, null, 12);
            ((OplusPanelViewPager) this.mView).removeView(view);
        }
        this.slidSwitchAnimation.getHorizontalTranslationValue().release();
        this.qsPanelView = null;
        if (z) {
            View viewOnCreateQSPanelView = this.separateQSManager.onCreateQSPanelView((ViewGroup) this.mView);
            this.qsPanelView = viewOnCreateQSPanelView;
            if (viewOnCreateQSPanelView != null) {
                ensureProgressiveHelperReady();
                CentralSurfaces centralSurfaces = this.centralSurfaces;
                if (centralSurfaces != null) {
                    ((CentralSurfacesImpl) centralSurfaces).initBrightnessMirrorController();
                }
                ((OplusPanelViewPager) this.mView).addView(this.qsPanelView);
            }
        }
    }

    public final void notifyNTEndMotionEvent(float f, boolean z) {
        this.isLastUpToExpand = z;
        if (isKeyguardVisible$1()) {
            return;
        }
        float f2 = this.currentQsFraction;
        PageType pageType = this.targetPage;
        OplusAxisSwipeDetector oplusAxisSwipeDetector = this.detector;
        Boolean boolValueOf = oplusAxisSwipeDetector != null ? Boolean.valueOf(oplusAxisSwipeDetector.isDraggingAndNotSettingState()) : null;
        boolean zIsQsVisible = this.separateQSManager.isQsVisible();
        NotificationPanelView notificationPanelView = this.notificationPanelView;
        Float fValueOf = notificationPanelView != null ? Float.valueOf(notificationPanelView.getAlpha()) : null;
        String qSAndNPVCTranslationX = getQSAndNPVCTranslationX();
        NotificationPanelView notificationPanelView2 = this.notificationPanelView;
        Integer numValueOf = notificationPanelView2 != null ? Integer.valueOf(notificationPanelView2.getVisibility()) : null;
        boolean zIsFullyExpanded = this.separateQSManager.isFullyExpanded();
        float expandedFraction = this.notificationPanelViewController.getExpandedFraction();
        int size = this.fractionListeners.size();
        StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("notifyNTEndMotionEvent expanded=", z, " fraction=", f, " currentQsFraction=");
        sbM.append(f2);
        sbM.append(" targetPage=");
        sbM.append(pageType);
        sbM.append(" dState=");
        sbM.append(boolValueOf);
        sbM.append(" isQsVisible=");
        sbM.append(zIsQsVisible);
        sbM.append(" ntfalpha=");
        sbM.append(fValueOf);
        sbM.append(" ");
        sbM.append(qSAndNPVCTranslationX);
        sbM.append(" ntfisVisible=");
        sbM.append(numValueOf);
        sbM.append(" qsFull=");
        sbM.append(zIsFullyExpanded);
        sbM.append(" notifyExpandedFraction=");
        sbM.append(expandedFraction);
        sbM.append(" fractionListeners.size=");
        sbM.append(size);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
        OplusAxisSwipeDetector oplusAxisSwipeDetector2 = this.detector;
        if ((oplusAxisSwipeDetector2 == null || !oplusAxisSwipeDetector2.isDraggingAndNotSettingState()) && z && this.fractionListeners.size() <= 0 && !this.slidSwitchAnimation.getHorizontalTranslationValue().isRunning()) {
            OplusAxisSwipeDetector oplusAxisSwipeDetector3 = this.detector;
            if (oplusAxisSwipeDetector3 == null || !oplusAxisSwipeDetector3.isBlocking()) {
                if (this.currentQsFraction >= 0.86f || this.separateQSManager.isQsVisible()) {
                    this.targetPage = PageType.NOTIFICATION;
                    LogUtil.i$default(LogUtil.TAG_QS, TAG, "notifyNTEndMotionEvent notify expand to true with endMotionEvent,should collapse QS", null, 8);
                    OplusSeparateQSManager.collapseQSPanel$default(this.separateQSManager, false, true, false, null, 12);
                }
            }
        }
    }

    public final void notifySeparateQSEndMotionEvent(float f, boolean z) {
        NotificationPanelView notificationPanelView;
        NotificationPanelView notificationPanelView2;
        this.isLastUpToExpand = z;
        if (isKeyguardVisible$1()) {
            return;
        }
        float f2 = this.currentNotifyFraction;
        OplusAxisSwipeDetector oplusAxisSwipeDetector = this.detector;
        Boolean boolValueOf = oplusAxisSwipeDetector != null ? Boolean.valueOf(oplusAxisSwipeDetector.isDraggingAndNotSettingState()) : null;
        PageType pageType = this.targetPage;
        NotificationPanelView notificationPanelView3 = this.notificationPanelView;
        Float fValueOf = notificationPanelView3 != null ? Float.valueOf(notificationPanelView3.getAlpha()) : null;
        NotificationPanelView notificationPanelView4 = this.notificationPanelView;
        Integer numValueOf = notificationPanelView4 != null ? Integer.valueOf(notificationPanelView4.getVisibility()) : null;
        boolean zIsFullyExpanded = this.separateQSManager.isFullyExpanded();
        String qSAndNPVCTranslationX = getQSAndNPVCTranslationX();
        float expandedFraction = this.notificationPanelViewController.getExpandedFraction();
        int size = this.fractionListeners.size();
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("notifySeparateQSEndMotionEvent currentNotifyFraction=", f2, " fraction=", f, " expanded=");
        sbM.append(z);
        sbM.append(" dState=");
        sbM.append(boolValueOf);
        sbM.append(" targetPage=");
        sbM.append(pageType);
        sbM.append(" ntfalpha=");
        sbM.append(fValueOf);
        sbM.append(" ntfisVisible=");
        sbM.append(numValueOf);
        sbM.append(" qsFull=");
        sbM.append(zIsFullyExpanded);
        sbM.append(" ");
        sbM.append(qSAndNPVCTranslationX);
        sbM.append(" notifyExpandedFraction=");
        sbM.append(expandedFraction);
        sbM.append(" fractionListeners.size=");
        sbM.append(size);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
        if (this.currentNotifyFraction == 0.0f && f == 0.0f && this.notificationPanelViewController.getExpandedFraction() == 0.0f && ((notificationPanelView2 = this.notificationPanelView) == null || notificationPanelView2.getVisibility() != 0)) {
            this.isTargetPageUpdate = false;
            this.downExpanded = SeparateQSStatisicUtil.EXPANDED.NONE;
        }
        OplusAxisSwipeDetector oplusAxisSwipeDetector2 = this.detector;
        if ((oplusAxisSwipeDetector2 == null || !oplusAxisSwipeDetector2.isDraggingAndNotSettingState()) && z && this.fractionListeners.size() <= 0 && !this.slidSwitchAnimation.getHorizontalTranslationValue().isRunning()) {
            OplusAxisSwipeDetector oplusAxisSwipeDetector3 = this.detector;
            if (oplusAxisSwipeDetector3 == null || !oplusAxisSwipeDetector3.isBlocking()) {
                if (this.currentNotifyFraction == 1.0f || this.notificationPanelViewController.getExpandedFraction() == 1.0f || ((notificationPanelView = this.notificationPanelView) != null && notificationPanelView.getVisibility() == 0)) {
                    this.targetPage = PageType.QS;
                    LogUtil.i$default(LogUtil.TAG_QS, TAG, "notifySeparateQSEndMotionEvent qs expand to true with endMotionEvent,should collapse notify", null, 8);
                    this.notificationPanelViewController.collapseNotifPanelWithoutAnimate();
                }
            }
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        OplusPanelViewPager oplusPanelViewPager = (OplusPanelViewPager) this.mView;
        TouchHandler touchHandler = new TouchHandler();
        touchHandler.this$0 = this;
        touchHandler.lastTouchDownTime = -1L;
        VarHandle.storeStoreFence();
        oplusPanelViewPager.setOnTouchListener(touchHandler);
        OplusPanelViewPager oplusPanelViewPager2 = (OplusPanelViewPager) this.mView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        oplusPanelViewPager2.setConfigurationChangeListener(anonymousClass1);
        this.centralSurfaces = (CentralSurfaces) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class);
        if (this.notificationPanelViewController.getView() instanceof NotificationPanelView) {
            ViewGroup view = this.notificationPanelViewController.getView();
            this.notificationPanelView = view instanceof NotificationPanelView ? (NotificationPanelView) view : null;
        }
        this.detector = new OplusAxisSwipeDetector(getContext(), this);
        this.notificationHotAreaHelper = new NotificationHotAreaHelper(this.notificationPanelViewController, this.notificationStackScrollLayoutController);
        this.sysUiStateController.addListener(this.sysStateControllerListener);
        this.slidSwitchAnimation.getHorizontalTranslationValue().setOnTranslationChangedCallback(this.translationChangedCallback);
    }

    public final void onScreenTurnedOff() {
        OplusSeparateQSManager.collapseQSPanel$default(this.separateQSManager, false, true, false, null, 12);
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    public void onScrollBlockEnd(PointF pointF, PointF pointF2, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            SeparateQSStatisicUtil.EXPANDED expanded = this.downExpanded;
            boolean z2 = this.downOnRight;
            View view = this.qsPanelView;
            Log.d("SystemUi--QuickSettings", "OplusPanelViewPagerController-->".concat("onScrollBlockEnd velocity=" + pointF + " displacement=" + pointF2 + " downExpanded=" + expanded + " downOnRight=" + z2 + " qsPanelView.translationX=" + (view != null ? Float.valueOf(view.getTranslationX()) : null)));
        }
        OplusAxisSwipeDetector oplusAxisSwipeDetector = this.detector;
        if (oplusAxisSwipeDetector == null) {
            return;
        }
        int iOrdinal = oplusAxisSwipeDetector.getBlockScrollMode().ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                return;
            }
            oplusAxisSwipeDetector.setBlockScrollMode(OplusSwipeDetector.BlockScrollMode.UNDECIDED);
            clearProgressiveDownEvent();
            OplusAxisSwipeDetector oplusAxisSwipeDetector2 = this.detector;
            if (oplusAxisSwipeDetector2 != null) {
                oplusAxisSwipeDetector2.finishedScrolling();
                return;
            }
            return;
        }
        float f = pointF2.x;
        this.lastHorizontalScrollNext = z;
        flingHorizontalTranslationToState(f, z, true);
        clearProgressiveDownEvent();
        OplusAxisSwipeDetector oplusAxisSwipeDetector3 = this.detector;
        if (oplusAxisSwipeDetector3 != null) {
            oplusAxisSwipeDetector3.finishedScrolling();
        }
        oplusAxisSwipeDetector.setBlockScrollMode(OplusSwipeDetector.BlockScrollMode.UNDECIDED);
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    public void onScrollBlockStart(MotionEvent motionEvent, PointF pointF) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onScrollBlockStart", null, 8);
        prepareHorizontalTranslationStart(true);
        ensureProgressiveHelperReady();
        syncHorizontalTranslationDown();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0179  */
    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onScrollBlocking(android.graphics.PointF r14) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.OplusPanelViewPagerController.onScrollBlocking(android.graphics.PointF):void");
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    public void onScrollX(float f, MotionEvent motionEvent) {
        syncHorizontalTranslationMove(f);
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    public void onScrollXEnd(PointF pointF, float f, MotionEvent motionEvent, boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onScrollXEnd shouldScrollToNext=" + z + " downExpanded=" + this.downExpanded + " " + this.lastDownExpanded + " velocity=" + pointF + " displacement=" + f + " " + getQSAndNPVCTranslationX(), null, 8);
        this.lastHorizontalScrollNext = z;
        flingHorizontalTranslationToState(f, z, true);
        clearProgressiveDownEvent();
        OplusAxisSwipeDetector oplusAxisSwipeDetector = this.detector;
        if (oplusAxisSwipeDetector != null) {
            oplusAxisSwipeDetector.finishedScrolling();
        }
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    public void onScrollXEndOverScroll(PointF pointF, float f, MotionEvent motionEvent, boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onScrollXEndOverScroll displacement=" + f + " downExpanded=" + this.downExpanded + " " + getQSAndNPVCTranslationX(), null, 8);
        this.lastHorizontalScrollNext = false;
        flingHorizontalTranslationToState(0.0f, false, true);
        clearProgressiveDownEvent();
        OplusAxisSwipeDetector oplusAxisSwipeDetector = this.detector;
        if (oplusAxisSwipeDetector != null) {
            oplusAxisSwipeDetector.finishedScrolling();
        }
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    public void onScrollXOverScroll(float f, MotionEvent motionEvent) {
        this.isOverScroll = true;
        if (f >= 0.0f) {
            f = -f;
        }
        float fCalculateRubberband = this.slidSwitchAnimation.getOverScrollTranslationValue().getProgressiveController().calculateRubberband(f, this.screenWidth);
        Float lastDownExpandedTranslationX = getLastDownExpandedTranslationX();
        int iFloatValue = lastDownExpandedTranslationX != null ? (int) lastDownExpandedTranslationX.floatValue() : 0;
        OplusSlidSwitchAnimation oplusSlidSwitchAnimation = this.slidSwitchAnimation;
        if (f < 0.0f) {
            oplusSlidSwitchAnimation.getOverScrollTranslationValue().getProgressiveController().moveToRubberband(-fCalculateRubberband, iFloatValue);
        } else {
            oplusSlidSwitchAnimation.getOverScrollTranslationValue().getProgressiveController().moveToRubberband(fCalculateRubberband, iFloatValue);
        }
    }

    public final void onScrollXStart(float f) {
        if (shouldBlockOccludedHorizontalQsExpand()) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "onScrollXStart ignored: occluded and panels collapsed", null, 8);
            return;
        }
        this.separateQSManager.setClipToPaddingForScroll(true);
        this.separateQSManager.handleIgnoreParentBoundsForScroll(true);
        boolean zIsRunning = this.slidSwitchAnimation.getHorizontalTranslationValue().isRunning();
        SeparateQSStatisicUtil.EXPANDED expanded = this.downExpanded;
        this.horizontalSwitchFrom = expanded;
        this.lastHorizontalScrollNext = false;
        SeparateQSStatisicUtil.EXPANDED expanded2 = this.lastDownExpanded;
        float f2 = this.initTranslationX;
        String qSAndNPVCTranslationX = getQSAndNPVCTranslationX();
        SeparateQSStatisicUtil.EXPANDED expanded3 = this.horizontalSwitchFrom;
        StringBuilder sb = new StringBuilder("onScrollXStart displacement=");
        sb.append(f);
        sb.append(" downExpanded=");
        sb.append(expanded);
        sb.append(" ");
        sb.append(expanded2);
        sb.append(" initTranslationX=");
        sb.append(f2);
        sb.append(" ");
        DeviceSettingItem$$ExternalSyntheticOutline0.m(qSAndNPVCTranslationX, " isHTRunning=", ", horizontalSwitchFrom=", sb, zIsRunning);
        sb.append(expanded3);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, sb.toString(), null, 8);
        adjustLastDownExpanded();
        prepareHorizontalTranslationStart(zIsRunning);
        ensureProgressiveHelperReady();
        syncHorizontalTranslationDown();
        this.slidSwitchAnimation.getHorizontalTranslationValue().updateSDKLogEnabled$1();
    }

    public final void onScrollXStartOverScroll(float f) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onScrollXStartOverScroll displacement=" + f + " downExpanded=" + this.downExpanded + " " + this.lastDownExpanded + " " + getQSAndNPVCTranslationX(), null, 8);
        this.notificationStackScrollLayoutController.getView().mExt.setHorizontalSwitchState(true);
        this.notificationStackScrollLayoutController.mView.resetScrollPosition();
        this.separateQSManager.setClipToPaddingForScroll(true);
        this.separateQSManager.handleIgnoreParentBoundsForScroll(true);
        adjustLastDownExpanded();
        ensureProgressiveHelperReady();
        syncHorizontalTranslationDown();
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    public void onScrollY(float f, MotionEvent motionEvent) {
        if (this.fractionListeners.isEmpty()) {
            onScrollYPrepare(motionEvent);
        }
        if (this.downExpanded == SeparateQSStatisicUtil.EXPANDED.QS) {
            this.notificationPanelViewController.getView().dispatchTouchEvent(motionEvent);
        }
        if (this.downExpanded == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION) {
            if (this.notificationPanelView == null || this.statusBarStateController.getState() != 1) {
                this.separateQSManager.dispatchTouchEvent(motionEvent);
            } else {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "onScrollY but status is KEYGUARD", null, 8);
            }
        }
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    public void onScrollYEnd(PointF pointF, float f, MotionEvent motionEvent, boolean z) {
        float f2 = this.currentQsFraction;
        float f3 = this.currentNotifyFraction;
        boolean z2 = this.isLastUpToExpand;
        SeparateQSStatisicUtil.EXPANDED expanded = this.downExpanded;
        StringBuilder sb = new StringBuilder("onScrollYEnd velocity=");
        sb.append(pointF);
        sb.append(" displacement=");
        sb.append(f);
        sb.append(" currentQsFraction=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, f2, " currentNotifyFraction=", f3, " shouldScrollToNext=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(" isLastUpToExpand=", " downExpanded=", sb, z, z2);
        sb.append(expanded);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, sb.toString(), null, 8);
        this.isScrollYTracking = false;
        SeparateQSStatisicUtil.EXPANDED expanded2 = this.downExpanded;
        if (expanded2 == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION) {
            OplusSlidSwitchAnimation.FractionChangeListener fractionChangeListener = this.qsFractionListener;
            if (fractionChangeListener != null && ((z && this.currentQsFraction >= 1.0f) || (!z && this.currentQsFraction < 0.86f))) {
                fractionChangeListener.onFractionChangeFinished(this.currentQsFraction >= 1.0f);
            }
            this.separateQSManager.dispatchTouchEvent(motionEvent);
        } else if (expanded2 == SeparateQSStatisicUtil.EXPANDED.QS) {
            OplusSlidSwitchAnimation.FractionChangeListener fractionChangeListener2 = this.notificationFractionListener;
            if (fractionChangeListener2 != null && ((z && this.currentNotifyFraction >= 1.0f) || (!z && this.currentNotifyFraction < 0.86f))) {
                fractionChangeListener2.onFractionChangeFinished(this.currentNotifyFraction >= 1.0f);
            }
            this.notificationPanelViewController.getView().dispatchTouchEvent(motionEvent);
            ((LevelPositionAlgorithm) this.levelPositionAlgorithm.get()).releaseAlgorithm(0.0f);
        }
        OplusAxisSwipeDetector oplusAxisSwipeDetector = this.detector;
        if (oplusAxisSwipeDetector != null) {
            oplusAxisSwipeDetector.finishedScrolling();
        }
    }

    public final void onScrollYPrepare(MotionEvent motionEvent) {
        this.fractionListeners.clear();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.qsFractionListener = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(2);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.notificationFractionListener = anonymousClass12;
        this.fractionListeners.add(anonymousClass12);
        OplusSlidSwitchAnimation.FractionChangeListener fractionChangeListener = this.qsFractionListener;
        if (fractionChangeListener != null) {
            this.fractionListeners.add(fractionChangeListener);
        }
        if (this.downExpanded == SeparateQSStatisicUtil.EXPANDED.QS) {
            TemporarilyInfoManager.Companion.getInstance().setStarted(false);
            this.notificationPanelViewController.getView().dispatchTouchEvent(motionEvent);
            NotificationPanelView notificationPanelView = this.notificationPanelView;
            if (notificationPanelView != null) {
                notificationPanelView.bringToFront();
            }
        }
        if (this.downExpanded == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION) {
            this.separateQSManager.dispatchTouchEvent(motionEvent);
            View view = this.qsPanelView;
            if (view != null) {
                view.bringToFront();
            }
        }
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollListener
    public void onScrollYStart(float f, MotionEvent motionEvent) {
        View view;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onScrollYStart downExpanded:" + this.downExpanded, null, 8);
        this.isScrollYTracking = true;
        onScrollYPrepare(motionEvent);
        OplusSlidSwitchAnimation.HorizontalTranslationValue horizontalTranslationValue = this.slidSwitchAnimation.getHorizontalTranslationValue();
        boolean z = horizontalTranslationValue.getProgressiveController().isLogicRunning() || horizontalTranslationValue.getProgressiveController().isRubberbandLogicRunning();
        int iOrdinal = this.downExpanded.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2 && (view = this.qsPanelView) != null) {
                setScaleDisable(view, z);
                return;
            }
            return;
        }
        NotificationPanelView notificationPanelView = this.notificationPanelView;
        if (notificationPanelView != null) {
            setScaleDisable(notificationPanelView, z);
        }
    }

    public final void onSeparateNotifyExpandChange(boolean z) {
        if (!z || this.staticInfo.getDisuse()) {
            return;
        }
        if (this.staticInfo.getFrom() == SeparateQSStatisicUtil.EXPANDED.NONE || isKeyguardVisible$1()) {
            onTrackComm(SeparateQSStatisicUtil.EXPANDED.NOTIFICATION);
        }
    }

    public final void onTrackComm(SeparateQSStatisicUtil.EXPANDED expanded) {
        this.staticInfo.setTo(expanded);
        SeparateQSStatisicUtil.collectSeparateQsAndNotiExpandEvent(getContext(), this.staticInfo);
        this.staticInfo.reset();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.separateQSManager.addCallback(this.separateQSPluginListener);
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.mView, Dispatchers.getMain().getImmediate(), new C22451(null), 2);
        ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.statusBarHeight = SystemBarUtils.getStatusBarHeight(getContext());
        this.statusBarStateController.addCallback(this.statusBarStateListener);
        this.panelAnimationEx.getPanelExpandFraction().addCallback(this.panelAnimationFractionListener);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.separateQSManager.removeCallback(this.separateQSPluginListener);
        this.statusBarStateController.removeCallback(this.statusBarStateListener);
        this.panelAnimationEx.getPanelExpandFraction().removeCallback(this.panelAnimationFractionListener);
        this.slidSwitchAnimation.getHorizontalTranslationValue().release();
    }

    public final void prepareHorizontalTranslationStart(boolean z) {
        if (shouldBlockOccludedHorizontalQsExpand()) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "prepareHorizontalTranslationStart ignored: occluded and panels collapsed", null, 8);
            return;
        }
        this.notificationStackScrollLayoutController.getView().mExt.setHorizontalSwitchState(true);
        this.notificationStackScrollLayoutController.mView.resetScrollPosition();
        int iOrdinal = this.downExpanded.ordinal();
        if (iOrdinal == 1) {
            boolean zIsQsOnLeft = isQsOnLeft();
            float f = this.screenWidth;
            if (zIsQsOnLeft) {
                f = -f;
            }
            this.initTranslationX = f;
            View view = this.qsPanelView;
            if (view != null) {
                view.setTranslationX(f);
            }
            View view2 = this.qsPanelView;
            if (view2 != null) {
                view2.setAlpha(1.0f);
            }
            this.separateQSManager.expandQSPanel(false, z);
            JankUtils.gfxSceneBegin(getContext(), 22, JankUtils.NC_TO_QS, 0L, 4L, false);
        } else if (iOrdinal == 2) {
            boolean zIsQsOnLeft2 = isQsOnLeft();
            float f2 = this.screenWidth;
            if (!zIsQsOnLeft2) {
                f2 = -f2;
            }
            this.initTranslationX = f2;
            NotificationPanelView notificationPanelView = this.notificationPanelView;
            if (notificationPanelView != null) {
                notificationPanelView.setTranslationX(f2);
            }
            NotificationPanelView notificationPanelView2 = this.notificationPanelView;
            if (notificationPanelView2 != null) {
                notificationPanelView2.setAlpha(1.0f);
            }
            NotificationPanelViewController notificationPanelViewController = this.notificationPanelViewController;
            notificationPanelViewController.getClass();
            LogUtil.i(LogUtil.TAG_QS, "NotificationPanelView", "expandNotifPanelWithoutAnimate");
            notificationPanelViewController.mFixedDuration = 0;
            ((NotificationRowShowAnimationEx) DependencyEx.sDependency.getDependency(NotificationRowShowAnimationEx.class)).expandedNoAnimation();
            notificationPanelViewController.notifyExpandingStarted();
            notificationPanelViewController.fling("expandNotifPanelWithoutAnimate", 0.0f, true, false, 1.0f);
            notificationPanelViewController.mFixedDuration = -1;
            TemporarilyInfoManager.Companion.getInstance().setStarted(false);
            JankUtils.gfxSceneBegin(getContext(), 23, JankUtils.QS_TO_NC, 0L, 4L, false);
        }
        if (z) {
            return;
        }
        JankUtils.callGcSupression(3000);
    }

    public final void resetHorizontalTranslationView() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "resetHorizontalTranslationView", null, 8);
        View view = this.qsPanelView;
        if (view != null) {
            view.setTranslationX(0.0f);
        }
        NotificationPanelView notificationPanelView = this.notificationPanelView;
        if (notificationPanelView != null) {
            notificationPanelView.setTranslationX(0.0f);
        }
        this.separateQSManager.setClipToPaddingForScroll(false);
        this.separateQSManager.handleIgnoreParentBoundsForScroll(false);
    }

    public final SeparateQSStatisicUtil.EXPANDED resolveReadablePanelForTranslationX() {
        View view = this.qsPanelView;
        boolean z = false;
        boolean z2 = view != null && view.getVisibility() == 0 && view.isShown() && !this.separateQSManager.isFullyCollapsed();
        NotificationPanelView notificationPanelView = this.notificationPanelView;
        if (notificationPanelView != null && notificationPanelView.getVisibility() == 0 && notificationPanelView.isShown() && !this.notificationPanelViewController.isFullyCollapsed()) {
            z = true;
        }
        boolean zIsRunning = this.slidSwitchAnimation.getHorizontalTranslationValue().isRunning();
        if (z2 && !z && !zIsRunning) {
            return SeparateQSStatisicUtil.EXPANDED.QS;
        }
        if (z && !z2 && !zIsRunning) {
            return SeparateQSStatisicUtil.EXPANDED.NOTIFICATION;
        }
        SeparateQSStatisicUtil.EXPANDED expanded = this.lastDownExpanded;
        return (expanded == SeparateQSStatisicUtil.EXPANDED.QS || expanded == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION) ? expanded : this.downExpanded;
    }

    public final void setScaleDisable(View view, boolean z) {
        view.setTag(R.id.scale_disable_tag, Boolean.valueOf(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void settleHorizontalScrollPreserveGesture() {
        /*
            r5 = this;
            com.oplus.systemui.separate.animation.OplusSlidSwitchAnimation r0 = r5.slidSwitchAnimation
            com.oplus.systemui.separate.animation.OplusSlidSwitchAnimation$HorizontalTranslationValue r0 = r0.getHorizontalTranslationValue()
            boolean r1 = r5.getLastScrollToNext()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L1d
            com.oplus.systemui.separate.event.OplusAxisSwipeDetector r1 = r5.detector
            if (r1 == 0) goto L17
            boolean r1 = r1.shouldScrollXToNext()
            goto L18
        L17:
            r1 = r3
        L18:
            if (r1 == 0) goto L1b
            goto L1d
        L1b:
            r1 = r3
            goto L1e
        L1d:
            r1 = r2
        L1e:
            r4 = 0
            r5.flingHorizontalTranslationToState(r4, r1, r2)
            r0.setBlocking(r3)
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController r5 = r5.notificationStackScrollLayoutController
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r5 = r5.getView()
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt r5 = r5.mExt
            r5.setHorizontalSwitchState(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.OplusPanelViewPagerController.settleHorizontalScrollPreserveGesture():void");
    }

    public final boolean shouldBlockOccludedHorizontalQsExpand() {
        return ((KeyguardStateControllerImpl) this.keyguardStateController).mOccluded && this.separateQSManager.isFullyCollapsed() && this.notificationPanelViewController.isFullyCollapsed();
    }

    public final void stopHorizontalSlideSwitchOnCollapse(PanelType panelType) {
        boolean zIsRunning = this.slidSwitchAnimation.getHorizontalTranslationValue().isRunning();
        boolean zIsRunningAnimation = this.notificationPanelViewController.mPanelAnimationEx.isRunningAnimation();
        boolean zIsQsAnimationRunning = this.separateQSManager.isQsAnimationRunning();
        boolean zIsClosing = this.notificationPanelViewController.isClosing();
        boolean zIsClosing2 = this.separateQSManager.isClosing();
        boolean z = this.currentNotifyFraction > 0.0f && this.currentQsFraction > 0.0f;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            SeparateQSStatisicUtil.EXPANDED expanded = this.downExpanded;
            String qSAndNPVCTranslationX = getQSAndNPVCTranslationX();
            StringBuilder sb = new StringBuilder("stopHorizontalSlideSwitchOnCollapse callerPanel=");
            sb.append(panelType);
            sb.append(" downExpanded=");
            sb.append(expanded);
            sb.append(" ");
            DeviceSettingItem$$ExternalSyntheticOutline0.m(qSAndNPVCTranslationX, " isHRunning=", " ntfRunning=", sb, zIsRunning);
            KeyguardLogger$$ExternalSyntheticOutline0.m(" qsRunning=", " isNtfClosing=", sb, zIsRunningAnimation, zIsQsAnimationRunning);
            Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(" isQsClosing=", "OplusPanelViewPagerController-->", sb, zIsClosing, zIsClosing2));
        }
        if (panelType == null) {
            OplusSlidSwitchAnimation.HorizontalTranslationValue horizontalTranslationValue = this.slidSwitchAnimation.getHorizontalTranslationValue();
            if (horizontalTranslationValue.isRunning()) {
                horizontalTranslationValue.getProgressiveController().skipToEnd();
                return;
            }
            return;
        }
        if (zIsRunning && z) {
            int iOrdinal = panelType.ordinal();
            if (iOrdinal == 0) {
                if (this.downExpanded == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION) {
                    OplusSeparateQSManager.collapseQSPanel$default(this.separateQSManager, false, true, false, null, 12);
                }
            } else if (iOrdinal == 1 && this.downExpanded == SeparateQSStatisicUtil.EXPANDED.QS) {
                this.notificationPanelViewController.collapseNotifPanelWithoutAnimate();
            }
        }
    }

    public final void switchBlockingGestureToVertical(OplusAxisSwipeDetector oplusAxisSwipeDetector) {
        PageType pageType = getDownOnQsArea() ? PageType.QS : PageType.NOTIFICATION;
        this.targetPage = pageType;
        if (pageType == PageType.QS) {
            OplusSeparateQSManager.collapseQSPanel$default(this.separateQSManager, false, true, false, null, 12);
        } else {
            this.notificationPanelViewController.collapseNotifPanelWithoutAnimate();
            this.skipQsToNotifyScrollForVerticalHandoff = true;
        }
        oplusAxisSwipeDetector.switchBlockingToDraggingY();
    }

    public final void syncHorizontalTranslationDown() {
        OplusSlidSwitchAnimation.HorizontalTranslationValue horizontalTranslationValue = this.slidSwitchAnimation.getHorizontalTranslationValue();
        Float lastDownExpandedTranslationX = getLastDownExpandedTranslationX();
        if (lastDownExpandedTranslationX != null) {
            horizontalTranslationValue.getProgressiveController().downTo(lastDownExpandedTranslationX.floatValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void syncHorizontalTranslationMove(float r7) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.OplusPanelViewPagerController.syncHorizontalTranslationMove(float):void");
    }

    public final void transferQNSwitchForKeyguard(float f, float f2, boolean z) {
        NotificationPanelView notificationPanelView;
        this.currentQsFraction = f;
        CentralSurfaces centralSurfaces = this.centralSurfaces;
        if (centralSurfaces == null || !((CentralSurfacesImpl) centralSurfaces).isKeyguardShowing()) {
            return;
        }
        OplusAxisSwipeDetector oplusAxisSwipeDetector = this.detector;
        if (oplusAxisSwipeDetector == null || !oplusAxisSwipeDetector.isDraggingOrSettling()) {
            float fCoerceIn = RangesKt___RangesKt.coerceIn(1.0f - (f / 0.45f), 0.0f, 1.0f);
            if ((fCoerceIn == 0.0f || fCoerceIn == 1.0f) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m(NotificationPanelViewController$$ExternalSyntheticOutline0.m("transferQNSwitchForKeyguard expanded=", z, " expansion=", f2, " alpha="), fCoerceIn, "OplusPanelViewPagerController-->", "SystemUi--QuickSettings");
            }
            this.statusBarKeyguardViewManager.setQsExpansion(f2);
            if (z) {
                this.targetPage = PageType.QS;
                if (f2 == 1.0f && !this.staticInfo.getDisuse() && this.downOnYHotArea) {
                    onTrackComm(SeparateQSStatisicUtil.EXPANDED.QS);
                }
            } else if (f2 == 0.0f) {
                NotificationPanelView notificationPanelView2 = this.notificationPanelView;
                if (Intrinsics.areEqual(notificationPanelView2 != null ? Float.valueOf(notificationPanelView2.getTransitionAlpha()) : null, 0.0f) && (notificationPanelView = this.notificationPanelView) != null) {
                    notificationPanelView.setTransitionAlpha(1.0f);
                }
            }
            NotificationPanelView notificationPanelView3 = this.notificationPanelView;
            if (notificationPanelView3 != null) {
                updateNotificationPanelAlpha(notificationPanelView3, fCoerceIn, "transfer");
            }
        }
    }

    public final void updateNotifyExpandFraction(float f, boolean z) {
        SeparateQSStatisicUtil.EXPANDED expanded;
        OplusSlidSwitchAnimation.FractionChangeListener fractionChangeListener;
        this.currentNotifyFraction = f;
        if (isKeyguardVisible$1() || (expanded = this.downExpanded) == SeparateQSStatisicUtil.EXPANDED.NOTIFICATION) {
            return;
        }
        if (expanded == SeparateQSStatisicUtil.EXPANDED.NONE && this.currentNotifyFraction >= 0.86f && this.currentQsFraction != 0.0f) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusPanelViewPagerController-->avoid overlap, collapseQSPanel");
            }
            OplusSeparateQSManager.collapseQSPanel$default(this.separateQSManager, false, true, false, null, 12);
        }
        if (!z && f == 0.0f) {
            this.hasCalledDownEvent = false;
        }
        if (this.fractionListeners.isEmpty() || !CollectionsKt___CollectionsKt.contains(this.fractionListeners, this.notificationFractionListener) || (fractionChangeListener = this.notificationFractionListener) == null) {
            return;
        }
        if (f <= 1.0f) {
            fractionChangeListener.onFractionChanged(f);
        }
        if ((f != 0.0f && f < 1.0f) || this.isScrollYTracking) {
            return;
        }
        fractionChangeListener.onFractionChangeFinished(f >= 1.0f);
    }

    public final void updateQSExpandFraction(float f, boolean z, boolean z2) {
        OplusSlidSwitchAnimation.FractionChangeListener fractionChangeListener;
        this.currentQsFraction = f;
        if (isKeyguardVisible$1()) {
            return;
        }
        if (f == 0.0f) {
            NotificationPanelView notificationPanelView = this.notificationPanelView;
            if (!Intrinsics.areEqual(notificationPanelView != null ? Float.valueOf(notificationPanelView.getTransitionAlpha()) : null, 1.0f)) {
                NotificationPanelView notificationPanelView2 = this.notificationPanelView;
                if (notificationPanelView2 != null) {
                    updateNotificationPanelAlpha(notificationPanelView2, 1.0f, "updateQSExpandFraction");
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "OplusPanelViewPagerController-->updateQSExpandFraction force set transitionAlpha = 1 for notificationPanelView");
                }
            }
        }
        if (z && !this.staticInfo.getDisuse() && this.staticInfo.getFrom() == SeparateQSStatisicUtil.EXPANDED.NONE) {
            onTrackComm(SeparateQSStatisicUtil.EXPANDED.QS);
            NotificationPanelViewControllerEx ext = this.notificationPanelViewController.getExt();
            if (ext != null) {
                ext.resetHeadsUpAnimationStatus();
            }
        }
        SeparateQSStatisicUtil.EXPANDED expanded = this.downExpanded;
        if (expanded == SeparateQSStatisicUtil.EXPANDED.QS) {
            return;
        }
        if (expanded == SeparateQSStatisicUtil.EXPANDED.NONE && this.currentQsFraction >= 0.86f && this.currentNotifyFraction != 0.0f) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusPanelViewPagerController-->avoid overlap, collapseNotifPanelWithoutAnimate");
            }
            this.notificationPanelViewController.collapseNotifPanelWithoutAnimate();
        }
        if (!z2 && f == 0.0f) {
            this.hasCalledDownEvent = false;
        }
        if (this.fractionListeners.isEmpty() || !CollectionsKt___CollectionsKt.contains(this.fractionListeners, this.qsFractionListener) || (fractionChangeListener = this.qsFractionListener) == null) {
            return;
        }
        if (f <= 1.0f) {
            fractionChangeListener.onFractionChanged(f);
        }
        if ((f != 0.0f && f < 1.0f) || this.isScrollYTracking) {
            return;
        }
        fractionChangeListener.onFractionChangeFinished(f >= 1.0f);
    }
}
