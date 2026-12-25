package com.android.mechanics.debug;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.mechanics.MotionValueState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MotionValueDebuggerKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final ProvidableCompositionLocal<MotionValueDebugController> LocalMotionValueDebugController = CompositionLocalKt.staticCompositionLocalOf(new MotionValueDebuggerKt$$ExternalSyntheticLambda2());

    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DebugEffect(com.android.mechanics.MotionValueState r7, androidx.compose.runtime.Composer r8, int r9) {
        /*
            r0 = 589007802(0x231b8bba, float:8.432155E-18)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            r1 = r9 & 6
            r2 = 2
            r3 = 4
            if (r1 != 0) goto L18
            boolean r1 = r8.changed(r7)
            if (r1 == 0) goto L15
            r1 = r3
            goto L16
        L15:
            r1 = r2
        L16:
            r1 = r1 | r9
            goto L19
        L18:
            r1 = r9
        L19:
            r4 = r1 & 3
            r5 = 0
            r6 = 1
            if (r4 == r2) goto L21
            r2 = r6
            goto L22
        L21:
            r2 = r5
        L22:
            r4 = r1 & 1
            boolean r2 = r8.shouldExecute(r2, r4)
            if (r2 == 0) goto L8b
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L36
            r2 = -1
            java.lang.String r4 = "com.android.mechanics.debug.DebugEffect (MotionValueDebugger.kt:77)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r4)
        L36:
            androidx.compose.runtime.ProvidableCompositionLocal<com.android.mechanics.debug.MotionValueDebugController> r0 = com.android.mechanics.debug.MotionValueDebuggerKt.LocalMotionValueDebugController
            java.lang.Object r0 = r8.consume(r0)
            com.android.mechanics.debug.MotionValueDebugController r0 = (com.android.mechanics.debug.MotionValueDebugController) r0
            if (r0 == 0) goto L7a
            r2 = -2104792094(0xffffffff828b6be2, float:-2.0486136E-37)
            r8.startReplaceGroup(r2)
            boolean r2 = r8.changed(r0)
            r4 = r1 & 14
            if (r4 != r3) goto L4f
            r5 = r6
        L4f:
            r2 = r2 | r5
            java.lang.Object r3 = r8.rememberedValue()
            if (r2 != 0) goto L5e
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L6d
        L5e:
            com.android.mechanics.debug.MotionValueDebuggerKt$$ExternalSyntheticLambda0 r3 = new com.android.mechanics.debug.MotionValueDebuggerKt$$ExternalSyntheticLambda0
            r3.<init>()
            r3.f$0 = r0
            r3.f$1 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r3)
        L6d:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            int r1 = r1 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r0, r7, r3, r8, r1)
        L76:
            r8.endReplaceGroup()
            goto L81
        L7a:
            r0 = -2108128376(0xffffffff82588388, float:-1.5906921E-37)
            r8.startReplaceGroup(r0)
            goto L76
        L81:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L8e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L8e
        L8b:
            r8.skipToGroupEnd()
        L8e:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto La3
            com.android.mechanics.debug.MotionValueDebuggerKt$$ExternalSyntheticLambda1 r0 = new com.android.mechanics.debug.MotionValueDebuggerKt$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r7
            r0.f$1 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateScope(r0)
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.debug.MotionValueDebuggerKt.DebugEffect(com.android.mechanics.MotionValueState, androidx.compose.runtime.Composer, int):void");
    }

    public static final void MotionValueDebuggerProvider(boolean z, Function2 function2, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2117014908);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                z = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2117014908, i3, -1, "com.android.mechanics.debug.MotionValueDebuggerProvider (MotionValueDebugger.kt:65)");
            }
            boolean z2 = (i3 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = z ? new MotionValueDebugController() : null;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ProvidedValue providedValueProvides = LocalMotionValueDebugController.provides((MotionValueDebugController) objRememberedValue);
            MotionValueDebuggerKt$$ExternalSyntheticLambda3 motionValueDebuggerKt$$ExternalSyntheticLambda3 = new MotionValueDebuggerKt$$ExternalSyntheticLambda3();
            motionValueDebuggerKt$$ExternalSyntheticLambda3.f$0 = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-2048737852, true, motionValueDebuggerKt$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MotionValueDebuggerKt$$ExternalSyntheticLambda4 motionValueDebuggerKt$$ExternalSyntheticLambda4 = new MotionValueDebuggerKt$$ExternalSyntheticLambda4();
            motionValueDebuggerKt$$ExternalSyntheticLambda4.f$0 = z;
            motionValueDebuggerKt$$ExternalSyntheticLambda4.f$1 = function2;
            motionValueDebuggerKt$$ExternalSyntheticLambda4.f$2 = i;
            motionValueDebuggerKt$$ExternalSyntheticLambda4.f$3 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(motionValueDebuggerKt$$ExternalSyntheticLambda4);
        }
    }

    public static final Modifier debugMotionValue(Modifier modifier, MotionValueState motionValueState) {
        return modifier.then(new DebugMotionValueElement(motionValueState));
    }

    public static final ProvidableCompositionLocal<MotionValueDebugController> getLocalMotionValueDebugController() {
        return LocalMotionValueDebugController;
    }
}
