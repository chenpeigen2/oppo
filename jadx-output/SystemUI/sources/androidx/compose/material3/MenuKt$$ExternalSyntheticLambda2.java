package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.SegmentedMenuTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MenuKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PaddingValues f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ FiniteAnimationSpec f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ Function2 f$12;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ MenuItemColors f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ FiniteAnimationSpec f$9;

    public /* synthetic */ MenuKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2;
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        long j2;
        switch (this.$r8$classId) {
            case 0:
                PaddingValues paddingValues = this.f$0;
                Function2 function22 = this.f$1;
                Function2 function23 = this.f$2;
                Function2 function24 = this.f$3;
                boolean z4 = this.f$4;
                MenuItemColors menuItemColors = this.f$5;
                boolean z5 = this.f$6;
                boolean z6 = this.f$7;
                boolean z7 = this.f$8;
                FiniteAnimationSpec finiteAnimationSpec = this.f$9;
                FiniteAnimationSpec finiteAnimationSpec2 = this.f$10;
                Function2 function25 = this.f$11;
                Function2 function26 = this.f$12;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        function2 = function25;
                        ComposerKt.traceEventStart(532192956, iIntValue, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous> (Menu.kt:1151)");
                    } else {
                        function2 = function25;
                    }
                    TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge();
                    MenuKt$$ExternalSyntheticLambda2 menuKt$$ExternalSyntheticLambda2 = new MenuKt$$ExternalSyntheticLambda2(1);
                    menuKt$$ExternalSyntheticLambda2.f$0 = paddingValues;
                    menuKt$$ExternalSyntheticLambda2.f$1 = function22;
                    menuKt$$ExternalSyntheticLambda2.f$2 = function23;
                    menuKt$$ExternalSyntheticLambda2.f$3 = function24;
                    menuKt$$ExternalSyntheticLambda2.f$4 = z4;
                    menuKt$$ExternalSyntheticLambda2.f$5 = menuItemColors;
                    menuKt$$ExternalSyntheticLambda2.f$6 = z5;
                    menuKt$$ExternalSyntheticLambda2.f$7 = z6;
                    menuKt$$ExternalSyntheticLambda2.f$8 = z7;
                    menuKt$$ExternalSyntheticLambda2.f$9 = finiteAnimationSpec;
                    menuKt$$ExternalSyntheticLambda2.f$10 = finiteAnimationSpec2;
                    menuKt$$ExternalSyntheticLambda2.f$11 = function2;
                    menuKt$$ExternalSyntheticLambda2.f$12 = function26;
                    VarHandle.storeStoreFence();
                    TextKt.ProvideTextStyle(labelLarge, ComposableLambdaKt.rememberComposableLambda(1001050475, true, menuKt$$ExternalSyntheticLambda2, composer, 54), composer, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                PaddingValues paddingValues2 = this.f$0;
                Function2 function27 = this.f$1;
                Function2 function28 = this.f$2;
                Function2 function29 = this.f$3;
                boolean z8 = this.f$4;
                MenuItemColors menuItemColors2 = this.f$5;
                boolean z9 = this.f$6;
                boolean z10 = this.f$7;
                boolean z11 = this.f$8;
                FiniteAnimationSpec finiteAnimationSpec3 = this.f$9;
                FiniteAnimationSpec finiteAnimationSpec4 = this.f$10;
                Function2 function210 = this.f$11;
                Function2 function211 = this.f$12;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        z = z9;
                        ComposerKt.traceEventStart(1001050475, iIntValue2, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:1152)");
                    } else {
                        z = z9;
                    }
                    Modifier.Companion companion = Modifier.Companion;
                    Modifier modifierPadding = PaddingKt.padding(SizeKt.m508sizeInqDBjuR0$default(companion, MenuKt.DropdownMenuItemDefaultMinWidth, SegmentedMenuTokens.INSTANCE.m2413getItemD9Ej5fM(), MenuKt.DropdownMenuItemDefaultMaxWidth, 0.0f, 8), paddingValues2);
                    boolean z12 = (function27 == null && function28 == null) ? false : true;
                    boolean z13 = function29 != null;
                    DropdownMenuItemMeasurePolicy dropdownMenuItemMeasurePolicy = new DropdownMenuItemMeasurePolicy();
                    dropdownMenuItemMeasurePolicy.hasLeadingIcon = z12;
                    dropdownMenuItemMeasurePolicy.hasTrailingIcon = z13;
                    VarHandle.storeStoreFence();
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierPadding);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                    Function0 constructor = companion2.getConstructor();
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer2);
                    Updater.m2602setimpl(composerM2598constructorimpl, dropdownMenuItemMeasurePolicy, companion2.getSetMeasurePolicy());
                    Updater.m2602setimpl(composerM2598constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                    Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                    if (z8) {
                        composer2.startReplaceGroup(1630732834);
                        ProvidableCompositionLocal<Color> localContentColor = ContentColorKt.getLocalContentColor();
                        if (!z) {
                            z2 = z11;
                            j2 = menuItemColors2.disabledLeadingIconColor;
                        } else if (z10) {
                            z2 = z11;
                            j2 = menuItemColors2.selectedLeadingIconColor;
                        } else {
                            z2 = z11;
                            j2 = menuItemColors2.leadingIconColor;
                        }
                        ProvidedValue providedValueProvides = localContentColor.provides(Color.m2994boximpl(j2));
                        MenuKt$$ExternalSyntheticLambda22 menuKt$$ExternalSyntheticLambda22 = new MenuKt$$ExternalSyntheticLambda22();
                        menuKt$$ExternalSyntheticLambda22.f$0 = function28;
                        menuKt$$ExternalSyntheticLambda22.f$1 = function27;
                        menuKt$$ExternalSyntheticLambda22.f$2 = z10;
                        menuKt$$ExternalSyntheticLambda22.f$3 = finiteAnimationSpec3;
                        menuKt$$ExternalSyntheticLambda22.f$4 = finiteAnimationSpec4;
                        VarHandle.storeStoreFence();
                        CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1729823385, true, menuKt$$ExternalSyntheticLambda22, composer2, 54), composer2, 56);
                        composer2.endReplaceGroup();
                    } else {
                        z2 = z11;
                        composer2.startReplaceGroup(1633081518);
                        composer2.endReplaceGroup();
                    }
                    ProvidableCompositionLocal<Color> localContentColor2 = ContentColorKt.getLocalContentColor();
                    if (!z) {
                        z3 = z2;
                        j = menuItemColors2.disabledTextColor;
                    } else if (z10) {
                        z3 = z2;
                        j = menuItemColors2.selectedTextColor;
                    } else {
                        z3 = z2;
                        j = menuItemColors2.textColor;
                    }
                    ProvidedValue providedValueProvides2 = localContentColor2.provides(Color.m2994boximpl(j));
                    MenuKt$$ExternalSyntheticLambda23 menuKt$$ExternalSyntheticLambda23 = new MenuKt$$ExternalSyntheticLambda23();
                    boolean z14 = z3;
                    menuKt$$ExternalSyntheticLambda23.f$0 = z14;
                    menuKt$$ExternalSyntheticLambda23.f$1 = function210;
                    menuKt$$ExternalSyntheticLambda23.f$2 = function211;
                    VarHandle.storeStoreFence();
                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides2, ComposableLambdaKt.rememberComposableLambda(-237456556, true, menuKt$$ExternalSyntheticLambda23, composer2, 54), composer2, 56);
                    if (z14) {
                        composer2.startReplaceGroup(1634378713);
                        ProvidedValue providedValueProvides3 = ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(z ? z10 ? menuItemColors2.selectedTrailingIconColor : menuItemColors2.trailingIconColor : menuItemColors2.disabledTrailingIconColor));
                        MenuKt$$ExternalSyntheticLambda19 menuKt$$ExternalSyntheticLambda19 = new MenuKt$$ExternalSyntheticLambda19(2);
                        menuKt$$ExternalSyntheticLambda19.f$0 = function29;
                        VarHandle.storeStoreFence();
                        CompositionLocalKt.CompositionLocalProvider(providedValueProvides3, ComposableLambdaKt.rememberComposableLambda(-1717686974, true, menuKt$$ExternalSyntheticLambda19, composer2, 54), composer2, 56);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(1635044686);
                        composer2.endReplaceGroup();
                    }
                    if (z8) {
                        composer2.startReplaceGroup(1635169213);
                        Modifier modifierLayoutId = LayoutIdKt.layoutId(companion, "ghostLeadingIcon");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierLayoutId);
                        Function0 constructor2 = companion2.getConstructor();
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                            throw null;
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composer2);
                        ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
                        Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                        MenuKt$$ExternalSyntheticLambda25 menuKt$$ExternalSyntheticLambda25 = new MenuKt$$ExternalSyntheticLambda25();
                        menuKt$$ExternalSyntheticLambda25.f$0 = function27;
                        menuKt$$ExternalSyntheticLambda25.f$1 = function28;
                        VarHandle.storeStoreFence();
                        MenuKt.WrappedLeadingIcon(ComposableLambdaKt.rememberComposableLambda(15262301, true, menuKt$$ExternalSyntheticLambda25, composer2, 54), composer2, 6);
                        composer2.endNode();
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(1635616078);
                        composer2.endReplaceGroup();
                    }
                    composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
