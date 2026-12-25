package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShortcutSubCategory f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function1 f$4;

    public /* synthetic */ ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4, types: [com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v5 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i;
        int i2;
        int i3;
        Shortcut shortcut;
        float f;
        ?? r10;
        List<Shortcut> list;
        Modifier modifier;
        boolean z;
        switch (this.$r8$classId) {
            case 0:
                ShortcutSubCategory shortcutSubCategory = this.f$0;
                boolean z2 = this.f$1;
                String str = this.f$2;
                boolean z3 = this.f$3;
                Function1 function1 = this.f$4;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i4 = 0;
                int i5 = 2;
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-26093035, iIntValue, -1, "com.android.systemui.keyboard.shortcut.ui.composable.SubCategoryContainerDualPane.<anonymous> (ShortcutHelperEndSidePanel.kt:192)");
                    }
                    Modifier.Companion companion = Modifier.Companion;
                    Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(companion, Dp.m4514constructorimpl(16.0f));
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM464padding3ABfNKs);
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
                    ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                    Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                    ShortcutHelperSharedComponentsKt.SubCategoryTitle(shortcutSubCategory.getLabel(), PaddingKt.m464padding3ABfNKs(companion, Dp.m4514constructorimpl(8.0f)), composer, 48, 0);
                    SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion, Dp.m4514constructorimpl(8.0f)), composer, 6);
                    composer.startReplaceGroup(-1240066748);
                    List<Shortcut> shortcuts = shortcutSubCategory.getShortcuts();
                    int size = shortcuts.size();
                    int i6 = 0;
                    Composer composer2 = composer;
                    while (i6 < size) {
                        Shortcut shortcut2 = shortcuts.get(i6);
                        if (i6 > 0) {
                            composer2.startReplaceGroup(-117457662);
                            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(Modifier.Companion, Dp.m4514constructorimpl(8.0f), 0.0f, i5, null);
                            long jM1192getSurfaceContainerHigh0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composer2, i4).m1192getSurfaceContainerHigh0d7_KjU();
                            i2 = i5;
                            i3 = i6;
                            f = 0.0f;
                            Composer composer3 = composer2;
                            i = size;
                            shortcut = shortcut2;
                            DividerKt.m1248HorizontalDivider9IZ8Weo(modifierM466paddingVpY3zN4$default, 0.0f, jM1192getSurfaceContainerHigh0d7_KjU, composer3, 6, 2);
                            r10 = composer3;
                        } else {
                            i = size;
                            i2 = i5;
                            i3 = i6;
                            shortcut = shortcut2;
                            f = 0.0f;
                            composer2.startReplaceGroup(-125455414);
                            r10 = composer2;
                        }
                        r10.endReplaceGroup();
                        Modifier modifierM466paddingVpY3zN4$default2 = PaddingKt.m466paddingVpY3zN4$default(Modifier.Companion, f, Dp.m4514constructorimpl(8.0f), 1, null);
                        if (z2 && shortcut.isCustomizable) {
                            list = shortcuts;
                            modifier = modifierM466paddingVpY3zN4$default2;
                            z = true;
                        } else {
                            list = shortcuts;
                            modifier = modifierM466paddingVpY3zN4$default2;
                            z = false;
                        }
                        boolean zChanged = r10.changed(function1) | r10.changedInstance(shortcutSubCategory);
                        ?? RememberedValue = r10.rememberedValue();
                        if (zChanged || RememberedValue == Composer.Companion.getEmpty()) {
                            RememberedValue = new ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda3();
                            RememberedValue.f$0 = function1;
                            RememberedValue.f$1 = shortcutSubCategory;
                            VarHandle.storeStoreFence();
                            r10.updateRememberedValue(RememberedValue);
                        }
                        List<Shortcut> list2 = list;
                        ShortcutHelperSharedComponentsKt.Shortcut(modifier, str, shortcut, z3, z, (Function1) RememberedValue, r10, 6, 0);
                        i6 = i3 + 1;
                        shortcuts = list2;
                        size = i;
                        i5 = i2;
                        i4 = 0;
                        composer2 = r10;
                    }
                    if (ChangeSize$$ExternalSyntheticOutline0.m(composer2)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                ((Integer) obj2).getClass();
                ShortcutHelperEndSidePanelKt.SubCategoryContainerDualPane(this.f$2, this.f$0, this.f$1, this.f$4, this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                return Unit.INSTANCE;
        }
    }
}
