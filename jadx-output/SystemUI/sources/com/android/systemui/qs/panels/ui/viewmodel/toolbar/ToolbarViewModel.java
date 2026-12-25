package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import android.content.Context;
import android.view.ContextThemeWrapper;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsSecurityButtonViewModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt;
import com.android.systemui.qs.panels.ui.viewmodel.TextFeedbackContentViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserMode;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ToolbarViewModel extends HydratedActivatable {
    public static final long COLLAPSED_SECURITY_INFO_DELAY;
    private final EditModeButtonViewModel.Factory editModeButtonViewModelFactory;
    private final FalsingInteractor falsingInteractor;
    private final FooterActionsInteractor footerActionsInteractor;
    private final MutableState globalActionsDialogLite$delegate;
    private final Provider globalActionsDialogLiteProvider;
    private final HeadlessSystemUserMode hsum;
    private final MutableState isInlinePowerMenuVisible$delegate;
    private final CoroutineDispatcher mainDispatcher;
    private final Function0 onPowerMenuToggleButtonClicked;
    private final FooterActionsButtonViewModel powerButtonViewModel;
    private final PowerMenuViewModel.Factory powerMenuViewModelFactory;
    private final ContextThemeWrapper qsThemedContext;
    private final MutableState securityInfoShowCollapsed$delegate;
    private final MutableState securityInfoViewModel$delegate;
    private final SelectedUserInteractor selectedUserInteractor;
    private final ReadOnlyProperty settingsButtonViewModel$delegate;
    private final ShadeInteractor shadeInteractor;
    private final TextFeedbackContentViewModel.Factory textFeedbackContentViewModelFactory;
    private final ReadOnlyProperty userSwitcherViewModel$delegate;
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(ToolbarViewModel.class, "userSwitcherViewModel", "getUserSwitcherViewModel()Lcom/android/systemui/qs/footer/ui/viewmodel/FooterActionsButtonViewModel;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, ToolbarViewModel.class, "settingsButtonViewModel", "getSettingsButtonViewModel()Lcom/android/systemui/qs/footer/ui/viewmodel/FooterActionsButtonViewModel;", 0)};
    private static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getCOLLAPSED_SECURITY_INFO_DELAY-UwyO8pc, reason: not valid java name */
        public final long m6511getCOLLAPSED_SECURITY_INFO_DELAYUwyO8pc() {
            return ToolbarViewModel.COLLAPSED_SECURITY_INFO_DELAY;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ToolbarViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ToolbarViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ToolbarViewModel toolbarViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = toolbarViewModel;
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
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                ToolbarViewModel toolbarViewModel = this.this$0;
                toolbarViewModel.setGlobalActionsDialogLite((GlobalActionsDialogLite) toolbarViewModel.globalActionsDialogLiteProvider.get());
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C03462 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ToolbarViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$2$2, reason: invalid class name and collision with other inner class name */
            public final class C03472 implements FlowCollector {
                public /* synthetic */ ToolbarViewModel this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    if (!((Boolean) obj).booleanValue()) {
                        this.this$0.setInlinePowerMenuVisible(false);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03462(ToolbarViewModel toolbarViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = toolbarViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03462(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03462) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow qsExpansion = this.this$0.shadeInteractor.getQsExpansion();
                    ToolbarViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1 toolbarViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1 = new ToolbarViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1();
                    toolbarViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = qsExpansion;
                    VarHandle.storeStoreFence();
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(toolbarViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1);
                    ToolbarViewModel toolbarViewModel = this.this$0;
                    C03472 c03472 = new C03472();
                    c03472.this$0 = toolbarViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(c03472, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ToolbarViewModel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$2, reason: invalid class name and collision with other inner class name */
            final class C03482 extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ ToolbarViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03482(ToolbarViewModel toolbarViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = toolbarViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C03482 c03482 = new C03482(this.this$0, continuation);
                    c03482.L$0 = obj;
                    return c03482;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C03482) create((FooterActionsSecurityButtonViewModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    FooterActionsSecurityButtonViewModel footerActionsSecurityButtonViewModel = (FooterActionsSecurityButtonViewModel) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.setSecurityInfoShowCollapsed(footerActionsSecurityButtonViewModel == null);
                        this.this$0.setSecurityInfoViewModel(footerActionsSecurityButtonViewModel);
                        long jM6511getCOLLAPSED_SECURITY_INFO_DELAYUwyO8pc = ToolbarViewModel.Companion.m6511getCOLLAPSED_SECURITY_INFO_DELAYUwyO8pc();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(footerActionsSecurityButtonViewModel);
                        this.label = 1;
                        if (DelayKt.m11125delayVtjQ1oo(jM6511getCOLLAPSED_SECURITY_INFO_DELAYUwyO8pc, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.this$0.setSecurityInfoShowCollapsed(true);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ToolbarViewModel toolbarViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = toolbarViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow securityButtonConfig = this.this$0.footerActionsInteractor.getSecurityButtonConfig();
                    ToolbarViewModel toolbarViewModel = this.this$0;
                    ToolbarViewModel$special$$inlined$map$1 toolbarViewModel$special$$inlined$map$1 = new ToolbarViewModel$special$$inlined$map$1(i2);
                    toolbarViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = securityButtonConfig;
                    toolbarViewModel$special$$inlined$map$1.this$0 = toolbarViewModel;
                    VarHandle.storeStoreFence();
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(toolbarViewModel$special$$inlined$map$1);
                    C03482 c03482 = new C03482(this.this$0, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(flowDistinctUntilChanged, c03482, this) == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = ToolbarViewModel.this.new AnonymousClass2(continuation);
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
            BuildersKt.launch$default(coroutineScope, ToolbarViewModel.this.mainDispatcher, null, new AnonymousClass1(ToolbarViewModel.this, null), 2);
            if (ToolbarViewModel.this.getUseInlinePowerMenu()) {
                BuildersKt.launch$default(coroutineScope, null, null, new C03462(ToolbarViewModel.this, null), 3);
            }
            return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(ToolbarViewModel.this, null), 3);
        }
    }

    public static Unit $r8$lambda$obYfIOxSj1hkqOGpCH7Ajz_Ekaw(ToolbarViewModel toolbarViewModel) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.large_screen_qs_inline_power_menu to be enabled.");
        toolbarViewModel.setInlinePowerMenuVisible(!toolbarViewModel.isInlinePowerMenuVisible());
        return Unit.INSTANCE;
    }

    static {
        Duration.Companion companion = Duration.Companion;
        COLLAPSED_SECURITY_INFO_DELAY = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }

    public ToolbarViewModel(EditModeButtonViewModel.Factory factory, TextFeedbackContentViewModel.Factory factory2, PowerMenuViewModel.Factory factory3, ShadeInteractor shadeInteractor, FooterActionsInteractor footerActionsInteractor, Provider provider, FalsingInteractor falsingInteractor, SelectedUserInteractor selectedUserInteractor, HeadlessSystemUserMode headlessSystemUserMode, Context context, CoroutineDispatcher coroutineDispatcher) {
        super(3, null, false);
        this.editModeButtonViewModelFactory = factory;
        this.textFeedbackContentViewModelFactory = factory2;
        this.powerMenuViewModelFactory = factory3;
        this.shadeInteractor = shadeInteractor;
        this.footerActionsInteractor = footerActionsInteractor;
        this.globalActionsDialogLiteProvider = provider;
        this.falsingInteractor = falsingInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.hsum = headlessSystemUserMode;
        this.mainDispatcher = coroutineDispatcher;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme_SystemUI_QuickSettings);
        this.qsThemedContext = contextThemeWrapper;
        this.powerButtonViewModel = new FooterActionsButtonViewModel.PowerActionViewModel(contextThemeWrapper, new ToolbarViewModel$powerButtonViewModel$1(1, this, ToolbarViewModel.class, "onPowerButtonClicked", "onPowerButtonClicked(Lcom/android/systemui/animation/Expandable;)V", 0));
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(FooterActionsViewModelKt.userSwitcherViewModel(contextThemeWrapper, footerActionsInteractor, new ToolbarViewModel$userSwitcherViewModel$2(1, this, ToolbarViewModel.class, "onUserSwitcherClicked", "onUserSwitcherClicked(Lcom/android/systemui/animation/Expandable;)V", 0)), (Flow) null);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.userSwitcherViewModel$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        Flow selectedUser = selectedUserInteractor.getSelectedUser();
        ToolbarViewModel$special$$inlined$map$1 toolbarViewModel$special$$inlined$map$1 = new ToolbarViewModel$special$$inlined$map$1(0);
        toolbarViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = selectedUser;
        toolbarViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.settingsButtonViewModel$delegate = hydratedStateOf(toolbarViewModel$special$$inlined$map$1, (ToolbarViewModel$special$$inlined$map$1) null).provideDelegate(this, kPropertyArr[1]);
        this.isInlinePowerMenuVisible$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
        this.securityInfoViewModel$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.securityInfoShowCollapsed$delegate = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
        this.globalActionsDialogLite$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        ToolbarViewModel$$ExternalSyntheticLambda0 toolbarViewModel$$ExternalSyntheticLambda0 = new ToolbarViewModel$$ExternalSyntheticLambda0();
        toolbarViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.onPowerMenuToggleButtonClicked = toolbarViewModel$$ExternalSyntheticLambda0;
    }

    public static final void access$onPowerButtonClicked(ToolbarViewModel toolbarViewModel, Expandable expandable) {
        GlobalActionsDialogLite globalActionsDialogLite;
        if (toolbarViewModel.falsingInteractor.isFalseTap(1) || (globalActionsDialogLite = toolbarViewModel.getGlobalActionsDialogLite()) == null) {
            return;
        }
        toolbarViewModel.footerActionsInteractor.showPowerMenuDialog(globalActionsDialogLite, expandable);
    }

    public static final void access$onSettingsButtonClicked(ToolbarViewModel toolbarViewModel, Expandable expandable) {
        if (toolbarViewModel.falsingInteractor.isFalseTap(1)) {
            return;
        }
        toolbarViewModel.footerActionsInteractor.showSettings(expandable);
    }

    public static final void access$onUserSwitcherClicked(ToolbarViewModel toolbarViewModel, Expandable expandable) {
        if (toolbarViewModel.falsingInteractor.isFalseTap(1)) {
            return;
        }
        toolbarViewModel.footerActionsInteractor.showUserSwitcher(expandable);
    }

    private final GlobalActionsDialogLite getGlobalActionsDialogLite() {
        return (GlobalActionsDialogLite) this.globalActionsDialogLite$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setGlobalActionsDialogLite(GlobalActionsDialogLite globalActionsDialogLite) {
        this.globalActionsDialogLite$delegate.setValue(globalActionsDialogLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInlinePowerMenuVisible(boolean z) {
        this.isInlinePowerMenuVisible$delegate.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSecurityInfoShowCollapsed(boolean z) {
        this.securityInfoShowCollapsed$delegate.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSecurityInfoViewModel(FooterActionsSecurityButtonViewModel footerActionsSecurityButtonViewModel) {
        this.securityInfoViewModel$delegate.setValue(footerActionsSecurityButtonViewModel);
    }

    public final EditModeButtonViewModel.Factory getEditModeButtonViewModelFactory() {
        return this.editModeButtonViewModelFactory;
    }

    public final FooterActionsButtonViewModel getPowerButtonViewModel() {
        return this.powerButtonViewModel;
    }

    public final PowerMenuToggleButtonUiState getPowerMenuToggleButtonUiState() {
        return new PowerMenuToggleButtonUiState(this.onPowerMenuToggleButtonClicked, isInlinePowerMenuVisible());
    }

    public final PowerMenuViewModel.Factory getPowerMenuViewModelFactory() {
        return this.powerMenuViewModelFactory;
    }

    public final boolean getSecurityInfoShowCollapsed() {
        return ((Boolean) this.securityInfoShowCollapsed$delegate.getValue()).booleanValue();
    }

    public final FooterActionsSecurityButtonViewModel getSecurityInfoViewModel() {
        return (FooterActionsSecurityButtonViewModel) this.securityInfoViewModel$delegate.getValue();
    }

    public final FooterActionsButtonViewModel getSettingsButtonViewModel() {
        return (FooterActionsButtonViewModel) this.settingsButtonViewModel$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final TextFeedbackContentViewModel.Factory getTextFeedbackContentViewModelFactory() {
        return this.textFeedbackContentViewModelFactory;
    }

    public final boolean getUseInlinePowerMenu() {
        return false;
    }

    public final FooterActionsButtonViewModel getUserSwitcherViewModel() {
        return (FooterActionsButtonViewModel) this.userSwitcherViewModel$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean isInlinePowerMenuVisible() {
        return ((Boolean) this.isInlinePowerMenuVisible$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onDeactivated(Continuation continuation) {
        GlobalActionsDialogLite globalActionsDialogLite = getGlobalActionsDialogLite();
        if (globalActionsDialogLite != null) {
            globalActionsDialogLite.destroy();
        }
        return Unit.INSTANCE;
    }

    public final void onPowerMenuDismissed() {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.large_screen_qs_inline_power_menu to be enabled.");
        setInlinePowerMenuVisible(false);
    }

    public final void onSecurityButtonClicked(Context context, Expandable expandable) {
        if (this.falsingInteractor.isFalseTap(1)) {
            return;
        }
        this.footerActionsInteractor.showDeviceMonitoringDialog(context, expandable);
    }
}
