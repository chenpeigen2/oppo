package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextFieldDelegate;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.autofill.ContentDataType;
import androidx.compose.ui.autofill.ContentType;
import androidx.compose.ui.autofill.FillableData;
import androidx.compose.ui.autofill.FillableData_androidKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.DeleteAllCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.FinishComposingTextCommand;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TransformedText;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CoreTextFieldSemanticsModifierNode extends DelegatingNode implements SemanticsModifierNode {
    public boolean enabled;
    private FocusRequester focusRequester;
    private ImeOptions imeOptions;
    public boolean isPassword;
    private TextFieldSelectionManager manager;
    private OffsetMapping offsetMapping;
    public boolean readOnly;
    private LegacyTextFieldState state;
    private TransformedText transformedText;
    private TextFieldValue value;

    public static boolean $r8$lambda$1oCRAaLxNeVJf3ObKYXdLCkxCb8(CoreTextFieldSemanticsModifierNode coreTextFieldSemanticsModifierNode, AnnotatedString annotatedString) {
        if (coreTextFieldSemanticsModifierNode.readOnly || !coreTextFieldSemanticsModifierNode.enabled) {
            return false;
        }
        androidx.compose.ui.text.input.TextInputSession inputSession = coreTextFieldSemanticsModifierNode.state.getInputSession();
        if (inputSession != null) {
            TextFieldDelegate.Companion.onEditCommand$foundation(CollectionsKt__CollectionsKt.listOf((Object[]) new EditCommand[]{new FinishComposingTextCommand(), new CommitTextCommand(annotatedString, 1)}), coreTextFieldSemanticsModifierNode.state.getProcessor(), coreTextFieldSemanticsModifierNode.state.getOnValueChange(), inputSession);
            return true;
        }
        String text = coreTextFieldSemanticsModifierNode.value.getText();
        long jM4363getSelectiond9O1mEE = coreTextFieldSemanticsModifierNode.value.m4363getSelectiond9O1mEE();
        TextRange.Companion companion = TextRange.Companion;
        String string = StringsKt__StringsKt.replaceRange(text, (int) (jM4363getSelectiond9O1mEE >> 32), (int) (coreTextFieldSemanticsModifierNode.value.m4363getSelectiond9O1mEE() & 4294967295L), annotatedString).toString();
        int length = annotatedString.getLength() + ((int) (coreTextFieldSemanticsModifierNode.value.m4363getSelectiond9O1mEE() >> 32));
        coreTextFieldSemanticsModifierNode.state.getOnValueChange().invoke(new TextFieldValue(4, string, TextRangeKt.TextRange(length, length)));
        return true;
    }

    public static boolean $r8$lambda$23cpgN1YAZErRY6zKJuf9Vx1hnM(CoreTextFieldSemanticsModifierNode coreTextFieldSemanticsModifierNode, int i, int i2, boolean z) {
        if (!z) {
            i = coreTextFieldSemanticsModifierNode.offsetMapping.transformedToOriginal(i);
        }
        if (!z) {
            i2 = coreTextFieldSemanticsModifierNode.offsetMapping.transformedToOriginal(i2);
        }
        if (coreTextFieldSemanticsModifierNode.enabled) {
            long jM4363getSelectiond9O1mEE = coreTextFieldSemanticsModifierNode.value.m4363getSelectiond9O1mEE();
            TextRange.Companion companion = TextRange.Companion;
            if (i != ((int) (jM4363getSelectiond9O1mEE >> 32)) || i2 != ((int) (coreTextFieldSemanticsModifierNode.value.m4363getSelectiond9O1mEE() & 4294967295L))) {
                if (Math.min(i, i2) < 0 || Math.max(i, i2) > coreTextFieldSemanticsModifierNode.value.getAnnotatedString().getLength()) {
                    coreTextFieldSemanticsModifierNode.manager.exitSelectionMode$foundation();
                    return false;
                }
                if (z || i == i2) {
                    coreTextFieldSemanticsModifierNode.manager.exitSelectionMode$foundation();
                } else {
                    coreTextFieldSemanticsModifierNode.manager.enterSelectionMode$foundation(true);
                }
                coreTextFieldSemanticsModifierNode.state.getOnValueChange().invoke(new TextFieldValue(coreTextFieldSemanticsModifierNode.value.getAnnotatedString(), TextRangeKt.TextRange(i, i2), (TextRange) null));
                return true;
            }
        }
        return false;
    }

    public static void $r8$lambda$3gv9SuBqeUuRO5d0AvnBfXBKj5M(CoreTextFieldSemanticsModifierNode coreTextFieldSemanticsModifierNode, FillableData fillableData) {
        coreTextFieldSemanticsModifierNode.state.setJustAutofilled(true);
        coreTextFieldSemanticsModifierNode.state.setAutofillHighlightOn(true);
        handleTextUpdateFromSemantics(coreTextFieldSemanticsModifierNode.state, (String) fillableData.getTextValue(), coreTextFieldSemanticsModifierNode.readOnly, coreTextFieldSemanticsModifierNode.enabled);
    }

    public static boolean $r8$lambda$vbrPtQOCpP_4RNBlmKZxSlbPaRA(CoreTextFieldSemanticsModifierNode coreTextFieldSemanticsModifierNode, List list) {
        if (coreTextFieldSemanticsModifierNode.state.getLayoutResult() == null) {
            return false;
        }
        TextLayoutResultProxy layoutResult = coreTextFieldSemanticsModifierNode.state.getLayoutResult();
        layoutResult.getClass();
        list.add(layoutResult.getValue());
        return true;
    }

    public CoreTextFieldSemanticsModifierNode(TransformedText transformedText, TextFieldValue textFieldValue, LegacyTextFieldState legacyTextFieldState, boolean z, boolean z2, boolean z3, OffsetMapping offsetMapping, TextFieldSelectionManager textFieldSelectionManager, ImeOptions imeOptions, FocusRequester focusRequester) {
        this.transformedText = transformedText;
        this.value = textFieldValue;
        this.state = legacyTextFieldState;
        this.readOnly = z;
        this.enabled = z2;
        this.isPassword = z3;
        this.offsetMapping = offsetMapping;
        this.manager = textFieldSelectionManager;
        this.imeOptions = imeOptions;
        this.focusRequester = focusRequester;
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(4);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        textFieldSelectionManager.setRequestAutofillAction$foundation(coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0);
    }

    public static void handleTextUpdateFromSemantics(LegacyTextFieldState legacyTextFieldState, String str, boolean z, boolean z2) {
        if (z || !z2) {
            return;
        }
        androidx.compose.ui.text.input.TextInputSession inputSession = legacyTextFieldState.getInputSession();
        if (inputSession != null) {
            TextFieldDelegate.Companion.onEditCommand$foundation(CollectionsKt__CollectionsKt.listOf((Object[]) new EditCommand[]{new DeleteAllCommand(), new CommitTextCommand(str, 1)}), legacyTextFieldState.getProcessor(), legacyTextFieldState.getOnValueChange(), inputSession);
            return;
        }
        Function1 onValueChange = legacyTextFieldState.getOnValueChange();
        int length = str.length();
        onValueChange.invoke(new TextFieldValue(4, str, TextRangeKt.TextRange(length, length)));
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.setInputText(semanticsPropertyReceiver, this.value.getAnnotatedString());
        SemanticsPropertiesKt.setEditableText(semanticsPropertyReceiver, this.transformedText.getText());
        SemanticsPropertiesKt.m4093setTextSelectionRangeFDrldGo(semanticsPropertyReceiver, this.value.m4363getSelectiond9O1mEE());
        SemanticsPropertiesKt.setContentDataType(semanticsPropertyReceiver, ContentDataType.Companion.getText());
        FillableData fillableDataCreateFromText = FillableData_androidKt.createFromText(FillableData.Companion, this.value.getAnnotatedString());
        if (fillableDataCreateFromText != null) {
            SemanticsPropertiesKt.setFillableData(semanticsPropertyReceiver, fillableDataCreateFromText);
        }
        boolean z = false;
        z = false;
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2(z ? 1 : 0);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onFillData(semanticsPropertyReceiver, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2);
        int iM4325getKeyboardTypePjHm6EE = this.imeOptions.m4325getKeyboardTypePjHm6EE();
        KeyboardType.Companion companion = KeyboardType.Companion;
        if (iM4325getKeyboardTypePjHm6EE == companion.m4350getEmailPjHm6EE()) {
            SemanticsPropertiesKt.setContentType(semanticsPropertyReceiver, ContentType.Companion.getEmailAddress());
        } else if (iM4325getKeyboardTypePjHm6EE == companion.m4353getPasswordPjHm6EE() || iM4325getKeyboardTypePjHm6EE == companion.m4352getNumberPasswordPjHm6EE()) {
            SemanticsPropertiesKt.setContentType(semanticsPropertyReceiver, ContentType.Companion.getPassword());
        } else if (iM4325getKeyboardTypePjHm6EE == companion.m4354getPhonePjHm6EE()) {
            SemanticsPropertiesKt.setContentType(semanticsPropertyReceiver, ContentType.Companion.getPhoneNumber());
        }
        if (!this.enabled) {
            SemanticsPropertiesKt.disabled(semanticsPropertyReceiver);
        }
        if (this.isPassword) {
            SemanticsPropertiesKt.password(semanticsPropertyReceiver);
        }
        int i = 1;
        if (this.enabled && !this.readOnly) {
            z = true;
        }
        SemanticsPropertiesKt.setEditable(semanticsPropertyReceiver, z);
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda22 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2(i);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.getTextLayoutResult(semanticsPropertyReceiver, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda22);
        int i2 = 2;
        if (z) {
            CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda23 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2(i2);
            coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda23.f$0 = this;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.setText(semanticsPropertyReceiver, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda23);
            CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda6 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda6 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda6();
            coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda6.f$0 = this;
            coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda6.f$1 = semanticsPropertyReceiver;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.insertTextAtCursor(semanticsPropertyReceiver, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda6);
        }
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda7 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda7 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda7();
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.setSelection(semanticsPropertyReceiver, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda7);
        int iM4324getImeActioneUduSuo = this.imeOptions.m4324getImeActioneUduSuo();
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(6);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.m4088onImeAction9UiTYpY(semanticsPropertyReceiver, iM4324getImeActioneUduSuo, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0);
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda02 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(7);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onClick(semanticsPropertyReceiver, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda02);
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda03 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(i);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onLongClick(semanticsPropertyReceiver, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda03);
        if (!TextRange.m4215getCollapsedimpl(this.value.m4363getSelectiond9O1mEE()) && !this.isPassword) {
            CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda04 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(i2);
            coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda04.f$0 = this;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.copyText(semanticsPropertyReceiver, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda04);
            if (this.enabled && !this.readOnly) {
                CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda05 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(3);
                coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda05.f$0 = this;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.cutText(semanticsPropertyReceiver, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda05);
            }
        }
        if (!this.enabled || this.readOnly) {
            return;
        }
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda06 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(5);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.pasteText(semanticsPropertyReceiver, null, coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda06);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final FocusRequester getFocusRequester() {
        return this.focusRequester;
    }

    public final ImeOptions getImeOptions() {
        return this.imeOptions;
    }

    public final TextFieldSelectionManager getManager() {
        return this.manager;
    }

    public final OffsetMapping getOffsetMapping() {
        return this.offsetMapping;
    }

    public final boolean getReadOnly() {
        return this.readOnly;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public boolean getShouldMergeDescendantSemantics() {
        return true;
    }

    public final LegacyTextFieldState getState() {
        return this.state;
    }

    public final TransformedText getTransformedText() {
        return this.transformedText;
    }

    public final TextFieldValue getValue() {
        return this.value;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public final void setFocusRequester(FocusRequester focusRequester) {
        this.focusRequester = focusRequester;
    }

    public final void setImeOptions(ImeOptions imeOptions) {
        this.imeOptions = imeOptions;
    }

    public final void setManager(TextFieldSelectionManager textFieldSelectionManager) {
        this.manager = textFieldSelectionManager;
    }

    public final void setOffsetMapping(OffsetMapping offsetMapping) {
        this.offsetMapping = offsetMapping;
    }

    public final void setPassword(boolean z) {
        this.isPassword = z;
    }

    public final void setReadOnly(boolean z) {
        this.readOnly = z;
    }

    public final void setState(LegacyTextFieldState legacyTextFieldState) {
        this.state = legacyTextFieldState;
    }

    public final void setTransformedText(TransformedText transformedText) {
        this.transformedText = transformedText;
    }

    public final void setValue(TextFieldValue textFieldValue) {
        this.value = textFieldValue;
    }

    public final void updateNodeSemantics(TransformedText transformedText, TextFieldValue textFieldValue, LegacyTextFieldState legacyTextFieldState, boolean z, boolean z2, boolean z3, OffsetMapping offsetMapping, TextFieldSelectionManager textFieldSelectionManager, ImeOptions imeOptions, FocusRequester focusRequester) {
        boolean z4 = this.enabled;
        int i = 0;
        boolean z5 = z4 && !this.readOnly;
        boolean z6 = this.isPassword;
        ImeOptions imeOptions2 = this.imeOptions;
        TextFieldSelectionManager textFieldSelectionManager2 = this.manager;
        boolean z7 = z2 && !z;
        this.transformedText = transformedText;
        this.value = textFieldValue;
        this.state = legacyTextFieldState;
        this.readOnly = z;
        this.enabled = z2;
        this.offsetMapping = offsetMapping;
        this.manager = textFieldSelectionManager;
        this.imeOptions = imeOptions;
        this.focusRequester = focusRequester;
        if (z2 != z4 || z7 != z5 || !Intrinsics.areEqual(imeOptions, imeOptions2) || z3 != z6 || !TextRange.m4215getCollapsedimpl(textFieldValue.m4363getSelectiond9O1mEE())) {
            SemanticsModifierNodeKt.invalidateSemantics(this);
        }
        if (Intrinsics.areEqual(textFieldSelectionManager, textFieldSelectionManager2)) {
            return;
        }
        CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 = new CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(i);
        coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        textFieldSelectionManager.setRequestAutofillAction$foundation(coreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0);
    }
}
