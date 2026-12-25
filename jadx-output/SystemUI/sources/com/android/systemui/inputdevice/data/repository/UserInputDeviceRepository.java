package com.android.systemui.inputdevice.data.repository;

import com.android.systemui.inputdevice.data.model.UserDeviceConnectionStatus;
import com.android.systemui.keyboard.data.repository.KeyboardRepository;
import com.android.systemui.touchpad.data.repository.TouchpadRepository;
import com.android.systemui.user.data.repository.UserRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserInputDeviceRepository {
    private final CoroutineDispatcher backgroundDispatcher;
    private final Flow isAnyKeyboardConnectedForUser;
    private final Flow isAnyTouchpadConnectedForUser;
    private final Flow selectedUserId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.data.repository.UserInputDeviceRepository$isAnyKeyboardConnectedForUser$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ int I$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            int iIntValue = ((Number) obj2).intValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.I$0 = iIntValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            int i = this.I$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new UserDeviceConnectionStatus(z, i);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.data.repository.UserInputDeviceRepository$isAnyTouchpadConnectedForUser$1, reason: invalid class name and case insensitive filesystem */
    final class C13371 extends SuspendLambda implements Function3 {
        /* synthetic */ int I$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            int iIntValue = ((Number) obj2).intValue();
            C13371 c13371 = new C13371(3, (Continuation) obj3);
            c13371.Z$0 = zBooleanValue;
            c13371.I$0 = iIntValue;
            return c13371.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            int i = this.I$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new UserDeviceConnectionStatus(z, i);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public UserInputDeviceRepository(CoroutineDispatcher coroutineDispatcher, KeyboardRepository keyboardRepository, TouchpadRepository touchpadRepository, UserRepository userRepository) {
        this.backgroundDispatcher = coroutineDispatcher;
        StateFlow selectedUser = userRepository.getSelectedUser();
        UserInputDeviceRepository$special$$inlined$map$1 userInputDeviceRepository$special$$inlined$map$1 = new UserInputDeviceRepository$special$$inlined$map$1(1);
        userInputDeviceRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = selectedUser;
        VarHandle.storeStoreFence();
        UserInputDeviceRepository$special$$inlined$map$1 userInputDeviceRepository$special$$inlined$map$12 = new UserInputDeviceRepository$special$$inlined$map$1(0);
        userInputDeviceRepository$special$$inlined$map$12.$this_unsafeTransform$inlined = userInputDeviceRepository$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.selectedUserId = userInputDeviceRepository$special$$inlined$map$12;
        this.isAnyKeyboardConnectedForUser = FlowKt.flowOn(FlowKt.flowCombine(keyboardRepository.isAnyKeyboardConnected(), userInputDeviceRepository$special$$inlined$map$12, new AnonymousClass1(3, null)), coroutineDispatcher);
        this.isAnyTouchpadConnectedForUser = FlowKt.flowOn(FlowKt.flowCombine(touchpadRepository.isAnyTouchpadConnected(), userInputDeviceRepository$special$$inlined$map$12, new C13371(3, null)), coroutineDispatcher);
    }

    public final Flow isAnyKeyboardConnectedForUser() {
        return this.isAnyKeyboardConnectedForUser;
    }

    public final Flow isAnyTouchpadConnectedForUser() {
        return this.isAnyTouchpadConnectedForUser;
    }
}
