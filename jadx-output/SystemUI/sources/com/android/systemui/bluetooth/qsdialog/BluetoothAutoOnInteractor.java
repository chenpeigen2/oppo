package com.android.systemui.bluetooth.qsdialog;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothAutoOnInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BluetoothAutoOnInteractor";
    private final BluetoothAutoOnRepository bluetoothAutoOnRepository;
    private final Flow isEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor$setEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BluetoothAutoOnInteractor.this.setEnabled(false, this);
        }
    }

    public BluetoothAutoOnInteractor(BluetoothAutoOnRepository bluetoothAutoOnRepository) {
        this.bluetoothAutoOnRepository = bluetoothAutoOnRepository;
        this.isEnabled = bluetoothAutoOnRepository.isAutoOn$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
    }

    public final Object isAutoOnSupported(Continuation continuation) {
        return this.bluetoothAutoOnRepository.isAutoOnSupported(continuation);
    }

    public final Flow isEnabled() {
        return this.isEnabled;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r5.setAutoOn(r6, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setEnabled(boolean r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor$setEnabled$1 r0 = (com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor$setEnabled$1 r0 = new com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor$setEnabled$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L66
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L33:
            boolean r6 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L47
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.Z$0 = r6
            r0.label = r4
            java.lang.Object r7 = r5.isAutoOnSupported(r0)
            if (r7 != r1) goto L47
            goto L65
        L47:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L59
            java.lang.String r5 = "BluetoothAutoOnInteractor"
            java.lang.String r6 = "Trying to set toggle value while feature not available."
            android.util.Log.e(r5, r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L59:
            com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnRepository r5 = r5.bluetoothAutoOnRepository
            r0.Z$0 = r6
            r0.label = r3
            java.lang.Object r5 = r5.setAutoOn(r6, r0)
            if (r5 != r1) goto L66
        L65:
            return r1
        L66:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor.setEnabled(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
