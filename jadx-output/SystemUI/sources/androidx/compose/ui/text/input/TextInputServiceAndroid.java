package androidx.compose.ui.text.input;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.input.pointer.MatrixPositionCalculator;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.emoji2.text.EmojiCompat;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TextInputServiceAndroid implements PlatformTextInputService {
    private final Lazy baseInputConnection$delegate;
    private final CursorAnchorInfoController cursorAnchorInfoController;
    public boolean editorHasFocus;
    private Rect focusedRect;
    private Runnable frameCallback;
    private List<WeakReference<RecordingInputConnection>> ics;
    private ImeOptions imeOptions;
    private final Executor inputCommandProcessorExecutor;
    private final InputMethodManager inputMethodManager;
    private Function1 onEditCommand;
    private Function1 onImeActionPerformed;
    private TextFieldValue state;
    private final MutableVector textInputCommandQueue;
    private final View view;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    final class TextInputCommand {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TextInputCommand[] $VALUES;
        public static final TextInputCommand HideKeyboard;
        public static final TextInputCommand ShowKeyboard;
        public static final TextInputCommand StartInput;
        public static final TextInputCommand StopInput;

        static {
            TextInputCommand textInputCommand = new TextInputCommand("StartInput", 0);
            StartInput = textInputCommand;
            TextInputCommand textInputCommand2 = new TextInputCommand("StopInput", 1);
            StopInput = textInputCommand2;
            TextInputCommand textInputCommand3 = new TextInputCommand("ShowKeyboard", 2);
            ShowKeyboard = textInputCommand3;
            TextInputCommand textInputCommand4 = new TextInputCommand("HideKeyboard", 3);
            HideKeyboard = textInputCommand4;
            TextInputCommand[] textInputCommandArr = {textInputCommand, textInputCommand2, textInputCommand3, textInputCommand4};
            $VALUES = textInputCommandArr;
            $ENTRIES = EnumEntriesKt.enumEntries(textInputCommandArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TextInputCommand valueOf(String str) {
            return (TextInputCommand) Enum.valueOf(TextInputCommand.class, str);
        }

        public static TextInputCommand[] values() {
            return (TextInputCommand[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.text.input.TextInputServiceAndroid$createInputConnection$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements InputEventCallback2 {
        public /* synthetic */ TextInputServiceAndroid this$0;

        @Override // androidx.compose.ui.text.input.InputEventCallback2
        public final void onConnectionClosed(RecordingInputConnection recordingInputConnection) {
            TextInputServiceAndroid textInputServiceAndroid = this.this$0;
            int size = textInputServiceAndroid.ics.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(((WeakReference) textInputServiceAndroid.ics.get(i)).get(), recordingInputConnection)) {
                    textInputServiceAndroid.ics.remove(i);
                    return;
                }
            }
        }

        @Override // androidx.compose.ui.text.input.InputEventCallback2
        public final void onEditCommands(List list) {
            this.this$0.onEditCommand.invoke(list);
        }

        @Override // androidx.compose.ui.text.input.InputEventCallback2
        public final void onKeyEvent(KeyEvent keyEvent) {
            this.this$0.getBaseInputConnection().sendKeyEvent(keyEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v6, types: [T, java.lang.Boolean] */
    public static void $r8$lambda$zNpvCQLl1ENH3QB4YtK5xCBYq3w(TextInputServiceAndroid textInputServiceAndroid) {
        View viewFindFocus;
        textInputServiceAndroid.frameCallback = null;
        if (!textInputServiceAndroid.view.isFocused() && (viewFindFocus = textInputServiceAndroid.view.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
            textInputServiceAndroid.textInputCommandQueue.clear();
            return;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        MutableVector mutableVector = textInputServiceAndroid.textInputCommandQueue;
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i = 0; i < size; i++) {
            TextInputCommand textInputCommand = (TextInputCommand) objArr[i];
            int iOrdinal = textInputCommand.ordinal();
            if (iOrdinal == 0) {
                ?? r7 = Boolean.TRUE;
                ref$ObjectRef.element = r7;
                ref$ObjectRef2.element = r7;
            } else if (iOrdinal == 1) {
                ?? r72 = Boolean.FALSE;
                ref$ObjectRef.element = r72;
                ref$ObjectRef2.element = r72;
            } else if (iOrdinal != 2 && iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            } else if (!Intrinsics.areEqual(ref$ObjectRef.element, Boolean.FALSE)) {
                ref$ObjectRef2.element = Boolean.valueOf(textInputCommand == TextInputCommand.ShowKeyboard);
            }
        }
        textInputServiceAndroid.textInputCommandQueue.clear();
        if (Intrinsics.areEqual(ref$ObjectRef.element, Boolean.TRUE)) {
            ((InputMethodManagerImpl) textInputServiceAndroid.inputMethodManager).restartInput();
        }
        Boolean bool = (Boolean) ref$ObjectRef2.element;
        if (bool != null) {
            textInputServiceAndroid.setKeyboardVisibleImmediately(bool.booleanValue());
        }
        if (Intrinsics.areEqual(ref$ObjectRef.element, Boolean.FALSE)) {
            ((InputMethodManagerImpl) textInputServiceAndroid.inputMethodManager).restartInput();
        }
    }

    public TextInputServiceAndroid(View view, MatrixPositionCalculator matrixPositionCalculator, InputMethodManager inputMethodManager, Executor executor) {
        this.view = view;
        this.inputMethodManager = inputMethodManager;
        this.inputCommandProcessorExecutor = executor;
        this.onEditCommand = new Function1() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$onEditCommand$1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return Unit.INSTANCE;
            }
        };
        this.onImeActionPerformed = new Function1() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$onImeActionPerformed$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                int i = ((ImeAction) obj).value;
                return Unit.INSTANCE;
            }
        };
        this.state = new TextFieldValue(4, "", TextRange.Companion.m4221getZerod9O1mEE());
        this.imeOptions = ImeOptions.Companion.getDefault();
        this.ics = new ArrayList();
        this.baseInputConnection$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$baseInputConnection$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new BaseInputConnection(this.this$0.getView(), false);
            }
        });
        this.cursorAnchorInfoController = new CursorAnchorInfoController(matrixPositionCalculator, inputMethodManager);
        this.textInputCommandQueue = new MutableVector(new TextInputCommand[16], 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection getBaseInputConnection() {
        return (BaseInputConnection) this.baseInputConnection$delegate.getValue();
    }

    private final void setKeyboardVisibleImmediately(boolean z) {
        InputMethodManager inputMethodManager = this.inputMethodManager;
        if (z) {
            ((InputMethodManagerImpl) inputMethodManager).showSoftInput();
        } else {
            ((InputMethodManagerImpl) inputMethodManager).hideSoftInput();
        }
    }

    public final InputConnection createInputConnection(EditorInfo editorInfo) {
        if (!this.editorHasFocus) {
            return null;
        }
        TextInputServiceAndroid_androidKt.update(editorInfo, this.imeOptions, this.state);
        if (EmojiCompat.isConfigured()) {
            EmojiCompat.get().updateEditorInfo(editorInfo);
        }
        TextFieldValue textFieldValue = this.state;
        boolean autoCorrect = this.imeOptions.getAutoCorrect();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        RecordingInputConnection recordingInputConnection = new RecordingInputConnection(textFieldValue, anonymousClass1, autoCorrect);
        this.ics.add(new WeakReference<>(recordingInputConnection));
        return recordingInputConnection;
    }

    public final TextFieldValue getState$ui() {
        return this.state;
    }

    public final View getView() {
        return this.view;
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void hideSoftwareKeyboard() {
        sendInputCommand(TextInputCommand.HideKeyboard);
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    @Deprecated
    public void notifyFocusedRect(androidx.compose.ui.geometry.Rect rect) {
        Rect rect2;
        this.focusedRect = new Rect(MathKt.roundToInt(rect.getLeft()), MathKt.roundToInt(rect.getTop()), MathKt.roundToInt(rect.getRight()), MathKt.roundToInt(rect.getBottom()));
        if (!this.ics.isEmpty() || (rect2 = this.focusedRect) == null) {
            return;
        }
        this.view.requestRectangleOnScreen(new Rect(rect2));
    }

    public final void sendInputCommand(TextInputCommand textInputCommand) {
        this.textInputCommandQueue.add(textInputCommand);
        if (this.frameCallback == null) {
            TextInputServiceAndroid$$ExternalSyntheticLambda0 textInputServiceAndroid$$ExternalSyntheticLambda0 = new TextInputServiceAndroid$$ExternalSyntheticLambda0();
            textInputServiceAndroid$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.inputCommandProcessorExecutor.execute(textInputServiceAndroid$$ExternalSyntheticLambda0);
            this.frameCallback = textInputServiceAndroid$$ExternalSyntheticLambda0;
        }
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void showSoftwareKeyboard() {
        sendInputCommand(TextInputCommand.ShowKeyboard);
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void startInput(TextFieldValue textFieldValue, ImeOptions imeOptions, Function1 function1, Function1 function12) {
        this.editorHasFocus = true;
        this.state = textFieldValue;
        this.imeOptions = imeOptions;
        this.onEditCommand = function1;
        this.onImeActionPerformed = function12;
        sendInputCommand(TextInputCommand.StartInput);
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void stopInput() {
        this.editorHasFocus = false;
        this.onEditCommand = new Function1() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return Unit.INSTANCE;
            }
        };
        this.onImeActionPerformed = new Function1() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid.stopInput.2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                int i = ((ImeAction) obj).value;
                return Unit.INSTANCE;
            }
        };
        this.focusedRect = null;
        sendInputCommand(TextInputCommand.StopInput);
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void updateState(TextFieldValue textFieldValue, TextFieldValue textFieldValue2) {
        boolean z = (TextRange.m4214equalsimpl0(this.state.m4363getSelectiond9O1mEE(), textFieldValue2.m4363getSelectiond9O1mEE()) && Intrinsics.areEqual(this.state.m4362getCompositionMzsxiRA(), textFieldValue2.m4362getCompositionMzsxiRA())) ? false : true;
        this.state = textFieldValue2;
        int size = this.ics.size();
        for (int i = 0; i < size; i++) {
            RecordingInputConnection recordingInputConnection = this.ics.get(i).get();
            if (recordingInputConnection != null) {
                recordingInputConnection.setMTextFieldValue$ui(textFieldValue2);
            }
        }
        this.cursorAnchorInfoController.invalidate();
        if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
            if (z) {
                InputMethodManager inputMethodManager = this.inputMethodManager;
                int iM4218getMinimpl = TextRange.m4218getMinimpl(textFieldValue2.m4363getSelectiond9O1mEE());
                int iM4217getMaximpl = TextRange.m4217getMaximpl(textFieldValue2.m4363getSelectiond9O1mEE());
                TextRange textRangeM4362getCompositionMzsxiRA = this.state.m4362getCompositionMzsxiRA();
                int iM4218getMinimpl2 = textRangeM4362getCompositionMzsxiRA != null ? TextRange.m4218getMinimpl(textRangeM4362getCompositionMzsxiRA.packedValue) : -1;
                TextRange textRangeM4362getCompositionMzsxiRA2 = this.state.m4362getCompositionMzsxiRA();
                ((InputMethodManagerImpl) inputMethodManager).updateSelection(iM4218getMinimpl, iM4217getMaximpl, iM4218getMinimpl2, textRangeM4362getCompositionMzsxiRA2 != null ? TextRange.m4217getMaximpl(textRangeM4362getCompositionMzsxiRA2.packedValue) : -1);
                return;
            }
            return;
        }
        if (textFieldValue != null && (!Intrinsics.areEqual(textFieldValue.getText(), textFieldValue2.getText()) || (TextRange.m4214equalsimpl0(textFieldValue.m4363getSelectiond9O1mEE(), textFieldValue2.m4363getSelectiond9O1mEE()) && !Intrinsics.areEqual(textFieldValue.m4362getCompositionMzsxiRA(), textFieldValue2.m4362getCompositionMzsxiRA())))) {
            ((InputMethodManagerImpl) this.inputMethodManager).restartInput();
            return;
        }
        int size2 = this.ics.size();
        for (int i2 = 0; i2 < size2; i2++) {
            RecordingInputConnection recordingInputConnection2 = this.ics.get(i2).get();
            if (recordingInputConnection2 != null) {
                recordingInputConnection2.updateInputState(this.state, this.inputMethodManager);
            }
        }
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void updateTextLayoutResult(TextFieldValue textFieldValue, OffsetMapping offsetMapping, TextLayoutResult textLayoutResult, Function1 function1, androidx.compose.ui.geometry.Rect rect, androidx.compose.ui.geometry.Rect rect2) {
        this.cursorAnchorInfoController.updateTextLayoutResult(textFieldValue, offsetMapping, textLayoutResult, function1, rect, rect2);
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void startInput() {
        sendInputCommand(TextInputCommand.StartInput);
    }

    public TextInputServiceAndroid(View view, MatrixPositionCalculator matrixPositionCalculator) {
        this(view, matrixPositionCalculator, new InputMethodManagerImpl(view), TextInputServiceAndroid_androidKt.asExecutor(Choreographer.getInstance()));
    }
}
