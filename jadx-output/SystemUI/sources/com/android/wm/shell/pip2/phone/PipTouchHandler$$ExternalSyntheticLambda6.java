package com.android.wm.shell.pip2.phone;

import android.view.InputEvent;
import com.android.wm.shell.pip2.phone.PipAccessibilityInteractionConnection;
import com.android.wm.shell.pip2.phone.PipInputConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PipTouchHandler$$ExternalSyntheticLambda6 implements PipInputConsumer.RegistrationListener, PipInputConsumer.InputListener, PipAccessibilityInteractionConnection.AccessibilityCallbacks {
    public /* synthetic */ PipTouchHandler f$0;

    @Override // com.android.wm.shell.pip2.phone.PipAccessibilityInteractionConnection.AccessibilityCallbacks
    public void onAccessibilityShowMenu() {
        this.f$0.onAccessibilityShowMenu();
    }

    @Override // com.android.wm.shell.pip2.phone.PipInputConsumer.InputListener
    public boolean onInputEvent(InputEvent inputEvent) {
        return this.f$0.handleTouchEvent(inputEvent);
    }

    @Override // com.android.wm.shell.pip2.phone.PipInputConsumer.RegistrationListener
    public void onRegistrationChanged(boolean z) {
        this.f$0.onRegistrationChanged(z);
    }
}
