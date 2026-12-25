package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.common.ui.icons.EditKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ComposableSingletons$EditModeButtonKt {
    public static final ComposableSingletons$EditModeButtonKt INSTANCE = new ComposableSingletons$EditModeButtonKt();

    /* renamed from: lambda$-2080145666, reason: not valid java name */
    private static Function2 f100lambda$2080145666;
    private static Function2 lambda$2035914546;

    static {
        final int i = 0;
        f100lambda$2080145666 = ComposableLambdaKt.composableLambdaInstance(-2080145666, false, new Function2() { // from class: com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2080145666, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt.lambda$-2080145666.<anonymous> (EditModeButton.kt:138)");
                            }
                            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.qs_edit_mode_tooltip, composer, 0), PaddingKt.m465paddingVpY3zN4(Modifier.Companion, Dp.m4514constructorimpl(8.0f), Dp.m4514constructorimpl(12.0f)), 0L, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, 0, false, 2, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 0).getLabelLarge(), composer, 48, 24576, 113660);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2035914546, iIntValue2, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt.lambda$2035914546.<anonymous> (EditModeButton.kt:158)");
                            }
                            IconKt.m1372Iconww6aTOc(EditKt.getEdit(), StringResources_androidKt.stringResource(R.string.accessibility_quick_settings_edit, composer2, 0), (Modifier) null, 0L, composer2, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i2 = 1;
        lambda$2035914546 = ComposableLambdaKt.composableLambdaInstance(2035914546, false, new Function2() { // from class: com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2080145666, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt.lambda$-2080145666.<anonymous> (EditModeButton.kt:138)");
                            }
                            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.qs_edit_mode_tooltip, composer, 0), PaddingKt.m465paddingVpY3zN4(Modifier.Companion, Dp.m4514constructorimpl(8.0f), Dp.m4514constructorimpl(12.0f)), 0L, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, 0, false, 2, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 0).getLabelLarge(), composer, 48, 24576, 113660);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2035914546, iIntValue2, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt.lambda$2035914546.<anonymous> (EditModeButton.kt:158)");
                            }
                            IconKt.m1372Iconww6aTOc(EditKt.getEdit(), StringResources_androidKt.stringResource(R.string.accessibility_quick_settings_edit, composer2, 0), (Modifier) null, 0L, composer2, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* renamed from: getLambda$-2080145666$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function2 m6483xd77f8b01() {
        return f100lambda$2080145666;
    }

    public final Function2 getLambda$2035914546$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return lambda$2035914546;
    }
}
