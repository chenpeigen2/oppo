package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.minmode.MinModeManager;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.ui.viewmodel.NotificationShadeWindowModel;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenAlphaViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final ReadOnlyProperty alpha$delegate;
    private final AlternateBouncerToAodTransitionViewModel alternateBouncerToAodTransitionViewModel;
    private final AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel;
    private final AlternateBouncerToLockscreenTransitionViewModel alternateBouncerToLockscreenTransitionViewModel;
    private final AlternateBouncerToOccludedTransitionViewModel alternateBouncerToOccludedTransitionViewModel;
    private final AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel;
    private final AodToOccludedTransitionViewModel aodToOccludedTransitionViewModel;
    private final DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel;
    private final DozingToOccludedTransitionViewModel dozingToOccludedTransitionViewModel;
    private final DozingTransitionFlows dozingTransitionFlows;
    private final Flow hideKeyguard;
    private final KeyguardInteractor keyguardInteractor;
    private final LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel;
    private final State nonAuthUIAlpha$delegate;
    private final Flow nonAuthUiFlows;
    private final OccludedToAlternateBouncerTransitionViewModel occludedToAlternateBouncerTransitionViewModel;
    private final OccludedToAodTransitionViewModel occludedToAodTransitionViewModel;
    private final OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel;
    private final ToAodEndStateTransitionViewModel toAodEndStateTransitionViewModel;
    private final ToLockscreenEndStateTransitionViewModel toLockscreenEndStateTransitionViewModel;
    private final ViewStateAccessor viewStateAccessor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        LockscreenAlphaViewModel create(ViewStateAccessor viewStateAccessor);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LockscreenAlphaViewModel.class, "alpha", "getAlpha()F", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public LockscreenAlphaViewModel(KeyguardTransitionInteractor keyguardTransitionInteractor, Optional<MinModeManager> optional, NotificationShadeWindowModel notificationShadeWindowModel, AlternateBouncerToAodTransitionViewModel alternateBouncerToAodTransitionViewModel, AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel, AlternateBouncerToLockscreenTransitionViewModel alternateBouncerToLockscreenTransitionViewModel, AlternateBouncerToOccludedTransitionViewModel alternateBouncerToOccludedTransitionViewModel, AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel, AodToOccludedTransitionViewModel aodToOccludedTransitionViewModel, DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel, DozingToOccludedTransitionViewModel dozingToOccludedTransitionViewModel, LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel, OccludedToAlternateBouncerTransitionViewModel occludedToAlternateBouncerTransitionViewModel, OccludedToAodTransitionViewModel occludedToAodTransitionViewModel, OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel, ToLockscreenEndStateTransitionViewModel toLockscreenEndStateTransitionViewModel, ToAodEndStateTransitionViewModel toAodEndStateTransitionViewModel, KeyguardInteractor keyguardInteractor, DozingTransitionFlows dozingTransitionFlows, ViewStateAccessor viewStateAccessor) {
        super(3, null, false);
        this.alternateBouncerToAodTransitionViewModel = alternateBouncerToAodTransitionViewModel;
        this.alternateBouncerToGoneTransitionViewModel = alternateBouncerToGoneTransitionViewModel;
        this.alternateBouncerToLockscreenTransitionViewModel = alternateBouncerToLockscreenTransitionViewModel;
        this.alternateBouncerToOccludedTransitionViewModel = alternateBouncerToOccludedTransitionViewModel;
        this.aodToLockscreenTransitionViewModel = aodToLockscreenTransitionViewModel;
        this.aodToOccludedTransitionViewModel = aodToOccludedTransitionViewModel;
        this.dozingToLockscreenTransitionViewModel = dozingToLockscreenTransitionViewModel;
        this.dozingToOccludedTransitionViewModel = dozingToOccludedTransitionViewModel;
        this.lockscreenToAodTransitionViewModel = lockscreenToAodTransitionViewModel;
        this.occludedToAlternateBouncerTransitionViewModel = occludedToAlternateBouncerTransitionViewModel;
        this.occludedToAodTransitionViewModel = occludedToAodTransitionViewModel;
        this.offToLockscreenTransitionViewModel = offToLockscreenTransitionViewModel;
        this.toLockscreenEndStateTransitionViewModel = toLockscreenEndStateTransitionViewModel;
        this.toAodEndStateTransitionViewModel = toAodEndStateTransitionViewModel;
        this.keyguardInteractor = keyguardInteractor;
        this.dozingTransitionFlows = dozingTransitionFlows;
        this.viewStateAccessor = viewStateAccessor;
        Flow flowIsMinModeInForegroundFlow = optional.isPresent() ? optional.get().isMinModeInForegroundFlow() : FlowKt.flowOf(Boolean.FALSE);
        Flow flowIsKeyguardOccluded = notificationShadeWindowModel.isKeyguardOccluded();
        Flow flowTransitionValue = keyguardTransitionInteractor.transitionValue(KeyguardState.OFF);
        LockscreenAlphaViewModel$special$$inlined$map$1 lockscreenAlphaViewModel$special$$inlined$map$1 = new LockscreenAlphaViewModel$special$$inlined$map$1();
        lockscreenAlphaViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransitionValue;
        lockscreenAlphaViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowOnStart = FlowKt.onStart(lockscreenAlphaViewModel$special$$inlined$map$1, new LockscreenAlphaViewModel$hideKeyguard$2(2, null));
        Flow flowTransitionValue2 = keyguardTransitionInteractor.transitionValue(Scenes.Gone, KeyguardState.GONE);
        LockscreenAlphaViewModel$special$$inlined$map$2 lockscreenAlphaViewModel$special$$inlined$map$2 = new LockscreenAlphaViewModel$special$$inlined$map$2();
        lockscreenAlphaViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flowTransitionValue2;
        VarHandle.storeStoreFence();
        Flow flowAnyOf = BooleanFlowOperators.anyOf(flowIsMinModeInForegroundFlow, flowIsKeyguardOccluded, flowOnStart, FlowKt.onStart(lockscreenAlphaViewModel$special$$inlined$map$2, new LockscreenAlphaViewModel$hideKeyguard$4(2, null)));
        this.hideKeyguard = flowAnyOf;
        this.alpha$delegate = hydratedStateOf(FlowKt.distinctUntilChanged(FlowKt.combine(flowAnyOf, FlowKt.onStart(FlowKt.merge(keyguardInteractor.getDismissAlpha(), alternateBouncerToAodTransitionViewModel.lockscreenAlpha(viewStateAccessor), alternateBouncerToGoneTransitionViewModel.lockscreenAlpha(viewStateAccessor), alternateBouncerToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor), alternateBouncerToOccludedTransitionViewModel.getLockscreenAlpha(), aodToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor), aodToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor), dozingToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor), dozingToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor), lockscreenToAodTransitionViewModel.lockscreenAlpha(viewStateAccessor), lockscreenToAodTransitionViewModel.getLockscreenAlphaOnFold(), occludedToAlternateBouncerTransitionViewModel.getLockscreenAlpha(), occludedToAodTransitionViewModel.getLockscreenAlpha(), offToLockscreenTransitionViewModel.getLockscreenAlpha(), dozingTransitionFlows.lockscreenAlpha(null), toLockscreenEndStateTransitionViewModel.getLockscreenAlpha(), toAodEndStateTransitionViewModel.getLockscreenAlpha()), new LockscreenAlphaViewModel$alpha$4(2, null)), new LockscreenAlphaViewModel$alpha$5(3, null))), (Flow) Float.valueOf(0.0f)).provideDelegate(this, $$delegatedProperties[0]);
        Flow nonAuthUIAlpha = dozingTransitionFlows.getNonAuthUIAlpha();
        this.nonAuthUiFlows = nonAuthUIAlpha;
        this.nonAuthUIAlpha$delegate = hydratedStateOf(nonAuthUIAlpha, "nonAuthUI", Float.valueOf(1.0f));
    }

    public final float getAlpha() {
        return ((Number) this.alpha$delegate.getValue(this, $$delegatedProperties[0])).floatValue();
    }

    public final float getNonAuthUIAlpha() {
        return ((Number) this.nonAuthUIAlpha$delegate.getValue()).floatValue();
    }
}
