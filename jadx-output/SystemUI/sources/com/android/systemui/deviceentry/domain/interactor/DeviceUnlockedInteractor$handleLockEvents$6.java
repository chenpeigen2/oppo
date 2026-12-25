package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class DeviceUnlockedInteractor$handleLockEvents$6 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return DeviceUnlockedInteractor.access$onLockEvent((DeviceUnlockedInteractor) this.receiver, (DeviceUnlockedInteractor.LockEvent) obj, (Continuation) obj2);
    }
}
