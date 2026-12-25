package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data;

import android.view.InputDevice;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusShortcutInputDeviceRepository$activeInputDevice$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ OplusShortcutState $state;
    int label;
    final /* synthetic */ OplusShortcutInputDeviceRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusShortcutInputDeviceRepository$activeInputDevice$1$1(OplusShortcutState oplusShortcutState, OplusShortcutInputDeviceRepository oplusShortcutInputDeviceRepository, Continuation continuation) {
        super(2, continuation);
        this.$state = oplusShortcutState;
        this.this$0 = oplusShortcutInputDeviceRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusShortcutInputDeviceRepository$activeInputDevice$1$1(this.$state, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusShortcutInputDeviceRepository$activeInputDevice$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int deviceId = ((OplusShortcutState.Active) this.$state).getDeviceId();
            OplusShortcutInputDeviceRepository oplusShortcutInputDeviceRepository = this.this$0;
            if (deviceId >= 0) {
                return oplusShortcutInputDeviceRepository.inputManager.getInputDevice(((OplusShortcutState.Active) this.$state).getDeviceId());
            }
            this.label = 1;
            obj = BuildersKt.withContext(oplusShortcutInputDeviceRepository.backgroundContext, new OplusShortcutInputDeviceRepository$findPhysicalKeyboard$2(oplusShortcutInputDeviceRepository, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return (InputDevice) obj;
    }
}
