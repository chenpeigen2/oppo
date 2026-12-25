package androidx.compose.material3;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda57 implements Function2 {
    public /* synthetic */ Shape f$0;
    public /* synthetic */ SearchBarState f$1;
    public /* synthetic */ Dp f$2;
    public /* synthetic */ SearchBarColors f$3;
    public /* synthetic */ Function3 f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Shape shape = this.f$0;
        SearchBarState searchBarState = this.f$1;
        Dp dp = this.f$2;
        SearchBarColors searchBarColors = this.f$3;
        Function3 function3 = this.f$4;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        boolean z = false;
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1966576354, iIntValue, -1, "androidx.compose.material3.DockedSearchBarLayout.<anonymous> (SearchBar.kt:3290)");
            }
            if (shape != null) {
                composer.startReplaceGroup(1372806238);
                AnimationSpec animationSpecForExpand$material3 = searchBarState.getAnimationSpecForExpand$material3();
                FiniteAnimationSpec finiteAnimationSpecSnap = animationSpecForExpand$material3 instanceof FiniteAnimationSpec ? (FiniteAnimationSpec) animationSpecForExpand$material3 : null;
                if (finiteAnimationSpecSnap == null) {
                    finiteAnimationSpecSnap = AnimationSpecKt.snap(0);
                }
                AnimationSpec animationSpecForCollapse$material3 = searchBarState.getAnimationSpecForCollapse$material3();
                FiniteAnimationSpec finiteAnimationSpecSnap2 = animationSpecForCollapse$material3 instanceof FiniteAnimationSpec ? (FiniteAnimationSpec) animationSpecForCollapse$material3 : null;
                if (finiteAnimationSpecSnap2 == null) {
                    finiteAnimationSpecSnap2 = AnimationSpecKt.snap(0);
                }
                Modifier modifierAlpha = AlphaKt.alpha(ClipKt.clip(BackgroundKt.m138backgroundbw27NRU(PaddingKt.m468paddingqDBjuR0$default(Modifier.Companion, 0.0f, dp != null ? dp.value : Dp.m4514constructorimpl(0.0f), 0.0f, 0.0f, 13, null), searchBarColors.m1563getContainerColor0d7_KjU(), shape), shape), searchBarState.getContentProgress$material3());
                if (searchBarState.getProgress() > 0.1f && searchBarState.getTargetValue() == SearchBarValue.Expanded) {
                    z = true;
                }
                Object objRememberedValue = composer.rememberedValue();
                Composer.Companion companion = Composer.Companion;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = new SearchBarKt$$ExternalSyntheticLambda11(1);
                    composer.updateRememberedValue(objRememberedValue);
                }
                EnterTransition enterTransitionSlideIn = EnterExitTransitionKt.slideIn(finiteAnimationSpecSnap, (Function1) objRememberedValue);
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new SearchBarKt$$ExternalSyntheticLambda11(2);
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ExitTransition exitTransitionSlideOut = EnterExitTransitionKt.slideOut(finiteAnimationSpecSnap2, (Function1) objRememberedValue2);
                SearchBarKt$$ExternalSyntheticLambda66 searchBarKt$$ExternalSyntheticLambda66 = new SearchBarKt$$ExternalSyntheticLambda66();
                searchBarKt$$ExternalSyntheticLambda66.f$0 = function3;
                VarHandle.storeStoreFence();
                AnimatedVisibilityKt.AnimatedVisibility(z, modifierAlpha, enterTransitionSlideIn, exitTransitionSlideOut, (String) null, ComposableLambdaKt.rememberComposableLambda(-1402963311, true, searchBarKt$$ExternalSyntheticLambda66, composer, 54), composer, 196608, 16);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1374145097);
                Modifier.Companion companion2 = Modifier.Companion;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion2);
                ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
                Function0 constructor = companion3.getConstructor();
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer);
                ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                DividerKt.m1248HorizontalDivider9IZ8Weo(null, 0.0f, searchBarColors.m1564getDividerColor0d7_KjU(), composer, 0, 3);
                function3.invoke(columnScopeInstance, composer, 6);
                composer.endNode();
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
