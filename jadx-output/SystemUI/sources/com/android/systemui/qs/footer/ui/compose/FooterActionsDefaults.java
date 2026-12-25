package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;
import com.android.compose.theme.ColorKt;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FooterActionsDefaults {
    public static final FooterActionsDefaults INSTANCE = new FooterActionsDefaults();
    public static final float FooterButtonHeight = Dp.m4514constructorimpl(40.0f);

    public final ButtonColors activeButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1409368590, i, -1, "com.android.systemui.qs.footer.ui.compose.FooterActionsDefaults.activeButtonColors (FooterActions.kt:681)");
        }
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ButtonColors buttonColors = new ButtonColors(materialTheme.getColorScheme(composer, 0).m1164getOnPrimary0d7_KjU(), materialTheme.getColorScheme(composer, 0).m1180getPrimary0d7_KjU());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColors;
    }

    public final TextButtonColors blurTextButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(492029833, i, -1, "com.android.systemui.qs.footer.ui.compose.FooterActionsDefaults.blurTextButtonColors (FooterActions.kt:705)");
        }
        TextButtonColors textButtonColors = new TextButtonColors(MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5006getSurfaceEffect10d7_KjU(), null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textButtonColors;
    }

    /* renamed from: getFooterButtonHeight-D9Ej5fM, reason: not valid java name */
    public final float m6426getFooterButtonHeightD9Ej5fM() {
        return FooterButtonHeight;
    }

    public final ButtonColors inactiveButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-679242829, i, -1, "com.android.systemui.qs.footer.ui.compose.FooterActionsDefaults.inactiveButtonColors (FooterActions.kt:689)");
        }
        ButtonColors buttonColors = new ButtonColors(MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5006getSurfaceEffect10d7_KjU());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColors;
    }

    public final TextButtonColors numberButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1268522658, i, -1, "com.android.systemui.qs.footer.ui.compose.FooterActionsDefaults.numberButtonColors (FooterActions.kt:723)");
        }
        TextButtonColors textButtonColors = new TextButtonColors(ColorKt.colorAttr(R.attr.onShadeInactiveVariant, composer, 0), ColorKt.colorAttr(R.attr.shadeInactive, composer, 0), null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textButtonColors;
    }

    public final TextButtonColors textButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1579040830, i, -1, "com.android.systemui.qs.footer.ui.compose.FooterActionsDefaults.textButtonColors (FooterActions.kt:714)");
        }
        TextButtonColors textButtonColors = new TextButtonColors(ColorKt.colorAttr(R.attr.onShadeInactiveVariant, composer, 0), ColorKt.colorAttr(R.attr.underSurface, composer, 0), BorderStrokeKt.m156BorderStrokecXLIe8U(Dp.m4514constructorimpl(1.0f), ColorKt.colorAttr(R.attr.shadeInactive, composer, 0)));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textButtonColors;
    }

    public final ButtonColors userSwitcherButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1050253100, i, -1, "com.android.systemui.qs.footer.ui.compose.FooterActionsDefaults.userSwitcherButtonColors (FooterActions.kt:697)");
        }
        ButtonColors buttonColors = new ButtonColors(Color.Companion.m3028getUnspecified0d7_KjU(), ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5006getSurfaceEffect10d7_KjU());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColors;
    }
}
