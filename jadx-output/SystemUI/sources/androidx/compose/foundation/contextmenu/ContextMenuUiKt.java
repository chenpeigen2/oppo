package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.compose.ui.window.PopupProperties;
import com.android.wm.shell.transition.Transitions;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ContextMenuUiKt {
    private static final ContextMenuColors DefaultContextMenuColors;
    private static final PopupProperties DefaultPopupProperties = new PopupProperties(true, 30);

    static {
        Color.Companion companion = Color.Companion;
        long jM3029getWhite0d7_KjU = companion.m3029getWhite0d7_KjU();
        long jM3018getBlack0d7_KjU = companion.m3018getBlack0d7_KjU();
        long jM3018getBlack0d7_KjU2 = companion.m3018getBlack0d7_KjU();
        long jM3018getBlack0d7_KjU3 = companion.m3018getBlack0d7_KjU();
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jM3018getBlack0d7_KjU3), Color.m3001getGreenimpl(jM3018getBlack0d7_KjU3), Color.m2999getBlueimpl(jM3018getBlack0d7_KjU3), 0.38f, Color.m3000getColorSpaceimpl(jM3018getBlack0d7_KjU3));
        long jM3018getBlack0d7_KjU4 = companion.m3018getBlack0d7_KjU();
        DefaultContextMenuColors = new ContextMenuColors(jM3029getWhite0d7_KjU, jM3018getBlack0d7_KjU, jM3018getBlack0d7_KjU2, jColor, ColorKt.Color(Color.m3002getRedimpl(jM3018getBlack0d7_KjU4), Color.m3001getGreenimpl(jM3018getBlack0d7_KjU4), Color.m2999getBlueimpl(jM3018getBlack0d7_KjU4), 0.38f, Color.m3000getColorSpaceimpl(jM3018getBlack0d7_KjU4)));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ContextMenuColumn(androidx.compose.foundation.contextmenu.ContextMenuColors r21, androidx.compose.ui.Modifier r22, kotlin.jvm.functions.Function3 r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.contextmenu.ContextMenuUiKt.ContextMenuColumn(androidx.compose.foundation.contextmenu.ContextMenuColors, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void ContextMenuColumnBuilder(Modifier modifier, ContextMenuColors contextMenuColors, Function1 function1, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-625529233);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(contextMenuColors) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i6 = 1;
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (i5 != 0) {
                contextMenuColors = DefaultContextMenuColors;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-625529233, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder (ContextMenuUi.kt:132)");
            }
            ContextMenuUiKt$$ExternalSyntheticLambda1 contextMenuUiKt$$ExternalSyntheticLambda1 = new ContextMenuUiKt$$ExternalSyntheticLambda1();
            contextMenuUiKt$$ExternalSyntheticLambda1.f$0 = function1;
            contextMenuUiKt$$ExternalSyntheticLambda1.f$1 = contextMenuColors;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-250345048, true, contextMenuUiKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54);
            int i7 = ((i3 >> 3) & 14) | 384 | ((i3 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            Modifier modifier2 = modifier;
            ContextMenuColors contextMenuColors2 = contextMenuColors;
            ContextMenuColumn(contextMenuColors2, modifier2, composableLambdaRememberComposableLambda, composerStartRestartGroup, i7, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            contextMenuColors = contextMenuColors2;
            modifier = modifier2;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContextMenuUiKt$$ExternalSyntheticLambda0 contextMenuUiKt$$ExternalSyntheticLambda0 = new ContextMenuUiKt$$ExternalSyntheticLambda0(i6);
            contextMenuUiKt$$ExternalSyntheticLambda0.f$1 = modifier;
            contextMenuUiKt$$ExternalSyntheticLambda0.f$0 = contextMenuColors;
            contextMenuUiKt$$ExternalSyntheticLambda0.f$2 = function1;
            contextMenuUiKt$$ExternalSyntheticLambda0.f$3 = i;
            contextMenuUiKt$$ExternalSyntheticLambda0.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contextMenuUiKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ContextMenuItem(java.lang.String r24, boolean r25, androidx.compose.foundation.contextmenu.ContextMenuColors r26, androidx.compose.ui.Modifier r27, kotlin.jvm.functions.Function3 r28, kotlin.jvm.functions.Function0 r29, androidx.compose.runtime.Composer r30, int r31, int r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.contextmenu.ContextMenuUiKt.ContextMenuItem(java.lang.String, boolean, androidx.compose.foundation.contextmenu.ContextMenuColors, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void ContextMenuPopup(PopupPositionProvider popupPositionProvider, Function0 function0, Modifier modifier, ContextMenuColors contextMenuColors, Function1 function1, Composer composer, int i, int i2) {
        int i3;
        PopupPositionProvider popupPositionProvider2;
        Function0 function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(-305401220);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(popupPositionProvider) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(contextMenuColors) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-305401220, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.kt:117)");
            }
            PopupProperties popupProperties = DefaultPopupProperties;
            ContextMenuUiKt$$ExternalSyntheticLambda6 contextMenuUiKt$$ExternalSyntheticLambda6 = new ContextMenuUiKt$$ExternalSyntheticLambda6();
            contextMenuUiKt$$ExternalSyntheticLambda6.f$0 = modifier;
            contextMenuUiKt$$ExternalSyntheticLambda6.f$1 = contextMenuColors;
            contextMenuUiKt$$ExternalSyntheticLambda6.f$2 = function1;
            VarHandle.storeStoreFence();
            popupPositionProvider2 = popupPositionProvider;
            function02 = function0;
            AndroidPopup_androidKt.Popup(popupPositionProvider2, function02, popupProperties, ComposableLambdaKt.rememberComposableLambda(-1271367778, true, contextMenuUiKt$$ExternalSyntheticLambda6, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 14) | 3456 | (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            popupPositionProvider2 = popupPositionProvider;
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContextMenuUiKt$$ExternalSyntheticLambda7 contextMenuUiKt$$ExternalSyntheticLambda7 = new ContextMenuUiKt$$ExternalSyntheticLambda7();
            contextMenuUiKt$$ExternalSyntheticLambda7.f$0 = popupPositionProvider2;
            contextMenuUiKt$$ExternalSyntheticLambda7.f$1 = function02;
            contextMenuUiKt$$ExternalSyntheticLambda7.f$2 = modifier;
            contextMenuUiKt$$ExternalSyntheticLambda7.f$3 = contextMenuColors;
            contextMenuUiKt$$ExternalSyntheticLambda7.f$4 = function1;
            contextMenuUiKt$$ExternalSyntheticLambda7.f$5 = i;
            contextMenuUiKt$$ExternalSyntheticLambda7.f$6 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contextMenuUiKt$$ExternalSyntheticLambda7);
        }
    }

    public static final ContextMenuColors getDefaultContextMenuColors() {
        return DefaultContextMenuColors;
    }

    public static final void ContextMenuPopup(PopupPositionProvider popupPositionProvider, Function0 function0, Modifier modifier, Function1 function1, Composer composer, int i, int i2) {
        int i3;
        PopupPositionProvider popupPositionProvider2;
        Function0 function02;
        Function1 function12;
        Composer composerStartRestartGroup = composer.startRestartGroup(307841774);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(popupPositionProvider) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(307841774, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.kt:99)");
            }
            popupPositionProvider2 = popupPositionProvider;
            function02 = function0;
            function12 = function1;
            ContextMenuPopup(popupPositionProvider2, function02, modifier2, ContextMenuUi_androidKt.computeContextMenuColors(composerStartRestartGroup, 0), function12, composerStartRestartGroup, (i3 & Transitions.TRANSIT_END_RECENTS_TRANSITION) | ((i3 << 3) & 57344), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        } else {
            popupPositionProvider2 = popupPositionProvider;
            function02 = function0;
            function12 = function1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContextMenuUiKt$$ExternalSyntheticLambda3 contextMenuUiKt$$ExternalSyntheticLambda3 = new ContextMenuUiKt$$ExternalSyntheticLambda3();
            contextMenuUiKt$$ExternalSyntheticLambda3.f$0 = popupPositionProvider2;
            contextMenuUiKt$$ExternalSyntheticLambda3.f$1 = function02;
            contextMenuUiKt$$ExternalSyntheticLambda3.f$2 = modifier;
            contextMenuUiKt$$ExternalSyntheticLambda3.f$3 = function12;
            contextMenuUiKt$$ExternalSyntheticLambda3.f$4 = i;
            contextMenuUiKt$$ExternalSyntheticLambda3.f$5 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contextMenuUiKt$$ExternalSyntheticLambda3);
        }
    }
}
