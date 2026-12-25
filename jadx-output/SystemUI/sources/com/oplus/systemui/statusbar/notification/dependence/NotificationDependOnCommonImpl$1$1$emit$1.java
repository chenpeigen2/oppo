package com.oplus.systemui.statusbar.notification.dependence;

import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommonImpl;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class NotificationDependOnCommonImpl$1$1$emit$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NotificationDependOnCommonImpl.AnonymousClass1.C09071 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationDependOnCommonImpl$1$1$emit$1(NotificationDependOnCommonImpl.AnonymousClass1.C09071 c09071, Continuation continuation) {
        super(continuation);
        this.this$0 = c09071;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(0, this);
    }
}
