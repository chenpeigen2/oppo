package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditScreenWithSearchKt$$ExternalSyntheticLambda5 implements Function3 {
    public /* synthetic */ SelectionHandler f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ State f$7;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SelectionHandler selectionHandler = this.f$0;
        List list = this.f$1;
        Function1 function1 = this.f$2;
        Function3 function3 = this.f$3;
        Function1 function12 = this.f$4;
        Function1 function13 = this.f$5;
        Function1 function14 = this.f$6;
        State state = this.f$7;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-123963763, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreenWithSearch.<anonymous>.<anonymous> (EditScreenWithSearch.kt:111)");
            }
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            List list2 = (List) state.getValue();
            if (list2 != null) {
                composer.startReplaceGroup(-1324915424);
                EditScreenWithSearchKt.SearchResults(list2, selectionHandler, list, function1, function3, function12, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1324542928);
                EditScreenWithSearchKt.LoadingIcon(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), composer, 6);
                composer.endReplaceGroup();
            }
            EditScreenKt.FloatingSaveButton(boxScopeInstance, list, function13, function14, PaddingKt.m466paddingVpY3zN4$default(companion, Dp.m4514constructorimpl(8.0f), 0.0f, 2, null), composer, 24582, 0);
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
