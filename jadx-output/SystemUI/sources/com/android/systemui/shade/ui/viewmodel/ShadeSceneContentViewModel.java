package com.android.systemui.shade.ui.viewmodel;

import androidx.lifecycle.LifecycleOwner;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.qs.FooterActionsController;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.qs.panels.domain.interactor.TileSquishinessInteractor;
import com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.QuickQuickSettingsViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.SceneFamilies;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeStatusBarComponentsInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.android.systemui.unfold.domain.interactor.UnfoldTransitionInteractor;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeSceneContentViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(ShadeSceneContentViewModel.class, "isTransparencyEnabled", "isTransparencyEnabled()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, ShadeSceneContentViewModel.class, "shadeMode", "getShadeMode()Lcom/android/systemui/shade/shared/model/ShadeMode;", 0), new PropertyReference1Impl(ShadeSceneContentViewModel.class, "isDeviceEntered", "isDeviceEntered()Z", 0), new PropertyReference1Impl(ShadeSceneContentViewModel.class, "showMedia", "getShowMedia()Z", 0), new PropertyReference1Impl(ShadeSceneContentViewModel.class, "isQsEnabled", "isQsEnabled()Z", 0), new PropertyReference1Impl(ShadeSceneContentViewModel.class, "unfoldTranslationXForStartSide", "getUnfoldTranslationXForStartSide()F", 0)};
    public static final Companion Companion = new Companion();
    private static final MediaUiBehavior qqsMediaUiBehavior = new MediaUiBehavior(true, false, MediaCarouselVisibility.WhenAnyCardIsActive, null, 10);
    private final BlurConfig blurConfig;
    private final FooterActionsController footerActionsController;
    private final AtomicBoolean footerActionsControllerInitialized;
    private final FooterActionsViewModel.Factory footerActionsViewModelFactory;
    private final ReadOnlyProperty isDeviceEntered$delegate;
    private final ReadOnlyProperty isQsEnabled$delegate;
    private final ReadOnlyProperty isTransparencyEnabled$delegate;
    private final CoroutineDispatcher mainDispatcher;
    private final MediaCarouselInteractor mediaCarouselInteractor;
    private final MediaViewModel.Factory mediaViewModelFactory;
    private final MediaInRowInLandscapeViewModel qqsMediaInRowViewModel;
    private final QuickSettingsContainerViewModel.Factory qsContainerViewModelFactory;
    private final QuickQuickSettingsViewModel.Factory quickQuickSettingsViewModel;
    private final SceneInteractor sceneInteractor;
    private final ShadeHeaderViewModel.Factory shadeHeaderViewModelFactory;
    private final ReadOnlyProperty shadeMode$delegate;
    private final ShadeModeInteractor shadeModeInteractor;
    private final ReadOnlyProperty showMedia$delegate;
    private final TileSquishinessInteractor tileSquishinessInteractor;
    private final ReadOnlyProperty unfoldTranslationXForStartSide$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MediaUiBehavior getQqsMediaUiBehavior() {
            return ShadeSceneContentViewModel.qqsMediaUiBehavior;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ShadeSceneContentViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$detectShadeModeChanges$1, reason: invalid class name */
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
            return ShadeSceneContentViewModel.this.detectShadeModeChanges(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$detectShadeModeChanges$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ ShadeSceneContentViewModel this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$detectShadeModeChanges$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ ShadeMode $shadeMode;
            int label;
            final /* synthetic */ ShadeSceneContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ShadeMode shadeMode, ShadeSceneContentViewModel shadeSceneContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.$shadeMode = shadeMode;
                this.this$0 = shadeSceneContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$shadeMode, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                if (this.$shadeMode instanceof ShadeMode.Dual) {
                    this.this$0.sceneInteractor.snapToScene(SceneFamilies.Home, "Unfold while on notifications shade", SceneInteractor.HideOverlayCommand.HideAll.INSTANCE, null);
                    this.this$0.sceneInteractor.instantlyShowOverlay(Overlays.NotificationsShade, "Unfold while on notifications shade");
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            ShadeSceneContentViewModel shadeSceneContentViewModel = this.this$0;
            Object objWithContext = BuildersKt.withContext(shadeSceneContentViewModel.mainDispatcher, new AnonymousClass1((ShadeMode) obj, shadeSceneContentViewModel, null), continuation);
            return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$2, reason: invalid class name and case insensitive filesystem */
    final class C15992 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeSceneContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ShadeSceneContentViewModel shadeSceneContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeSceneContentViewModel;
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
                    MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = this.this$0.qqsMediaInRowViewModel;
                    this.label = 1;
                    if (mediaInRowInLandscapeViewModel.activate(this) == coroutine_suspended) {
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

        public C15992(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C15992 c15992 = ShadeSceneContentViewModel.this.new C15992(continuation);
            c15992.L$0 = obj;
            return c15992;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15992) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(ShadeSceneContentViewModel.this, null), 7);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public ShadeSceneContentViewModel(CoroutineDispatcher coroutineDispatcher, QuickSettingsContainerViewModel.Factory factory, QuickQuickSettingsViewModel.Factory factory2, ShadeHeaderViewModel.Factory factory3, MediaCarouselInteractor mediaCarouselInteractor, ShadeModeInteractor shadeModeInteractor, MediaViewModel.Factory factory4, FooterActionsViewModel.Factory factory5, FooterActionsController footerActionsController, BlurConfig blurConfig, UnfoldTransitionInteractor unfoldTransitionInteractor, DeviceEntryInteractor deviceEntryInteractor, SceneInteractor sceneInteractor, TileSquishinessInteractor tileSquishinessInteractor, WindowRootViewBlurInteractor windowRootViewBlurInteractor, MediaInRowInLandscapeViewModel.Factory factory6, ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor) {
        super(3, null, false);
        this.mainDispatcher = coroutineDispatcher;
        this.qsContainerViewModelFactory = factory;
        this.quickQuickSettingsViewModel = factory2;
        this.shadeHeaderViewModelFactory = factory3;
        this.mediaCarouselInteractor = mediaCarouselInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.mediaViewModelFactory = factory4;
        this.footerActionsViewModelFactory = factory5;
        this.footerActionsController = footerActionsController;
        this.blurConfig = blurConfig;
        this.sceneInteractor = sceneInteractor;
        this.tileSquishinessInteractor = tileSquishinessInteractor;
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(windowRootViewBlurInteractor.isBlurCurrentlySupported());
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.isTransparencyEnabled$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.shadeMode$delegate = hydratedStateOf(shadeModeInteractor.getShadeMode()).provideDelegate(this, kPropertyArr[1]);
        this.isDeviceEntered$delegate = hydratedStateOf(deviceEntryInteractor.isDeviceEntered()).provideDelegate(this, kPropertyArr[2]);
        this.showMedia$delegate = hydratedStateOf(mediaCarouselInteractor.getHasActiveMedia()).provideDelegate(this, kPropertyArr[3]);
        StateFlow disableFlags = shadeStatusBarComponentsInteractor.getDisableFlags();
        ShadeSceneContentViewModel$special$$inlined$map$1 shadeSceneContentViewModel$special$$inlined$map$1 = new ShadeSceneContentViewModel$special$$inlined$map$1();
        shadeSceneContentViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = disableFlags;
        VarHandle.storeStoreFence();
        this.isQsEnabled$delegate = hydratedStateOf((Flow) shadeSceneContentViewModel$special$$inlined$map$1, (ShadeSceneContentViewModel$special$$inlined$map$1) Boolean.valueOf(((DisableFlagsModel) shadeStatusBarComponentsInteractor.getDisableFlags().getValue()).isQuickSettingsEnabled())).provideDelegate(this, kPropertyArr[4]);
        this.unfoldTranslationXForStartSide$delegate = hydratedStateOf(unfoldTransitionInteractor.unfoldTranslationX(true), (Flow) Float.valueOf(0.0f)).provideDelegate(this, kPropertyArr[5]);
        this.footerActionsControllerInitialized = new AtomicBoolean(false);
        this.qqsMediaInRowViewModel = factory6.create(1, qqsMediaUiBehavior);
    }

    public final float calculateBlur(TransitionState transitionState) {
        if (isTransparencyEnabled() && Intrinsics.areEqual(Scenes.Shade, transitionState.getCurrentScene()) && transitionState.getCurrentOverlays().contains(Overlays.Bouncer)) {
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
            boolean r0 = r6 instanceof com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$detectShadeModeChanges$1 r0 = (com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$detectShadeModeChanges$1 r0 = new com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$detectShadeModeChanges$1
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
            com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$detectShadeModeChanges$2 r2 = new com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$detectShadeModeChanges$2
            r2.<init>()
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel.detectShadeModeChanges(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final FooterActionsViewModel getFooterActionsViewModel(LifecycleOwner lifecycleOwner) {
        if (this.footerActionsControllerInitialized.compareAndSet(false, true)) {
            this.footerActionsController.init();
        }
        return this.footerActionsViewModelFactory.create(lifecycleOwner);
    }

    public final MediaCarouselInteractor getMediaCarouselInteractor() {
        return this.mediaCarouselInteractor;
    }

    public final MediaViewModel.Factory getMediaViewModelFactory() {
        return this.mediaViewModelFactory;
    }

    public final QuickSettingsContainerViewModel.Factory getQsContainerViewModelFactory() {
        return this.qsContainerViewModelFactory;
    }

    public final QuickQuickSettingsViewModel.Factory getQuickQuickSettingsViewModel() {
        return this.quickQuickSettingsViewModel;
    }

    public final ShadeHeaderViewModel.Factory getShadeHeaderViewModelFactory() {
        return this.shadeHeaderViewModelFactory;
    }

    public final ShadeMode getShadeMode() {
        return (ShadeMode) this.shadeMode$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final boolean getShowMedia() {
        return ((Boolean) this.showMedia$delegate.getValue(this, $$delegatedProperties[3])).booleanValue();
    }

    public final boolean getShowMediaInRow() {
        return this.qqsMediaInRowViewModel.getShouldMediaShowInRow();
    }

    public final float getUnfoldTranslationXForStartSide() {
        return ((Number) this.unfoldTranslationXForStartSide$delegate.getValue(this, $$delegatedProperties[5])).floatValue();
    }

    public final boolean isEmptySpaceClickable(TransitionState transitionState) {
        return (((Boolean) this.isDeviceEntered$delegate.getValue(this, $$delegatedProperties[2])).booleanValue() || transitionState.isTransitioningBetween(Scenes.Shade, Scenes.QuickSettings)) ? false : true;
    }

    public final boolean isQsEnabled() {
        return ((Boolean) this.isQsEnabled$delegate.getValue(this, $$delegatedProperties[4])).booleanValue();
    }

    public final boolean isTransparencyEnabled() {
        return ((Boolean) this.isTransparencyEnabled$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C15992(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onEmptySpaceClicked(TransitionState transitionState) {
        if (isEmptySpaceClickable(transitionState)) {
            SceneInteractor.changeScene$default(this.sceneInteractor, SceneFamilies.Home, "Shade empty space clicked.", null, null, false, null, 60);
        }
    }

    public final void onMediaSwipeToDismiss() {
        this.mediaCarouselInteractor.onSwipeToDismiss();
    }

    public final void setTileSquishiness(float f) {
        this.tileSquishinessInteractor.setSquishinessValue(RangesKt___RangesKt.coerceIn((f * 0.9f) + 0.1f, 0.0f, 1.0f));
    }
}
