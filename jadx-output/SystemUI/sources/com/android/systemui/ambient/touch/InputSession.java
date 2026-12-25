package com.android.systemui.ambient.touch;

import android.os.Looper;
import android.view.Choreographer;
import android.view.GestureDetector;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class InputSession {
    public final GestureDetector mGestureDetector;
    public final InputChannelCompat$InputEventReceiver mInputEventReceiver;
    public final InputMonitorCompat mInputMonitor;
    public boolean mPilfering;

    public InputSession(InputMonitorCompat inputMonitorCompat, GestureDetector gestureDetector, InputChannelCompat$InputEventListener inputChannelCompat$InputEventListener, Choreographer choreographer, Looper looper, boolean z) {
        this.mInputMonitor = inputMonitorCompat;
        this.mGestureDetector = gestureDetector;
        InputSession$$ExternalSyntheticLambda0 inputSession$$ExternalSyntheticLambda0 = new InputSession$$ExternalSyntheticLambda0();
        inputSession$$ExternalSyntheticLambda0.f$0 = this;
        inputSession$$ExternalSyntheticLambda0.f$1 = inputChannelCompat$InputEventListener;
        inputSession$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        this.mInputEventReceiver = inputMonitorCompat.getInputReceiver(looper, choreographer, inputSession$$ExternalSyntheticLambda0);
    }
}
