package androidx.compose.foundation.text.input.internal;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.platform.PlatformTextInputMethodRequest;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.emoji2.text.EmojiCompat;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LegacyTextInputMethodRequest implements PlatformTextInputMethodRequest {
    private final Lazy baseInputConnection$delegate;
    private final LegacyCursorAnchorInfoController cursorAnchorInfoController;
    private Rect focusedRect;
    private final InputMethodManager inputMethodManager;
    private LegacyTextFieldState legacyTextFieldState;
    private Function1 onEditCommand;
    private Function1 onImeActionPerformed;
    private TextFieldSelectionManager textFieldSelectionManager;
    private final View view;
    private ViewConfiguration viewConfiguration;
    private TextFieldValue state = new TextFieldValue(4, "", TextRange.Companion.m4221getZerod9O1mEE());
    private ImeOptions imeOptions = ImeOptions.Companion.getDefault();
    private List<WeakReference<RecordingInputConnection>> ics = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$createInputConnection$1, reason: invalid class name */
    public final class AnonymousClass1 implements InputEventCallback2 {
        public /* synthetic */ LegacyTextInputMethodRequest this$0;

        @Override // androidx.compose.foundation.text.input.internal.InputEventCallback2
        public final void onConnectionClosed(RecordingInputConnection recordingInputConnection) {
            LegacyTextInputMethodRequest legacyTextInputMethodRequest = this.this$0;
            int size = legacyTextInputMethodRequest.ics.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(((WeakReference) legacyTextInputMethodRequest.ics.get(i)).get(), recordingInputConnection)) {
                    legacyTextInputMethodRequest.ics.remove(i);
                    return;
                }
            }
        }

        @Override // androidx.compose.foundation.text.input.internal.InputEventCallback2
        public final void onEditCommands(List list) {
            this.this$0.onEditCommand.invoke(list);
        }

        @Override // androidx.compose.foundation.text.input.internal.InputEventCallback2
        public final void onKeyEvent(KeyEvent keyEvent) {
            this.this$0.getBaseInputConnection().sendKeyEvent(keyEvent);
        }
    }

    public static BaseInputConnection $r8$lambda$6HRoe4_Gt8HdqYaROehwHxxiIeI(LegacyTextInputMethodRequest legacyTextInputMethodRequest) {
        return new BaseInputConnection(legacyTextInputMethodRequest.view, false);
    }

    public LegacyTextInputMethodRequest(View view, Function1 function1, InputMethodManager inputMethodManager) {
        this.view = view;
        this.inputMethodManager = inputMethodManager;
        final int i = 0;
        this.onEditCommand = new Function1() { // from class: androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        break;
                    default:
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        final int i2 = 1;
        this.onImeActionPerformed = new Function1() { // from class: androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        break;
                    default:
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LegacyTextInputMethodRequest$$ExternalSyntheticLambda2 legacyTextInputMethodRequest$$ExternalSyntheticLambda2 = new LegacyTextInputMethodRequest$$ExternalSyntheticLambda2();
        legacyTextInputMethodRequest$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.baseInputConnection$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) legacyTextInputMethodRequest$$ExternalSyntheticLambda2);
        this.cursorAnchorInfoController = new LegacyCursorAnchorInfoController(function1, inputMethodManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection getBaseInputConnection() {
        return (BaseInputConnection) this.baseInputConnection$delegate.getValue();
    }

    @Override // androidx.compose.ui.platform.PlatformTextInputMethodRequest
    public RecordingInputConnection createInputConnection(EditorInfo editorInfo) {
        EditorInfo_androidKt.m833updatepLxbY9I(editorInfo, this.state.getText(), this.state.m4363getSelectiond9O1mEE(), this.imeOptions, null);
        int i = LegacyPlatformTextInputServiceAdapter_androidKt.$r8$clinit;
        if (EmojiCompat.isConfigured()) {
            EmojiCompat.get().updateEditorInfo(editorInfo);
        }
        TextFieldValue textFieldValue = this.state;
        boolean autoCorrect = this.imeOptions.getAutoCorrect();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        RecordingInputConnection recordingInputConnection = new RecordingInputConnection(textFieldValue, anonymousClass1, autoCorrect, this.legacyTextFieldState, this.textFieldSelectionManager, this.viewConfiguration);
        this.ics.add(new WeakReference<>(recordingInputConnection));
        return recordingInputConnection;
    }

    public final Rect getFocusedRect$foundation() {
        return this.focusedRect;
    }

    public final TextFieldValue getState() {
        return this.state;
    }

    public final View getView() {
        return this.view;
    }

    public final void notifyFocusedRect(androidx.compose.ui.geometry.Rect rect) {
        Rect rect2;
        this.focusedRect = new Rect(MathKt.roundToInt(rect.getLeft()), MathKt.roundToInt(rect.getTop()), MathKt.roundToInt(rect.getRight()), MathKt.roundToInt(rect.getBottom()));
        if (!this.ics.isEmpty() || (rect2 = this.focusedRect) == null) {
            return;
        }
        this.view.requestRectangleOnScreen(new Rect(rect2));
    }

    public final void setFocusedRect$foundation(Rect rect) {
        this.focusedRect = rect;
    }

    public final void startInput(TextFieldValue textFieldValue, LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode legacyPlatformTextInputNode, ImeOptions imeOptions, Function1 function1, Function1 function12) {
        this.state = textFieldValue;
        this.imeOptions = imeOptions;
        this.onEditCommand = function1;
        this.onImeActionPerformed = function12;
        this.legacyTextFieldState = legacyPlatformTextInputNode != null ? legacyPlatformTextInputNode.getLegacyTextFieldState() : null;
        this.textFieldSelectionManager = legacyPlatformTextInputNode != null ? legacyPlatformTextInputNode.getTextFieldSelectionManager() : null;
        this.viewConfiguration = legacyPlatformTextInputNode != null ? legacyPlatformTextInputNode.getViewConfiguration() : null;
    }

    public final void updateState(TextFieldValue textFieldValue, TextFieldValue textFieldValue2) {
        boolean z = (TextRange.m4214equalsimpl0(this.state.m4363getSelectiond9O1mEE(), textFieldValue2.m4363getSelectiond9O1mEE()) && Intrinsics.areEqual(this.state.m4362getCompositionMzsxiRA(), textFieldValue2.m4362getCompositionMzsxiRA())) ? false : true;
        this.state = textFieldValue2;
        int size = this.ics.size();
        for (int i = 0; i < size; i++) {
            RecordingInputConnection recordingInputConnection = this.ics.get(i).get();
            if (recordingInputConnection != null) {
                recordingInputConnection.setTextFieldValue$foundation(textFieldValue2);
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

    public final void updateTextLayoutResult(TextFieldValue textFieldValue, OffsetMapping offsetMapping, TextLayoutResult textLayoutResult, androidx.compose.ui.geometry.Rect rect, androidx.compose.ui.geometry.Rect rect2) {
        this.cursorAnchorInfoController.updateTextLayoutResult(textFieldValue, offsetMapping, textLayoutResult, rect, rect2);
    }
}
