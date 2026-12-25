package com.android.systemui.common.ui.compose.windowinsets;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.internal.policy.ScreenDecorationsUtils;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ScreenDecorProviderKt {
    private static final ProvidableCompositionLocal<Function0> LocalDisplayCutout = CompositionLocalKt.staticCompositionLocalOf(new ScreenDecorProviderKt$$ExternalSyntheticLambda4(0));
    private static final ProvidableCompositionLocal<Dp> LocalScreenCornerRadius = CompositionLocalKt.staticCompositionLocalOf(new ScreenDecorProviderKt$$ExternalSyntheticLambda4(1));

    public static final void ScreenDecorProvider(Function0 function0, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(530830393);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(530830393, i2, -1, "com.android.systemui.common.ui.compose.windowinsets.ScreenDecorProvider (ScreenDecorProvider.kt:54)");
            }
            ProvidedValue[] providedValueArr = {LocalScreenCornerRadius.provides(Dp.m4512boximpl(rememberScreenCornerRadius(composerStartRestartGroup, 0))), LocalDisplayCutout.provides(rememberDisplayCutout(function0, composerStartRestartGroup, i2 & 14))};
            ScreenDecorProviderKt$$ExternalSyntheticLambda2 screenDecorProviderKt$$ExternalSyntheticLambda2 = new ScreenDecorProviderKt$$ExternalSyntheticLambda2();
            screenDecorProviderKt$$ExternalSyntheticLambda2.f$0 = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(2057262969, true, screenDecorProviderKt$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScreenDecorProviderKt$$ExternalSyntheticLambda3 screenDecorProviderKt$$ExternalSyntheticLambda3 = new ScreenDecorProviderKt$$ExternalSyntheticLambda3();
            screenDecorProviderKt$$ExternalSyntheticLambda3.f$0 = function0;
            screenDecorProviderKt$$ExternalSyntheticLambda3.f$1 = function2;
            screenDecorProviderKt$$ExternalSyntheticLambda3.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(screenDecorProviderKt$$ExternalSyntheticLambda3);
        }
    }

    public static final ProvidableCompositionLocal<Function0> getLocalDisplayCutout() {
        return LocalDisplayCutout;
    }

    public static final ProvidableCompositionLocal<Dp> getLocalScreenCornerRadius() {
        return LocalScreenCornerRadius;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.jvm.functions.Function0 rememberDisplayCutout(kotlin.jvm.functions.Function0 r3, androidx.compose.runtime.Composer r4, int r5) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "com.android.systemui.common.ui.compose.windowinsets.rememberDisplayCutout (ScreenDecorProvider.kt:72)"
            r2 = -1030987863(0xffffffffc28c5fa9, float:-70.18684)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r5, r0, r1)
        Lf:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            java.lang.Object r0 = r4.consume(r0)
            android.content.Context r0 = (android.content.Context) r0
            r1 = r5 & 14
            r1 = r1 ^ 6
            r2 = 4
            if (r1 <= r2) goto L26
            boolean r1 = r4.changed(r3)
            if (r1 != 0) goto L2a
        L26:
            r5 = r5 & 6
            if (r5 != r2) goto L2c
        L2a:
            r5 = 1
            goto L2d
        L2c:
            r5 = 0
        L2d:
            boolean r1 = r4.changed(r0)
            r5 = r5 | r1
            java.lang.Object r1 = r4.rememberedValue()
            if (r5 != 0) goto L40
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r1 != r5) goto L5d
        L40:
            com.android.systemui.common.ui.compose.windowinsets.ScreenDecorProviderKt$$ExternalSyntheticLambda0 r5 = new com.android.systemui.common.ui.compose.windowinsets.ScreenDecorProviderKt$$ExternalSyntheticLambda0
            r5.<init>()
            r5.f$0 = r3
            r5.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.compose.runtime.State r3 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r5)
            com.android.systemui.common.ui.compose.windowinsets.ScreenDecorProviderKt$$ExternalSyntheticLambda1 r1 = new com.android.systemui.common.ui.compose.windowinsets.ScreenDecorProviderKt$$ExternalSyntheticLambda1
            r1.<init>()
            r1.f$0 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r1)
        L5d:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L68
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L68:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.ui.compose.windowinsets.ScreenDecorProviderKt.rememberDisplayCutout(kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):kotlin.jvm.functions.Function0");
    }

    public static final float rememberScreenCornerRadius(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(296445010, i, -1, "com.android.systemui.common.ui.compose.windowinsets.rememberScreenCornerRadius (ScreenDecorProvider.kt:64)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        boolean zChanged = composer.changed(context.getDisplay().getUniqueId());
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = Float.valueOf(ScreenDecorationsUtils.getWindowCornerRadius(context));
            composer.updateRememberedValue(objRememberedValue);
        }
        float fMo235toDpu2uoSUM = ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo235toDpu2uoSUM(((Number) objRememberedValue).floatValue());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fMo235toDpu2uoSUM;
    }
}
