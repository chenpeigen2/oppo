package com.android.systemui.keyboard.stickykeys.ui.view;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.keyboard.stickykeys.shared.model.Locked;
import com.android.systemui.keyboard.stickykeys.shared.model.ModifierKey;
import com.android.systemui.keyboard.stickykeys.ui.viewmodel.StickyKeysIndicatorViewModel;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StickyKeysIndicatorKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StickyKeysIndicatorKt$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        int i2 = 2;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                StickyKeysIndicatorViewModel stickyKeysIndicatorViewModel = (StickyKeysIndicatorViewModel) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1769291460, iIntValue, -1, "com.android.systemui.keyboard.stickykeys.ui.view.createStickyKeyIndicatorView.<anonymous>.<anonymous> (StickyKeysIndicator.kt:47)");
                    }
                    StickyKeysIndicatorKt$$ExternalSyntheticLambda3 stickyKeysIndicatorKt$$ExternalSyntheticLambda3 = new StickyKeysIndicatorKt$$ExternalSyntheticLambda3(z ? 1 : 0);
                    stickyKeysIndicatorKt$$ExternalSyntheticLambda3.f$0 = stickyKeysIndicatorViewModel;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(474739514, true, stickyKeysIndicatorKt$$ExternalSyntheticLambda3, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 1:
                StickyKeysIndicatorViewModel stickyKeysIndicatorViewModel2 = (StickyKeysIndicatorViewModel) obj3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(474739514, iIntValue2, -1, "com.android.systemui.keyboard.stickykeys.ui.view.createStickyKeyIndicatorView.<anonymous>.<anonymous>.<anonymous> (StickyKeysIndicator.kt:48)");
                    }
                    ProvidedValue providedValueProvides = ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(MaterialTheme.INSTANCE.getColorScheme(composer2, 0).m1173getOnSurfaceVariant0d7_KjU()));
                    StickyKeysIndicatorKt$$ExternalSyntheticLambda3 stickyKeysIndicatorKt$$ExternalSyntheticLambda32 = new StickyKeysIndicatorKt$$ExternalSyntheticLambda3(i2);
                    stickyKeysIndicatorKt$$ExternalSyntheticLambda32.f$0 = stickyKeysIndicatorViewModel2;
                    VarHandle.storeStoreFence();
                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(2070702074, true, stickyKeysIndicatorKt$$ExternalSyntheticLambda32, composer2, 54), composer2, 56);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            case 2:
                StickyKeysIndicatorViewModel stickyKeysIndicatorViewModel3 = (StickyKeysIndicatorViewModel) obj3;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2070702074, iIntValue3, -1, "com.android.systemui.keyboard.stickykeys.ui.view.createStickyKeyIndicatorView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StickyKeysIndicator.kt:50)");
                    }
                    StickyKeysIndicatorKt.StickyKeysIndicator(stickyKeysIndicatorViewModel3, composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                Map map = (Map) obj3;
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (composer4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1119523152, iIntValue4, -1, "com.android.systemui.keyboard.stickykeys.ui.view.StickyKeysIndicator.<anonymous> (StickyKeysIndicator.kt:70)");
                    }
                    Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                    Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                    Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(16.0f));
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composer4, 54);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierM464padding3ABfNKs);
                    ComposeUiNode.Companion companion = ComposeUiNode.Companion;
                    Function0 constructor = companion.getConstructor();
                    if (composer4.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        composer4.createNode(constructor);
                    } else {
                        composer4.useNode();
                    }
                    Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer4);
                    ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                    Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                    composer4.startReplaceGroup(-973939058);
                    for (Map.Entry entry : map.entrySet()) {
                        ModifierKey modifierKey = (ModifierKey) entry.getKey();
                        boolean z = ((Locked) entry.getValue()).locked;
                        composer4.startMovableGroup(827953546, modifierKey);
                        StickyKeysIndicatorKt.m5933StickyKeyTextGLLOLKI(modifierKey, z, null, composer4, 0);
                        composer4.endMovableGroup();
                    }
                    if (ChangeSize$$ExternalSyntheticOutline0.m(composer4)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
