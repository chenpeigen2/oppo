package com.android.wm.shell.pip.phone;

import android.view.InputEvent;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.pip.IPipAnimationListener;
import com.android.wm.shell.pip.phone.PipInputConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda5 implements PipInputConsumer.InputListener, PipInputConsumer.RegistrationListener, SingleInstanceRemoteListener.RemoteCall {
    public /* synthetic */ Object f$0;

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public void accept(Object obj) {
        ((IPipAnimationListener) obj).onPipResourceDimensionsChanged((IPipAnimationListener.PipResources) this.f$0);
    }

    @Override // com.android.wm.shell.pip.phone.PipInputConsumer.InputListener
    public boolean onInputEvent(InputEvent inputEvent) {
        return ((PipTouchHandler) this.f$0).handleTouchEvent(inputEvent);
    }

    @Override // com.android.wm.shell.pip.phone.PipInputConsumer.RegistrationListener
    public void onRegistrationChanged(boolean z) {
        ((PipTouchHandler) this.f$0).onRegistrationChanged(z);
    }
}
