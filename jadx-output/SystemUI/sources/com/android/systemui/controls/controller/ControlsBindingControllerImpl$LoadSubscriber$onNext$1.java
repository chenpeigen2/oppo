package com.android.systemui.controls.controller;

import android.os.IBinder;
import android.service.controls.Control;
import android.service.controls.IControlsSubscription;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsBindingControllerImpl$LoadSubscriber$onNext$1 implements Runnable {
    public /* synthetic */ Control $c;
    public /* synthetic */ IBinder $token;
    public /* synthetic */ ControlsBindingControllerImpl.LoadSubscriber this$0;
    public /* synthetic */ ControlsBindingControllerImpl this$1;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.isTerminated.get()) {
            return;
        }
        this.this$0.getLoadedControls().add(this.$c);
        if (this.this$0.getLoadedControls().size() >= this.this$0.getRequestLimit()) {
            ControlsBindingControllerImpl.LoadSubscriber loadSubscriber = this.this$0;
            ControlsBindingControllerImpl controlsBindingControllerImpl = this.this$1;
            IBinder iBinder = this.$token;
            ArrayList<Control> loadedControls = loadSubscriber.getLoadedControls();
            IControlsSubscription iControlsSubscription = this.this$0.subscription;
            if (iControlsSubscription == null) {
                iControlsSubscription = null;
            }
            loadSubscriber.maybeTerminateAndRun(new ControlsBindingControllerImpl.OnCancelAndLoadRunnable(controlsBindingControllerImpl, iBinder, loadedControls, iControlsSubscription, this.this$0.getCallback()));
        }
    }
}
