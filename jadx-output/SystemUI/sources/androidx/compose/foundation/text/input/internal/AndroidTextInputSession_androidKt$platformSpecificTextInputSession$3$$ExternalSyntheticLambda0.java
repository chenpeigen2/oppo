package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.foundation.content.internal.ReceiveContentConfiguration;
import androidx.compose.ui.platform.PlatformTextInputMethodRequest;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.input.ImeOptions;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$$ExternalSyntheticLambda0 implements PlatformTextInputMethodRequest {
    public /* synthetic */ TransformedTextFieldState f$0;
    public /* synthetic */ ImeOptions f$1;
    public /* synthetic */ ReceiveContentConfiguration f$2;
    public /* synthetic */ ComposeInputMethodManager f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ CursorAnchorInfoController f$5;
    public /* synthetic */ TextLayoutState f$6;
    public /* synthetic */ Function0 f$7;
    public /* synthetic */ ViewConfiguration f$8;
    public /* synthetic */ Function1 f$9;

    @Override // androidx.compose.ui.platform.PlatformTextInputMethodRequest
    public final InputConnection createInputConnection(EditorInfo editorInfo) {
        TransformedTextFieldState transformedTextFieldState = this.f$0;
        ImeOptions imeOptions = this.f$1;
        ReceiveContentConfiguration receiveContentConfiguration = this.f$2;
        ComposeInputMethodManager composeInputMethodManager = this.f$3;
        Function1 function1 = this.f$4;
        CursorAnchorInfoController cursorAnchorInfoController = this.f$5;
        TextLayoutState textLayoutState = this.f$6;
        Function0 function0 = this.f$7;
        ViewConfiguration viewConfiguration = this.f$8;
        Function1 function12 = this.f$9;
        DefaultImeEditCommandScope defaultImeEditCommandScope = new DefaultImeEditCommandScope(transformedTextFieldState);
        AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1 androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1 = new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1();
        androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1.$imeEditCommandScope = defaultImeEditCommandScope;
        androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1.$state = transformedTextFieldState;
        androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1.$composeImm = composeInputMethodManager;
        androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1.$onImeAction = function1;
        androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1.$receiveContentConfiguration = receiveContentConfiguration;
        androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1.$cursorUpdatesController = cursorAnchorInfoController;
        androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1.$layoutState = textLayoutState;
        androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1.$updateSelectionState = function0;
        androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1.$viewConfiguration = viewConfiguration;
        androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1.$updateTouchMode = function12;
        androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1.$$delegate_0 = defaultImeEditCommandScope;
        VarHandle.storeStoreFence();
        EditorInfo_androidKt.m833updatepLxbY9I(editorInfo, transformedTextFieldState.getVisualText(), transformedTextFieldState.getVisualText().m813getSelectiond9O1mEE(), imeOptions, receiveContentConfiguration != null ? AndroidTextInputSession_androidKt.ALL_MIME_TYPES : null);
        return new StatelessInputConnection(androidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1, editorInfo);
    }
}
