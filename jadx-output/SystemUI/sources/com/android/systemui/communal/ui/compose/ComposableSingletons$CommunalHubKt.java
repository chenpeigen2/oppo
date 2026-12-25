package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.outlined.EditKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.systemui.R;
import com.android.systemui.communal.util.DensityUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ComposableSingletons$CommunalHubKt {

    /* renamed from: lambda$-1962818462, reason: not valid java name */
    private static Function2 f56lambda$1962818462;
    private static Function2 lambda$1023936589;
    public static final ComposableSingletons$CommunalHubKt INSTANCE = new ComposableSingletons$CommunalHubKt();
    private static Function3 lambda$878073318 = ComposableLambdaKt.composableLambdaInstance(878073318, false, new ComposableSingletons$CommunalHubKt$$ExternalSyntheticLambda0(0));

    /* renamed from: lambda$-1201601488, reason: not valid java name */
    private static Function3 f50lambda$1201601488 = ComposableLambdaKt.composableLambdaInstance(-1201601488, false, new ComposableSingletons$CommunalHubKt$$ExternalSyntheticLambda0(3));

    /* renamed from: lambda$-1696780144, reason: not valid java name */
    private static Function3 f53lambda$1696780144 = ComposableLambdaKt.composableLambdaInstance(-1696780144, false, new ComposableSingletons$CommunalHubKt$$ExternalSyntheticLambda0(4));

    /* renamed from: lambda$-1548944782, reason: not valid java name */
    private static Function3 f52lambda$1548944782 = ComposableLambdaKt.composableLambdaInstance(-1548944782, false, new ComposableSingletons$CommunalHubKt$$ExternalSyntheticLambda0(5));

    /* renamed from: lambda$-1263281864, reason: not valid java name */
    private static Function3 f51lambda$1263281864 = ComposableLambdaKt.composableLambdaInstance(-1263281864, false, new ComposableSingletons$CommunalHubKt$$ExternalSyntheticLambda0(6));

    /* renamed from: lambda$-1707479242, reason: not valid java name */
    private static Function3 f54lambda$1707479242 = ComposableLambdaKt.composableLambdaInstance(-1707479242, false, new ComposableSingletons$CommunalHubKt$$ExternalSyntheticLambda0(7));

    /* renamed from: lambda$-1769929298, reason: not valid java name */
    private static Function3 f55lambda$1769929298 = ComposableLambdaKt.composableLambdaInstance(-1769929298, false, new ComposableSingletons$CommunalHubKt$$ExternalSyntheticLambda0(8));

    static {
        final int i = 0;
        lambda$1023936589 = ComposableLambdaKt.composableLambdaInstance(1023936589, false, new Function2() { // from class: com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Composer composer = (Composer) obj;
                Integer num = (Integer) obj2;
                switch (i) {
                    case 0:
                        int iIntValue = num.intValue();
                        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1023936589, iIntValue, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$1023936589.<anonymous> (CommunalHub.kt:1384)");
                            }
                            Modifier modifierPadding = PaddingKt.padding(Modifier.Companion, Dimensions.Companion.getButtonPadding());
                            Arrangement arrangement = Arrangement.INSTANCE;
                            float fM1106getIconSpacingD9Ej5fM = ButtonDefaults.INSTANCE.m1106getIconSpacingD9Ej5fM();
                            Alignment.Companion companion = Alignment.Companion;
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.m385spacedByD5KLDUw(fM1106getIconSpacingD9Ej5fM, companion.getCenterHorizontally()), companion.getCenterVertically(), composer, 48);
                            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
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
                            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                            IconKt.m1372Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, composer, 48, 12);
                            CommunalHubKt.ToolbarButtonText(composer, 0, StringResources_androidKt.stringResource(R.string.cancel, composer, 0));
                            composer.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    default:
                        int iIntValue2 = num.intValue();
                        if (composer.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1962818462, iIntValue2, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$-1962818462.<anonymous> (CommunalHub.kt:1865)");
                            }
                            IconKt.m1372Iconww6aTOc(EditKt.getEdit(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.edit_widget, composer, 0), PaddingKt.m464padding3ABfNKs(Modifier.Companion, DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(12)), 0L, composer, 0, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                }
            }
        });
        final int i2 = 1;
        f56lambda$1962818462 = ComposableLambdaKt.composableLambdaInstance(-1962818462, false, new Function2() { // from class: com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Composer composer = (Composer) obj;
                Integer num = (Integer) obj2;
                switch (i2) {
                    case 0:
                        int iIntValue = num.intValue();
                        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1023936589, iIntValue, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$1023936589.<anonymous> (CommunalHub.kt:1384)");
                            }
                            Modifier modifierPadding = PaddingKt.padding(Modifier.Companion, Dimensions.Companion.getButtonPadding());
                            Arrangement arrangement = Arrangement.INSTANCE;
                            float fM1106getIconSpacingD9Ej5fM = ButtonDefaults.INSTANCE.m1106getIconSpacingD9Ej5fM();
                            Alignment.Companion companion = Alignment.Companion;
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.m385spacedByD5KLDUw(fM1106getIconSpacingD9Ej5fM, companion.getCenterHorizontally()), companion.getCenterVertically(), composer, 48);
                            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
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
                            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                            IconKt.m1372Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, composer, 48, 12);
                            CommunalHubKt.ToolbarButtonText(composer, 0, StringResources_androidKt.stringResource(R.string.cancel, composer, 0));
                            composer.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    default:
                        int iIntValue2 = num.intValue();
                        if (composer.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1962818462, iIntValue2, -1, "com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$-1962818462.<anonymous> (CommunalHub.kt:1865)");
                            }
                            IconKt.m1372Iconww6aTOc(EditKt.getEdit(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.edit_widget, composer, 0), PaddingKt.m464padding3ABfNKs(Modifier.Companion, DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(12)), 0L, composer, 0, 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                }
            }
        });
    }

    /* renamed from: getLambda$-1201601488$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function3 m5609x1d659ddc() {
        return f50lambda$1201601488;
    }

    /* renamed from: getLambda$-1263281864$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function3 m5610x5a5e4292() {
        return f51lambda$1263281864;
    }

    /* renamed from: getLambda$-1548944782$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function3 m5611x6a51f33b() {
        return f52lambda$1548944782;
    }

    /* renamed from: getLambda$-1696780144$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function3 m5612xbbd62597() {
        return f53lambda$1696780144;
    }

    /* renamed from: getLambda$-1707479242$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function3 m5613x14d35014() {
        return f54lambda$1707479242;
    }

    /* renamed from: getLambda$-1769929298$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function3 m5614x1c5b96c1() {
        return f55lambda$1769929298;
    }

    /* renamed from: getLambda$-1962818462$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function2 m5615x84a35086() {
        return f56lambda$1962818462;
    }

    public final Function2 getLambda$1023936589$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return lambda$1023936589;
    }

    public final Function3 getLambda$878073318$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return lambda$878073318;
    }
}
