package com.android.systemui.shade.ui.composable;

import android.view.View;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.scene.session.ui.composable.SaveableSession;
import com.android.systemui.scene.session.ui.composable.SessionKt;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SingleShadeNestedScrollLayoutKt {
    private static final String TAG = "FlexiNotifs";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r37v0, types: [com.android.systemui.scene.session.ui.composable.SaveableSession, com.android.systemui.scene.session.ui.composable.Session, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r47v1, types: [java.lang.Throwable] */
    public static final void SingleShadeNestedScrollLayout(ContentScope contentScope, Modifier modifier, SaveableSession saveableSession, NotificationsPlaceholderViewModel notificationsPlaceholderViewModel, ScrollState scrollState, OffsetOverscrollEffect offsetOverscrollEffect, OffsetOverscrollEffect offsetOverscrollEffect2, InteractionJankMonitor interactionJankMonitor, Function2 function2, Function2 function22, Function4 function4, Function0 function0, Composer composer, int i, int i2, int i3) {
        int i4;
        int i5;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel2;
        InteractionJankMonitor interactionJankMonitor2;
        Function0 function02;
        Modifier modifier2;
        Composer composer2;
        MutableIntState mutableIntState;
        Animatable animatable;
        int i6;
        Continuation continuation;
        Composer composer3;
        Object obj;
        Animatable animatable2;
        Object singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$1$1;
        Boolean bool;
        Composer composerStartRestartGroup = composer.startRestartGroup(893288658);
        if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i7 = i3 & 1;
        if (i7 != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= (i & 512) == 0 ? composerStartRestartGroup.changed((Object) saveableSession) : composerStartRestartGroup.changedInstance(saveableSession) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(notificationsPlaceholderViewModel) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(scrollState) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((i & 196608) == 0) {
            i4 |= composerStartRestartGroup.changed(offsetOverscrollEffect) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((i & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changed(offsetOverscrollEffect2) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if ((i & 12582912) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(interactionJankMonitor) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function22) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i5 = i2 | (composerStartRestartGroup.changedInstance(function4) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i8 = i5;
        if (composerStartRestartGroup.shouldExecute(((i4 & 306783379) == 306783378 && (i8 & 19) == 18) ? false : true, i4 & 1)) {
            Modifier modifier3 = i7 != 0 ? Modifier.Companion : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(893288658, i4, i8, "com.android.systemui.shade.ui.composable.SingleShadeNestedScrollLayout (SingleShadeNestedScrollLayout.kt:92)");
            }
            Modifier modifier4 = modifier3;
            int i9 = i4;
            final int i10 = 0;
            CoroutineScope coroutineScopeSessionCoroutineScope = SessionKt.sessionCoroutineScope(saveableSession, "SingleShadeNestedScrollLayout", null, composerStartRestartGroup, ((i4 >> 6) & 14) | 48, 2);
            View view = (View) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
            Object[] objArr = new Object[0];
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.android.systemui.shade.ui.composable.SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i10) {
                        }
                        return SnapshotIntStateKt.mutableIntStateOf(0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            int i11 = ((i9 << 3) & 7168) | 390;
            Animatable animatable3 = (Animatable) saveableSession.rememberSession("ScrimOffset", objArr, (Function0) objRememberedValue, composerStartRestartGroup, i11);
            Object[] objArr2 = new Object[0];
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                final int i12 = 1;
                objRememberedValue2 = new Function0() { // from class: com.android.systemui.shade.ui.composable.SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i12) {
                        }
                        return SnapshotIntStateKt.mutableIntStateOf(0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableIntState mutableIntState2 = (MutableIntState) saveableSession.rememberSession("OverlappableHeaderHeight", objArr2, (Function0) objRememberedValue2, composerStartRestartGroup, i11);
            Object[] objArr3 = new Object[0];
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                final int i13 = 2;
                objRememberedValue3 = new Function0() { // from class: com.android.systemui.shade.ui.composable.SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i13) {
                        }
                        return SnapshotIntStateKt.mutableIntStateOf(0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableIntState mutableIntState3 = (MutableIntState) saveableSession.rememberSession("MinScrimHeight", objArr3, (Function0) objRememberedValue3, composerStartRestartGroup, i11);
            Object[] objArr4 = new Object[0];
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                final int i14 = 3;
                objRememberedValue4 = new Function0() { // from class: com.android.systemui.shade.ui.composable.SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i14) {
                        }
                        return SnapshotIntStateKt.mutableIntStateOf(0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableIntState mutableIntState4 = (MutableIntState) saveableSession.rememberSession("ScrimContentHeight", objArr4, (Function0) objRememberedValue4, composerStartRestartGroup, i11);
            if (contentScope.isAlwaysComposedContentVisible()) {
                composerStartRestartGroup.startReplaceGroup(347607885);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == companion.getEmpty()) {
                    SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda4 singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda4 = new SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda4();
                    singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda4.f$0 = scrollState;
                    singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda4.f$1 = offsetOverscrollEffect;
                    singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda4.f$2 = offsetOverscrollEffect2;
                    animatable2 = animatable3;
                    singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda4.f$3 = animatable2;
                    VarHandle.storeStoreFence();
                    objRememberedValue5 = SnapshotStateKt.derivedStateOf(singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda4);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    animatable2 = animatable3;
                }
                State state = (State) objRememberedValue5;
                Boolean bool2 = (Boolean) state.getValue();
                bool2.booleanValue();
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(interactionJankMonitor) | composerStartRestartGroup.changedInstance(view) | composerStartRestartGroup.changedInstance(notificationsPlaceholderViewModel);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue6 == companion.getEmpty()) {
                    mutableIntState = mutableIntState4;
                    interactionJankMonitor2 = interactionJankMonitor;
                    bool = bool2;
                    composer3 = composerStartRestartGroup;
                    animatable = animatable2;
                    notificationsPlaceholderViewModel2 = notificationsPlaceholderViewModel;
                    continuation = null;
                    singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$1$1 = new SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$1$1(interactionJankMonitor2, view, notificationsPlaceholderViewModel2, state, null);
                    composer3.updateRememberedValue(singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$1$1);
                } else {
                    mutableIntState = mutableIntState4;
                    bool = bool2;
                    notificationsPlaceholderViewModel2 = notificationsPlaceholderViewModel;
                    interactionJankMonitor2 = interactionJankMonitor;
                    singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$1$1 = objRememberedValue6;
                    composer3 = composerStartRestartGroup;
                    continuation = null;
                    animatable = animatable2;
                }
                EffectsKt.LaunchedEffect(bool, (Function2) singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$1$1, composer3, 0);
                boolean zChangedInstance2 = composer3.changedInstance(animatable);
                int i15 = i9 & 57344;
                i6 = FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR;
                boolean zChangedInstance3 = zChangedInstance2 | (i15 == 16384) | composer3.changedInstance(notificationsPlaceholderViewModel2);
                Object objRememberedValue7 = composer3.rememberedValue();
                if (zChangedInstance3 || objRememberedValue7 == companion.getEmpty()) {
                    objRememberedValue7 = new SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$2$1(animatable, scrollState, notificationsPlaceholderViewModel2, continuation);
                    composer3.updateRememberedValue(objRememberedValue7);
                }
                EffectsKt.LaunchedEffect(scrollState, animatable, (Function2) objRememberedValue7, composer3, ((i9 >> 12) & 14) | 64);
            } else {
                mutableIntState = mutableIntState4;
                notificationsPlaceholderViewModel2 = notificationsPlaceholderViewModel;
                interactionJankMonitor2 = interactionJankMonitor;
                animatable = animatable3;
                i6 = FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR;
                continuation = null;
                composer3 = composerStartRestartGroup;
                composer3.startReplaceGroup(341157808);
            }
            composer3.endReplaceGroup();
            boolean z = (i9 & 57344) == i6;
            Object objRememberedValue8 = composer3.rememberedValue();
            if (z || objRememberedValue8 == companion.getEmpty()) {
                SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda5 singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda5 = new SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda5(0);
                singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda5.f$0 = scrollState;
                VarHandle.storeStoreFence();
                objRememberedValue8 = SnapshotStateKt.derivedStateOf(singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda5);
                composer3.updateRememberedValue(objRememberedValue8);
            }
            State state2 = (State) objRememberedValue8;
            boolean zChanged = composer3.changed(mutableIntState) | composer3.changed(mutableIntState3) | composer3.changedInstance(animatable);
            Object objRememberedValue9 = composer3.rememberedValue();
            if (zChanged || objRememberedValue9 == companion.getEmpty()) {
                objRememberedValue9 = new SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$3$1(mutableIntState, mutableIntState3, animatable, continuation);
                composer3.updateRememberedValue(objRememberedValue9);
            }
            Composer composer4 = composer3;
            LaunchedEffectWithLifecycleKt.LaunchedEffectWithLifecycle(mutableIntState, mutableIntState3, animatable, null, null, null, (Function2) objRememberedValue9, composer4, 512, 56);
            Composer composer5 = composer4;
            Object objRememberedValue10 = composer5.rememberedValue();
            if (objRememberedValue10 == companion.getEmpty()) {
                objRememberedValue10 = SnapshotIntStateKt.mutableIntStateOf(0);
                composer5.updateRememberedValue(objRememberedValue10);
            }
            MutableIntState mutableIntState5 = (MutableIntState) objRememberedValue10;
            SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda6 singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda6 = new SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda6();
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda6.f$0 = state2;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda6.f$1 = function2;
            VarHandle.storeStoreFence();
            ?? r47 = continuation;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1795376786, true, singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda6, composer5, 54);
            SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda7 singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda7 = new SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda7();
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda7.f$0 = function22;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1852190227, true, singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda7, composer5, 54);
            SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8 singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8 = new SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8();
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8.f$0 = contentScope;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8.f$1 = animatable;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8.f$2 = coroutineScopeSessionCoroutineScope;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8.f$3 = mutableIntState2;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8.f$4 = notificationsPlaceholderViewModel2;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8.f$5 = mutableIntState3;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8.f$6 = mutableIntState;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8.f$7 = scrollState;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8.f$8 = function4;
            VarHandle.storeStoreFence();
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Function2[]{composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, ComposableLambdaKt.rememberComposableLambda(1909003668, true, singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda8, composer5, 54)});
            boolean zChangedInstance4 = composer5.changedInstance(animatable) | ((i8 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32) | composer5.changed(mutableIntState2) | composer5.changed(mutableIntState3);
            Object objRememberedValue11 = composer5.rememberedValue();
            if (zChangedInstance4 || objRememberedValue11 == companion.getEmpty()) {
                SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1 singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1 = new SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1();
                function02 = function0;
                singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1.$cutoutInsetsProvider = function02;
                singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1.$scrimOffset = animatable;
                singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1.$overlappableHeaderHeight = mutableIntState2;
                singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1.$minScrimHeight = mutableIntState3;
                singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1.$scrimHeight$delegate = mutableIntState5;
                VarHandle.storeStoreFence();
                composer5.updateRememberedValue(singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1);
                obj = singleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1;
            } else {
                function02 = function0;
                obj = objRememberedValue11;
            }
            MultiContentMeasurePolicy multiContentMeasurePolicy = (MultiContentMeasurePolicy) obj;
            Function2 function2CombineAsVirtualLayouts = LayoutKt.combineAsVirtualLayouts(listListOf);
            boolean zChanged2 = composer5.changed(multiContentMeasurePolicy);
            Object objRememberedValue12 = composer5.rememberedValue();
            if (zChanged2 || objRememberedValue12 == companion.getEmpty()) {
                objRememberedValue12 = MultiContentMeasurePolicyKt.createMeasurePolicy(multiContentMeasurePolicy);
                composer5.updateRememberedValue(objRememberedValue12);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue12;
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer5, 0));
            CompositionLocalMap currentCompositionLocalMap = composer5.getCurrentCompositionLocalMap();
            modifier2 = modifier4;
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer5, modifier2);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composer5.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw r47;
            }
            composer5.startReusableNode();
            if (composer5.getInserting()) {
                composer5.createNode(constructor);
            } else {
                composer5.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer5);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            boolean zM = FlowLayoutKt$$ExternalSyntheticOutline0.m(function2CombineAsVirtualLayouts, composer5, 0);
            composer2 = composer5;
            if (zM) {
                ComposerKt.traceEventEnd();
                composer2 = composer5;
            }
        } else {
            notificationsPlaceholderViewModel2 = notificationsPlaceholderViewModel;
            interactionJankMonitor2 = interactionJankMonitor;
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9 singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9 = new SingleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9();
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$0 = contentScope;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$1 = modifier2;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$2 = saveableSession;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$3 = notificationsPlaceholderViewModel2;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$4 = scrollState;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$5 = offsetOverscrollEffect;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$6 = offsetOverscrollEffect2;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$7 = interactionJankMonitor2;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$8 = function2;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$9 = function22;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$10 = function4;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$11 = function02;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$12 = i;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$13 = i2;
            singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9.f$14 = i3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(singleShadeNestedScrollLayoutKt$$ExternalSyntheticLambda9);
        }
    }
}
