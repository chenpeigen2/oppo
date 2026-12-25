package com.android.systemui.statusbar.gesture;

import android.os.Looper;
import android.view.Choreographer;
import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class GenericGestureDetector {
    private final Map<String, Function1> callbacks = new LinkedHashMap();
    public final int displayId;
    private InputMonitorCompat inputMonitor;
    private InputChannelCompat$InputEventReceiver inputReceiver;
    private final String tag;

    public GenericGestureDetector(String str, int i) {
        this.tag = str;
        this.displayId = i;
    }

    public final void addOnGestureDetectedCallback(String str, Function1 function1) {
        synchronized (this.callbacks) {
            boolean zIsEmpty = this.callbacks.isEmpty();
            this.callbacks.put(str, function1);
            if (zIsEmpty) {
                startGestureListening$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            }
        }
    }

    public final void onGestureDetected$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(MotionEvent motionEvent) {
        ArrayList arrayList;
        synchronized (this.callbacks) {
            arrayList = new ArrayList(this.callbacks.values());
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Function1) obj).invoke(motionEvent);
        }
    }

    public abstract void onInputEvent(InputEvent inputEvent);

    public final void removeOnGestureDetectedCallback(String str) {
        synchronized (this.callbacks) {
            this.callbacks.remove(str);
            if (this.callbacks.isEmpty()) {
                stopGestureListening$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            }
        }
    }

    public void startGestureListening$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        stopGestureListening$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        InputMonitorCompat inputMonitorCompat = new InputMonitorCompat(this.tag, this.displayId);
        Looper mainLooper = Looper.getMainLooper();
        Choreographer choreographer = Choreographer.getInstance();
        GenericGestureDetector$startGestureListening$1$1 genericGestureDetector$startGestureListening$1$1 = new GenericGestureDetector$startGestureListening$1$1();
        genericGestureDetector$startGestureListening$1$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        this.inputReceiver = inputMonitorCompat.getInputReceiver(mainLooper, choreographer, genericGestureDetector$startGestureListening$1$1);
        this.inputMonitor = inputMonitorCompat;
    }

    public void stopGestureListening$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        InputMonitorCompat inputMonitorCompat = this.inputMonitor;
        if (inputMonitorCompat != null) {
            this.inputMonitor = null;
            inputMonitorCompat.dispose();
        }
        InputChannelCompat$InputEventReceiver inputChannelCompat$InputEventReceiver = this.inputReceiver;
        if (inputChannelCompat$InputEventReceiver != null) {
            this.inputReceiver = null;
            inputChannelCompat$InputEventReceiver.dispose();
        }
    }
}
