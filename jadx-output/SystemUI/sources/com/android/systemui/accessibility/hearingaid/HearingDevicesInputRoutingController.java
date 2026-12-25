package com.android.systemui.accessibility.hearingaid;

import android.content.Context;
import android.media.AudioManager;
import android.util.Log;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.HearingAidAudioRoutingHelper;
import com.android.systemui.R;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class HearingDevicesInputRoutingController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "HearingDevicesInputRoutingController";
    private final AudioManager audioManager;
    private final HearingAidAudioRoutingHelper audioRoutingHelper;
    private final CoroutineDispatcher backgroundDispatcher;
    private final CoroutineScope bgCoroutineScope;
    private CachedBluetoothDevice cachedDevice;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String[] getInputRoutingOptions(Context context) {
            return context.getResources().getStringArray(R.array.hearing_device_input_routing_options);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        HearingDevicesInputRoutingController create(Context context);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface InputRoutingControlAvailableCallback {
        void onResult(boolean z);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InputRoutingValue {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InputRoutingValue[] $VALUES;

        static {
            InputRoutingValue[] inputRoutingValueArr = {new InputRoutingValue("HEARING_DEVICE", 0), new InputRoutingValue("BUILTIN_MIC", 1)};
            $VALUES = inputRoutingValueArr;
            $ENTRIES = EnumEntriesKt.enumEntries(inputRoutingValueArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static InputRoutingValue valueOf(String str) {
            return (InputRoutingValue) Enum.valueOf(InputRoutingValue.class, str);
        }

        public static InputRoutingValue[] values() {
            return (InputRoutingValue[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController$isInputRoutingControlAvailable$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ InputRoutingControlAvailableCallback $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InputRoutingControlAvailableCallback inputRoutingControlAvailableCallback, Continuation continuation) {
            super(2, continuation);
            this.$callback = inputRoutingControlAvailableCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HearingDevicesInputRoutingController.this.new AnonymousClass1(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HearingDevicesInputRoutingController hearingDevicesInputRoutingController = HearingDevicesInputRoutingController.this;
                this.label = 1;
                obj = HearingDevicesInputRoutingController.access$isInputRoutingControlAvailableInternal(hearingDevicesInputRoutingController, this);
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
            this.$callback.onResult(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }
    }

    public HearingDevicesInputRoutingController(Context context, AudioManager audioManager, CoroutineDispatcher coroutineDispatcher) {
        this.audioManager = audioManager;
        this.backgroundDispatcher = coroutineDispatcher;
        this.audioRoutingHelper = new HearingAidAudioRoutingHelper(context);
        this.bgCoroutineScope = CoroutineScopeKt.CoroutineScope(coroutineDispatcher);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$isInputRoutingControlAvailableInternal(com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController.access$isInputRoutingControlAvailableInternal(com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final String[] getInputRoutingOptions(Context context) {
        return Companion.getInputRoutingOptions(context);
    }

    public final int getUserPreferredInputRoutingValue() {
        CachedBluetoothDevice cachedBluetoothDevice = this.cachedDevice;
        if (cachedBluetoothDevice == null) {
            InputRoutingValue[] inputRoutingValueArr = InputRoutingValue.$VALUES;
            return 0;
        }
        if (cachedBluetoothDevice.getDevice().isMicrophonePreferredForCalls()) {
            InputRoutingValue[] inputRoutingValueArr2 = InputRoutingValue.$VALUES;
            return 0;
        }
        InputRoutingValue[] inputRoutingValueArr3 = InputRoutingValue.$VALUES;
        return 1;
    }

    public final void isInputRoutingControlAvailable(InputRoutingControlAvailableCallback inputRoutingControlAvailableCallback) {
        BuildersKt.launch$default(this.bgCoroutineScope, null, null, new AnonymousClass1(inputRoutingControlAvailableCallback, null), 3);
    }

    public final void selectInputRouting(int i) {
        CachedBluetoothDevice cachedBluetoothDevice = this.cachedDevice;
        if (cachedBluetoothDevice == null) {
            return;
        }
        InputRoutingValue[] inputRoutingValueArr = InputRoutingValue.$VALUES;
        boolean z = i == 1;
        if (!this.audioRoutingHelper.setPreferredInputDeviceForCalls(cachedBluetoothDevice, z ? 2 : 0)) {
            Log.d(TAG, "Fail to configure setPreferredInputDeviceForCalls");
        }
        boolean z2 = !z;
        cachedBluetoothDevice.getDevice().setMicrophonePreferredForCalls(z2);
        Set<CachedBluetoothDevice> memberDevice = cachedBluetoothDevice.getMemberDevice();
        memberDevice.getClass();
        if (memberDevice.isEmpty()) {
            return;
        }
        Iterator<T> it = memberDevice.iterator();
        while (it.hasNext()) {
            ((CachedBluetoothDevice) it.next()).getDevice().setMicrophonePreferredForCalls(z2);
        }
    }

    public final void setDevice(CachedBluetoothDevice cachedBluetoothDevice) {
        this.cachedDevice = cachedBluetoothDevice;
    }
}
