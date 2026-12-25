package com.oplus.systemui.biometrics.ui.binder;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import com.coui.appcompat.lockview.COUISimpleLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnPasswordTextChangeListener implements TextWatcher {
    private final View confirmButton;
    public final boolean isPinFourOrPinSix;
    private final Function0 onFirstInput;
    private final Function1 onSubmit;
    public final int pinLength;
    private final COUISimpleLock simpleLock;

    public OnPasswordTextChangeListener(COUISimpleLock cOUISimpleLock, boolean z, View view, int i, Function1 function1, Function0 function0) {
        this.simpleLock = cOUISimpleLock;
        this.isPinFourOrPinSix = z;
        this.confirmButton = view;
        this.pinLength = i;
        this.onSubmit = function1;
        this.onFirstInput = function0;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int length = editable.length();
        if (this.isPinFourOrPinSix) {
            if (this.pinLength == length) {
                this.onSubmit.invoke(editable);
            }
        } else {
            View view = this.confirmButton;
            if (view != null) {
                view.setEnabled(length >= 4);
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final View getConfirmButton() {
        return this.confirmButton;
    }

    public final Function0 getOnFirstInput() {
        return this.onFirstInput;
    }

    public final Function1 getOnSubmit() {
        return this.onSubmit;
    }

    public final int getPinLength() {
        return this.pinLength;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.isPinFourOrPinSix) {
            int i4 = i3 - i2;
            if (i4 == -1) {
                this.simpleLock.setDeleteLast(true);
            } else if (i4 == 1) {
                this.simpleLock.setOneCode(i3);
            }
        }
        if (!TextUtils.isEmpty(charSequence) && i == 0 && i2 == 0 && i3 == 1) {
            this.onFirstInput.invoke();
        }
    }
}
