package com.oplus.systemui.keyguard.presentation.view;

import com.oplus.keyguard.security.widget.PinSimpleLockInputWidget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PresentationFixedPinView$setPasswordEntryEnabled$1$1 implements Runnable {
    public /* synthetic */ PinSimpleLockInputWidget $it;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$it.hasFocus()) {
            return;
        }
        this.$it.requestFocus();
    }
}
