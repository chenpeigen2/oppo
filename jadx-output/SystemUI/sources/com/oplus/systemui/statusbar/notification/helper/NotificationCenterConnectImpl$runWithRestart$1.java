package com.oplus.systemui.statusbar.notification.helper;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class NotificationCenterConnectImpl$runWithRestart$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NotificationCenterConnectImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationCenterConnectImpl$runWithRestart$1(NotificationCenterConnectImpl notificationCenterConnectImpl, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = notificationCenterConnectImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return NotificationCenterConnectImpl.access$runWithRestart(this.this$0, null, null, this);
    }
}
