package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class LocalStatusIconContextKt {
    private static final ProvidableCompositionLocal<StatusIconContext> LocalStatusIconContext = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new LocalStatusIconContextKt$$ExternalSyntheticLambda1());

    public static final void WithStatusIconContext(TintedIconManager.Factory factory, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1109413055);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(factory) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1109413055, i2, -1, "com.android.systemui.shade.ui.composable.WithStatusIconContext (LocalStatusIconContext.kt:71)");
            }
            CompositionLocalKt.CompositionLocalProvider(LocalStatusIconContext.provides(rememberStatusIconContext(factory, composerStartRestartGroup, i2 & 14)), function2, composerStartRestartGroup, (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LocalStatusIconContextKt$$ExternalSyntheticLambda0 localStatusIconContextKt$$ExternalSyntheticLambda0 = new LocalStatusIconContextKt$$ExternalSyntheticLambda0();
            localStatusIconContextKt$$ExternalSyntheticLambda0.f$0 = factory;
            localStatusIconContextKt$$ExternalSyntheticLambda0.f$1 = function2;
            localStatusIconContextKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(localStatusIconContextKt$$ExternalSyntheticLambda0);
        }
    }

    public static final ProvidableCompositionLocal<StatusIconContext> getLocalStatusIconContext() {
        return LocalStatusIconContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.systemui.shade.ui.composable.StatusIconContext rememberStatusIconContext(com.android.systemui.statusbar.phone.ui.TintedIconManager.Factory r3, androidx.compose.runtime.Composer r4, int r5) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "com.android.systemui.shade.ui.composable.rememberStatusIconContext (LocalStatusIconContext.kt:87)"
            r2 = 499548139(0x1dc67feb, float:5.2542428E-21)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r5, r0, r1)
        Lf:
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            java.lang.Object r5 = r4.consume(r5)
            android.content.Context r5 = (android.content.Context) r5
            boolean r0 = r4.changed(r5)
            boolean r1 = r4.changed(r3)
            r0 = r0 | r1
            java.lang.Object r1 = r4.rememberedValue()
            if (r0 != 0) goto L30
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L54
        L30:
            com.android.systemui.shade.ui.composable.LocalStatusIconContextKt$rememberStatusIconContext$1$1 r1 = new com.android.systemui.shade.ui.composable.LocalStatusIconContextKt$rememberStatusIconContext$1$1
            r1.<init>()
            r1.$context = r5
            r1.$tintedIconManagerFactory = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r1.iconContainerByContentKey = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r1.iconManagerByContentKey = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r1.movableContentByIconManager = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r1)
        L54:
            com.android.systemui.shade.ui.composable.LocalStatusIconContextKt$rememberStatusIconContext$1$1 r1 = (com.android.systemui.shade.ui.composable.LocalStatusIconContextKt$rememberStatusIconContext$1$1) r1
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L5f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.LocalStatusIconContextKt.rememberStatusIconContext(com.android.systemui.statusbar.phone.ui.TintedIconManager$Factory, androidx.compose.runtime.Composer, int):com.android.systemui.shade.ui.composable.StatusIconContext");
    }
}
