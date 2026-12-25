package com.android.systemui.qs.ui.viewmodel;

import androidx.lifecycle.LifecycleOwner;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.qs.FooterActionsController;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.SceneFamilies;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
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
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsSceneContentViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final BlurConfig blurConfig;
    private final FooterActionsController footerActionsController;
    private final AtomicBoolean footerActionsControllerInitialized;
    private final FooterActionsViewModel.Factory footerActionsViewModelFactory;
    private final ReadOnlyProperty isTransparencyEnabled$delegate;
    private final CoroutineDispatcher mainDispatcher;
    private final QuickSettingsContainerViewModel qsContainerViewModel;
    private final SceneInteractor sceneInteractor;
    private final ShadeHeaderViewModel.Factory shadeHeaderViewModelFactory;
    private final ShadeModeInteractor shadeModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        QuickSettingsSceneContentViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel$detectShadeModeChanges$1, reason: invalid class name */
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
            return QuickSettingsSceneContentViewModel.this.detectShadeModeChanges(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel$detectShadeModeChanges$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ QuickSettingsSceneContentViewModel this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel$detectShadeModeChanges$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ ShadeMode $shadeMode;
            int label;
            final /* synthetic */ QuickSettingsSceneContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ShadeMode shadeMode, QuickSettingsSceneContentViewModel quickSettingsSceneContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.$shadeMode = shadeMode;
                this.this$0 = quickSettingsSceneContentViewModel;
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
                ShadeMode shadeMode = this.$shadeMode;
                if (shadeMode instanceof ShadeMode.Split) {
                    this.this$0.sceneInteractor.snapToScene(Scenes.Shade, "Unfold while on Quick Settings", SceneInteractor.HideOverlayCommand.HideAll.INSTANCE, null);
                } else if (shadeMode instanceof ShadeMode.Dual) {
                    this.this$0.sceneInteractor.snapToScene(SceneFamilies.Home, "Unfold while on Quick Settings", SceneInteractor.HideOverlayCommand.HideAll.INSTANCE, null);
                    this.this$0.sceneInteractor.instantlyShowOverlay(Overlays.QuickSettingsShade, "Unfold while on Quick Settings");
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            QuickSettingsSceneContentViewModel quickSettingsSceneContentViewModel = this.this$0;
            Object objWithContext = BuildersKt.withContext(quickSettingsSceneContentViewModel.mainDispatcher, new AnonymousClass1((ShadeMode) obj, quickSettingsSceneContentViewModel, null), continuation);
            return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel$onActivated$2, reason: invalid class name and case insensitive filesystem */
    final class C15282 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QuickSettingsSceneContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(QuickSettingsSceneContentViewModel quickSettingsSceneContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = quickSettingsSceneContentViewModel;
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
                    QuickSettingsContainerViewModel qsContainerViewModel = this.this$0.getQsContainerViewModel();
                    this.label = 1;
                    if (qsContainerViewModel.activate(this) == coroutine_suspended) {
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

        public C15282(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C15282 c15282 = QuickSettingsSceneContentViewModel.this.new C15282(continuation);
            c15282.L$0 = obj;
            return c15282;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15282) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(QuickSettingsSceneContentViewModel.this, null), 7);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(QuickSettingsSceneContentViewModel.class, "isTransparencyEnabled", "isTransparencyEnabled()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public QuickSettingsSceneContentViewModel(ShadeHeaderViewModel.Factory factory, QuickSettingsContainerViewModel.Factory factory2, FooterActionsViewModel.Factory factory3, FooterActionsController footerActionsController, ShadeModeInteractor shadeModeInteractor, SceneInteractor sceneInteractor, CoroutineDispatcher coroutineDispatcher, WindowRootViewBlurInteractor windowRootViewBlurInteractor, BlurConfig blurConfig) {
        super(3, null, false);
        this.shadeHeaderViewModelFactory = factory;
        this.footerActionsViewModelFactory = factory3;
        this.footerActionsController = footerActionsController;
        this.shadeModeInteractor = shadeModeInteractor;
        this.sceneInteractor = sceneInteractor;
        this.mainDispatcher = coroutineDispatcher;
        this.blurConfig = blurConfig;
        this.qsContainerViewModel = factory2.create(true);
        this.isTransparencyEnabled$delegate = hydratedStateOf(windowRootViewBlurInteractor.isBlurCurrentlySupported()).provideDelegate(this, $$delegatedProperties[0]);
        this.footerActionsControllerInitialized = new AtomicBoolean(false);
    }

    public final float calculateBlur(TransitionState transitionState) {
        if (isTransparencyEnabled() && Intrinsics.areEqual(Scenes.QuickSettings, transitionState.getCurrentScene()) && transitionState.getCurrentOverlays().contains(Overlays.Bouncer)) {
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
            boolean r0 = r6 instanceof com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel$detectShadeModeChanges$1 r0 = (com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel$detectShadeModeChanges$1 r0 = new com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel$detectShadeModeChanges$1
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
            com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel$detectShadeModeChanges$2 r2 = new com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel$detectShadeModeChanges$2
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel.detectShadeModeChanges(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final FooterActionsViewModel getFooterActionsViewModel(LifecycleOwner lifecycleOwner) {
        if (this.footerActionsControllerInitialized.compareAndSet(false, true)) {
            this.footerActionsController.init();
        }
        return this.footerActionsViewModelFactory.create(lifecycleOwner);
    }

    public final QuickSettingsContainerViewModel getQsContainerViewModel() {
        return this.qsContainerViewModel;
    }

    public final ShadeHeaderViewModel.Factory getShadeHeaderViewModelFactory() {
        return this.shadeHeaderViewModelFactory;
    }

    public final boolean isTransparencyEnabled() {
        return ((Boolean) this.isTransparencyEnabled$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C15282(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
