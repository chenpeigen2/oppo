package androidx.compose.foundation.text;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequesterImpl;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.internal.TextFieldCoreModifier;
import androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda18 implements Function2 {
    public /* synthetic */ TextFieldLineLimits f$0;
    public /* synthetic */ TextLayoutState f$1;
    public /* synthetic */ ScrollState f$10;
    public /* synthetic */ Orientation f$11;
    public /* synthetic */ ToolbarRequesterImpl f$12;
    public /* synthetic */ PlatformSelectionBehaviors f$13;
    public /* synthetic */ boolean f$14;
    public /* synthetic */ Function2 f$15;
    public /* synthetic */ KeyboardOptions f$16;
    public /* synthetic */ TextStyle f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ TransformedTextFieldState f$5;
    public /* synthetic */ TextFieldSelectionState f$6;
    public /* synthetic */ Brush f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int maxHeightInLines;
        int minHeightInLines;
        boolean z;
        boolean z2;
        TextFieldLineLimits textFieldLineLimits = this.f$0;
        TextLayoutState textLayoutState = this.f$1;
        TextStyle textStyle = this.f$2;
        boolean z3 = this.f$3;
        boolean z4 = this.f$4;
        TransformedTextFieldState transformedTextFieldState = this.f$5;
        TextFieldSelectionState textFieldSelectionState = this.f$6;
        Brush brush = this.f$7;
        boolean z5 = this.f$8;
        boolean z6 = this.f$9;
        ScrollState scrollState = this.f$10;
        Orientation orientation = this.f$11;
        ToolbarRequesterImpl toolbarRequesterImpl = this.f$12;
        PlatformSelectionBehaviors platformSelectionBehaviors = this.f$13;
        boolean z7 = this.f$14;
        Function2 function2 = this.f$15;
        KeyboardOptions keyboardOptions = this.f$16;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1969169726, iIntValue, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous>.<anonymous> (BasicTextField.kt:469)");
            }
            if (textFieldLineLimits instanceof TextFieldLineLimits.MultiLine) {
                TextFieldLineLimits.MultiLine multiLine = (TextFieldLineLimits.MultiLine) textFieldLineLimits;
                minHeightInLines = multiLine.getMinHeightInLines();
                maxHeightInLines = multiLine.getMaxHeightInLines();
            } else {
                maxHeightInLines = 1;
                minHeightInLines = 1;
            }
            Modifier.Companion companion = Modifier.Companion;
            BasicTextFieldKt$$ExternalSyntheticLambda19 basicTextFieldKt$$ExternalSyntheticLambda19 = new BasicTextFieldKt$$ExternalSyntheticLambda19();
            basicTextFieldKt$$ExternalSyntheticLambda19.f$0 = textLayoutState;
            VarHandle.storeStoreFence();
            Modifier modifierClipToBounds = ClipKt.clipToBounds(TextFieldSizeKt.textFieldMinSize(HeightInLinesModifierKt.heightInLines(LayoutModifierKt.layout(companion, basicTextFieldKt$$ExternalSyntheticLambda19), textStyle, minHeightInLines, maxHeightInLines), textStyle));
            if (!z5 || z6) {
                z = z7;
                z2 = false;
            } else {
                z = z7;
                z2 = true;
            }
            Modifier modifierThen = modifierClipToBounds.then(new TextFieldCoreModifier(z3, z4, textLayoutState, transformedTextFieldState, textFieldSelectionState, brush, z2, scrollState, orientation, toolbarRequesterImpl, platformSelectionBehaviors));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierThen);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            BoxKt.Box(new TextFieldTextLayoutModifier(textLayoutState, transformedTextFieldState, textStyle, z, function2, keyboardOptions), composer, 0);
            if (z5 && z3 && textFieldSelectionState.isInTouchMode()) {
                composer.startReplaceGroup(-810654004);
                BasicTextFieldKt.TextFieldSelectionHandles(textFieldSelectionState, composer, 0);
                if (z6) {
                    composer.startReplaceGroup(-810412514);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-810526873);
                    BasicTextFieldKt.TextFieldCursorHandle(textFieldSelectionState, composer, 0);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-810390690);
                composer.endReplaceGroup();
            }
            composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
