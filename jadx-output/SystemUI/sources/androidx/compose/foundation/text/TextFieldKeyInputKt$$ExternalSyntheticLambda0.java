package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import com.oplus.systemui.notification.lockscreen.capsule.metaball.EarDrawableShaderStringKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldKeyInputKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ LegacyTextFieldState f$0;
    public /* synthetic */ TextFieldSelectionManager f$1;
    public /* synthetic */ TextFieldValue f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ OffsetMapping f$5;
    public /* synthetic */ UndoManager f$6;
    public /* synthetic */ Function1 f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LegacyTextFieldState legacyTextFieldState = this.f$0;
        TextFieldSelectionManager textFieldSelectionManager = this.f$1;
        TextFieldValue textFieldValue = this.f$2;
        boolean z = this.f$3;
        boolean z2 = this.f$4;
        OffsetMapping offsetMapping = this.f$5;
        UndoManager undoManager = this.f$6;
        Function1 function1 = this.f$7;
        int i = this.f$8;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        composer.startReplaceGroup(851809892);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(851809892, iIntValue, -1, "androidx.compose.foundation.text.textFieldKeyInput.<anonymous> (TextFieldKeyInput.kt:256)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = new TextPreparedSelectionState();
            composer.updateRememberedValue(objRememberedValue);
        }
        TextPreparedSelectionState textPreparedSelectionState = (TextPreparedSelectionState) objRememberedValue;
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new DeadKeyCombiner();
            composer.updateRememberedValue(objRememberedValue2);
        }
        TextFieldKeyInput textFieldKeyInput = new TextFieldKeyInput(legacyTextFieldState, textFieldSelectionManager, textFieldValue, z, z2, textPreparedSelectionState, offsetMapping, undoManager, (DeadKeyCombiner) objRememberedValue2, function1, i);
        Modifier.Companion companion2 = Modifier.Companion;
        boolean zChangedInstance = composer.changedInstance(textFieldKeyInput);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
            TextFieldKeyInputKt$textFieldKeyInput$2$1$1 textFieldKeyInputKt$textFieldKeyInput$2$1$1 = new TextFieldKeyInputKt$textFieldKeyInput$2$1$1(1, textFieldKeyInput, TextFieldKeyInput.class, EarDrawableShaderStringKt.EAR_DRAWABLE_SHADER_UNIFORM_PROCESS, "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
            composer.updateRememberedValue(textFieldKeyInputKt$textFieldKeyInput$2$1$1);
            objRememberedValue3 = textFieldKeyInputKt$textFieldKeyInput$2$1$1;
        }
        Modifier modifierOnKeyEvent = KeyInputModifierKt.onKeyEvent(companion2, (Function1) ((KFunction) objRememberedValue3));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierOnKeyEvent;
    }
}
