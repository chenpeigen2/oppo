package com.android.systemui.common.ui.compose;

import android.os.UserHandle;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.platform.PlatformTextInputMethodRequest;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SelectedUserAwareInputConnectionKt$SelectedUserAwareInputConnection$1$1$modifiedRequest$1 implements PlatformTextInputMethodRequest {
    public /* synthetic */ PlatformTextInputMethodRequest $request;
    public /* synthetic */ int $selectedUserId;

    @Override // androidx.compose.ui.platform.PlatformTextInputMethodRequest
    public final InputConnection createInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionCreateInputConnection = this.$request.createInputConnection(editorInfo);
        editorInfo.targetInputMethodUser = UserHandle.of(this.$selectedUserId);
        return inputConnectionCreateInputConnection;
    }
}
