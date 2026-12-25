package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AndroidCursorHandle_androidKt {
    public static final float CursorHandleHeight;
    public static final float CursorHandleWidth;

    static {
        float fM4514constructorimpl = Dp.m4514constructorimpl(25.0f);
        CursorHandleHeight = fM4514constructorimpl;
        CursorHandleWidth = Dp.m4514constructorimpl(Dp.m4514constructorimpl(fM4514constructorimpl * 2.0f) / 2.4142137f);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* renamed from: CursorHandle-USBMPiE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m673CursorHandleUSBMPiE(androidx.compose.foundation.text.selection.OffsetProvider r7, androidx.compose.ui.Modifier r8, long r9, androidx.compose.runtime.Composer r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.AndroidCursorHandle_androidKt.m673CursorHandleUSBMPiE(androidx.compose.foundation.text.selection.OffsetProvider, androidx.compose.ui.Modifier, long, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void DefaultCursorHandle(Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(694251107, i3, -1, "androidx.compose.foundation.text.DefaultCursorHandle (AndroidCursorHandle.android.kt:82)");
            }
            Modifier modifierM506sizeVpY3zN4 = SizeKt.m506sizeVpY3zN4(modifier, CursorHandleWidth, CursorHandleHeight);
            long jM1023getHandleColor0d7_KjU = ((TextSelectionColors) composerStartRestartGroup.consume(TextSelectionColorsKt.getLocalTextSelectionColors())).m1023getHandleColor0d7_KjU();
            AndroidCursorHandle_androidKt$$ExternalSyntheticLambda4 androidCursorHandle_androidKt$$ExternalSyntheticLambda4 = new AndroidCursorHandle_androidKt$$ExternalSyntheticLambda4();
            androidCursorHandle_androidKt$$ExternalSyntheticLambda4.f$0 = jM1023getHandleColor0d7_KjU;
            VarHandle.storeStoreFence();
            SpacerKt.Spacer(DrawModifierKt.drawWithCache(modifierM506sizeVpY3zN4, androidCursorHandle_androidKt$$ExternalSyntheticLambda4), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AndroidCursorHandle_androidKt$$ExternalSyntheticLambda3 androidCursorHandle_androidKt$$ExternalSyntheticLambda3 = new AndroidCursorHandle_androidKt$$ExternalSyntheticLambda3();
            androidCursorHandle_androidKt$$ExternalSyntheticLambda3.f$0 = modifier;
            androidCursorHandle_androidKt$$ExternalSyntheticLambda3.f$2 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(androidCursorHandle_androidKt$$ExternalSyntheticLambda3);
        }
    }

    public static final float getCursorHandleHeight() {
        return CursorHandleHeight;
    }

    public static final float getCursorHandleWidth() {
        return CursorHandleWidth;
    }
}
