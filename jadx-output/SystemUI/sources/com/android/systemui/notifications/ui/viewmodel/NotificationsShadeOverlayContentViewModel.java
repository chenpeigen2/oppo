package com.android.systemui.notifications.ui.viewmodel;

import android.content.res.Resources;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Rect;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeStatusBarComponentsInteractor;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationsShadeOverlayContentViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(NotificationsShadeOverlayContentViewModel.class, "showMedia", "getShowMedia()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, NotificationsShadeOverlayContentViewModel.class, "isTransparencyEnabled", "isTransparencyEnabled()Z", 0), new PropertyReference1Impl(NotificationsShadeOverlayContentViewModel.class, "alignmentOnWideScreens", "getAlignmentOnWideScreens()Landroidx/compose/ui/Alignment$Horizontal;", 0)};
    private final ReadOnlyProperty alignmentOnWideScreens$delegate;
    private final BlurConfig blurConfig;
    private final ReadOnlyProperty isTransparencyEnabled$delegate;
    private final CoroutineDispatcher mainDispatcher;
    private final MediaCarouselInteractor mediaCarouselInteractor;
    private final MediaUiBehavior mediaUiBehavior;
    private final MediaViewModel.Factory mediaViewModelFactory;
    private final NotificationsPlaceholderViewModel.Factory notificationsPlaceholderViewModelFactory;
    private final Resources resources;
    private final SceneInteractor sceneInteractor;
    private final ShadeHeaderViewModel.Factory shadeHeaderViewModelFactory;
    private final ShadeInteractor shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    private final State showHeader$delegate;
    private final ReadOnlyProperty showMedia$delegate;
    private final State statusBarHeightPx$delegate;
    private final SystemBarUtilsState systemBarUtilsState;
    private final WindowRootViewBlurInteractor windowRootViewBlurInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        NotificationsShadeOverlayContentViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NotificationsShadeOverlayContentViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2$1$2, reason: invalid class name and collision with other inner class name */
            public final class C03252 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ NotificationsShadeOverlayContentViewModel this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2$1$2$1, reason: invalid class name and collision with other inner class name */
                final class C03261 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ NotificationsShadeOverlayContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03261(NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = notificationsShadeOverlayContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C03261(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C03261) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.shadeInteractor.collapseNotificationsShade("device became non-interactive", null);
                        return Unit.INSTANCE;
                    }
                }

                public /* synthetic */ C03252(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            ((Boolean) obj).booleanValue();
                            NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel = this.this$0;
                            Object objWithContext = BuildersKt.withContext(notificationsShadeOverlayContentViewModel.mainDispatcher, new C03261(notificationsShadeOverlayContentViewModel, null), continuation);
                            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                            break;
                        default:
                            NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel2 = this.this$0;
                            Object objWithContext2 = BuildersKt.withContext(notificationsShadeOverlayContentViewModel2.mainDispatcher, new NotificationsShadeOverlayContentViewModel$onActivated$2$2$2$1(notificationsShadeOverlayContentViewModel2, null), continuation);
                            if (objWithContext2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationsShadeOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.this$0.shadeInteractor.isShadeTouchable());
                    NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel = this.this$0;
                    C03252 c03252 = new C03252(0);
                    c03252.this$0 = notificationsShadeOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    NotificationsShadeOverlayContentViewModel$onActivated$2$1$invokeSuspend$$inlined$filter$1$2 notificationsShadeOverlayContentViewModel$onActivated$2$1$invokeSuspend$$inlined$filter$1$2 = new NotificationsShadeOverlayContentViewModel$onActivated$2$1$invokeSuspend$$inlined$filter$1$2();
                    notificationsShadeOverlayContentViewModel$onActivated$2$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c03252;
                    VarHandle.storeStoreFence();
                    Object objCollect = flowDistinctUntilChanged.collect(notificationsShadeOverlayContentViewModel$onActivated$2$1$invokeSuspend$$inlined$filter$1$2, this);
                    if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objCollect = Unit.INSTANCE;
                    }
                    if (objCollect == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C03272 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NotificationsShadeOverlayContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03272(NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationsShadeOverlayContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03272(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03272) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow shadeMode = this.this$0.shadeModeInteractor.getShadeMode();
                    NotificationsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1 notificationsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1 = new NotificationsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1();
                    notificationsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = shadeMode;
                    VarHandle.storeStoreFence();
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(notificationsShadeOverlayContentViewModel$onActivated$2$2$invokeSuspend$$inlined$filter$1);
                    NotificationsShadeOverlayContentViewModel notificationsShadeOverlayContentViewModel = this.this$0;
                    AnonymousClass1.C03252 c03252 = new AnonymousClass1.C03252(i2);
                    c03252.this$0 = notificationsShadeOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(c03252, this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = NotificationsShadeOverlayContentViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(NotificationsShadeOverlayContentViewModel.this, null), 7);
            return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03272(NotificationsShadeOverlayContentViewModel.this, null), 7);
        }
    }

    public NotificationsShadeOverlayContentViewModel(CoroutineDispatcher coroutineDispatcher, ShadeHeaderViewModel.Factory factory, NotificationsPlaceholderViewModel.Factory factory2, Resources resources, SystemBarUtilsState systemBarUtilsState, DesktopInteractor desktopInteractor, SceneInteractor sceneInteractor, ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor, MediaCarouselInteractor mediaCarouselInteractor, MediaViewModel.Factory factory3, BlurConfig blurConfig, WindowRootViewBlurInteractor windowRootViewBlurInteractor, ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor) {
        super(3, null, false);
        this.mainDispatcher = coroutineDispatcher;
        this.shadeHeaderViewModelFactory = factory;
        this.notificationsPlaceholderViewModelFactory = factory2;
        this.resources = resources;
        this.systemBarUtilsState = systemBarUtilsState;
        this.sceneInteractor = sceneInteractor;
        this.shadeInteractor = shadeInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.mediaCarouselInteractor = mediaCarouselInteractor;
        this.mediaViewModelFactory = factory3;
        this.blurConfig = blurConfig;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
        this.showHeader$delegate = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(LatestConflatedKt.flatMapLatestConflated(shadeStatusBarComponentsInteractor.getDisableFlags(), new NotificationsShadeOverlayContentViewModel$showMedia$2(this, null)), (Flow) Boolean.valueOf(((DisableFlagsModel) shadeStatusBarComponentsInteractor.getDisableFlags().getValue()).isQuickSettingsEnabled() && ((Boolean) mediaCarouselInteractor.getHasActiveMedia().getValue()).booleanValue()));
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.showMedia$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.isTransparencyEnabled$delegate = hydratedStateOf(windowRootViewBlurInteractor.isBlurCurrentlySupported()).provideDelegate(this, kPropertyArr[1]);
        this.alignmentOnWideScreens$delegate = hydratedStateOf((Flow) shadeModeInteractor.getNotificationStackHorizontalAlignment(), (StateFlow) Alignment.Companion.getStart()).provideDelegate(this, kPropertyArr[2]);
        this.statusBarHeightPx$delegate = hydratedStateOf(systemBarUtilsState.getStatusBarHeight(), "NotificationsShadeOverlayContentViewModel#statusBarHeight", Integer.valueOf(resources.getDimensionPixelSize(R.dimen.status_bar_height)));
        this.mediaUiBehavior = new MediaUiBehavior(true, false, MediaCarouselVisibility.WhenAnyCardIsActive, null, 10);
    }

    public final float calculateTargetBlurRadius(TransitionState transitionState) {
        if (((Boolean) this.windowRootViewBlurInteractor.isBlurCurrentlySupported().getValue()).booleanValue() && transitionState.getCurrentOverlays().contains(Overlays.NotificationsShade) && transitionState.getCurrentOverlays().contains(Overlays.Bouncer)) {
            return this.blurConfig.getMaxBlurRadiusPx();
        }
        return 0.0f;
    }

    public final Alignment.Horizontal getAlignmentOnWideScreens() {
        return (Alignment.Horizontal) this.alignmentOnWideScreens$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final MediaUiBehavior getMediaUiBehavior() {
        return this.mediaUiBehavior;
    }

    public final MediaViewModel.Factory getMediaViewModelFactory() {
        return this.mediaViewModelFactory;
    }

    public final NotificationsPlaceholderViewModel.Factory getNotificationsPlaceholderViewModelFactory() {
        return this.notificationsPlaceholderViewModelFactory;
    }

    public final SceneInteractor getSceneInteractor() {
        return this.sceneInteractor;
    }

    public final ShadeHeaderViewModel.Factory getShadeHeaderViewModelFactory() {
        return this.shadeHeaderViewModelFactory;
    }

    public final boolean getShowHeader() {
        return ((Boolean) this.showHeader$delegate.getValue()).booleanValue();
    }

    public final boolean getShowMedia() {
        return ((Boolean) this.showMedia$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final int getStatusBarHeightPx() {
        return ((Number) this.statusBarHeightPx$delegate.getValue()).intValue();
    }

    public final boolean isTransparencyEnabled() {
        return ((Boolean) this.isTransparencyEnabled$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onMediaSwipeToDismiss() {
        this.mediaCarouselInteractor.onSwipeToDismiss();
    }

    public final void onScrimClicked() {
        this.shadeInteractor.collapseNotificationsShade("shade scrim clicked", null);
    }

    public final void onShadeOverlayBoundsChanged(Rect rect) {
        this.shadeInteractor.setShadeOverlayBounds(rect != null ? new android.graphics.Rect(MathKt.roundToInt(rect.getLeft()), MathKt.roundToInt(rect.getTop()), MathKt.roundToInt(rect.getRight()), MathKt.roundToInt(rect.getBottom())) : null);
    }
}
