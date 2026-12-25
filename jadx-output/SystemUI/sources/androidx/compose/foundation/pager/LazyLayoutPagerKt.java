package androidx.compose.foundation.pager;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollableAreaKt;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.foundation.gestures.BringIntoViewSpec_androidKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasurePolicy;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.reflect.KProperty0;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyLayoutPagerKt {
    /* renamed from: Pager-eLwUrMk, reason: not valid java name */
    public static final void m606PagereLwUrMk(Modifier modifier, PagerState pagerState, PaddingValues paddingValues, boolean z, Orientation orientation, TargetedFlingBehavior targetedFlingBehavior, boolean z2, OverscrollEffect overscrollEffect, int i, float f, PageSize pageSize, NestedScrollConnection nestedScrollConnection, Function1 function1, Alignment.Horizontal horizontal, Alignment.Vertical vertical, SnapPosition snapPosition, Function4 function4, Composer composer, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        Modifier modifier2;
        PaddingValues paddingValues2;
        Orientation orientation2;
        TargetedFlingBehavior targetedFlingBehavior2;
        boolean z3;
        OverscrollEffect overscrollEffect2;
        PagerState pagerState2;
        Composer composer2;
        PageSize pageSize2;
        boolean z4;
        int i8;
        float f2;
        Object obj;
        int i9;
        int i10;
        float f3;
        boolean z5;
        Object obj2;
        Modifier modifierLazyLayoutBeyondBoundsModifier;
        Composer composerStartRestartGroup = composer.startRestartGroup(-572816025);
        if ((i2 & 6) == 0) {
            i5 = i2 | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(pagerState) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= composerStartRestartGroup.changed(paddingValues) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= composerStartRestartGroup.changed(orientation.ordinal()) ? 16384 : 8192;
        }
        int i11 = i2 & 196608;
        int i12 = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        if (i11 == 0) {
            i5 |= composerStartRestartGroup.changed(targetedFlingBehavior) ? 131072 : 65536;
        }
        int i13 = i2 & 1572864;
        int i14 = OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        if (i13 == 0) {
            i5 |= composerStartRestartGroup.changed(z2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= composerStartRestartGroup.changed(overscrollEffect) ? 8388608 : 4194304;
        }
        int i15 = i4 & 256;
        if (i15 != 0) {
            i5 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            i5 |= composerStartRestartGroup.changed(i) ? 67108864 : 33554432;
        }
        int i16 = i4 & 512;
        if (i16 != 0) {
            i5 |= 805306368;
            i6 = i16;
        } else if ((i2 & 805306368) == 0) {
            i6 = i16;
            i5 |= composerStartRestartGroup.changed(f) ? 536870912 : 268435456;
        } else {
            i6 = i16;
        }
        int i17 = i5;
        if ((i3 & 6) == 0) {
            i7 = i3 | (composerStartRestartGroup.changed(pageSize) ? 4 : 2);
        } else {
            i7 = i3;
        }
        if ((i3 & 48) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(nestedScrollConnection) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i7 |= composerStartRestartGroup.changed(horizontal) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i7 |= composerStartRestartGroup.changed(vertical) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if (composerStartRestartGroup.changed(snapPosition)) {
                i12 = 131072;
            }
            i7 |= i12;
        }
        if ((i3 & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(function4)) {
                i14 = 1048576;
            }
            i7 |= i14;
        }
        int i18 = i7;
        if (composerStartRestartGroup.shouldExecute(((i17 & 306783379) == 306783378 && (599187 & i18) == 599186) ? false : true, i17 & 1)) {
            int i19 = i15 != 0 ? 0 : i;
            float fM4514constructorimpl = i6 != 0 ? Dp.m4514constructorimpl(0.0f) : f;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-572816025, i17, i18, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:106)");
            }
            if (i19 < 0) {
                InlineClassHelperKt.throwIllegalArgumentException("beyondViewportPageCount should be greater than or equal to 0, you selected " + i19);
            }
            int i20 = i17 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
            boolean z6 = i20 == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z6 || objRememberedValue == Composer.Companion.getEmpty()) {
                LazyLayoutPagerKt$$ExternalSyntheticLambda0 lazyLayoutPagerKt$$ExternalSyntheticLambda0 = new LazyLayoutPagerKt$$ExternalSyntheticLambda0(0);
                lazyLayoutPagerKt$$ExternalSyntheticLambda0.f$0 = pagerState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(lazyLayoutPagerKt$$ExternalSyntheticLambda0);
                obj = lazyLayoutPagerKt$$ExternalSyntheticLambda0;
            } else {
                obj = objRememberedValue;
            }
            Function0 function0 = (Function0) obj;
            int i21 = i17 >> 3;
            int i22 = i21 & 14;
            int i23 = i18 >> 15;
            int i24 = i22 | (i23 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i18 & 896);
            if (ComposerKt.isTraceInProgress()) {
                i9 = i18;
                i10 = i19;
                f3 = fM4514constructorimpl;
                ComposerKt.traceEventStart(1052364153, i24, -1, "androidx.compose.foundation.pager.rememberPagerItemProviderLambda (LazyLayoutPager.kt:268)");
            } else {
                i9 = i18;
                i10 = i19;
                f3 = fM4514constructorimpl;
            }
            State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function4, composerStartRestartGroup, (i24 >> 3) & 14);
            State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(function1, composerStartRestartGroup, (i24 >> 6) & 14);
            boolean zChanged = ((((i24 & 14) ^ 6) > 4 && composerStartRestartGroup.changed(pagerState)) || (i24 & 6) == 4) | composerStartRestartGroup.changed(stateRememberUpdatedState) | composerStartRestartGroup.changed(stateRememberUpdatedState2) | composerStartRestartGroup.changed(function0);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
                SnapshotMutationPolicy snapshotMutationPolicyReferentialEqualityPolicy = SnapshotStateKt.referentialEqualityPolicy();
                LazyLayoutPagerKt$$ExternalSyntheticLambda3 lazyLayoutPagerKt$$ExternalSyntheticLambda3 = new LazyLayoutPagerKt$$ExternalSyntheticLambda3();
                lazyLayoutPagerKt$$ExternalSyntheticLambda3.f$0 = stateRememberUpdatedState;
                lazyLayoutPagerKt$$ExternalSyntheticLambda3.f$1 = stateRememberUpdatedState2;
                lazyLayoutPagerKt$$ExternalSyntheticLambda3.f$2 = function0;
                VarHandle.storeStoreFence();
                State stateDerivedStateOf = SnapshotStateKt.derivedStateOf(snapshotMutationPolicyReferentialEqualityPolicy, lazyLayoutPagerKt$$ExternalSyntheticLambda3);
                SnapshotMutationPolicy snapshotMutationPolicyReferentialEqualityPolicy2 = SnapshotStateKt.referentialEqualityPolicy();
                LazyLayoutPagerKt$$ExternalSyntheticLambda4 lazyLayoutPagerKt$$ExternalSyntheticLambda4 = new LazyLayoutPagerKt$$ExternalSyntheticLambda4();
                lazyLayoutPagerKt$$ExternalSyntheticLambda4.f$0 = stateDerivedStateOf;
                lazyLayoutPagerKt$$ExternalSyntheticLambda4.f$1 = pagerState;
                VarHandle.storeStoreFence();
                objRememberedValue2 = new LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$1(SnapshotStateKt.derivedStateOf(snapshotMutationPolicyReferentialEqualityPolicy2, lazyLayoutPagerKt$$ExternalSyntheticLambda4), State.class, "value", "getValue()Ljava/lang/Object;", 0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            KProperty0 kProperty0 = (KProperty0) objRememberedValue2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue3;
            boolean z7 = i20 == 32;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z7 || objRememberedValue4 == companion.getEmpty()) {
                z5 = true;
                LazyLayoutPagerKt$$ExternalSyntheticLambda0 lazyLayoutPagerKt$$ExternalSyntheticLambda02 = new LazyLayoutPagerKt$$ExternalSyntheticLambda0(1);
                lazyLayoutPagerKt$$ExternalSyntheticLambda02.f$0 = pagerState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(lazyLayoutPagerKt$$ExternalSyntheticLambda02);
                obj2 = lazyLayoutPagerKt$$ExternalSyntheticLambda02;
            } else {
                z5 = true;
                obj2 = objRememberedValue4;
            }
            Function0 function02 = (Function0) obj2;
            int i25 = i17 >> 9;
            int i26 = (i17 & 65520) | (i25 & 458752) | (i25 & 3670016) | ((i9 << 21) & 29360128);
            int i27 = i9 << 15;
            int i28 = i26 | (i27 & 234881024) | (i27 & 1879048192);
            int i29 = i23 & 14;
            boolean z8 = z5;
            int i30 = i10;
            float f4 = f3;
            LazyLayoutMeasurePolicy lazyLayoutMeasurePolicyM612rememberPagerMeasurePolicy8u0NR3k = PagerMeasurePolicyKt.m612rememberPagerMeasurePolicy8u0NR3k(kProperty0, pagerState, paddingValues, z, orientation, i30, f4, pageSize, horizontal, vertical, snapPosition, coroutineScope, function02, composerStartRestartGroup, i28, i29);
            paddingValues2 = paddingValues;
            pageSize2 = pageSize;
            Orientation orientation3 = Orientation.Vertical;
            LazyLayoutSemanticState lazyLayoutSemanticStateRememberPagerSemanticState = PagerSemanticsKt.rememberPagerSemanticState(pagerState, orientation == orientation3 ? z8 : false, composerStartRestartGroup, i22);
            boolean z9 = (i20 == 32 ? z8 : false) | ((i17 & 458752) == 131072 ? z8 : false);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z9 || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new PagerWrapperFlingBehavior(targetedFlingBehavior, pagerState);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            PagerWrapperFlingBehavior pagerWrapperFlingBehavior = (PagerWrapperFlingBehavior) objRememberedValue5;
            BringIntoViewSpec bringIntoViewSpec = (BringIntoViewSpec) composerStartRestartGroup.consume(BringIntoViewSpec_androidKt.getLocalBringIntoViewSpec());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            composerStartRestartGroup.startReplaceGroup(-853904960);
            boolean zChanged2 = (i20 == 32 ? z8 : false) | composerStartRestartGroup.changed(bringIntoViewSpec) | composerStartRestartGroup.changed(layoutDirection.ordinal());
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue6 == companion.getEmpty()) {
                objRememberedValue6 = new PagerBringIntoViewSpec(pagerState, bringIntoViewSpec, layoutDirection);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            PagerBringIntoViewSpec pagerBringIntoViewSpec = (PagerBringIntoViewSpec) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            if (z2) {
                composerStartRestartGroup.startReplaceGroup(-853484445);
                modifierLazyLayoutBeyondBoundsModifier = LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(Modifier.Companion, PagerBeyondBoundsModifierKt.rememberPagerBeyondBoundsState(pagerState, i30, composerStartRestartGroup, i22 | ((i17 >> 21) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT)), pagerState.getBeyondBoundsInfo$foundation(), z, orientation);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-853054661);
                composerStartRestartGroup.endReplaceGroup();
                modifierLazyLayoutBeyondBoundsModifier = Modifier.Companion;
            }
            int i31 = (i21 & 7168) | ((i17 >> 6) & 57344) | ((i17 << 6) & 458752);
            targetedFlingBehavior2 = targetedFlingBehavior;
            modifier2 = modifier;
            Modifier modifierScrollableArea = ScrollableAreaKt.scrollableArea(PagerKt.pagerSemantics(LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier.then(pagerState.getRemeasurementModifier$foundation()).then(pagerState.getAwaitLayoutModifier$foundation()), kProperty0, lazyLayoutSemanticStateRememberPagerSemanticState, orientation, z2, z, composerStartRestartGroup, i31), pagerState, orientation == orientation3 ? z8 : false, coroutineScope, z2).then(modifierLazyLayoutBeyondBoundsModifier), pagerState, orientation, overscrollEffect, z2, z, pagerWrapperFlingBehavior, pagerState.getInternalInteractionSource$foundation(), pagerBringIntoViewSpec);
            pagerState2 = pagerState;
            orientation2 = orientation;
            overscrollEffect2 = overscrollEffect;
            z3 = z2;
            z4 = z;
            Modifier.Companion companion2 = Modifier.Companion;
            LazyLayoutPagerKt$dragDirectionDetector$1 lazyLayoutPagerKt$dragDirectionDetector$1 = new LazyLayoutPagerKt$dragDirectionDetector$1();
            lazyLayoutPagerKt$dragDirectionDetector$1.$state = pagerState2;
            VarHandle.storeStoreFence();
            composer2 = composerStartRestartGroup;
            LazyLayoutKt.LazyLayout(kProperty0, NestedScrollModifierKt.nestedScroll(modifierScrollableArea.then(SuspendingPointerInputFilterKt.pointerInput(companion2, pagerState2, lazyLayoutPagerKt$dragDirectionDetector$1)), nestedScrollConnection, null), pagerState2.getPrefetchState$foundation(), lazyLayoutMeasurePolicyM612rememberPagerMeasurePolicy8u0NR3k, composer2, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f2 = f4;
            i8 = i30;
        } else {
            modifier2 = modifier;
            paddingValues2 = paddingValues;
            orientation2 = orientation;
            targetedFlingBehavior2 = targetedFlingBehavior;
            z3 = z2;
            overscrollEffect2 = overscrollEffect;
            pagerState2 = pagerState;
            composer2 = composerStartRestartGroup;
            pageSize2 = pageSize;
            z4 = z;
            composer2.skipToGroupEnd();
            i8 = i;
            f2 = f;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LazyLayoutPagerKt$$ExternalSyntheticLambda2 lazyLayoutPagerKt$$ExternalSyntheticLambda2 = new LazyLayoutPagerKt$$ExternalSyntheticLambda2();
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$0 = modifier2;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$1 = pagerState2;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$2 = paddingValues2;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$3 = z4;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$4 = orientation2;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$5 = targetedFlingBehavior2;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$6 = z3;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$7 = overscrollEffect2;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$8 = i8;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$9 = f2;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$10 = pageSize2;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$11 = nestedScrollConnection;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$12 = function1;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$13 = horizontal;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$14 = vertical;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$15 = snapPosition;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$16 = function4;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$17 = i2;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$18 = i3;
            lazyLayoutPagerKt$$ExternalSyntheticLambda2.f$19 = i4;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lazyLayoutPagerKt$$ExternalSyntheticLambda2);
        }
    }
}
