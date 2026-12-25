package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.statusbar.notification.promoted.AODPromotedNotificationKt;
import com.android.systemui.statusbar.notification.promoted.ui.viewmodel.AODPromotedNotificationViewModel;
import com.android.systemui.util.ui.AnimatedValue;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AodPromotedNotificationAreaElementProvider implements LockscreenElementProvider {
    private final AODPromotedNotificationViewModel.Factory aodPromotedNotificationViewModelFactory;
    private final Context context;
    private final Lazy elements$delegate;
    private final KeyguardRootViewModel keyguardRootViewModel;

    public static Unit $r8$lambda$m5RSY6_WqQCEUoLx_mdp3dGXsfA(AodPromotedNotificationAreaElementProvider aodPromotedNotificationAreaElementProvider, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1633529449, i, -1, "com.android.systemui.keyguard.ui.composable.elements.AodPromotedNotificationAreaElementProvider.AodPromotedNotificationArea.<anonymous> (AodPromotedNotificationAreaElementProvider.kt:90)");
        }
        AODPromotedNotificationKt.AODPromotedNotification(aodPromotedNotificationAreaElementProvider.aodPromotedNotificationViewModelFactory, SysuiTestTagKt.sysuiResTag(Modifier.Companion, "aod_promoted_notification_frame"), composer, 48, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public AodPromotedNotificationAreaElementProvider(Context context, KeyguardRootViewModel keyguardRootViewModel, AODPromotedNotificationViewModel.Factory factory) {
        this.context = context;
        this.keyguardRootViewModel = keyguardRootViewModel;
        this.aodPromotedNotificationViewModelFactory = factory;
        AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda0 aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda0 = new AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda0();
        aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda0);
    }

    public final void AodPromotedNotificationArea(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
        int i2;
        Object value;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1657704383);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1657704383, i3, -1, "com.android.systemui.keyguard.ui.composable.elements.AodPromotedNotificationAreaElementProvider.AodPromotedNotificationArea (AodPromotedNotificationAreaElementProvider.kt:73)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(this.keyguardRootViewModel.isAodPromotedNotifVisible(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                AnimatedValue animatedValue = (AnimatedValue) stateCollectAsStateWithLifecycle.getValue();
                if (animatedValue instanceof AnimatedValue.Animating) {
                    value = ((AnimatedValue.Animating) animatedValue).getValue();
                } else {
                    if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return;
                    }
                    value = ((AnimatedValue.NotAnimating) animatedValue).getValue();
                }
                objRememberedValue = new MutableTransitionState(value);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableTransitionState mutableTransitionState = (MutableTransitionState) objRememberedValue;
            AnimatedValue animatedValue2 = (AnimatedValue) stateCollectAsStateWithLifecycle.getValue();
            Boolean boolValueOf = Boolean.valueOf(mutableTransitionState.isIdle());
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(mutableTransitionState) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new AodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1(mutableTransitionState, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(animatedValue2, boolValueOf, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
            EnterTransition enterTransitionFadeIn$default = ((AnimatedValue) stateCollectAsStateWithLifecycle.getValue()) instanceof AnimatedValue.Animating ? EnterExitTransitionKt.fadeIn$default(null, 3) : EnterTransition.Companion.getNone();
            ExitTransition exitTransitionFadeOut$default = ((AnimatedValue) stateCollectAsStateWithLifecycle.getValue()) instanceof AnimatedValue.Animating ? EnterExitTransitionKt.fadeOut$default(null, 3) : ExitTransition.Companion.getNone();
            Modifier modifierNonAuthUI = lockscreenScope.nonAuthUI(lockscreenScope.burnInAware(modifier, false));
            AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda1 aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda1 = new AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda1();
            aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(mutableTransitionState, modifierNonAuthUI, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(1633529449, true, aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 196608, 16);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2 aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2 = new AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2();
            aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2.f$0 = this;
            aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2.f$1 = lockscreenScope;
            aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2.f$2 = modifier;
            aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PromotedNotificationElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.Notifications.AOD.INSTANCE.getPromoted();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public PromotedNotificationElement() {
            this.context = AodPromotedNotificationAreaElementProvider.this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public void LockscreenElement(LockscreenScope<? extends ElementContentScope> lockscreenScope, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(76114318);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(76114318, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.AodPromotedNotificationAreaElementProvider.PromotedNotificationElement.LockscreenElement (AodPromotedNotificationAreaElementProvider.kt:65)");
                }
                AodPromotedNotificationAreaElementProvider.this.AodPromotedNotificationArea(lockscreenScope, null, composerStartRestartGroup, i2 & 14);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                AodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0 aodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0 = new AodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0();
                aodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0.f$0 = this;
                aodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                aodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(aodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public BaseLockscreenElement.ElementSource getSource() {
            return this.source;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public ElementKey getKey() {
            return this.key;
        }
    }
}
