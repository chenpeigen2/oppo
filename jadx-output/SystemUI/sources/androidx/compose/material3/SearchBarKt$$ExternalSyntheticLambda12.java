package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda12 implements Function2 {
    public /* synthetic */ PaddingValues f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ MutableState f$10;
    public /* synthetic */ SearchBarState f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ AppBarWithSearchColors f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Shape f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ float f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier.Companion companion;
        RowScopeInstance rowScopeInstance;
        PaddingValues paddingValues = this.f$0;
        Function2 function2 = this.f$1;
        SearchBarState searchBarState = this.f$2;
        Function3 function3 = this.f$3;
        AppBarWithSearchColors appBarWithSearchColors = this.f$4;
        Function2 function22 = this.f$5;
        Shape shape = this.f$6;
        boolean z = this.f$7;
        float fM4514constructorimpl = this.f$8;
        float fM4514constructorimpl2 = this.f$9;
        MutableState mutableState = this.f$10;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1374718147, iIntValue, -1, "androidx.compose.material3.AppBarWithSearch.<anonymous> (SearchBar.kt:457)");
            }
            Modifier.Companion companion2 = Modifier.Companion;
            Modifier modifierPadding = PaddingKt.padding(companion2, paddingValues);
            Alignment.Companion companion3 = Alignment.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), companion3.getCenterVertically(), composer, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
            ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
            Function0 constructor = companion4.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            if (function2 == null) {
                composer.startReplaceGroup(-1469475485);
                composer.endReplaceGroup();
                rowScopeInstance = rowScopeInstance2;
                companion = companion2;
            } else {
                composer.startReplaceGroup(-1469475484);
                companion = companion2;
                Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(companion, SearchBarKt.AppBarWithSearchHorizontalPadding, 0.0f, 0.0f, 0.0f, 14, null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion3.getTopStart(), false);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM468paddingqDBjuR0$default);
                rowScopeInstance = rowScopeInstance2;
                Function0 constructor2 = companion4.getConstructor();
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composer);
                ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
                Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(appBarWithSearchColors.m1061getAppBarNavigationIconColor0d7_KjU())), function2, composer, 8);
                composer.endNode();
                composer.endReplaceGroup();
            }
            Modifier.Companion companion5 = companion;
            Modifier modifierAlpha = AlphaKt.alpha(RowScope.weight$default(rowScopeInstance, companion5, 1.0f, false, 2, null), !searchBarState.getExpandsToFullScreen$material3() || !SearchBarKt.isExpanded(searchBarState) || searchBarState.getTargetValue() == SearchBarValue.Expanded ? 1.0f : 0.0f);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion3.getTopStart(), false);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierAlpha);
            Function0 constructor3 = companion4.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM2598constructorimpl3 = Updater.m2598constructorimpl(composer);
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, composerM2598constructorimpl3, currentCompositionLocalMap3);
            Updater.m2602setimpl(composerM2598constructorimpl3, modifierMaterializeModifier3, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl3, Integer.valueOf(iHashCode3), composerM2598constructorimpl3));
            Modifier modifierAlign = BoxScopeInstance.INSTANCE.align(SizeKt.m510widthInVpY3zN4(PaddingKt.m465paddingVpY3zN4(companion5, SearchBarKt.SearchBarAsTopBarPadding, SearchBarKt.AppBarWithSearchVerticalPadding), SearchBarKt.SearchBarMinWidth, SearchBarKt.SearchBarMaxWidth), companion3.getCenter());
            SearchBarColors searchBarColors = (SearchBarColors) mutableState.getValue();
            if (!z) {
                fM4514constructorimpl = Dp.m4514constructorimpl(0.0f);
            }
            if (!z) {
                fM4514constructorimpl2 = Dp.m4514constructorimpl(0.0f);
            }
            SearchBarKt.m1587SearchBarnbWgWpA(searchBarState, function22, modifierAlign, shape, searchBarColors, fM4514constructorimpl, fM4514constructorimpl2, composer, 0, 0);
            composer.endNode();
            if (function3 == null) {
                composer.startReplaceGroup(-1468061699);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1468061698);
                SearchBarKt$$ExternalSyntheticLambda49 searchBarKt$$ExternalSyntheticLambda49 = new SearchBarKt$$ExternalSyntheticLambda49(1);
                searchBarKt$$ExternalSyntheticLambda49.f$0 = function3;
                VarHandle.storeStoreFence();
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(862714396, true, searchBarKt$$ExternalSyntheticLambda49, composer, 54);
                Modifier modifierM468paddingqDBjuR0$default2 = PaddingKt.m468paddingqDBjuR0$default(companion5, 0.0f, 0.0f, SearchBarKt.AppBarWithSearchHorizontalPadding, 0.0f, 11, null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(companion3.getTopStart(), false);
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierM468paddingqDBjuR0$default2);
                Function0 constructor4 = companion4.getConstructor();
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor4);
                } else {
                    composer.useNode();
                }
                Composer composerM2598constructorimpl4 = Updater.m2598constructorimpl(composer);
                ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, composerM2598constructorimpl4, currentCompositionLocalMap4);
                Updater.m2602setimpl(composerM2598constructorimpl4, modifierMaterializeModifier4, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl4, Integer.valueOf(iHashCode4), composerM2598constructorimpl4));
                CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(appBarWithSearchColors.m1059getAppBarActionIconColor0d7_KjU())), composableLambdaRememberComposableLambda, composer, 56);
                composer.endNode();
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
