package androidx.compose.foundation.text;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequesterImpl;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BasicTextFieldKt {
    private static final TextFieldDecorator DefaultTextFieldDecorator = BasicTextFieldKt$DefaultTextFieldDecorator$1.INSTANCE;
    public static final long MinTouchTargetSizeForHandles = DpKt.m4523DpSizeYgX7TsA(Dp.m4514constructorimpl(40.0f), Dp.m4514constructorimpl(40.0f));

    public static Unit $r8$lambda$U8IU3SJiT6XBfKDptRir9AlF148(TextFieldDecorator textFieldDecorator, TextFieldLineLimits textFieldLineLimits, TextLayoutState textLayoutState, TextStyle textStyle, boolean z, boolean z2, TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, Brush brush, boolean z3, boolean z4, ScrollState scrollState, Orientation orientation, ToolbarRequesterImpl toolbarRequesterImpl, PlatformSelectionBehaviors platformSelectionBehaviors, boolean z5, Function2 function2, KeyboardOptions keyboardOptions, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-673241599, i, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous> (BasicTextField.kt:467)");
            }
            if (textFieldDecorator == null) {
                textFieldDecorator = DefaultTextFieldDecorator;
            }
            BasicTextFieldKt$$ExternalSyntheticLambda18 basicTextFieldKt$$ExternalSyntheticLambda18 = new BasicTextFieldKt$$ExternalSyntheticLambda18();
            basicTextFieldKt$$ExternalSyntheticLambda18.f$0 = textFieldLineLimits;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$1 = textLayoutState;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$2 = textStyle;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$3 = z;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$4 = z2;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$5 = transformedTextFieldState;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$6 = textFieldSelectionState;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$7 = brush;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$8 = z3;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$9 = z4;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$10 = scrollState;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$11 = orientation;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$12 = toolbarRequesterImpl;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$13 = platformSelectionBehaviors;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$14 = z5;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$15 = function2;
            basicTextFieldKt$$ExternalSyntheticLambda18.f$16 = keyboardOptions;
            VarHandle.storeStoreFence();
            textFieldDecorator.Decoration(ComposableLambdaKt.rememberComposableLambda(1969169726, true, basicTextFieldKt$$ExternalSyntheticLambda18, composer, 54), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:389:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BasicTextField(androidx.compose.foundation.text.input.TextFieldState r46, androidx.compose.ui.Modifier r47, boolean r48, boolean r49, androidx.compose.foundation.text.input.InputTransformation r50, androidx.compose.ui.text.TextStyle r51, androidx.compose.foundation.text.KeyboardOptions r52, androidx.compose.foundation.text.input.KeyboardActionHandler r53, androidx.compose.foundation.text.input.TextFieldLineLimits r54, kotlin.jvm.functions.Function2 r55, androidx.compose.foundation.interaction.MutableInteractionSource r56, androidx.compose.ui.graphics.Brush r57, androidx.compose.foundation.text.input.internal.CodepointTransformation r58, androidx.compose.foundation.text.input.OutputTransformation r59, androidx.compose.foundation.text.input.TextFieldDecorator r60, androidx.compose.foundation.ScrollState r61, boolean r62, androidx.compose.runtime.Composer r63, int r64, int r65, int r66) {
        /*
            Method dump skipped, instructions count: 2031
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(androidx.compose.foundation.text.input.TextFieldState, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.foundation.text.input.InputTransformation, androidx.compose.ui.text.TextStyle, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.input.KeyboardActionHandler, androidx.compose.foundation.text.input.TextFieldLineLimits, kotlin.jvm.functions.Function2, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Brush, androidx.compose.foundation.text.input.internal.CodepointTransformation, androidx.compose.foundation.text.input.OutputTransformation, androidx.compose.foundation.text.input.TextFieldDecorator, androidx.compose.foundation.ScrollState, boolean, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TextFieldCursorHandle(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            r0 = 1991581797(0x76b52065, float:1.8368413E33)
            androidx.compose.runtime.Composer r5 = r10.startRestartGroup(r0)
            r10 = r11 & 6
            r1 = 2
            if (r10 != 0) goto L17
            boolean r10 = r5.changedInstance(r9)
            if (r10 == 0) goto L14
            r10 = 4
            goto L15
        L14:
            r10 = r1
        L15:
            r10 = r10 | r11
            goto L18
        L17:
            r10 = r11
        L18:
            r2 = r10 & 3
            r3 = 0
            r8 = 1
            if (r2 == r1) goto L20
            r1 = r8
            goto L21
        L20:
            r1 = r3
        L21:
            r2 = r10 & 1
            boolean r1 = r5.shouldExecute(r1, r2)
            if (r1 == 0) goto Ld4
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L35
            r1 = -1
            java.lang.String r2 = "androidx.compose.foundation.text.TextFieldCursorHandle (BasicTextField.kt:564)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r1, r2)
        L35:
            boolean r10 = r5.changed(r9)
            java.lang.Object r0 = r5.rememberedValue()
            if (r10 != 0) goto L47
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r0 != r10) goto L58
        L47:
            androidx.compose.foundation.text.BasicTextFieldKt$$ExternalSyntheticLambda4 r10 = new androidx.compose.foundation.text.BasicTextFieldKt$$ExternalSyntheticLambda4
            r10.<init>(r8)
            r10.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r10)
            r5.updateRememberedValue(r0)
        L58:
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r10 = r0.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lc1
            r10 = 535437134(0x1fea1f4e, float:9.9154644E-20)
            r5.startReplaceGroup(r10)
            boolean r10 = r5.changedInstance(r9)
            java.lang.Object r0 = r5.rememberedValue()
            if (r10 != 0) goto L7e
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r0 != r10) goto L8b
        L7e:
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$1$1 r0 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$1$1
            r0.<init>(r3)
            r0.$selectionState = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r0)
        L8b:
            r1 = r0
            androidx.compose.foundation.text.selection.OffsetProvider r1 = (androidx.compose.foundation.text.selection.OffsetProvider) r1
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            boolean r0 = r5.changedInstance(r9)
            java.lang.Object r2 = r5.rememberedValue()
            if (r0 != 0) goto La2
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto Laf
        La2:
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$2$1 r2 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$2$1
            r2.<init>(r3)
            r2.$selectionState = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r2)
        Laf:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r2 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r2
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r10, r9, r2)
            r6 = 384(0x180, float:5.38E-43)
            r7 = 0
            long r3 = androidx.compose.foundation.text.BasicTextFieldKt.MinTouchTargetSizeForHandles
            androidx.compose.foundation.text.AndroidCursorHandle_androidKt.m673CursorHandleUSBMPiE(r1, r2, r3, r5, r6, r7)
            r5.endReplaceGroup()
            goto Lca
        Lc1:
            r10 = 535820573(0x1feff91d, float:1.0163256E-19)
            r5.startReplaceGroup(r10)
            r5.endReplaceGroup()
        Lca:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto Ld7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Ld7
        Ld4:
            r5.skipToGroupEnd()
        Ld7:
            androidx.compose.runtime.ScopeUpdateScope r10 = r5.endRestartGroup()
            if (r10 == 0) goto Lec
            androidx.compose.foundation.text.BasicTextFieldKt$$ExternalSyntheticLambda6 r0 = new androidx.compose.foundation.text.BasicTextFieldKt$$ExternalSyntheticLambda6
            r0.<init>(r8)
            r0.f$0 = r9
            r0.f$1 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r0)
        Lec:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextFieldKt.TextFieldCursorHandle(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TextFieldSelectionHandles(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r16, androidx.compose.runtime.Composer r17, int r18) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextFieldKt.TextFieldSelectionHandles(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BasicTextField(androidx.compose.foundation.text.input.TextFieldState r35, androidx.compose.ui.Modifier r36, boolean r37, boolean r38, androidx.compose.foundation.text.input.InputTransformation r39, androidx.compose.ui.text.TextStyle r40, androidx.compose.foundation.text.KeyboardOptions r41, androidx.compose.foundation.text.input.KeyboardActionHandler r42, androidx.compose.foundation.text.input.TextFieldLineLimits r43, kotlin.jvm.functions.Function2 r44, androidx.compose.foundation.interaction.MutableInteractionSource r45, androidx.compose.ui.graphics.Brush r46, androidx.compose.foundation.text.input.OutputTransformation r47, androidx.compose.foundation.text.input.TextFieldDecorator r48, androidx.compose.foundation.ScrollState r49, androidx.compose.runtime.Composer r50, int r51, int r52, int r53) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(androidx.compose.foundation.text.input.TextFieldState, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.foundation.text.input.InputTransformation, androidx.compose.ui.text.TextStyle, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.input.KeyboardActionHandler, androidx.compose.foundation.text.input.TextFieldLineLimits, kotlin.jvm.functions.Function2, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Brush, androidx.compose.foundation.text.input.OutputTransformation, androidx.compose.foundation.text.input.TextFieldDecorator, androidx.compose.foundation.ScrollState, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:280:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BasicTextField(java.lang.String r42, kotlin.jvm.functions.Function1 r43, androidx.compose.ui.Modifier r44, boolean r45, boolean r46, androidx.compose.ui.text.TextStyle r47, androidx.compose.foundation.text.KeyboardOptions r48, androidx.compose.foundation.text.KeyboardActions r49, boolean r50, int r51, int r52, androidx.compose.ui.text.input.VisualTransformation r53, kotlin.jvm.functions.Function1 r54, androidx.compose.foundation.interaction.MutableInteractionSource r55, androidx.compose.ui.graphics.Brush r56, kotlin.jvm.functions.Function3 r57, androidx.compose.runtime.Composer r58, int r59, int r60, int r61) {
        /*
            Method dump skipped, instructions count: 1241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, int, androidx.compose.ui.text.input.VisualTransformation, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Brush, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BasicTextField(androidx.compose.ui.text.input.TextFieldValue r37, kotlin.jvm.functions.Function1 r38, androidx.compose.ui.Modifier r39, boolean r40, boolean r41, androidx.compose.ui.text.TextStyle r42, androidx.compose.foundation.text.KeyboardOptions r43, androidx.compose.foundation.text.KeyboardActions r44, boolean r45, int r46, int r47, androidx.compose.ui.text.input.VisualTransformation r48, kotlin.jvm.functions.Function1 r49, androidx.compose.foundation.interaction.MutableInteractionSource r50, androidx.compose.ui.graphics.Brush r51, kotlin.jvm.functions.Function3 r52, androidx.compose.runtime.Composer r53, int r54, int r55, int r56) {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(androidx.compose.ui.text.input.TextFieldValue, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, int, androidx.compose.ui.text.input.VisualTransformation, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Brush, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }
}
