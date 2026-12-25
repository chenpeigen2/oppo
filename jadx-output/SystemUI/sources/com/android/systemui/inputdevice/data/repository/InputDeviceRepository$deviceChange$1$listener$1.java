package com.android.systemui.inputdevice.data.repository;

import android.hardware.input.InputManager;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.inputdevice.data.repository.InputDeviceRepository;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class InputDeviceRepository$deviceChange$1$listener$1 implements InputManager.InputDeviceListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Ref$ObjectRef $connectedDevices;
    public /* synthetic */ InputDeviceRepository this$0;

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.Set] */
    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceAdded(int i) {
        Ref$ObjectRef ref$ObjectRef = this.$connectedDevices;
        ref$ObjectRef.element = SetsKt___SetsKt.plus((Set<? extends Integer>) ref$ObjectRef.element, Integer.valueOf(i));
        InputDeviceRepository inputDeviceRepository = this.this$0;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Pair pair = TuplesKt.to(this.$connectedDevices.element, new InputDeviceRepository.DeviceAdded(i));
        inputDeviceRepository.getClass();
        ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, pair, InputDeviceRepository.TAG, "updated state");
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceChanged(int i) {
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.Set] */
    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceRemoved(int i) {
        Ref$ObjectRef ref$ObjectRef = this.$connectedDevices;
        ref$ObjectRef.element = SetsKt___SetsKt.minus((Set<? extends Integer>) ref$ObjectRef.element, Integer.valueOf(i));
        InputDeviceRepository inputDeviceRepository = this.this$0;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        Pair pair = TuplesKt.to(this.$connectedDevices.element, new InputDeviceRepository.DeviceRemoved(i));
        inputDeviceRepository.getClass();
        ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, pair, InputDeviceRepository.TAG, "updated state");
    }
}
