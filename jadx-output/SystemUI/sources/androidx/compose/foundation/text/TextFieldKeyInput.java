package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.car.app.navigation.model.Maneuver;
import androidx.compose.foundation.text.selection.TextFieldPreparedSelection;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.DeleteSurroundingTextCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.FinishComposingTextCommand;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.Collection;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldKeyInput {
    public final boolean editable;
    public final int imeAction;
    private final DeadKeyCombiner keyCombiner;
    private final KeyMapping keyMapping;
    private final OffsetMapping offsetMapping;
    private final Function1 onValueChange;
    private final TextPreparedSelectionState preparedSelectionState;
    private final TextFieldSelectionManager selectionManager;
    public final boolean singleLine;
    private final LegacyTextFieldState state;
    private final UndoManager undoManager;
    private final TextFieldValue value;

    public TextFieldKeyInput(LegacyTextFieldState legacyTextFieldState, TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, boolean z, boolean z2, TextPreparedSelectionState textPreparedSelectionState, OffsetMapping offsetMapping, UndoManager undoManager, DeadKeyCombiner deadKeyCombiner, Function1 function1, int i) {
        KeyMapping platformDefaultKeyMapping = KeyMapping_androidKt.getPlatformDefaultKeyMapping();
        this.state = legacyTextFieldState;
        this.selectionManager = textFieldSelectionManager;
        this.value = textFieldValue;
        this.editable = z;
        this.singleLine = z2;
        this.preparedSelectionState = textPreparedSelectionState;
        this.offsetMapping = offsetMapping;
        this.undoManager = undoManager;
        this.keyCombiner = deadKeyCombiner;
        this.keyMapping = platformDefaultKeyMapping;
        this.onValueChange = function1;
        this.imeAction = i;
    }

    public final void apply(List list) {
        EditProcessor processor = this.state.getProcessor();
        List<? extends EditCommand> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        mutableList.add(0, new FinishComposingTextCommand());
        this.onValueChange.invoke(processor.apply(mutableList));
    }

    public final boolean getEditable() {
        return this.editable;
    }

    public final OffsetMapping getOffsetMapping() {
        return this.offsetMapping;
    }

    public final TextPreparedSelectionState getPreparedSelectionState() {
        return this.preparedSelectionState;
    }

    public final TextFieldSelectionManager getSelectionManager() {
        return this.selectionManager;
    }

    public final boolean getSingleLine() {
        return this.singleLine;
    }

    public final LegacyTextFieldState getState() {
        return this.state;
    }

    public final UndoManager getUndoManager() {
        return this.undoManager;
    }

    public final TextFieldValue getValue() {
        return this.value;
    }

    /* renamed from: process-ZmokQxo, reason: not valid java name */
    public final boolean m773processZmokQxo(KeyEvent keyEvent) {
        KeyCommand keyCommandMo697mapZmokQxo;
        TextFieldValue textFieldValueUndo;
        TextFieldValue textFieldValueRedo;
        Integer numM694consumeZmokQxo;
        final int i = 1;
        CommitTextCommand commitTextCommand = null;
        if (TextFieldKeyInput_androidKt.m775isTypedEventZmokQxo(keyEvent) && (numM694consumeZmokQxo = this.keyCombiner.m694consumeZmokQxo(keyEvent)) != null) {
            commitTextCommand = new CommitTextCommand(StringsHelpers_jvmAndAndroidKt.appendCodePointX(new StringBuilder(), numM694consumeZmokQxo.intValue()).toString(), 1);
        }
        boolean z = this.editable;
        final int i2 = 0;
        if (commitTextCommand != null) {
            if (z) {
                apply(CollectionsKt__CollectionsJVMKt.listOf(commitTextCommand));
                this.preparedSelectionState.resetCachedX();
                return true;
            }
        } else if (KeyEvent_androidKt.m3710getTypeZmokQxo(keyEvent) == KeyEventType.Companion.m3706getKeyDownCS__XNY() && (keyCommandMo697mapZmokQxo = this.keyMapping.mo697mapZmokQxo(keyEvent)) != null && (!keyCommandMo697mapZmokQxo.getEditsText() || z)) {
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ref$BooleanRef.element = true;
            TextFieldPreparedSelection textFieldPreparedSelection = new TextFieldPreparedSelection(this.value, this.offsetMapping, this.state.getLayoutResult(), this.preparedSelectionState);
            int iOrdinal = keyCommandMo697mapZmokQxo.ordinal();
            boolean z2 = this.singleLine;
            switch (iOrdinal) {
                case 0:
                    textFieldPreparedSelection.collapseLeftOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            TextFieldPreparedSelection textFieldPreparedSelection2 = (TextFieldPreparedSelection) obj;
                            switch (i2) {
                                case 0:
                                    textFieldPreparedSelection2.moveCursorLeft();
                                    return Unit.INSTANCE;
                                case 1:
                                    textFieldPreparedSelection2.moveCursorRight();
                                    return Unit.INSTANCE;
                                case 2:
                                    int precedingCodePointOrEmojiStartIndex = textFieldPreparedSelection2.getPrecedingCodePointOrEmojiStartIndex();
                                    if (precedingCodePointOrEmojiStartIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE)) - precedingCodePointOrEmojiStartIndex, 0);
                                case 3:
                                    int nextCharacterIndex = textFieldPreparedSelection2.getNextCharacterIndex();
                                    if (nextCharacterIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE2 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion2 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, nextCharacterIndex - ((int) (4294967295L & jM959getSelectiond9O1mEE2)));
                                case 4:
                                    Integer previousWordOffset = textFieldPreparedSelection2.getPreviousWordOffset();
                                    if (previousWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue = previousWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE3 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion3 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE3)) - iIntValue, 0);
                                case 5:
                                    Integer nextWordOffset = textFieldPreparedSelection2.getNextWordOffset();
                                    if (nextWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue2 = nextWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE4 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion4 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue2 - ((int) (4294967295L & jM959getSelectiond9O1mEE4)));
                                case 6:
                                    Integer lineStartByOffset = textFieldPreparedSelection2.getLineStartByOffset();
                                    if (lineStartByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue3 = lineStartByOffset.intValue();
                                    long jM959getSelectiond9O1mEE5 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion5 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE5)) - iIntValue3, 0);
                                default:
                                    Integer lineEndByOffset = textFieldPreparedSelection2.getLineEndByOffset();
                                    if (lineEndByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue4 = lineEndByOffset.intValue();
                                    long jM959getSelectiond9O1mEE6 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion6 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue4 - ((int) (4294967295L & jM959getSelectiond9O1mEE6)));
                            }
                        }
                    });
                    break;
                case 1:
                    textFieldPreparedSelection.collapseRightOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            TextFieldPreparedSelection textFieldPreparedSelection2 = (TextFieldPreparedSelection) obj;
                            switch (i) {
                                case 0:
                                    textFieldPreparedSelection2.moveCursorLeft();
                                    return Unit.INSTANCE;
                                case 1:
                                    textFieldPreparedSelection2.moveCursorRight();
                                    return Unit.INSTANCE;
                                case 2:
                                    int precedingCodePointOrEmojiStartIndex = textFieldPreparedSelection2.getPrecedingCodePointOrEmojiStartIndex();
                                    if (precedingCodePointOrEmojiStartIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE)) - precedingCodePointOrEmojiStartIndex, 0);
                                case 3:
                                    int nextCharacterIndex = textFieldPreparedSelection2.getNextCharacterIndex();
                                    if (nextCharacterIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE2 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion2 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, nextCharacterIndex - ((int) (4294967295L & jM959getSelectiond9O1mEE2)));
                                case 4:
                                    Integer previousWordOffset = textFieldPreparedSelection2.getPreviousWordOffset();
                                    if (previousWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue = previousWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE3 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion3 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE3)) - iIntValue, 0);
                                case 5:
                                    Integer nextWordOffset = textFieldPreparedSelection2.getNextWordOffset();
                                    if (nextWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue2 = nextWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE4 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion4 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue2 - ((int) (4294967295L & jM959getSelectiond9O1mEE4)));
                                case 6:
                                    Integer lineStartByOffset = textFieldPreparedSelection2.getLineStartByOffset();
                                    if (lineStartByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue3 = lineStartByOffset.intValue();
                                    long jM959getSelectiond9O1mEE5 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion5 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE5)) - iIntValue3, 0);
                                default:
                                    Integer lineEndByOffset = textFieldPreparedSelection2.getLineEndByOffset();
                                    if (lineEndByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue4 = lineEndByOffset.intValue();
                                    long jM959getSelectiond9O1mEE6 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion6 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue4 - ((int) (4294967295L & jM959getSelectiond9O1mEE6)));
                            }
                        }
                    });
                    break;
                case 2:
                    textFieldPreparedSelection.moveCursorRightByWord();
                    break;
                case 3:
                    textFieldPreparedSelection.moveCursorLeftByWord();
                    break;
                case 4:
                    textFieldPreparedSelection.moveCursorNextByParagraph();
                    break;
                case 5:
                    textFieldPreparedSelection.moveCursorPrevByParagraph();
                    break;
                case 6:
                    textFieldPreparedSelection.moveCursorToLineStart();
                    break;
                case 7:
                    textFieldPreparedSelection.moveCursorToLineEnd();
                    break;
                case 8:
                    textFieldPreparedSelection.moveCursorToLineLeftSide();
                    break;
                case 9:
                    textFieldPreparedSelection.moveCursorToLineRightSide();
                    break;
                case 10:
                    textFieldPreparedSelection.moveCursorUpByLine();
                    break;
                case 11:
                    textFieldPreparedSelection.moveCursorDownByLine();
                    break;
                case 12:
                case 48:
                    break;
                case 13:
                    textFieldPreparedSelection.moveCursorUpByPage();
                    break;
                case 14:
                    textFieldPreparedSelection.moveCursorDownByPage();
                    break;
                case 15:
                    textFieldPreparedSelection.moveCursorToHome();
                    break;
                case 16:
                    textFieldPreparedSelection.moveCursorToEnd();
                    break;
                case 17:
                    this.selectionManager.copy$foundation(false);
                    break;
                case 18:
                    this.selectionManager.paste$foundation();
                    break;
                case 19:
                    this.selectionManager.cut$foundation();
                    break;
                case 20:
                    final int i3 = 2;
                    List<EditCommand> listDeleteIfSelectedOr = textFieldPreparedSelection.deleteIfSelectedOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            TextFieldPreparedSelection textFieldPreparedSelection2 = (TextFieldPreparedSelection) obj;
                            switch (i3) {
                                case 0:
                                    textFieldPreparedSelection2.moveCursorLeft();
                                    return Unit.INSTANCE;
                                case 1:
                                    textFieldPreparedSelection2.moveCursorRight();
                                    return Unit.INSTANCE;
                                case 2:
                                    int precedingCodePointOrEmojiStartIndex = textFieldPreparedSelection2.getPrecedingCodePointOrEmojiStartIndex();
                                    if (precedingCodePointOrEmojiStartIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE)) - precedingCodePointOrEmojiStartIndex, 0);
                                case 3:
                                    int nextCharacterIndex = textFieldPreparedSelection2.getNextCharacterIndex();
                                    if (nextCharacterIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE2 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion2 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, nextCharacterIndex - ((int) (4294967295L & jM959getSelectiond9O1mEE2)));
                                case 4:
                                    Integer previousWordOffset = textFieldPreparedSelection2.getPreviousWordOffset();
                                    if (previousWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue = previousWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE3 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion3 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE3)) - iIntValue, 0);
                                case 5:
                                    Integer nextWordOffset = textFieldPreparedSelection2.getNextWordOffset();
                                    if (nextWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue2 = nextWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE4 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion4 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue2 - ((int) (4294967295L & jM959getSelectiond9O1mEE4)));
                                case 6:
                                    Integer lineStartByOffset = textFieldPreparedSelection2.getLineStartByOffset();
                                    if (lineStartByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue3 = lineStartByOffset.intValue();
                                    long jM959getSelectiond9O1mEE5 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion5 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE5)) - iIntValue3, 0);
                                default:
                                    Integer lineEndByOffset = textFieldPreparedSelection2.getLineEndByOffset();
                                    if (lineEndByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue4 = lineEndByOffset.intValue();
                                    long jM959getSelectiond9O1mEE6 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion6 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue4 - ((int) (4294967295L & jM959getSelectiond9O1mEE6)));
                            }
                        }
                    });
                    if (listDeleteIfSelectedOr != null) {
                        apply(listDeleteIfSelectedOr);
                        break;
                    }
                    break;
                case 21:
                    final int i4 = 3;
                    List<EditCommand> listDeleteIfSelectedOr2 = textFieldPreparedSelection.deleteIfSelectedOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            TextFieldPreparedSelection textFieldPreparedSelection2 = (TextFieldPreparedSelection) obj;
                            switch (i4) {
                                case 0:
                                    textFieldPreparedSelection2.moveCursorLeft();
                                    return Unit.INSTANCE;
                                case 1:
                                    textFieldPreparedSelection2.moveCursorRight();
                                    return Unit.INSTANCE;
                                case 2:
                                    int precedingCodePointOrEmojiStartIndex = textFieldPreparedSelection2.getPrecedingCodePointOrEmojiStartIndex();
                                    if (precedingCodePointOrEmojiStartIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE)) - precedingCodePointOrEmojiStartIndex, 0);
                                case 3:
                                    int nextCharacterIndex = textFieldPreparedSelection2.getNextCharacterIndex();
                                    if (nextCharacterIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE2 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion2 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, nextCharacterIndex - ((int) (4294967295L & jM959getSelectiond9O1mEE2)));
                                case 4:
                                    Integer previousWordOffset = textFieldPreparedSelection2.getPreviousWordOffset();
                                    if (previousWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue = previousWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE3 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion3 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE3)) - iIntValue, 0);
                                case 5:
                                    Integer nextWordOffset = textFieldPreparedSelection2.getNextWordOffset();
                                    if (nextWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue2 = nextWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE4 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion4 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue2 - ((int) (4294967295L & jM959getSelectiond9O1mEE4)));
                                case 6:
                                    Integer lineStartByOffset = textFieldPreparedSelection2.getLineStartByOffset();
                                    if (lineStartByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue3 = lineStartByOffset.intValue();
                                    long jM959getSelectiond9O1mEE5 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion5 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE5)) - iIntValue3, 0);
                                default:
                                    Integer lineEndByOffset = textFieldPreparedSelection2.getLineEndByOffset();
                                    if (lineEndByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue4 = lineEndByOffset.intValue();
                                    long jM959getSelectiond9O1mEE6 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion6 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue4 - ((int) (4294967295L & jM959getSelectiond9O1mEE6)));
                            }
                        }
                    });
                    if (listDeleteIfSelectedOr2 != null) {
                        apply(listDeleteIfSelectedOr2);
                        break;
                    }
                    break;
                case 22:
                    final int i5 = 4;
                    List<EditCommand> listDeleteIfSelectedOr3 = textFieldPreparedSelection.deleteIfSelectedOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            TextFieldPreparedSelection textFieldPreparedSelection2 = (TextFieldPreparedSelection) obj;
                            switch (i5) {
                                case 0:
                                    textFieldPreparedSelection2.moveCursorLeft();
                                    return Unit.INSTANCE;
                                case 1:
                                    textFieldPreparedSelection2.moveCursorRight();
                                    return Unit.INSTANCE;
                                case 2:
                                    int precedingCodePointOrEmojiStartIndex = textFieldPreparedSelection2.getPrecedingCodePointOrEmojiStartIndex();
                                    if (precedingCodePointOrEmojiStartIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE)) - precedingCodePointOrEmojiStartIndex, 0);
                                case 3:
                                    int nextCharacterIndex = textFieldPreparedSelection2.getNextCharacterIndex();
                                    if (nextCharacterIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE2 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion2 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, nextCharacterIndex - ((int) (4294967295L & jM959getSelectiond9O1mEE2)));
                                case 4:
                                    Integer previousWordOffset = textFieldPreparedSelection2.getPreviousWordOffset();
                                    if (previousWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue = previousWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE3 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion3 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE3)) - iIntValue, 0);
                                case 5:
                                    Integer nextWordOffset = textFieldPreparedSelection2.getNextWordOffset();
                                    if (nextWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue2 = nextWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE4 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion4 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue2 - ((int) (4294967295L & jM959getSelectiond9O1mEE4)));
                                case 6:
                                    Integer lineStartByOffset = textFieldPreparedSelection2.getLineStartByOffset();
                                    if (lineStartByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue3 = lineStartByOffset.intValue();
                                    long jM959getSelectiond9O1mEE5 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion5 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE5)) - iIntValue3, 0);
                                default:
                                    Integer lineEndByOffset = textFieldPreparedSelection2.getLineEndByOffset();
                                    if (lineEndByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue4 = lineEndByOffset.intValue();
                                    long jM959getSelectiond9O1mEE6 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion6 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue4 - ((int) (4294967295L & jM959getSelectiond9O1mEE6)));
                            }
                        }
                    });
                    if (listDeleteIfSelectedOr3 != null) {
                        apply(listDeleteIfSelectedOr3);
                        break;
                    }
                    break;
                case 23:
                    final int i6 = 5;
                    List<EditCommand> listDeleteIfSelectedOr4 = textFieldPreparedSelection.deleteIfSelectedOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            TextFieldPreparedSelection textFieldPreparedSelection2 = (TextFieldPreparedSelection) obj;
                            switch (i6) {
                                case 0:
                                    textFieldPreparedSelection2.moveCursorLeft();
                                    return Unit.INSTANCE;
                                case 1:
                                    textFieldPreparedSelection2.moveCursorRight();
                                    return Unit.INSTANCE;
                                case 2:
                                    int precedingCodePointOrEmojiStartIndex = textFieldPreparedSelection2.getPrecedingCodePointOrEmojiStartIndex();
                                    if (precedingCodePointOrEmojiStartIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE)) - precedingCodePointOrEmojiStartIndex, 0);
                                case 3:
                                    int nextCharacterIndex = textFieldPreparedSelection2.getNextCharacterIndex();
                                    if (nextCharacterIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE2 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion2 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, nextCharacterIndex - ((int) (4294967295L & jM959getSelectiond9O1mEE2)));
                                case 4:
                                    Integer previousWordOffset = textFieldPreparedSelection2.getPreviousWordOffset();
                                    if (previousWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue = previousWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE3 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion3 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE3)) - iIntValue, 0);
                                case 5:
                                    Integer nextWordOffset = textFieldPreparedSelection2.getNextWordOffset();
                                    if (nextWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue2 = nextWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE4 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion4 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue2 - ((int) (4294967295L & jM959getSelectiond9O1mEE4)));
                                case 6:
                                    Integer lineStartByOffset = textFieldPreparedSelection2.getLineStartByOffset();
                                    if (lineStartByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue3 = lineStartByOffset.intValue();
                                    long jM959getSelectiond9O1mEE5 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion5 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE5)) - iIntValue3, 0);
                                default:
                                    Integer lineEndByOffset = textFieldPreparedSelection2.getLineEndByOffset();
                                    if (lineEndByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue4 = lineEndByOffset.intValue();
                                    long jM959getSelectiond9O1mEE6 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion6 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue4 - ((int) (4294967295L & jM959getSelectiond9O1mEE6)));
                            }
                        }
                    });
                    if (listDeleteIfSelectedOr4 != null) {
                        apply(listDeleteIfSelectedOr4);
                        break;
                    }
                    break;
                case 24:
                    final int i7 = 6;
                    List<EditCommand> listDeleteIfSelectedOr5 = textFieldPreparedSelection.deleteIfSelectedOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            TextFieldPreparedSelection textFieldPreparedSelection2 = (TextFieldPreparedSelection) obj;
                            switch (i7) {
                                case 0:
                                    textFieldPreparedSelection2.moveCursorLeft();
                                    return Unit.INSTANCE;
                                case 1:
                                    textFieldPreparedSelection2.moveCursorRight();
                                    return Unit.INSTANCE;
                                case 2:
                                    int precedingCodePointOrEmojiStartIndex = textFieldPreparedSelection2.getPrecedingCodePointOrEmojiStartIndex();
                                    if (precedingCodePointOrEmojiStartIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE)) - precedingCodePointOrEmojiStartIndex, 0);
                                case 3:
                                    int nextCharacterIndex = textFieldPreparedSelection2.getNextCharacterIndex();
                                    if (nextCharacterIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE2 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion2 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, nextCharacterIndex - ((int) (4294967295L & jM959getSelectiond9O1mEE2)));
                                case 4:
                                    Integer previousWordOffset = textFieldPreparedSelection2.getPreviousWordOffset();
                                    if (previousWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue = previousWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE3 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion3 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE3)) - iIntValue, 0);
                                case 5:
                                    Integer nextWordOffset = textFieldPreparedSelection2.getNextWordOffset();
                                    if (nextWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue2 = nextWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE4 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion4 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue2 - ((int) (4294967295L & jM959getSelectiond9O1mEE4)));
                                case 6:
                                    Integer lineStartByOffset = textFieldPreparedSelection2.getLineStartByOffset();
                                    if (lineStartByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue3 = lineStartByOffset.intValue();
                                    long jM959getSelectiond9O1mEE5 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion5 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE5)) - iIntValue3, 0);
                                default:
                                    Integer lineEndByOffset = textFieldPreparedSelection2.getLineEndByOffset();
                                    if (lineEndByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue4 = lineEndByOffset.intValue();
                                    long jM959getSelectiond9O1mEE6 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion6 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue4 - ((int) (4294967295L & jM959getSelectiond9O1mEE6)));
                            }
                        }
                    });
                    if (listDeleteIfSelectedOr5 != null) {
                        apply(listDeleteIfSelectedOr5);
                        break;
                    }
                    break;
                case 25:
                    final int i8 = 7;
                    List<EditCommand> listDeleteIfSelectedOr6 = textFieldPreparedSelection.deleteIfSelectedOr(new Function1() { // from class: androidx.compose.foundation.text.TextFieldKeyInput$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            TextFieldPreparedSelection textFieldPreparedSelection2 = (TextFieldPreparedSelection) obj;
                            switch (i8) {
                                case 0:
                                    textFieldPreparedSelection2.moveCursorLeft();
                                    return Unit.INSTANCE;
                                case 1:
                                    textFieldPreparedSelection2.moveCursorRight();
                                    return Unit.INSTANCE;
                                case 2:
                                    int precedingCodePointOrEmojiStartIndex = textFieldPreparedSelection2.getPrecedingCodePointOrEmojiStartIndex();
                                    if (precedingCodePointOrEmojiStartIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE)) - precedingCodePointOrEmojiStartIndex, 0);
                                case 3:
                                    int nextCharacterIndex = textFieldPreparedSelection2.getNextCharacterIndex();
                                    if (nextCharacterIndex == -1) {
                                        return null;
                                    }
                                    long jM959getSelectiond9O1mEE2 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion2 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, nextCharacterIndex - ((int) (4294967295L & jM959getSelectiond9O1mEE2)));
                                case 4:
                                    Integer previousWordOffset = textFieldPreparedSelection2.getPreviousWordOffset();
                                    if (previousWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue = previousWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE3 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion3 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE3)) - iIntValue, 0);
                                case 5:
                                    Integer nextWordOffset = textFieldPreparedSelection2.getNextWordOffset();
                                    if (nextWordOffset == null) {
                                        return null;
                                    }
                                    int iIntValue2 = nextWordOffset.intValue();
                                    long jM959getSelectiond9O1mEE4 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion4 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue2 - ((int) (4294967295L & jM959getSelectiond9O1mEE4)));
                                case 6:
                                    Integer lineStartByOffset = textFieldPreparedSelection2.getLineStartByOffset();
                                    if (lineStartByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue3 = lineStartByOffset.intValue();
                                    long jM959getSelectiond9O1mEE5 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion5 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(((int) (4294967295L & jM959getSelectiond9O1mEE5)) - iIntValue3, 0);
                                default:
                                    Integer lineEndByOffset = textFieldPreparedSelection2.getLineEndByOffset();
                                    if (lineEndByOffset == null) {
                                        return null;
                                    }
                                    int iIntValue4 = lineEndByOffset.intValue();
                                    long jM959getSelectiond9O1mEE6 = textFieldPreparedSelection2.m959getSelectiond9O1mEE();
                                    TextRange.Companion companion6 = TextRange.Companion;
                                    return new DeleteSurroundingTextCommand(0, iIntValue4 - ((int) (4294967295L & jM959getSelectiond9O1mEE6)));
                            }
                        }
                    });
                    if (listDeleteIfSelectedOr6 != null) {
                        apply(listDeleteIfSelectedOr6);
                        break;
                    }
                    break;
                case 26:
                    textFieldPreparedSelection.selectAll();
                    break;
                case 27:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorLeft()).selectMovement();
                    break;
                case 28:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorRight()).selectMovement();
                    break;
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorUpByLine()).selectMovement();
                    break;
                case 30:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorDownByLine()).selectMovement();
                    break;
                case 31:
                    textFieldPreparedSelection.moveCursorUpByPage().selectMovement();
                    break;
                case 32:
                    textFieldPreparedSelection.moveCursorDownByPage().selectMovement();
                    break;
                case 33:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorToHome()).selectMovement();
                    break;
                case 34:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorToEnd()).selectMovement();
                    break;
                case 35:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorLeftByWord()).selectMovement();
                    break;
                case 36:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorRightByWord()).selectMovement();
                    break;
                case 37:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorNextByParagraph()).selectMovement();
                    break;
                case 38:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorPrevByParagraph()).selectMovement();
                    break;
                case 39:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorToLineStart()).selectMovement();
                    break;
                case 40:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorToLineEnd()).selectMovement();
                    break;
                case 41:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorToLineLeftSide()).selectMovement();
                    break;
                case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                    ((TextFieldPreparedSelection) textFieldPreparedSelection.moveCursorToLineRightSide()).selectMovement();
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                    textFieldPreparedSelection.deselect();
                    break;
                case 44:
                    if (!z2) {
                        apply(CollectionsKt__CollectionsJVMKt.listOf(new CommitTextCommand(OplusKeyguardSimInputViewController.LINE_BREAKS, 1)));
                        break;
                    } else {
                        ref$BooleanRef.element = ((Boolean) this.state.getOnImeActionPerformedWithResult().invoke(ImeAction.m4302boximpl(this.imeAction))).booleanValue();
                        break;
                    }
                case 45:
                    if (!z2) {
                        apply(CollectionsKt__CollectionsJVMKt.listOf(new CommitTextCommand("\t", 1)));
                        break;
                    } else {
                        ref$BooleanRef.element = false;
                        break;
                    }
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                    UndoManager undoManager = this.undoManager;
                    if (undoManager != null) {
                        undoManager.makeSnapshot(textFieldPreparedSelection.getValue());
                    }
                    UndoManager undoManager2 = this.undoManager;
                    if (undoManager2 != null && (textFieldValueUndo = undoManager2.undo()) != null) {
                        this.onValueChange.invoke(textFieldValueUndo);
                        break;
                    }
                    break;
                case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                    UndoManager undoManager3 = this.undoManager;
                    if (undoManager3 != null && (textFieldValueRedo = undoManager3.redo()) != null) {
                        this.onValueChange.invoke(textFieldValueRedo);
                        break;
                    }
                    break;
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    break;
            }
            if (!TextRange.m4214equalsimpl0(textFieldPreparedSelection.m959getSelectiond9O1mEE(), this.value.m4363getSelectiond9O1mEE()) || !Intrinsics.areEqual(textFieldPreparedSelection.getAnnotatedString(), this.value.getAnnotatedString())) {
                this.onValueChange.invoke(textFieldPreparedSelection.getValue());
            }
            UndoManager undoManager4 = this.undoManager;
            if (undoManager4 != null) {
                undoManager4.forceNextSnapshot = true;
            }
            return ref$BooleanRef.element;
        }
        return false;
    }
}
