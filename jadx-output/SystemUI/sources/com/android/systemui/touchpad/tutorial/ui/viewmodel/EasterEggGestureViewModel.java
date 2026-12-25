package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.gesture.TouchpadEventsFilterKt;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class EasterEggGestureViewModel implements Consumer {
    private final Channel easterEggFinished;
    private final Flow easterEggTriggered;
    private final Flow gestureDone;
    private final GestureRecognizerAdapter gestureRecognizer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Event {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class GestureFinished implements Event {
            public static final GestureFinished INSTANCE = new GestureFinished();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof GestureFinished);
            }

            public final int hashCode() {
                return -909786848;
            }

            public String toString() {
                return "GestureFinished";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class StateRestarted implements Event {
            public static final StateRestarted INSTANCE = new StateRestarted();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof StateRestarted);
            }

            public final int hashCode() {
                return 425467000;
            }

            public String toString() {
                return "StateRestarted";
            }
        }
    }

    public EasterEggGestureViewModel(GestureRecognizerAdapter gestureRecognizerAdapter) {
        this.gestureRecognizer = gestureRecognizerAdapter;
        Flow gestureState = gestureRecognizerAdapter.getGestureState();
        EasterEggGestureViewModel$special$$inlined$map$2 easterEggGestureViewModel$special$$inlined$map$2 = new EasterEggGestureViewModel$special$$inlined$map$2(1);
        easterEggGestureViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = gestureState;
        VarHandle.storeStoreFence();
        this.gestureDone = easterEggGestureViewModel$special$$inlined$map$2;
        Channel channelChannel$default = ChannelKt.Channel$default(0, 7, null);
        this.easterEggFinished = channelChannel$default;
        EasterEggGestureViewModel$special$$inlined$map$2 easterEggGestureViewModel$special$$inlined$map$22 = new EasterEggGestureViewModel$special$$inlined$map$2(3);
        easterEggGestureViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = easterEggGestureViewModel$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        Flow flowReceiveAsFlow = FlowKt.receiveAsFlow(channelChannel$default);
        EasterEggGestureViewModel$special$$inlined$map$2 easterEggGestureViewModel$special$$inlined$map$23 = new EasterEggGestureViewModel$special$$inlined$map$2(0);
        easterEggGestureViewModel$special$$inlined$map$23.$this_unsafeTransform$inlined = flowReceiveAsFlow;
        VarHandle.storeStoreFence();
        Flow flowMerge = FlowKt.merge(easterEggGestureViewModel$special$$inlined$map$22, easterEggGestureViewModel$special$$inlined$map$23);
        EasterEggGestureViewModel$special$$inlined$map$2 easterEggGestureViewModel$special$$inlined$map$24 = new EasterEggGestureViewModel$special$$inlined$map$2(2);
        easterEggGestureViewModel$special$$inlined$map$24.$this_unsafeTransform$inlined = flowMerge;
        VarHandle.storeStoreFence();
        this.easterEggTriggered = FlowKt.onStart(easterEggGestureViewModel$special$$inlined$map$24, new EasterEggGestureViewModel$easterEggTriggered$4(2, null));
    }

    public final Flow getEasterEggTriggered() {
        return this.easterEggTriggered;
    }

    public final GestureRecognizerAdapter getGestureRecognizer() {
        return this.gestureRecognizer;
    }

    public final void onEasterEggFinished() {
        this.easterEggFinished.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }

    @Override // java.util.function.Consumer
    public void accept(MotionEvent motionEvent) {
        TouchpadEventsFilterKt.handleTouchpadMotionEvent(this.gestureRecognizer, motionEvent);
    }
}
