package androidx.compose.foundation;

import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CanvasKt {
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Canvas(androidx.compose.ui.Modifier r7, java.lang.String r8, kotlin.jvm.functions.Function1 r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            r0 = -1162737955(0xffffffffbab206dd, float:-0.0013582368)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            r1 = r11 & 6
            if (r1 != 0) goto L16
            boolean r1 = r10.changed(r7)
            if (r1 == 0) goto L13
            r1 = 4
            goto L14
        L13:
            r1 = 2
        L14:
            r1 = r1 | r11
            goto L17
        L16:
            r1 = r11
        L17:
            r2 = r11 & 48
            r3 = 32
            if (r2 != 0) goto L28
            boolean r2 = r10.changed(r8)
            if (r2 == 0) goto L25
            r2 = r3
            goto L27
        L25:
            r2 = 16
        L27:
            r1 = r1 | r2
        L28:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L38
            boolean r2 = r10.changedInstance(r9)
            if (r2 == 0) goto L35
            r2 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r2 = 128(0x80, float:1.8E-43)
        L37:
            r1 = r1 | r2
        L38:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            r5 = 0
            r6 = 1
            if (r2 == r4) goto L42
            r2 = r6
            goto L43
        L42:
            r2 = r5
        L43:
            r4 = r1 & 1
            boolean r2 = r10.shouldExecute(r2, r4)
            if (r2 == 0) goto L8f
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L57
            r2 = -1
            java.lang.String r4 = "androidx.compose.foundation.Canvas (Canvas.kt:62)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r4)
        L57:
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.DrawModifierKt.drawBehind(r7, r9)
            r1 = r1 & 112(0x70, float:1.57E-43)
            if (r1 != r3) goto L60
            goto L61
        L60:
            r6 = r5
        L61:
            java.lang.Object r1 = r10.rememberedValue()
            if (r6 != 0) goto L6f
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L7c
        L6f:
            androidx.compose.foundation.CanvasKt$$ExternalSyntheticLambda1 r1 = new androidx.compose.foundation.CanvasKt$$ExternalSyntheticLambda1
            r1.<init>()
            r1.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r1)
        L7c:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r0, r5, r1)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r10, r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L92
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L92
        L8f:
            r10.skipToGroupEnd()
        L92:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto Lab
            androidx.compose.foundation.CanvasKt$$ExternalSyntheticLambda2 r0 = new androidx.compose.foundation.CanvasKt$$ExternalSyntheticLambda2
            r0.<init>()
            r0.f$0 = r7
            r0.f$1 = r8
            r0.f$2 = r9
            r0.f$3 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r0)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.CanvasKt.Canvas(androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    public static final void Canvas(Modifier modifier, Function1 function1, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-932836462);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-932836462, i2, -1, "androidx.compose.foundation.Canvas (Canvas.kt:41)");
            }
            SpacerKt.Spacer(DrawModifierKt.drawBehind(modifier, function1), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CanvasKt$$ExternalSyntheticLambda0 canvasKt$$ExternalSyntheticLambda0 = new CanvasKt$$ExternalSyntheticLambda0();
            canvasKt$$ExternalSyntheticLambda0.f$0 = modifier;
            canvasKt$$ExternalSyntheticLambda0.f$1 = function1;
            canvasKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(canvasKt$$ExternalSyntheticLambda0);
        }
    }
}
