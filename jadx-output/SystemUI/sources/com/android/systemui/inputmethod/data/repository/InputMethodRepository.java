package com.android.systemui.inputmethod.data.repository;

import android.os.UserHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface InputMethodRepository {
    Object enabledInputMethods(UserHandle userHandle, boolean z, Continuation continuation);

    Object hideInputMethodPicker(int i, Continuation continuation);

    Flow selectedInputMethodSubtype(UserHandle userHandle);

    Object selectedInputMethodSubtypes(UserHandle userHandle, Continuation continuation);

    Object showInputMethodPicker(boolean z, int i, int i2, Continuation continuation);

    Object toggleInputMethodPicker(boolean z, int i, int i2, Continuation continuation);
}
