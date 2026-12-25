package com.android.systemui.qs.ui.viewmodel;

import android.content.res.Resources;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Rect;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.R;
import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.development.ui.viewmodel.BuildNumberViewModel;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.qs.panels.domain.interactor.QSPanelAppearanceInteractor;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel;
import com.android.systemui.qs.tiles.dialog.AudioDetailsViewModel;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.shade.domain.interactor.BaseShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackAppearanceInteractor;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimShape;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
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
public final class QuickSettingsShadeOverlayContentViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final AudioDetailsViewModel.Factory audioDetailsViewModelFactory;
    private final BlurConfig blurConfig;
    private final BuildNumberViewModel.Factory buildNumberViewModelFactory;
    private final DesktopInteractor desktopInteractor;
    private final ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor;
    private final ReadOnlyProperty isTransparencyEnabled$delegate;
    private final CoroutineDispatcher mainDispatcher;
    private final NotificationStackAppearanceInteractor notificationStackAppearanceInteractor;
    private final QSPanelAppearanceInteractor qsPanelAppearanceInteractor;
    private final Resources resources;
    private final SceneInteractor sceneInteractor;
    private final ShadeInteractor shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    private final State showHeader$delegate;
    private final State statusBarHeightPx$delegate;
    private final ToolbarViewModel.Factory toolbarViewModelFactory;
    private final CoroutineScope volumeSliderCoroutineScope;
    private final AudioStreamSliderViewModel volumeSliderViewModel;
    private final WindowRootViewBlurInteractor windowRootViewBlurInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        QuickSettingsShadeOverlayContentViewModel create(CoroutineScope coroutineScope);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$detectShadeModeChanges$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QuickSettingsShadeOverlayContentViewModel.this.detectShadeModeChanges(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QuickSettingsShadeOverlayContentViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2$1$2, reason: invalid class name and collision with other inner class name */
            public final class C03772 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ QuickSettingsShadeOverlayContentViewModel this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2$1$2$1, reason: invalid class name and collision with other inner class name */
                final class C03781 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ QuickSettingsShadeOverlayContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03781(QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = quickSettingsShadeOverlayContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C03781(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C03781) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        BaseShadeInteractor.collapseQuickSettingsShade$default(this.this$0.getShadeInteractor(), "device became non-interactive", null, 6);
                        return Unit.INSTANCE;
                    }
                }

                public /* synthetic */ C03772(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            ((Boolean) obj).booleanValue();
                            QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel = this.this$0;
                            Object objWithContext = BuildersKt.withContext(quickSettingsShadeOverlayContentViewModel.mainDispatcher, new C03781(quickSettingsShadeOverlayContentViewModel, null), continuation);
                            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                            break;
                        default:
                            QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel2 = this.this$0;
                            Object objWithContext2 = BuildersKt.withContext(quickSettingsShadeOverlayContentViewModel2.mainDispatcher, new QuickSettingsShadeOverlayContentViewModel$detectShadeModeChanges$2$1((ShadeMode) obj, quickSettingsShadeOverlayContentViewModel2, null), continuation);
                            if (objWithContext2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = quickSettingsShadeOverlayContentViewModel;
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
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.this$0.getShadeInteractor().isShadeTouchable());
                    QuickSettingsShadeOverlayContentViewModel$onActivated$2$1$invokeSuspend$$inlined$filter$1 quickSettingsShadeOverlayContentViewModel$onActivated$2$1$invokeSuspend$$inlined$filter$1 = new QuickSettingsShadeOverlayContentViewModel$onActivated$2$1$invokeSuspend$$inlined$filter$1();
                    quickSettingsShadeOverlayContentViewModel$onActivated$2$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
                    VarHandle.storeStoreFence();
                    QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel = this.this$0;
                    C03772 c03772 = new C03772(0);
                    c03772.this$0 = quickSettingsShadeOverlayContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (quickSettingsShadeOverlayContentViewModel$onActivated$2$1$invokeSuspend$$inlined$filter$1.collect(c03772, this) == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = QuickSettingsShadeOverlayContentViewModel.this.new AnonymousClass2(continuation);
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
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(QuickSettingsShadeOverlayContentViewModel.this, null), 3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(QuickSettingsShadeOverlayContentViewModel.class, "isTransparencyEnabled", "isTransparencyEnabled()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public QuickSettingsShadeOverlayContentViewModel(CoroutineDispatcher coroutineDispatcher, DesktopInteractor desktopInteractor, AudioStreamSliderViewModel.Factory factory, AudioDetailsViewModel.Factory factory2, BuildNumberViewModel.Factory factory3, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor, ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor, SceneInteractor sceneInteractor, NotificationStackAppearanceInteractor notificationStackAppearanceInteractor, Resources resources, SystemBarUtilsState systemBarUtilsState, CoroutineScope coroutineScope, ToolbarViewModel.Factory factory4, BlurConfig blurConfig, WindowRootViewBlurInteractor windowRootViewBlurInteractor, QSPanelAppearanceInteractor qSPanelAppearanceInteractor) {
        super(3, null, false);
        this.mainDispatcher = coroutineDispatcher;
        this.desktopInteractor = desktopInteractor;
        this.audioDetailsViewModelFactory = factory2;
        this.buildNumberViewModelFactory = factory3;
        this.expandedAudioTileDetailsFeatureInteractor = expandedAudioTileDetailsFeatureInteractor;
        this.shadeInteractor = shadeInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.sceneInteractor = sceneInteractor;
        this.notificationStackAppearanceInteractor = notificationStackAppearanceInteractor;
        this.resources = resources;
        this.volumeSliderCoroutineScope = coroutineScope;
        this.toolbarViewModelFactory = factory4;
        this.blurConfig = blurConfig;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
        this.qsPanelAppearanceInteractor = qSPanelAppearanceInteractor;
        this.showHeader$delegate = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
        StateFlow stateFlowIsBlurCurrentlySupported = windowRootViewBlurInteractor.isBlurCurrentlySupported();
        Boolean bool = (Boolean) windowRootViewBlurInteractor.isBlurCurrentlySupported().getValue();
        bool.getClass();
        this.isTransparencyEnabled$delegate = hydratedStateOf((Flow) stateFlowIsBlurCurrentlySupported, (StateFlow) bool).provideDelegate(this, $$delegatedProperties[0]);
        this.statusBarHeightPx$delegate = hydratedStateOf(systemBarUtilsState.getStatusBarHeight(), "QuickSettingsShadeOverlayContentViewModel#statusBarHeight", Integer.valueOf(resources.getDimensionPixelSize(R.dimen.status_bar_height)));
        expandedAudioTileDetailsFeatureInteractor.getClass();
        this.volumeSliderViewModel = null;
    }

    public final float calculateTargetBlurRadius(TransitionState transitionState) {
        if (((Boolean) this.windowRootViewBlurInteractor.isBlurCurrentlySupported().getValue()).booleanValue() && transitionState.getCurrentOverlays().contains(Overlays.QuickSettingsShade) && transitionState.getCurrentOverlays().contains(Overlays.Bouncer)) {
            return this.blurConfig.getMaxBlurRadiusPx();
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object detectShadeModeChanges(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$detectShadeModeChanges$1 r0 = (com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$detectShadeModeChanges$1 r0 = new com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$detectShadeModeChanges$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.shade.domain.interactor.ShadeModeInteractor r6 = r5.shadeModeInteractor
            kotlinx.coroutines.flow.StateFlow r6 = r6.getShadeMode()
            com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2$1$2 r2 = new com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel$onActivated$2$1$2
            r2.<init>(r4)
            r2.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            java.lang.Object r5 = r6.collect(r2, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel.detectShadeModeChanges(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final AudioDetailsViewModel.Factory getAudioDetailsViewModelFactory() {
        return this.audioDetailsViewModelFactory;
    }

    public final BuildNumberViewModel.Factory getBuildNumberViewModelFactory() {
        return this.buildNumberViewModelFactory;
    }

    public final DesktopInteractor getDesktopInteractor() {
        return this.desktopInteractor;
    }

    public final ExpandedAudioTileDetailsFeatureInteractor getExpandedAudioTileDetailsFeatureInteractor() {
        return this.expandedAudioTileDetailsFeatureInteractor;
    }

    public final NotificationStackAppearanceInteractor getNotificationStackAppearanceInteractor() {
        return this.notificationStackAppearanceInteractor;
    }

    public final SceneInteractor getSceneInteractor() {
        return this.sceneInteractor;
    }

    public final ShadeInteractor getShadeInteractor() {
        return this.shadeInteractor;
    }

    public final ShadeModeInteractor getShadeModeInteractor() {
        return this.shadeModeInteractor;
    }

    public final boolean getShowHeader() {
        return ((Boolean) this.showHeader$delegate.getValue()).booleanValue();
    }

    public final int getStatusBarHeightPx() {
        return ((Number) this.statusBarHeightPx$delegate.getValue()).intValue();
    }

    public final ToolbarViewModel.Factory getToolbarViewModelFactory() {
        return this.toolbarViewModelFactory;
    }

    public final AudioStreamSliderViewModel getVolumeSliderViewModel() {
        return this.volumeSliderViewModel;
    }

    public final boolean isTransparencyEnabled() {
        return ((Boolean) this.isTransparencyEnabled$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onPanelShapeInWindowChanged(ShadeScrimShape shadeScrimShape) {
        this.qsPanelAppearanceInteractor.setQsPanelShape(shadeScrimShape);
        this.notificationStackAppearanceInteractor.setQsPanelShapeInWindow(shadeScrimShape);
    }

    public final void onScrimClicked() {
        BaseShadeInteractor.collapseQuickSettingsShade$default(this.shadeInteractor, "shade scrim clicked", null, 6);
    }

    public final void onShadeOverlayBoundsChanged(Rect rect) {
        this.shadeInteractor.setShadeOverlayBounds(rect != null ? new android.graphics.Rect(MathKt.roundToInt(rect.getLeft()), MathKt.roundToInt(rect.getTop()), MathKt.roundToInt(rect.getRight()), MathKt.roundToInt(rect.getBottom())) : null);
    }
}
