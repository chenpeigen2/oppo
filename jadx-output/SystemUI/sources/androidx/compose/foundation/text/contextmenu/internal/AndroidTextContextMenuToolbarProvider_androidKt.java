package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProviderKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AndroidTextContextMenuToolbarProvider_androidKt {
    public static final void ProvidePlatformTextContextMenuToolbar(Modifier modifier, Function1 function1, Function2 function2, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(771959668);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(771959668, i3, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:84)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.neverEqualPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue2;
            if (objRememberedValue2 == companion.getEmpty()) {
                AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda3 androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda3 = new AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda3();
                androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda3.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda3);
                obj = androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda3;
            }
            ProvidedValue providedValueProvides = TextContextMenuProviderKt.getLocalTextContextMenuToolbarProvider().provides(platformTextContextMenuToolbarProvider((Function0) obj, function1, composerStartRestartGroup, (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6, 0));
            AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda4 androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda4 = new AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda4();
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda4.f$0 = modifier;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda4.f$1 = mutableState;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda4.f$2 = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-291176396, true, androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda4, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda5 androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda5 = new AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda5();
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda5.f$0 = modifier;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda5.f$1 = function1;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda5.f$2 = function2;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda5.f$3 = i;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda5.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider platformTextContextMenuToolbarProvider(kotlin.jvm.functions.Function0 r2, kotlin.jvm.functions.Function1 r3, androidx.compose.runtime.Composer r4, int r5, int r6) {
        /*
            r6 = r6 & 2
            if (r6 == 0) goto L5
            r3 = 0
        L5:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L14
            r6 = -1
            java.lang.String r0 = "androidx.compose.foundation.text.contextmenu.internal.platformTextContextMenuToolbarProvider (AndroidTextContextMenuToolbarProvider.android.kt:111)"
            r1 = 549805508(0x20c55dc4, float:3.3435147E-19)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r6, r0)
        L14:
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            java.lang.Object r5 = r4.consume(r5)
            android.view.View r5 = (android.view.View) r5
            boolean r6 = r4.changed(r5)
            java.lang.Object r0 = r4.rememberedValue()
            if (r6 != 0) goto L30
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto L38
        L30:
            androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider r0 = new androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider
            r0.<init>(r5, r3, r2)
            r4.updateRememberedValue(r0)
        L38:
            androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider r0 = (androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider) r0
            boolean r2 = r4.changedInstance(r0)
            java.lang.Object r3 = r4.rememberedValue()
            if (r2 != 0) goto L4c
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L5a
        L4c:
            androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0
            r2 = 1
            r3.<init>(r2)
            r3.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r3)
        L5a:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r2 = 0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r0, r3, r4, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L69
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L69:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt.platformTextContextMenuToolbarProvider(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider");
    }

    public static final void ProvidePlatformTextContextMenuToolbar(Modifier modifier, Function2 function2, Composer composer, int i, int i2) {
        int i3;
        Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(2064964257);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2064964257, i3, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:67)");
            }
            int i5 = (i3 & 14) | 48 | ((i3 << 3) & 896);
            Modifier modifier2 = modifier;
            function22 = function2;
            ProvidePlatformTextContextMenuToolbar(modifier2, null, function22, composerStartRestartGroup, i5, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        } else {
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1 androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1 = new AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1();
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1.f$0 = modifier;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1.f$1 = function22;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1.f$2 = i;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1.f$3 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1);
        }
    }
}
