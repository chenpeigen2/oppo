package com.android.systemui.shared.hardware;

import android.hardware.input.InputManager;
import android.view.InputDevice;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class InputManagerKt {
    public static final InputDevice findInputDevice(InputManager inputManager, Function1 function1) {
        Object next;
        Iterator<Object> it = getInputDeviceSequence(inputManager).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Boolean) function1.invoke((InputDevice) next)).booleanValue()) {
                break;
            }
        }
        return (InputDevice) next;
    }

    public static final Sequence getInputDeviceSequence(InputManager inputManager) {
        Sequence sequenceAsSequence = ArraysKt___ArraysKt.asSequence(inputManager.getInputDeviceIds());
        InputManagerKt$$ExternalSyntheticLambda3 inputManagerKt$$ExternalSyntheticLambda3 = new InputManagerKt$$ExternalSyntheticLambda3();
        inputManagerKt$$ExternalSyntheticLambda3.f$0 = inputManager;
        VarHandle.storeStoreFence();
        return SequencesKt___SequencesKt.mapNotNull(sequenceAsSequence, inputManagerKt$$ExternalSyntheticLambda3);
    }

    public static final boolean hasAnyStylusSource(InputManager inputManager) {
        return hasInputDevice(inputManager, new InputManagerKt$$ExternalSyntheticLambda0(2));
    }

    public static final boolean hasExternalStylusSource(InputManager inputManager) {
        return hasInputDevice(inputManager, new InputManagerKt$$ExternalSyntheticLambda0(1));
    }

    public static final boolean hasInputDevice(InputManager inputManager, Function1 function1) {
        Iterator<Object> it = getInputDeviceSequence(inputManager).iterator();
        while (it.hasNext()) {
            if (((Boolean) function1.invoke((InputDevice) it.next())).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean hasInternalStylusSource(InputManager inputManager) {
        return hasInputDevice(inputManager, new InputManagerKt$$ExternalSyntheticLambda0(0));
    }
}
