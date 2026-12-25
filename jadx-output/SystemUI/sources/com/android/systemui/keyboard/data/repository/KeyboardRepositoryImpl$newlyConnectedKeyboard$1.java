package com.android.systemui.keyboard.data.repository;

import com.android.systemui.inputdevice.data.repository.InputDeviceRepository;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyboardRepositoryImpl$newlyConnectedKeyboard$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ KeyboardRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardRepositoryImpl$newlyConnectedKeyboard$1(KeyboardRepositoryImpl keyboardRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyboardRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyboardRepositoryImpl$newlyConnectedKeyboard$1 keyboardRepositoryImpl$newlyConnectedKeyboard$1 = new KeyboardRepositoryImpl$newlyConnectedKeyboard$1(this.this$0, continuation);
        keyboardRepositoryImpl$newlyConnectedKeyboard$1.L$0 = obj;
        return keyboardRepositoryImpl$newlyConnectedKeyboard$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyboardRepositoryImpl$newlyConnectedKeyboard$1) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair = (Pair) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Collection collection = (Collection) pair.component1();
        InputDeviceRepository.DeviceChange deviceChange = (InputDeviceRepository.DeviceChange) pair.component2();
        if (!Intrinsics.areEqual(deviceChange, InputDeviceRepository.FreshStart.INSTANCE)) {
            if (deviceChange instanceof InputDeviceRepository.DeviceAdded) {
                InputDeviceRepository.DeviceAdded deviceAdded = (InputDeviceRepository.DeviceAdded) deviceChange;
                return KeyboardRepositoryImpl.access$isPhysicalFullKeyboard(this.this$0, deviceAdded.getDeviceId()) ? FlowKt.flowOf(Boxing.boxInt(deviceAdded.getDeviceId())) : FlowKt.emptyFlow();
            }
            if (deviceChange instanceof InputDeviceRepository.DeviceRemoved) {
                return FlowKt.emptyFlow();
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        KeyboardRepositoryImpl keyboardRepositoryImpl = this.this$0;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : collection) {
            if (KeyboardRepositoryImpl.access$isPhysicalFullKeyboard(keyboardRepositoryImpl, ((Number) obj2).intValue())) {
                arrayList.add(obj2);
            }
        }
        return FlowKt.asFlow(arrayList);
    }
}
