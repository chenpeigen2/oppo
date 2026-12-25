package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BasicTextContextMenuProviderKt {
    public static final void ProvideBasicTextContextMenu(Modifier modifier, ProvidableCompositionLocal<TextContextMenuProvider> providableCompositionLocal, Function5 function5, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-714464401);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(providableCompositionLocal) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function5) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-714464401, i2, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:80)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.neverEqualPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            BasicTextContextMenuProvider basicTextContextMenuProvider = basicTextContextMenuProvider(function5, composerStartRestartGroup, (i2 >> 6) & 14);
            ProvidedValue providedValueProvides = providableCompositionLocal.provides(basicTextContextMenuProvider);
            BasicTextContextMenuProviderKt$$ExternalSyntheticLambda4 basicTextContextMenuProviderKt$$ExternalSyntheticLambda4 = new BasicTextContextMenuProviderKt$$ExternalSyntheticLambda4();
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda4.f$0 = modifier;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda4.f$1 = (MutableState) objRememberedValue;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda4.f$2 = function2;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda4.f$3 = basicTextContextMenuProvider;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(274270255, true, basicTextContextMenuProviderKt$$ExternalSyntheticLambda4, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BasicTextContextMenuProviderKt$$ExternalSyntheticLambda5 basicTextContextMenuProviderKt$$ExternalSyntheticLambda5 = new BasicTextContextMenuProviderKt$$ExternalSyntheticLambda5();
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda5.f$0 = modifier;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda5.f$1 = providableCompositionLocal;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda5.f$2 = function5;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda5.f$3 = function2;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda5.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(basicTextContextMenuProviderKt$$ExternalSyntheticLambda5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider basicTextContextMenuProvider(kotlin.jvm.functions.Function5 r4, androidx.compose.runtime.Composer r5, int r6) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "androidx.compose.foundation.text.contextmenu.provider.basicTextContextMenuProvider (BasicTextContextMenuProvider.kt:106)"
            r2 = 100861460(0x6030614, float:2.4642827E-35)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r6, r0, r1)
        Lf:
            r0 = r6 & 14
            r0 = r0 ^ 6
            r1 = 1
            r2 = 0
            r3 = 4
            if (r0 <= r3) goto L1e
            boolean r0 = r5.changed(r4)
            if (r0 != 0) goto L22
        L1e:
            r6 = r6 & 6
            if (r6 != r3) goto L24
        L22:
            r6 = r1
            goto L25
        L24:
            r6 = r2
        L25:
            java.lang.Object r0 = r5.rememberedValue()
            if (r6 != 0) goto L33
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto L3b
        L33:
            androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider r0 = new androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider
            r0.<init>(r4)
            r5.updateRememberedValue(r0)
        L3b:
            androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider r0 = (androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider) r0
            boolean r4 = r5.changed(r0)
            java.lang.Object r6 = r5.rememberedValue()
            if (r4 != 0) goto L4f
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r6 != r4) goto L5c
        L4f:
            androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt$$ExternalSyntheticLambda0 r6 = new androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt$$ExternalSyntheticLambda0
            r6.<init>(r1)
            r6.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r6)
        L5c:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.runtime.EffectsKt.DisposableEffect(r0, r6, r5, r2)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L6a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt.basicTextContextMenuProvider(kotlin.jvm.functions.Function5, androidx.compose.runtime.Composer, int):androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider");
    }

    public static final void ProvideBasicTextContextMenu(ProvidableCompositionLocal<TextContextMenuProvider> providableCompositionLocal, Function5 function5, Function2 function2, Composer composer, int i) {
        int i2;
        ProvidableCompositionLocal<TextContextMenuProvider> providableCompositionLocal2;
        Function5 function52;
        Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(2072681886);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(providableCompositionLocal) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function5) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2072681886, i2, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:64)");
            }
            int i3 = i2 << 3;
            providableCompositionLocal2 = providableCompositionLocal;
            function52 = function5;
            function22 = function2;
            ProvideBasicTextContextMenu(Modifier.Companion, providableCompositionLocal2, function52, function22, composerStartRestartGroup, (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6 | (i3 & 896) | (i3 & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            providableCompositionLocal2 = providableCompositionLocal;
            function52 = function5;
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BasicTextContextMenuProviderKt$$ExternalSyntheticLambda2 basicTextContextMenuProviderKt$$ExternalSyntheticLambda2 = new BasicTextContextMenuProviderKt$$ExternalSyntheticLambda2();
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda2.f$0 = providableCompositionLocal2;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda2.f$1 = function52;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda2.f$2 = function22;
            basicTextContextMenuProviderKt$$ExternalSyntheticLambda2.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(basicTextContextMenuProviderKt$$ExternalSyntheticLambda2);
        }
    }
}
