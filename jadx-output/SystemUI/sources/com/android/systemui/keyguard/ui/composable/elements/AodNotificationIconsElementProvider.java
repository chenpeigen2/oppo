package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.MovableElementContentScope;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.systemui.R;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.AlwaysOnDisplayNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.StatusBarIconViewBindingFailureTracker;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerAlwaysOnDisplayViewModel;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.android.systemui.util.ui.AnimatedValue;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AodNotificationIconsElementProvider implements LockscreenElementProvider {
    private final ConfigurationState configurationState;
    private final Context context;
    private final Lazy elements$delegate;
    private final StatusBarIconViewBindingFailureTracker iconBindingFailureTracker;
    private final KeyguardRootViewModel keyguardRootViewModel;
    private final AlwaysOnDisplayNotificationIconViewStore nicAodIconViewStore;
    private final NotificationIconContainerAlwaysOnDisplayViewModel nicAodViewModel;
    private final SystemBarUtilsState systemBarUtilsState;

    public AodNotificationIconsElementProvider(Context context, KeyguardRootViewModel keyguardRootViewModel, ConfigurationState configurationState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, AlwaysOnDisplayNotificationIconViewStore alwaysOnDisplayNotificationIconViewStore, SystemBarUtilsState systemBarUtilsState) {
        this.context = context;
        this.keyguardRootViewModel = keyguardRootViewModel;
        this.configurationState = configurationState;
        this.iconBindingFailureTracker = statusBarIconViewBindingFailureTracker;
        this.nicAodViewModel = notificationIconContainerAlwaysOnDisplayViewModel;
        this.nicAodIconViewStore = alwaysOnDisplayNotificationIconViewStore;
        this.systemBarUtilsState = systemBarUtilsState;
        AodNotificationIconsElementProvider$$ExternalSyntheticLambda0 aodNotificationIconsElementProvider$$ExternalSyntheticLambda0 = new AodNotificationIconsElementProvider$$ExternalSyntheticLambda0();
        aodNotificationIconsElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(aodNotificationIconsElementProvider$$ExternalSyntheticLambda0);
    }

    public final void AodNotificationIcons(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Object value;
        Composer composerStartRestartGroup = composer.startRestartGroup(-335457562);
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
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-335457562, i3, -1, "com.android.systemui.keyguard.ui.composable.elements.AodNotificationIconsElementProvider.AodNotificationIcons (AodNotificationIconsElementProvider.kt:85)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(this.keyguardRootViewModel.isNotifIconContainerVisible(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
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
                objRememberedValue2 = new AodNotificationIconsElementProvider$AodNotificationIcons$1$1(mutableTransitionState, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(animatedValue2, boolValueOf, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            Modifier modifierNonAuthUI = lockscreenScope.nonAuthUI(lockscreenScope.burnInAware(PaddingKt.m468paddingqDBjuR0$default(SizeKt.m491height3ABfNKs(modifier2, PrimitiveResources_androidKt.dimensionResource(R.dimen.notification_shelf_height, composerStartRestartGroup, 0)), PrimitiveResources_androidKt.dimensionResource(R.dimen.below_clock_padding_start_icons, composerStartRestartGroup, 0), 0.0f, PrimitiveResources_androidKt.dimensionResource(R.dimen.shelf_icon_container_padding, composerStartRestartGroup, 0), 0.0f, 10, null), false));
            AodNotificationIconsElementProvider$$ExternalSyntheticLambda1 aodNotificationIconsElementProvider$$ExternalSyntheticLambda1 = new AodNotificationIconsElementProvider$$ExternalSyntheticLambda1();
            aodNotificationIconsElementProvider$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(mutableTransitionState, modifierNonAuthUI, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(-553808962, true, aodNotificationIconsElementProvider$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 200064, 16);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AodNotificationIconsElementProvider$$ExternalSyntheticLambda2 aodNotificationIconsElementProvider$$ExternalSyntheticLambda2 = new AodNotificationIconsElementProvider$$ExternalSyntheticLambda2();
            aodNotificationIconsElementProvider$$ExternalSyntheticLambda2.f$0 = this;
            aodNotificationIconsElementProvider$$ExternalSyntheticLambda2.f$1 = lockscreenScope;
            aodNotificationIconsElementProvider$$ExternalSyntheticLambda2.f$2 = modifier2;
            aodNotificationIconsElementProvider$$ExternalSyntheticLambda2.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(aodNotificationIconsElementProvider$$ExternalSyntheticLambda2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<MovableLockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AodNotificationElement implements MovableLockscreenElement {
        private final Context context;
        private final MovableElementKey key = LockscreenElementKeys.Notifications.AOD.INSTANCE.getIconShelf();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public AodNotificationElement() {
            this.context = AodNotificationIconsElementProvider.this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
        public void LockscreenElement(LockscreenScope<? extends MovableElementContentScope> lockscreenScope, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(1532385432);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1532385432, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.AodNotificationIconsElementProvider.AodNotificationElement.LockscreenElement (AodNotificationIconsElementProvider.kt:79)");
                }
                AodNotificationIconsElementProvider.this.AodNotificationIcons(lockscreenScope, null, composerStartRestartGroup, i2 & 14);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                AodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0 aodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0 = new AodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0();
                aodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0.f$0 = this;
                aodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                aodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(aodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0);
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
        public MovableElementKey getKey() {
            return this.key;
        }
    }
}
