package com.android.systemui.keyguard.ui.viewmodel;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.keyguard.shared.model.ClockSizeSetting;
import com.android.systemui.keyguard.ui.composable.elements.UnfoldTranslations;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardMediaViewModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.unfold.domain.interactor.UnfoldTransitionInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenUpperRegionViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(LockscreenUpperRegionViewModel.class, "isDozing", "isDozing()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, LockscreenUpperRegionViewModel.class, "isNotificationStackActive", "isNotificationStackActive()Z", 0), new PropertyReference1Impl(LockscreenUpperRegionViewModel.class, "isHeadsUpNotificationActive", "isHeadsUpNotificationActive()Z", 0), new PropertyReference1Impl(LockscreenUpperRegionViewModel.class, "isPromotedNotificationActive", "isPromotedNotificationActive()Z", 0), new PropertyReference1Impl(LockscreenUpperRegionViewModel.class, "shadeMode", "getShadeMode()Lcom/android/systemui/shade/shared/model/ShadeMode;", 0), new PropertyReference1Impl(LockscreenUpperRegionViewModel.class, "useDesktopStatusBar", "getUseDesktopStatusBar()Z", 0), new PropertyReference1Impl(LockscreenUpperRegionViewModel.class, "forcedClockSize", "getForcedClockSize()Lcom/android/systemui/keyguard/shared/model/ClockSize;", 0), new PropertyReference1Impl(LockscreenUpperRegionViewModel.class, "clockSizeSetting", "getClockSizeSetting()Lcom/android/systemui/keyguard/shared/model/ClockSizeSetting;", 0), new PropertyReference1Impl(LockscreenUpperRegionViewModel.class, "shouldSkipTransition", "getShouldSkipTransition()Z", 0)};
    private final ActiveNotificationsInteractor activeNotificationsInteractor;
    private final KeyguardClockInteractor clockInteractor;
    private final ReadOnlyProperty clockSizeSetting$delegate;
    private final DesktopInteractor desktopInteractor;
    private final ReadOnlyProperty forcedClockSize$delegate;
    private final HeadsUpNotificationInteractor headsUpNotificationInteractor;
    private final ReadOnlyProperty isDozing$delegate;
    private final ReadOnlyProperty isHeadsUpNotificationActive$delegate;
    private final ReadOnlyProperty isNotificationStackActive$delegate;
    private final ReadOnlyProperty isPromotedNotificationActive$delegate;
    private final KeyguardInteractor keyguardInteractor;
    private final Lazy keyguardMediaViewModel$delegate;
    private final KeyguardMediaViewModel.Factory keyguardMediaViewModelFactory;
    private final ReadOnlyProperty shadeMode$delegate;
    private final ShadeModeInteractor shadeModeInteractor;
    private final ReadOnlyProperty shouldSkipTransition$delegate;
    private final KeyguardTransitionInteractor transitionInteractor;
    private final UnfoldTransitionInteractor unfoldTransitionInteractor;
    private final UnfoldTranslations unfoldTranslations;
    private final ReadOnlyProperty useDesktopStatusBar$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Decision {
        public final Object choice;
        private final String reason;

        public Decision(Object obj, String str) {
            this.choice = obj;
            this.reason = str;
        }

        public final String component2() {
            return this.reason;
        }

        public final Decision copy(Object obj, String str) {
            return new Decision(obj, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Decision)) {
                return false;
            }
            Decision decision = (Decision) obj;
            return Intrinsics.areEqual(this.choice, decision.choice) && Intrinsics.areEqual(this.reason, decision.reason);
        }

        public final Object getChoice() {
            return this.choice;
        }

        public final String getReason() {
            return this.reason;
        }

        public final int hashCode() {
            Object obj = this.choice;
            return this.reason.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
        }

        public String toString() {
            return "Decision(choice=" + this.choice + ", reason=" + this.reason + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        LockscreenUpperRegionViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.viewmodel.LockscreenUpperRegionViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ LockscreenUpperRegionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LockscreenUpperRegionViewModel lockscreenUpperRegionViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = lockscreenUpperRegionViewModel;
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
                    KeyguardMediaViewModel keyguardMediaViewModel = this.this$0.getKeyguardMediaViewModel();
                    this.label = 1;
                    if (keyguardMediaViewModel.activate(this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = LockscreenUpperRegionViewModel.this.new AnonymousClass2(continuation);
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
                return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(LockscreenUpperRegionViewModel.this, null), 7);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public LockscreenUpperRegionViewModel(KeyguardClockInteractor keyguardClockInteractor, ShadeModeInteractor shadeModeInteractor, KeyguardInteractor keyguardInteractor, UnfoldTransitionInteractor unfoldTransitionInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor, KeyguardMediaViewModel.Factory factory, ActiveNotificationsInteractor activeNotificationsInteractor, DesktopInteractor desktopInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        super(3, null, false);
        this.clockInteractor = keyguardClockInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.unfoldTransitionInteractor = unfoldTransitionInteractor;
        this.headsUpNotificationInteractor = headsUpNotificationInteractor;
        this.keyguardMediaViewModelFactory = factory;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.desktopInteractor = desktopInteractor;
        this.transitionInteractor = keyguardTransitionInteractor;
        LockscreenUpperRegionViewModel$$ExternalSyntheticLambda0 lockscreenUpperRegionViewModel$$ExternalSyntheticLambda0 = new LockscreenUpperRegionViewModel$$ExternalSyntheticLambda0();
        lockscreenUpperRegionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardMediaViewModel$delegate = LazyKt__LazyJVMKt.lazy(lockscreenUpperRegionViewModel$$ExternalSyntheticLambda0);
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(keyguardInteractor.isDozing());
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.isDozing$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.isNotificationStackActive$delegate = hydratedStateOf(activeNotificationsInteractor.getAreAnyNotificationsPresent(), (Flow) Boolean.valueOf(activeNotificationsInteractor.getAreAnyNotificationsPresentValue())).provideDelegate(this, kPropertyArr[1]);
        Flow flowIsHeadsUpOrAnimatingAway = headsUpNotificationInteractor.isHeadsUpOrAnimatingAway();
        Boolean bool = Boolean.FALSE;
        this.isHeadsUpNotificationActive$delegate = hydratedStateOf(flowIsHeadsUpOrAnimatingAway, (Flow) bool).provideDelegate(this, kPropertyArr[2]);
        this.isPromotedNotificationActive$delegate = hydratedStateOf(keyguardClockInteractor.isAodPromotedNotificationPresent(), (Flow) bool).provideDelegate(this, kPropertyArr[3]);
        LockscreenUpperRegionViewModel$unfoldTranslations$1 lockscreenUpperRegionViewModel$unfoldTranslations$1 = new LockscreenUpperRegionViewModel$unfoldTranslations$1();
        Flow flowUnfoldTranslationX = unfoldTransitionInteractor.unfoldTranslationX(true);
        Float fValueOf = Float.valueOf(0.0f);
        lockscreenUpperRegionViewModel$unfoldTranslations$1.start$delegate = hydratedStateOf(flowUnfoldTranslationX, "unfoldTranslations.start", fValueOf);
        lockscreenUpperRegionViewModel$unfoldTranslations$1.end$delegate = hydratedStateOf(unfoldTransitionInteractor.unfoldTranslationX(false), "unfoldTranslations.end", fValueOf);
        VarHandle.storeStoreFence();
        this.unfoldTranslations = lockscreenUpperRegionViewModel$unfoldTranslations$1;
        this.shadeMode$delegate = hydratedStateOf(shadeModeInteractor.getShadeMode()).provideDelegate(this, kPropertyArr[4]);
        this.useDesktopStatusBar$delegate = hydratedStateOf(desktopInteractor.getUseDesktopStatusBar(), (Flow) desktopInteractor.getUseDesktopStatusBar().getValue()).provideDelegate(this, kPropertyArr[5]);
        this.forcedClockSize$delegate = hydratedStateOf(keyguardClockInteractor.getForcedClockSize(), (Flow) null).provideDelegate(this, kPropertyArr[6]);
        this.clockSizeSetting$delegate = hydratedStateOf(keyguardClockInteractor.getSelectedClockSize()).provideDelegate(this, kPropertyArr[7]);
        StateFlow transitionState = keyguardTransitionInteractor.getTransitionState();
        LockscreenUpperRegionViewModel$special$$inlined$map$1 lockscreenUpperRegionViewModel$special$$inlined$map$1 = new LockscreenUpperRegionViewModel$special$$inlined$map$1();
        lockscreenUpperRegionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionState;
        VarHandle.storeStoreFence();
        this.shouldSkipTransition$delegate = hydratedStateOf((Flow) lockscreenUpperRegionViewModel$special$$inlined$map$1, (LockscreenUpperRegionViewModel$special$$inlined$map$1) bool).provideDelegate(this, kPropertyArr[8]);
    }

    private final ClockSizeSetting getClockSizeSetting() {
        return (ClockSizeSetting) this.clockSizeSetting$delegate.getValue(this, $$delegatedProperties[7]);
    }

    private final ClockSize getForcedClockSize() {
        return (ClockSize) this.forcedClockSize$delegate.getValue(this, $$delegatedProperties[6]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KeyguardMediaViewModel getKeyguardMediaViewModel() {
        return (KeyguardMediaViewModel) this.keyguardMediaViewModel$delegate.getValue();
    }

    public final Decision evaluateClockSize(Function0 function0) {
        ClockSize forcedClockSize = getForcedClockSize();
        if (forcedClockSize != null) {
            return new Decision(forcedClockSize, "forcedClockSize");
        }
        int iOrdinal = getClockSizeSetting().ordinal();
        if (iOrdinal == 0) {
            return (Decision) function0.invoke();
        }
        if (iOrdinal == 1) {
            return new Decision(ClockSize.SMALL, "clockSizeSetting == SMALL");
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final ShadeMode getShadeMode() {
        return (ShadeMode) this.shadeMode$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final boolean getShouldSkipTransition() {
        return ((Boolean) this.shouldSkipTransition$delegate.getValue(this, $$delegatedProperties[8])).booleanValue();
    }

    public final UnfoldTranslations getUnfoldTranslations() {
        return this.unfoldTranslations;
    }

    public final boolean getUseDesktopStatusBar() {
        return ((Boolean) this.useDesktopStatusBar$delegate.getValue(this, $$delegatedProperties[5])).booleanValue();
    }

    public final boolean isDozing() {
        return ((Boolean) this.isDozing$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final boolean isHeadsUpNotificationActive() {
        return ((Boolean) this.isHeadsUpNotificationActive$delegate.getValue(this, $$delegatedProperties[2])).booleanValue();
    }

    public final boolean isMediaVisible() {
        return getKeyguardMediaViewModel().isMediaVisible();
    }

    public final boolean isNotificationStackActive() {
        return ((Boolean) this.isNotificationStackActive$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    public final boolean isPromotedNotificationActive() {
        return ((Boolean) this.isPromotedNotificationActive$delegate.getValue(this, $$delegatedProperties[3])).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
