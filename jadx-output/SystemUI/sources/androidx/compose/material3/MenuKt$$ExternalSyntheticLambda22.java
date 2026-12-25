package androidx.compose.material3;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MenuKt$$ExternalSyntheticLambda22 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ FiniteAnimationSpec f$3;
    public /* synthetic */ FiniteAnimationSpec f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2 = this.f$0;
        Function2 function22 = this.f$1;
        boolean z = this.f$2;
        FiniteAnimationSpec finiteAnimationSpec = this.f$3;
        FiniteAnimationSpec finiteAnimationSpec2 = this.f$4;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1729823385, iIntValue, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Menu.kt:1165)");
            }
            Modifier modifierLayoutId = LayoutIdKt.layoutId(Modifier.Companion, "leadingIcon");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenter(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierLayoutId);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            if (function2 != null) {
                composer.startReplaceGroup(-1776520232);
                if (function22 == null) {
                    composer.startReplaceGroup(-1776468989);
                    EnterTransition enterTransitionPlus = EnterExitTransitionKt.expandHorizontally$default(finiteAnimationSpec, null, 14).plus(EnterExitTransitionKt.fadeIn$default(finiteAnimationSpec2, 2));
                    ExitTransition exitTransitionPlus = EnterExitTransitionKt.shrinkHorizontally$default(finiteAnimationSpec, null, 14).plus(EnterExitTransitionKt.fadeOut$default(finiteAnimationSpec2, 2));
                    MenuKt$$ExternalSyntheticLambda28 menuKt$$ExternalSyntheticLambda28 = new MenuKt$$ExternalSyntheticLambda28(0);
                    menuKt$$ExternalSyntheticLambda28.f$0 = function2;
                    VarHandle.storeStoreFence();
                    AnimatedVisibilityKt.AnimatedVisibility(z, (Modifier) null, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(-371859771, true, menuKt$$ExternalSyntheticLambda28, composer, 54), composer, 196608, 18);
                    composer.endReplaceGroup();
                } else if (z) {
                    composer.startReplaceGroup(-1775080685);
                    MenuKt$$ExternalSyntheticLambda28 menuKt$$ExternalSyntheticLambda282 = new MenuKt$$ExternalSyntheticLambda28(1);
                    menuKt$$ExternalSyntheticLambda282.f$0 = function2;
                    VarHandle.storeStoreFence();
                    MenuKt.WrappedLeadingIcon(ComposableLambdaKt.rememberComposableLambda(-858426922, true, menuKt$$ExternalSyntheticLambda282, composer, 54), composer, 6);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1774951973);
                    MenuKt$$ExternalSyntheticLambda28 menuKt$$ExternalSyntheticLambda283 = new MenuKt$$ExternalSyntheticLambda28(2);
                    menuKt$$ExternalSyntheticLambda283.f$0 = function22;
                    VarHandle.storeStoreFence();
                    MenuKt.WrappedLeadingIcon(ComposableLambdaKt.rememberComposableLambda(-1181060170, true, menuKt$$ExternalSyntheticLambda283, composer, 54), composer, 6);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1774797190);
                MenuKt$$ExternalSyntheticLambda28 menuKt$$ExternalSyntheticLambda284 = new MenuKt$$ExternalSyntheticLambda28(3);
                menuKt$$ExternalSyntheticLambda284.f$0 = function22;
                VarHandle.storeStoreFence();
                MenuKt.WrappedLeadingIcon(ComposableLambdaKt.rememberComposableLambda(-358394575, true, menuKt$$ExternalSyntheticLambda284, composer, 54), composer, 6);
                composer.endReplaceGroup();
            }
            composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
