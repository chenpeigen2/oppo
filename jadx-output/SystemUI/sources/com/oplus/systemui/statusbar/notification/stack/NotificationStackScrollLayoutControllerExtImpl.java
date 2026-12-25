package com.oplus.systemui.statusbar.notification.stack;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RuntimeShader;
import android.os.Handler;
import android.util.Log;
import android.util.MathUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.statusbar.NotificationShadeDepthControllerEx;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.VisualStabilityCoordinatorEx;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflateDelayStrategy;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.NotificationMenuRow;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx;
import com.android.systemui.statusbar.notification.stack.NotificationSeedlingInteractor;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.OplusStatusBarNotificationActivityStarterEx;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import com.android.systemui.util.JankUtils;
import com.android.systemui.util.LargeScreenUtils;
import com.android.systemui.util.SeparateModeHelper;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplus.systemui.notification.aod.OplusPanoramicAodCoreStartable;
import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import com.oplus.systemui.notification.blur.OplusNotificationTiltShiftBlurController$nsslSizeChangedListener$1;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpContainerWindow;
import com.oplus.systemui.notification.lockscreen.LockScreenExpandOriginController;
import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractor;
import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl;
import com.oplus.systemui.panelanimation.platformblur.MaterialBlurStateManager;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRowControllerManager;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon;
import com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperExImpl;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationStackScrollLayoutControllerExtImpl extends NotificationStackScrollLayoutControllerExt {
    public static final Companion Companion = new Companion();
    private static final String MASK_AGSL = "uniform float fade;\nhalf4 main(float2 coord) {\n    float a = min(coord.y / fade, 1.0);\n    return half4(1.0, 1.0, 1.0, a);\n}\n";
    private static final String TAG = "NotificationStackScrollLayoutControllerExtImpl";
    private final MutableStateFlow _viewScaleFromPanelFlow;
    private final NotificationDependOnCommon common;
    public boolean hasRenderEffect;
    private final Lazy headsUpController;
    public boolean hiddenByKeyguardQsCover;
    public boolean isDownInNsslAlphaArea;
    public boolean isScrolling;
    private KeyguardUpdateMonitorCallback keyguardOccludeCallback;
    private final Lazy keyguardUpdateMonitor;
    private final Lazy lockScreenExpandOriginController;
    private final Handler mainHandler;
    private final Lazy materialBlurStateManager;
    private final NotifPipeline notifPipeline;
    private NotificationStackScrollLayout notifScroller;
    private final Lazy notificationActivityStarterLazy;
    private final Lazy notificationCapsuleInteractor;
    private final Lazy notificationPanelViewControllerEx;
    private final Lazy notificationSectionsManagerEx;
    private final NotificationSeedlingInteractor notificationSeedlingInteractor;
    private final Lazy notificationShadeDepthControllerEx;
    private NotificationStackScrollLayoutController nsslController;
    private final Lazy oplusPanelKeyguardAnimControllerImpl;
    private final Lazy oplusPanoramicAodRepository;
    public int ownScrollY;
    private final Runnable resetScrollState;
    private final Runnable scrollEndDebounceAction;
    private final SeedlingPluginManager seedlingPluginManager;
    public int statusBarState;
    private final StatusBarStateController statusBarStateController;
    private NotificationSwipeHelper swipeHelper;
    public int tiltShiftBlurContainerHeight;
    private final int[] tmpLocations;
    public float viewScaleFromPanel;
    public float viewScaleFromPanelAnim;
    public VisualStabilityCoordinatorEx visualStabilityCoordinatorEx;
    private final kotlin.Lazy strategy$delegate = LazyKt__LazyJVMKt.lazy(new NotificationStackScrollLayoutControllerExtImpl$$ExternalSyntheticLambda0());
    private final TopFadeDrawer topFadeDrawer = new TopFadeDrawer();
    private final CopyOnWriteArrayList<NotificationStackScrollLayoutControllerExt.OnSizeChangedListener> sizeChangedListeners = new CopyOnWriteArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TopFadeDrawer implements NotificationStackScrollLayout.OplusDispatchDrawHook {
        public int fadeHeight;
        private final Paint maskPaint;
        private RuntimeShader maskShader;
        public int maskShaderHeight;

        public TopFadeDrawer() {
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            this.maskPaint = paint;
            this.maskShaderHeight = -1;
        }

        public final int getFadeHeight() {
            return this.fadeHeight;
        }

        public boolean onDispatchDraw(Canvas canvas) {
            int iMin;
            float f;
            float f2;
            ViewGroup view;
            NotificationStackScrollLayoutControllerExtImpl notificationStackScrollLayoutControllerExtImpl = NotificationStackScrollLayoutControllerExtImpl.this;
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutControllerExtImpl.notifScroller;
            if (notificationStackScrollLayout != null && this.fadeHeight > 0 && canvas.isHardwareAccelerated()) {
                int width = notificationStackScrollLayout.getWidth();
                NotificationPanelViewController base = ((NotificationPanelViewControllerEx) notificationStackScrollLayoutControllerExtImpl.notificationPanelViewControllerEx.get()).getBase();
                int iMax = Math.max(width, (base == null || (view = base.getView()) == null) ? 0 : view.getWidth());
                int height = notificationStackScrollLayout.getHeight();
                if (iMax > 0 && height > 0 && (iMin = Math.min(this.fadeHeight, height)) > 0) {
                    canvas.save();
                    canvas.clipRect(Integer.MIN_VALUE, iMin, Integer.MAX_VALUE, Integer.MAX_VALUE);
                    notificationStackScrollLayout.drawDispatchedChildren(canvas);
                    canvas.restore();
                    if (((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayout.mExt).isHorizontalSwitch) {
                        f = iMax;
                        f2 = 0.20000005f * f;
                    } else {
                        f = 0.0f;
                        f2 = 0.0f;
                    }
                    float f3 = -f2;
                    float f4 = iMax + f;
                    float f5 = iMin;
                    int iSaveLayer = canvas.saveLayer(f3, 0.0f, f4, f5, null);
                    notificationStackScrollLayout.drawDispatchedChildren(canvas);
                    RuntimeShader runtimeShader = this.maskShader;
                    if (runtimeShader == null) {
                        runtimeShader = new RuntimeShader(NotificationStackScrollLayoutControllerExtImpl.MASK_AGSL);
                        this.maskShader = runtimeShader;
                        this.maskPaint.setShader(runtimeShader);
                    }
                    if (this.maskShaderHeight != iMin) {
                        runtimeShader.setFloatUniform("fade", f5);
                        this.maskShaderHeight = iMin;
                    }
                    canvas.drawRect(f3, 0.0f, f4, f5, this.maskPaint);
                    canvas.restoreToCount(iSaveLayer);
                    return true;
                }
            }
            return false;
        }

        public final void releaseMaskResources() {
            this.maskPaint.setShader(null);
            this.maskShader = null;
            this.maskShaderHeight = -1;
        }

        public final void setFadeHeight(int i) {
            this.fadeHeight = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExtImpl$attach$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ NotificationStackScrollLayoutControllerExtImpl this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardOccludeChange(boolean z, boolean z2) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController;
            if (z || (notificationStackScrollLayoutController = this.this$0.nsslController) == null || notificationStackScrollLayoutController.mView == null) {
                return;
            }
            notificationStackScrollLayoutController.updateAlpha$2();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExtImpl$attach$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExtImpl$attach$4$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ NotificationStackScrollLayoutControllerExtImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExtImpl$attach$4$1$1, reason: invalid class name and collision with other inner class name */
            final class C09111 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ NotificationStackScrollLayoutControllerExtImpl this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExtImpl$attach$4$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                public final class C09121 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ NotificationStackScrollLayoutControllerExtImpl this$0;

                    public /* synthetic */ C09121(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                float fFloatValue = ((Number) obj).floatValue();
                                NotificationStackScrollLayoutControllerExtImpl notificationStackScrollLayoutControllerExtImpl = this.this$0;
                                notificationStackScrollLayoutControllerExtImpl.viewScaleFromPanelAnim = fFloatValue;
                                notificationStackScrollLayoutControllerExtImpl.updateNotificationViewScale(false);
                                break;
                            default:
                                float fFloatValue2 = ((Number) obj).floatValue();
                                NotificationStackScrollLayout notificationStackScrollLayout = this.this$0.notifScroller;
                                if (notificationStackScrollLayout != null) {
                                    notificationStackScrollLayout.setTranslationYForPanelAnim(fFloatValue2);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C09111(NotificationStackScrollLayoutControllerExtImpl notificationStackScrollLayoutControllerExtImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationStackScrollLayoutControllerExtImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C09111(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C09111) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow notificationAnimScale = ((OplusPanelKeyguardAnimControllerImpl) this.this$0.oplusPanelKeyguardAnimControllerImpl.get()).getNotificationAnimScale();
                        NotificationStackScrollLayoutControllerExtImpl notificationStackScrollLayoutControllerExtImpl = this.this$0;
                        C09121 c09121 = new C09121(0);
                        c09121.this$0 = notificationStackScrollLayoutControllerExtImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (notificationAnimScale.collect(c09121, this) == coroutine_suspended) {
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

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExtImpl$attach$4$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ NotificationStackScrollLayoutControllerExtImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(NotificationStackScrollLayoutControllerExtImpl notificationStackScrollLayoutControllerExtImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationStackScrollLayoutControllerExtImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow notificationAnimTranslateY = ((OplusPanelKeyguardAnimControllerImpl) this.this$0.oplusPanelKeyguardAnimControllerImpl.get()).getNotificationAnimTranslateY();
                        NotificationStackScrollLayoutControllerExtImpl notificationStackScrollLayoutControllerExtImpl = this.this$0;
                        C09111.C09121 c09121 = new C09111.C09121(i2);
                        c09121.this$0 = notificationStackScrollLayoutControllerExtImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (notificationAnimTranslateY.collect(c09121, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(NotificationStackScrollLayoutControllerExtImpl notificationStackScrollLayoutControllerExtImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationStackScrollLayoutControllerExtImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C09111(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(this.this$0, null), 2);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass4(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass4 anonymousClass4 = NotificationStackScrollLayoutControllerExtImpl.this.new AnonymousClass4((Continuation) obj3);
            anonymousClass4.L$0 = (LifecycleOwner) obj;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(NotificationStackScrollLayoutControllerExtImpl.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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

    public NotificationStackScrollLayoutControllerExtImpl(Lazy lazy, SeedlingPluginManager seedlingPluginManager, NotificationDependOnCommon notificationDependOnCommon, Lazy lazy2, StatusBarStateController statusBarStateController, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, NotificationSeedlingInteractor notificationSeedlingInteractor, NotifPipeline notifPipeline, Lazy lazy7, Handler handler, Lazy lazy8, Lazy lazy9, Lazy lazy10, Lazy lazy11) {
        this.notificationSectionsManagerEx = lazy;
        this.seedlingPluginManager = seedlingPluginManager;
        this.common = notificationDependOnCommon;
        this.keyguardUpdateMonitor = lazy2;
        this.statusBarStateController = statusBarStateController;
        this.notificationActivityStarterLazy = lazy3;
        this.notificationShadeDepthControllerEx = lazy4;
        this.oplusPanelKeyguardAnimControllerImpl = lazy5;
        this.oplusPanoramicAodRepository = lazy6;
        this.notificationSeedlingInteractor = notificationSeedlingInteractor;
        this.notifPipeline = notifPipeline;
        this.headsUpController = lazy7;
        this.mainHandler = handler;
        this.notificationCapsuleInteractor = lazy8;
        this.notificationPanelViewControllerEx = lazy9;
        this.materialBlurStateManager = lazy10;
        this.lockScreenExpandOriginController = lazy11;
        NotificationStackScrollLayoutControllerExtImpl$resetScrollState$1 notificationStackScrollLayoutControllerExtImpl$resetScrollState$1 = new NotificationStackScrollLayoutControllerExtImpl$resetScrollState$1(1);
        notificationStackScrollLayoutControllerExtImpl$resetScrollState$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.scrollEndDebounceAction = notificationStackScrollLayoutControllerExtImpl$resetScrollState$1;
        NotificationStackScrollLayoutControllerExtImpl$resetScrollState$1 notificationStackScrollLayoutControllerExtImpl$resetScrollState$12 = new NotificationStackScrollLayoutControllerExtImpl$resetScrollState$1(0);
        notificationStackScrollLayoutControllerExtImpl$resetScrollState$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.resetScrollState = notificationStackScrollLayoutControllerExtImpl$resetScrollState$12;
        this._viewScaleFromPanelFlow = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));
        this.viewScaleFromPanel = 1.0f;
        this.viewScaleFromPanelAnim = 1.0f;
        this.tmpLocations = new int[2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotifInflateDelayStrategy getStrategy() {
        return (NotifInflateDelayStrategy) this.strategy$delegate.getValue();
    }

    private final boolean getTiltShiftBlurEnabled() {
        return ((MaterialBlurStateManager) this.materialBlurStateManager.get()).getTiltShiftBlurEnabled();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void addOnSizeChangedListener(NotificationStackScrollLayoutControllerExt.OnSizeChangedListener onSizeChangedListener) {
        this.sizeChangedListeners.addIfAbsent(onSizeChangedListener);
    }

    public final void applyKeyguardQsCoverVisibility(NotificationStackScrollLayout notificationStackScrollLayout, float f, float f2, int i) {
        if (notificationStackScrollLayout.getVisibility() == i) {
            this.hiddenByKeyguardQsCover = i == 4;
            return;
        }
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("syncVisibilityForKeyguardQsCoverAlpha: ", notificationStackScrollLayout.getVisibility(), i, " -> ", " alpha=");
        sbM.append(f);
        sbM.append(" qsExpansion=");
        sbM.append(f2);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM.toString(), null, 8);
        notificationStackScrollLayout.setVisibility(i);
        this.hiddenByKeyguardQsCover = i == 4;
    }

    public final void applyTopFade(View view, String str, int i) {
        if (view == null || this.ownScrollY == 0 || !getTiltShiftBlurEnabled() || i == 0) {
            return;
        }
        try {
            this.topFadeDrawer.setFadeHeight(i);
            this.hasRenderEffect = true;
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "applyTopFade width: " + view.getWidth() + "; height: " + i + "; reason: " + str, null, 8);
            Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void attach(NotificationStackScrollLayout notificationStackScrollLayout, NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationSwipeHelper notificationSwipeHelper) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotificationStackScrollLayoutControllerExtImpl-->attach");
        }
        this.notifScroller = notificationStackScrollLayout;
        this.nsslController = notificationStackScrollLayoutController;
        if (notificationStackScrollLayout != null) {
            notificationStackScrollLayout.setOplusDispatchDrawHook(this.topFadeDrawer);
        }
        this.swipeHelper = notificationSwipeHelper;
        if (this.keyguardOccludeCallback == null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).registerCallback(anonymousClass2);
            this.keyguardOccludeCallback = anonymousClass2;
        }
        this.seedlingPluginManager.setNssLController(notificationStackScrollLayoutController);
        this.visualStabilityCoordinatorEx = (VisualStabilityCoordinatorEx) DependencyEx.sDependency.getDependency(VisualStabilityCoordinatorEx.class);
        if (notificationStackScrollLayout != null) {
            RepeatWhenAttachedKt.repeatWhenAttached$default(notificationStackScrollLayout, null, new AnonymousClass4(null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean canChildBeDismissedInDirectionOverride(android.view.View r6, boolean r7) {
        /*
            r5 = this;
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L17
            java.lang.String r0 = "Notification"
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)
            if (r0 == 0) goto L17
            java.lang.String r0 = "canChildBeDismissedInDirectionOverride isRightOrDown="
            java.lang.String r1 = "NotificationStackScrollLayoutControllerExtImpl-->"
            java.lang.String r2 = "SystemUi--Notification"
            com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r0, r1, r2, r7)
        L17:
            if (r6 == 0) goto L4e
            boolean r0 = r6 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            if (r0 == 0) goto L4e
            r0 = r6
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r0
            boolean r1 = r0.mIsHeadsUp
            if (r1 == 0) goto L27
            r5 = 1000(0x3e8, float:1.401E-42)
            goto L2d
        L27:
            com.android.systemui.plugins.statusbar.StatusBarStateController r5 = r5.statusBarStateController
            int r5 = r5.getState()
        L2d:
            java.lang.String r1 = ""
            if (r7 == 0) goto L40
            android.content.Context r2 = r0.getContext()
            com.android.systemui.statusbar.notification.collection.NotificationEntry r0 = r0.getEntry()
            java.lang.String r3 = "swipe_right"
            com.oplus.systemui.statusbar.util.NotificationStatisticUtil.collectNotificationMenuEvent(r2, r0, r1, r3, r5)
            goto L4e
        L40:
            android.content.Context r2 = r0.getContext()
            com.android.systemui.statusbar.notification.collection.NotificationEntry r0 = r0.getEntry()
            java.lang.String r3 = "swipe_left"
            com.oplus.systemui.statusbar.util.NotificationStatisticUtil.collectNotificationMenuEvent(r2, r0, r1, r3, r5)
        L4e:
            r5 = 0
            r0 = 1
            if (r6 == 0) goto L59
            boolean r1 = r6.isLayoutRtl()
            if (r1 != r0) goto L59
            goto L5e
        L59:
            if (r7 != 0) goto L5d
            r7 = r0
            goto L5e
        L5d:
            r7 = r5
        L5e:
            com.oplusos.systemui.common.feature.FeatureOption r1 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r1.getClass()
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
            r2 = 0
            if (r1 != 0) goto L96
            if (r7 == 0) goto L96
            boolean r1 = r6 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            if (r1 == 0) goto L96
            r1 = r6
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r1 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r1
            com.android.systemui.statusbar.notification.headsup.PinnedStatus r3 = r1.mPinnedStatus
            boolean r3 = r3.isPinned()
            if (r3 != 0) goto L96
            com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin r1 = r1.getProvider()
            boolean r3 = r1 instanceof com.android.systemui.statusbar.notification.row.NotificationMenuRow
            if (r3 == 0) goto L86
            com.android.systemui.statusbar.notification.row.NotificationMenuRow r1 = (com.android.systemui.statusbar.notification.row.NotificationMenuRow) r1
            goto L87
        L86:
            r1 = r2
        L87:
            if (r1 == 0) goto Lbd
            boolean r3 = r1.isMenuSnapped()
            if (r3 != 0) goto L96
            boolean r1 = r1.isSnappingToDismiss()
            if (r1 != 0) goto L96
            goto Lbd
        L96:
            boolean r1 = r6 instanceof com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow
            if (r1 == 0) goto Lcb
            r1 = r6
            com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow r1 = (com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow) r1
            com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin r3 = r1.getProvider()
            boolean r4 = r3 instanceof com.oplus.systemui.statusbar.notification.customcard.OplusCustomMenuRow
            if (r4 == 0) goto La8
            r2 = r3
            com.oplus.systemui.statusbar.notification.customcard.OplusCustomMenuRow r2 = (com.oplus.systemui.statusbar.notification.customcard.OplusCustomMenuRow) r2
        La8:
            if (r2 == 0) goto Lb5
            boolean r3 = r2.mMenuSnapped
            if (r3 != 0) goto Lb5
            boolean r3 = r2.mSnappingToDismiss
            if (r3 != 0) goto Lb5
            if (r7 == 0) goto Lb5
            goto Lbd
        Lb5:
            if (r2 == 0) goto Lbe
            boolean r7 = r2.isImmersiveState()
            if (r7 == 0) goto Lbe
        Lbd:
            return r5
        Lbe:
            com.android.systemui.plugins.custom.CustomRowEntry r7 = r1.getEntry()
            if (r7 == 0) goto Lcb
            boolean r7 = r7.isShowDeleteMenu()
            if (r7 != r0) goto Lcb
            return r0
        Lcb:
            int r7 = com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.$r8$clinit
            boolean r7 = r6 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            if (r7 == 0) goto Ld7
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r6 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r6
            boolean r5 = r6.canExpandableViewBeDismissed()
        Ld7:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExtImpl.canChildBeDismissedInDirectionOverride(android.view.View, boolean):boolean");
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public boolean canMenuReset(View view, NotificationSwipeHelper notificationSwipeHelper) {
        return notificationSwipeHelper.getExposedMenuView() != null && Intrinsics.areEqual(view, notificationSwipeHelper.getExposedMenuView());
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public boolean canOplusCustomRowBeDismiss(View view) {
        CustomRowEntry entry;
        if ((view instanceof OplusCustomRow) && (entry = ((OplusCustomRow) view).getEntry()) != null) {
            return entry.isShowDeleteMenu();
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void dismissOplusCustomRow(View view) throws PendingIntent.CanceledException {
        if (view instanceof OplusCustomRow) {
            ((OplusCustomRowControllerManager) DependencyEx.sDependency.getDependency(OplusCustomRowControllerManager.class)).dissmissCustomRow((OplusCustomRow) view, OplusCustomRowControllerManager.ACTION_TYPE_RIGHT_DELETE);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public final void endScrollNotificationList(boolean z) {
        this.isScrolling = false;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "isScrolling: false", null, 8);
        NotificationShadeDepthControllerEx notificationShadeDepthControllerEx = (NotificationShadeDepthControllerEx) this.notificationShadeDepthControllerEx.get();
        if (notificationShadeDepthControllerEx != null) {
            notificationShadeDepthControllerEx.restrainNavigationBarInvertColor(2, false);
        }
        Handler handler = this.mainHandler;
        Runnable runnable = this.scrollEndDebounceAction;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 100L);
        if (z) {
            JankUtils.gfxSceneEnd(this.common.getApplicationContext(), 4);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public int getConstrainSwipeStartPosition(NotificationMenuRowPlugin notificationMenuRowPlugin) {
        View menuView = notificationMenuRowPlugin.getMenuView();
        return (menuView == null || !(menuView instanceof ViewGroup) || ((ViewGroup) menuView).getChildCount() > 0 || !(notificationMenuRowPlugin instanceof NotificationMenuRow)) ? super.getConstrainSwipeStartPosition(notificationMenuRowPlugin) : Math.abs((int) ((NotificationMenuRow) notificationMenuRowPlugin).getDismissThreshold());
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public boolean getHasOplusLogic() {
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public int getNsslWidth() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.notifScroller;
        if (notificationStackScrollLayout != null) {
            return notificationStackScrollLayout.getWidth();
        }
        return 0;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public Pair<Float, Float> getSettingDismissAnimator(float f, float f2, View view) throws Resources.NotFoundException {
        float f3;
        int[] locationOnScreen;
        NotificationStackScrollLayout notificationStackScrollLayout = this.notifScroller;
        float topPadding = 0.0f;
        if (notificationStackScrollLayout != null) {
            Context applicationContext = this.common.getApplicationContext();
            float translationY = view != null ? view.getTranslationY() : 0.0f;
            float height = view != null ? view.getHeight() : 0.0f;
            int dimensionPixelOffset = applicationContext.getResources().getDimensionPixelOffset(R.dimen.notification_shelf_height);
            int currentStackHeight = ((NotificationStackScrollLayoutExt) DependencyEx.sDependency.getDependency(NotificationStackScrollLayoutExt.class)).getCurrentStackHeight(notificationStackScrollLayout);
            float topPadding2 = notificationStackScrollLayout.getTopPadding();
            if (topPadding2 < f) {
                topPadding2 = f;
            }
            float f4 = currentStackHeight - dimensionPixelOffset;
            if (topPadding2 > f4) {
                topPadding2 = f4;
            }
            f3 = (topPadding2 - ((view == null || (locationOnScreen = view.getLocationOnScreen()) == null) ? 0 : locationOnScreen[1])) + translationY;
            float f5 = f + f2;
            if (f5 > f4) {
                float f6 = currentStackHeight + dimensionPixelOffset;
                if (f5 > f6) {
                    f5 = f6;
                }
                float f7 = f5 - f;
                if (0.0f < f7) {
                    topPadding = f7;
                }
            } else if (f < notificationStackScrollLayout.getTopPadding()) {
                topPadding = (f2 - notificationStackScrollLayout.getTopPadding()) + f;
            }
            if (topPadding > height) {
                topPadding = height / 2.0f;
            }
        } else {
            f3 = 0.0f;
        }
        return Pair.create(Float.valueOf(topPadding), Float.valueOf(f3));
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public Pair<Float, Integer> getSettingInitialAnimator(float f, float f2, float f3) throws Resources.NotFoundException {
        float f4;
        Context applicationContext = this.common.getApplicationContext();
        int topPadding = 0;
        if (LargeScreenUtils.shouldUseSplitNotificationShade(applicationContext.getResources())) {
            float height = ((NotificationPanelViewController) ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getShadeViewController()).getView().getHeight();
            float f5 = f + f3;
            if (f5 > height) {
                topPadding = (int) (height - f5);
                f = height - f3;
            }
        } else {
            int dimensionPixelOffset = applicationContext.getResources().getDimensionPixelOffset(R.dimen.notification_shelf_height);
            NotificationStackScrollLayout notificationStackScrollLayout = this.notifScroller;
            if (notificationStackScrollLayout != null) {
                int currentStackHeight = ((NotificationStackScrollLayoutExt) DependencyEx.sDependency.getDependency(NotificationStackScrollLayoutExt.class)).getCurrentStackHeight(notificationStackScrollLayout);
                float f6 = f + f3;
                int i = notificationStackScrollLayout.mMaxLayoutHeight;
                if (f6 > i - dimensionPixelOffset) {
                    int i2 = currentStackHeight + dimensionPixelOffset;
                    if (i > i2) {
                        i = i2;
                    }
                    topPadding = ((i - dimensionPixelOffset) - ((int) f3)) - ((int) f);
                    float f7 = f + f2;
                    float f8 = currentStackHeight;
                    if (f7 > f8) {
                        f7 = f8;
                    }
                    f4 = f7 - f;
                } else {
                    f4 = f2;
                }
                if (f < notificationStackScrollLayout.getTopPadding()) {
                    float f9 = (f + f2) - currentStackHeight;
                    if (0.0f >= f9) {
                        f9 = 0.0f;
                    }
                    f2 = (f2 - (notificationStackScrollLayout.getTopPadding() - f)) - f9;
                    float topPadding2 = notificationStackScrollLayout.getTopPadding();
                    if (f < topPadding2) {
                        f = topPadding2;
                    }
                    if (f + f3 > currentStackHeight - dimensionPixelOffset) {
                        int i3 = notificationStackScrollLayout.mMaxLayoutHeight;
                        int i4 = currentStackHeight + dimensionPixelOffset;
                        if (i3 > i4) {
                            i3 = i4;
                        }
                        topPadding = ((i3 - dimensionPixelOffset) - ((int) f3)) - notificationStackScrollLayout.getTopPadding();
                    }
                    f = f2;
                } else {
                    f = f4;
                }
            } else {
                f = f2;
            }
        }
        if (f > f3) {
            f = f3 / 2.0f;
        }
        return Pair.create(Float.valueOf(f), Integer.valueOf(topPadding));
    }

    public final float getViewScaleFromPanel() {
        return this.viewScaleFromPanel;
    }

    public final float getViewScaleFromPanelAnim() {
        return this.viewScaleFromPanelAnim;
    }

    public final Flow getViewScaleFromPanelFlow() {
        return this._viewScaleFromPanelFlow;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public boolean handleNsslAlphaAreaDownEvent(MotionEvent motionEvent) {
        NotificationStackScrollLayout notificationStackScrollLayout;
        Resources resources;
        NotificationPanelViewController notificationPanelController;
        boolean z = false;
        if (motionEvent.getActionMasked() == 0) {
            if (getTiltShiftBlurEnabled() && (notificationStackScrollLayout = this.notifScroller) != null && notificationStackScrollLayout.getIsExpanded()) {
                NotificationStackScrollLayout notificationStackScrollLayout2 = this.notifScroller;
                int minExpansionHeight = (notificationStackScrollLayout2 == null || (notificationPanelController = notificationStackScrollLayout2.getNotificationPanelController()) == null) ? 0 : notificationPanelController.getMinExpansionHeight();
                NotificationStackScrollLayout notificationStackScrollLayout3 = this.notifScroller;
                if (((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getOplusQSContainerEx().isInsideQsContainer(motionEvent, minExpansionHeight, (notificationStackScrollLayout3 == null || (resources = notificationStackScrollLayout3.getResources()) == null) ? false : LargeScreenUtils.shouldUseSplitNotificationShade(resources)) && this.ownScrollY != 0) {
                    z = true;
                }
            }
            this.isDownInNsslAlphaArea = z;
        }
        return z;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public boolean handleNsslAlphaAreaTouchEvent(MotionEvent motionEvent) {
        NotificationPanelViewController notificationPanelController;
        if (this.isDownInNsslAlphaArea) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 1) {
                LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "onTouchEvent onEmptySpaceClick", null, 8);
                NotificationStackScrollLayout notificationStackScrollLayout = this.notifScroller;
                if (notificationStackScrollLayout != null && (notificationPanelController = notificationStackScrollLayout.getNotificationPanelController()) != null) {
                    notificationPanelController.onEmptySpaceClick(motionEvent.getRawX(), motionEvent.getRawY());
                }
                this.isDownInNsslAlphaArea = false;
                return true;
            }
            if (actionMasked == 2) {
                NotificationSwipeHelper notificationSwipeHelper = this.swipeHelper;
                if (notificationSwipeHelper != null) {
                    notificationSwipeHelper.cancelLongPress();
                }
            } else if (actionMasked == 3) {
                this.isDownInNsslAlphaArea = false;
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public boolean isOplusCustomRow(View view) {
        return view instanceof OplusCustomRow;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public boolean isTouchInSideEmptyArea(NotificationStackScrollLayout notificationStackScrollLayout, MotionEvent motionEvent) {
        if (notificationStackScrollLayout.getFirstChildNotGone() instanceof EmptyShadeView) {
            return false;
        }
        ExpandableView firstChildNotGone = notificationStackScrollLayout.getFirstChildNotGone();
        ExpandableView lastChildNotGone = notificationStackScrollLayout.getLastChildNotGone();
        if (firstChildNotGone != null && lastChildNotGone != null) {
            float translationY = firstChildNotGone.getTranslationY();
            float scaleY = (lastChildNotGone.getScaleY() * lastChildNotGone.getActualHeight()) + lastChildNotGone.getTranslationY();
            float width = (notificationStackScrollLayout.getWidth() - firstChildNotGone.getWidth()) / 2.0f;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("isTouchInSideEmptyArea, startY: ", translationY, ", endY: ", scaleY, ", padding: ");
                sbM.append(width);
                sbM.append(", event: ");
                sbM.append(motionEvent);
                Log.d("SystemUi--Notification", "NotificationStackScrollLayoutControllerExtImpl-->".concat(sbM.toString()));
            }
            if ((motionEvent.getX() < width || motionEvent.getX() > notificationStackScrollLayout.getWidth() - width) && motionEvent.getY() >= translationY && motionEvent.getY() <= scaleY) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public final boolean needForceEnableAnimations(boolean z) {
        if (z || !((OplusPanoramicAodRepository) this.oplusPanoramicAodRepository.get()).getShouldUpdateUi() || ((OplusPanoramicAodCoreStartable) ((OplusPanoramicAodRepository) this.oplusPanoramicAodRepository.get())).isInScreenOffProcess) {
            return false;
        }
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            return true;
        }
        Log.d("SystemUi--Notification", "NotificationStackScrollLayoutControllerExtImpl-->needForceEnableAnimations::change to enable because shouldUpdateUi");
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public final void notifySizeChanged(int i, int i2, int i3, int i4) {
        Object objM10817constructorimpl;
        if (this.sizeChangedListeners.isEmpty()) {
            return;
        }
        Iterator<NotificationStackScrollLayoutControllerExt.OnSizeChangedListener> it = this.sizeChangedListeners.iterator();
        while (it.hasNext()) {
            try {
                ((OplusNotificationTiltShiftBlurController$nsslSizeChangedListener$1) it.next()).onSizeChanged(i, i3);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                thM10818exceptionOrNullimpl.printStackTrace();
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void notifyViewGroupChangeAllowed(View view) {
        VisualStabilityCoordinatorEx visualStabilityCoordinatorEx = this.visualStabilityCoordinatorEx;
        if (visualStabilityCoordinatorEx == null) {
            visualStabilityCoordinatorEx = null;
        }
        visualStabilityCoordinatorEx.notifyViewGroupChangeAllowed(view);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public final void nsslAlphaConfigChanged() {
        if (!getTiltShiftBlurEnabled()) {
            resetTopFade("nsslAlphaConfigChanged");
            this.topFadeDrawer.releaseMaskResources();
        } else if (this.statusBarState != 1) {
            applyTopFade(this.notifScroller, "nsslAlphaConfigChanged", this.tiltShiftBlurContainerHeight);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void onLockScreenExpandClicked(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        ((LockScreenExpandOriginController) this.lockScreenExpandOriginController.get()).onLockScreenExpandClicked(expandableNotificationRow, z);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public boolean onMenuClicked(View view, int i, int i2, NotificationMenuRowPlugin.MenuItem menuItem, NotificationSwipeHelper notificationSwipeHelper) {
        View contentView;
        if (view instanceof ExpandableNotificationRow) {
            Object gutsContent = menuItem.getGutsContent();
            if (gutsContent == null ? true : gutsContent instanceof NotificationGuts.GutsContent) {
                Object gutsContent2 = menuItem.getGutsContent();
                NotificationGuts.GutsContent gutsContent3 = gutsContent2 instanceof NotificationGuts.GutsContent ? (NotificationGuts.GutsContent) gutsContent2 : null;
                Object tag = (gutsContent3 == null || (contentView = gutsContent3.getContentView()) == null) ? null : contentView.getTag(R.id.notification_menu_item_type);
                if (Intrinsics.areEqual(tag, (Object) 3)) {
                    NotificationStatisticUtil.setReasonWhenRemoving(11);
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                    NotificationMenuRowPlugin provider = expandableNotificationRow.getProvider();
                    if ((provider != null ? provider.getMenuView() : null) != null) {
                        NotificationMenuRowPlugin provider2 = expandableNotificationRow.getProvider();
                        expandableNotificationRow.removeView(provider2 != null ? provider2.getMenuView() : null);
                        notificationSwipeHelper.clearExposedMenuView("onMenuClicked");
                        notificationSwipeHelper.setTranslatingParentView(null);
                    }
                    notificationSwipeHelper.dismiss(view, 0.0f);
                    return true;
                }
                if (Intrinsics.areEqual(tag, (Object) 0)) {
                    NotificationStatisticUtil.setSwipeLeftToShowMenu(true);
                    ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) view;
                    expandableNotificationRow2.doLongClickCallback(expandableNotificationRow2.getWidth() / 2, expandableNotificationRow2.getHeight() / 2);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public final void onRequestDisallowLongPress() {
        ((HeadsUpContainerWindow) this.headsUpController.get()).requestDisallowLongPress();
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public boolean onStartFloatWindow(ExpandableNotificationRow expandableNotificationRow, float f) {
        OplusStatusBarNotificationActivityStarterEx activityStarterEx;
        Object obj = this.notificationActivityStarterLazy.get();
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = obj instanceof StatusBarNotificationActivityStarter ? (StatusBarNotificationActivityStarter) obj : null;
        return (statusBarNotificationActivityStarter == null || (activityStarterEx = statusBarNotificationActivityStarter.getActivityStarterEx()) == null || !activityStarterEx.onStartFloatWindow(statusBarNotificationActivityStarter, expandableNotificationRow, f)) ? false : true;
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public final void onStatusBarStateChanged(int i) {
        this.statusBarState = i;
        if (i != 1) {
            this.hiddenByKeyguardQsCover = false;
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void oplusCustomMenuOnClick(View view, NotificationSwipeHelper notificationSwipeHelper, NotificationMenuRowPlugin.MenuItem menuItem) throws PendingIntent.CanceledException {
        if (view instanceof OplusCustomRow) {
            Object gutsContent = menuItem.getGutsContent();
            NotificationGuts.GutsContent gutsContent2 = gutsContent instanceof NotificationGuts.GutsContent ? (NotificationGuts.GutsContent) gutsContent : null;
            View contentView = gutsContent2 != null ? gutsContent2.getContentView() : null;
            Object tag = contentView != null ? contentView.getTag(R.id.notification_menu_item_type) : null;
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null && num.intValue() == 0) {
                ((OplusCustomRow) view).doLongClick(OplusCustomRowControllerManager.ACTION_TYPE_LEFT_SWIPE);
                return;
            }
            if (num != null && num.intValue() == 3) {
                OplusCustomRow oplusCustomRow = (OplusCustomRow) view;
                oplusCustomRow.closeMenuView();
                notificationSwipeHelper.clearExposedMenuView("oplusCustomMenuOnClick");
                notificationSwipeHelper.setTranslatingParentView(null);
                notificationSwipeHelper.dismiss(view, 0.0f);
                ((OplusCustomRowControllerManager) DependencyEx.sDependency.getDependency(OplusCustomRowControllerManager.class)).dissmissCustomRow(oplusCustomRow, OplusCustomRowControllerManager.ACTION_TYPE_LEFT_SWIPE_CLICK_DELETE);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void removeFromTransientContainer(View view) {
        OplusCustomRow oplusCustomRow = view instanceof OplusCustomRow ? (OplusCustomRow) view : null;
        if (oplusCustomRow != null) {
            oplusCustomRow.removeFromTransientContainer();
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void removeOnSizeChangedListener(NotificationStackScrollLayoutControllerExt.OnSizeChangedListener onSizeChangedListener) {
        this.sizeChangedListeners.remove(onSizeChangedListener);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void removeViewGroupChangeAllowed(View view) {
        if (view instanceof ExpandableNotificationRow) {
            VisualStabilityCoordinatorEx visualStabilityCoordinatorEx = this.visualStabilityCoordinatorEx;
            if (visualStabilityCoordinatorEx == null) {
                visualStabilityCoordinatorEx = null;
            }
            visualStabilityCoordinatorEx.removeViewGroupChangeAllowed(view);
        }
    }

    public final void resetTopFade(String str) {
        if (this.hasRenderEffect) {
            this.topFadeDrawer.setFadeHeight(0);
            this.hasRenderEffect = false;
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "reset renderEffect: ".concat(str), null, 8);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void setOwnScrollY(int i) {
        this.ownScrollY = i;
        if (i == 0) {
            resetTopFade("setOwnScrollY");
        } else {
            if (this.hasRenderEffect) {
                return;
            }
            applyTopFade(this.notifScroller, "setOwnScrollY", this.tiltShiftBlurContainerHeight);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void showEmptyShadeViewWhenExpansionStopped(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void snapChildIfNeeded(View view, boolean z, float f) {
        NotificationSwipeHelper notificationSwipeHelper = this.swipeHelper;
        if (notificationSwipeHelper != null) {
            notificationSwipeHelper.snapChildIfNeeded(view, z, f);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public final void startScrollNotificationList() {
        this.isScrolling = true;
        getStrategy().startWaitAction(5);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "isScrolling: true", null, 8);
        NotificationShadeDepthControllerEx notificationShadeDepthControllerEx = (NotificationShadeDepthControllerEx) this.notificationShadeDepthControllerEx.get();
        if (notificationShadeDepthControllerEx != null) {
            notificationShadeDepthControllerEx.restrainNavigationBarInvertColor(2, true);
        }
        JankUtils.gfxSceneBegin(this.common.getApplicationContext(), 4, JankUtils.NOTIFICATION_SCROLL_DESC, 0L, 260L, false);
        Handler handler = this.mainHandler;
        Runnable runnable = this.resetScrollState;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 3000L);
        JankUtils.callGcSupression(800);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void startSeedingViewIntent(Intent intent, int i, LaunchableView launchableView) {
        OplusStatusBarNotificationActivityStarterEx activityStarterEx;
        Object obj = this.notificationActivityStarterLazy.get();
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = obj instanceof StatusBarNotificationActivityStarter ? (StatusBarNotificationActivityStarter) obj : null;
        if (statusBarNotificationActivityStarter == null || (activityStarterEx = statusBarNotificationActivityStarter.getActivityStarterEx()) == null) {
            return;
        }
        activityStarterEx.startLaunchableViewIntent(intent, i, launchableView);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public void syncVisibilityForKeyguardQsCoverAlpha(NotificationStackScrollLayout notificationStackScrollLayout, float f, float f2, int i) {
        if (f == f2 && !SeparateModeHelper.INSTANCE.getSeparateMode() && i == 1) {
            float qsExpansionFraction = notificationStackScrollLayout.getQsExpansionFraction();
            if (qsExpansionFraction > 0.0f) {
                applyKeyguardQsCoverVisibility(notificationStackScrollLayout, f, qsExpansionFraction, f <= 0.0f ? 4 : 0);
            } else {
                if (!this.hiddenByKeyguardQsCover || f <= 0.0f) {
                    return;
                }
                applyKeyguardQsCoverVisibility(notificationStackScrollLayout, f, qsExpansionFraction, 0);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public final void updateHasSeedingOrMediaContainerValue() {
        this.notificationSeedlingInteractor.updateHasSeedingOrMediaContainerValue(((OplusNotificationSectionsManagerExImpl) this.notificationSectionsManagerEx.get()).hasNotificationSeedingContainer() || ((OplusNotificationSectionsManagerExImpl) this.notificationSectionsManagerEx.get()).hasMediaNotification());
    }

    public final void updateNotificationViewScale(boolean z) {
        NotificationPanelViewControllerEx notificationPanelViewControllerEx = (NotificationPanelViewControllerEx) this.notificationPanelViewControllerEx.get();
        kotlin.Pair<Float, Float> targetScaleFadePivot = notificationPanelViewControllerEx.getTargetScaleFadePivot();
        float fFloatValue = ((Number) targetScaleFadePivot.component1()).floatValue();
        float fFloatValue2 = ((Number) targetScaleFadePivot.component2()).floatValue();
        float fMin = this.viewScaleFromPanelAnim;
        if (fMin <= 1.0f) {
            fMin = MathUtils.min(this.viewScaleFromPanel, fMin);
        }
        NotificationStackScrollLayout notificationStackScrollLayout = this.notifScroller;
        if (notificationStackScrollLayout != null) {
            if (!((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayout.mExt).isViewScaleAnimationRunning()) {
                if (z) {
                    NotificationPanelViewController base = notificationPanelViewControllerEx.getBase();
                    if (notificationPanelViewControllerEx.canScaleFadePanelAtExpandFraction(base != null ? base.getExpandedFraction() : 1.0f)) {
                        notificationStackScrollLayout.getLocationInWindow(this.tmpLocations);
                        notificationStackScrollLayout.setPivotX(fFloatValue - this.tmpLocations[0]);
                        notificationStackScrollLayout.setPivotY(fFloatValue2 - this.tmpLocations[1]);
                    } else {
                        notificationStackScrollLayout.resetPivot();
                    }
                }
                notificationStackScrollLayout.setScaleX(fMin);
                notificationStackScrollLayout.setScaleY(fMin);
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationStackScrollLayoutControllerExtImpl-->Scale animation blocked - view scale animation is running");
            }
        }
        ((OplusNotificationCapsuleInteractorImpl) ((OplusNotificationCapsuleInteractor) this.notificationCapsuleInteractor.get())).updateScaleWithPivot(fMin, fFloatValue, fFloatValue2);
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public final void updateNsslAlphaAreaHeight(int i) {
        if (this.tiltShiftBlurContainerHeight == i) {
            return;
        }
        this.tiltShiftBlurContainerHeight = i;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "updateNsslAlphaAreaHeight: "), null, 8);
        if (this.statusBarState != 1) {
            applyTopFade(this.notifScroller, "nsslAlphaHeightChanged", this.tiltShiftBlurContainerHeight);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt
    public final void updateSplitShadeNotificationActions() {
        OplusNotificationTemplateViewWrapperEx oplusNotificationTemplateViewWrapperEx;
        NotificationContentView privateLayout;
        Iterator<T> it = this.notifPipeline.getAllNotifs().iterator();
        while (it.hasNext()) {
            ExpandableNotificationRow row = ((NotificationEntry) it.next()).getRow();
            NotificationViewWrapper visibleWrapper = (row == null || (privateLayout = row.getPrivateLayout()) == null) ? null : privateLayout.getVisibleWrapper(1);
            if (visibleWrapper != null && (visibleWrapper instanceof NotificationTemplateViewWrapper) && (oplusNotificationTemplateViewWrapperEx = ((NotificationTemplateViewWrapper) visibleWrapper).mTemplateViewWrapperEx) != null) {
                ((OplusNotificationTemplateViewWrapperExImpl) oplusNotificationTemplateViewWrapperEx).resolveNotificationActionSize();
            }
        }
    }

    public final void updateViewScaleFromPanel(float f) {
        this.viewScaleFromPanel = f;
        this._viewScaleFromPanelFlow.setValue(Float.valueOf(f));
        updateNotificationViewScale(true);
    }
}
