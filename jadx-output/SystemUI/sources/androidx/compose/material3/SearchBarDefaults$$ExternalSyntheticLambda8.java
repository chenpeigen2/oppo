package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarDefaults$$ExternalSyntheticLambda8 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;

    public /* synthetic */ SearchBarDefaults$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Function2 function2 = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1201848429, iIntValue, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous> (SearchBar.kt:2188)");
                    }
                    Modifier modifierM438offsetVpY3zN4$default = OffsetKt.m438offsetVpY3zN4$default(Modifier.Companion, SearchBarKt.SearchBarIconOffsetX, 0.0f, 2);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM438offsetVpY3zN4$default);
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
                    if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2, composer, 0)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 1:
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(314348414, iIntValue, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous> (SearchBar.kt:2374)");
                    }
                    Modifier modifierM438offsetVpY3zN4$default2 = OffsetKt.m438offsetVpY3zN4$default(Modifier.Companion, SearchBarKt.SearchBarIconOffsetX, 0.0f, 2);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM438offsetVpY3zN4$default2);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                    Function0 constructor2 = companion2.getConstructor();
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
                    ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, composerM2598constructorimpl2, currentCompositionLocalMap2);
                    Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                    if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2, composer, 0)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 2:
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(581893311, iIntValue, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous> (SearchBar.kt:2378)");
                    }
                    Modifier modifierM438offsetVpY3zN4$default3 = OffsetKt.m438offsetVpY3zN4$default(Modifier.Companion, Dp.m4514constructorimpl(-SearchBarKt.SearchBarIconOffsetX), 0.0f, 2);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM438offsetVpY3zN4$default3);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
                    Function0 constructor3 = companion3.getConstructor();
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
                    ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, composerM2598constructorimpl3, currentCompositionLocalMap3);
                    Updater.m2602setimpl(composerM2598constructorimpl3, modifierMaterializeModifier3, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl3, Integer.valueOf(iHashCode3), composerM2598constructorimpl3));
                    if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2, composer, 0)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 3:
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1718822048, iIntValue, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.kt:2507)");
                    }
                    Modifier modifierM438offsetVpY3zN4$default4 = OffsetKt.m438offsetVpY3zN4$default(Modifier.Companion, SearchBarKt.SearchBarIconOffsetX, 0.0f, 2);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierM438offsetVpY3zN4$default4);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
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
                    ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, composerM2598constructorimpl4, currentCompositionLocalMap4);
                    Updater.m2602setimpl(composerM2598constructorimpl4, modifierMaterializeModifier4, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl4, Integer.valueOf(iHashCode4), composerM2598constructorimpl4));
                    if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2, composer, 0)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 4:
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-305306680, iIntValue, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.kt:2511)");
                    }
                    Modifier modifierM438offsetVpY3zN4$default5 = OffsetKt.m438offsetVpY3zN4$default(Modifier.Companion, Dp.m4514constructorimpl(-SearchBarKt.SearchBarIconOffsetX), 0.0f, 2);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierM438offsetVpY3zN4$default5);
                    ComposeUiNode.Companion companion5 = ComposeUiNode.Companion;
                    Function0 constructor5 = companion5.getConstructor();
                    if (composer.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor5);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM2598constructorimpl5 = Updater.m2598constructorimpl(composer);
                    ChangeSize$$ExternalSyntheticOutline0.m(companion5, composerM2598constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy5, composerM2598constructorimpl5, currentCompositionLocalMap5);
                    Updater.m2602setimpl(composerM2598constructorimpl5, modifierMaterializeModifier5, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion5, composerM2598constructorimpl5, Integer.valueOf(iHashCode5), composerM2598constructorimpl5));
                    if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2, composer, 0)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2066530930, iIntValue, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous> (SearchBar.kt:2192)");
                    }
                    Modifier modifierM438offsetVpY3zN4$default6 = OffsetKt.m438offsetVpY3zN4$default(Modifier.Companion, Dp.m4514constructorimpl(-SearchBarKt.SearchBarIconOffsetX), 0.0f, 2);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, modifierM438offsetVpY3zN4$default6);
                    ComposeUiNode.Companion companion6 = ComposeUiNode.Companion;
                    Function0 constructor6 = companion6.getConstructor();
                    if (composer.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor6);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM2598constructorimpl6 = Updater.m2598constructorimpl(composer);
                    ChangeSize$$ExternalSyntheticOutline0.m(companion6, composerM2598constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy6, composerM2598constructorimpl6, currentCompositionLocalMap6);
                    Updater.m2602setimpl(composerM2598constructorimpl6, modifierMaterializeModifier6, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion6, composerM2598constructorimpl6, Integer.valueOf(iHashCode6), composerM2598constructorimpl6));
                    if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2, composer, 0)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
