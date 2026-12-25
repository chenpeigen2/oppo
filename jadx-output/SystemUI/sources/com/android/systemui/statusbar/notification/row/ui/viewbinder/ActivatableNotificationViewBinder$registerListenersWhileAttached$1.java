package com.android.systemui.statusbar.notification.row.ui.viewbinder;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class ActivatableNotificationViewBinder$registerListenersWhileAttached$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ActivatableNotificationViewBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivatableNotificationViewBinder$registerListenersWhileAttached$1(ActivatableNotificationViewBinder activatableNotificationViewBinder, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = activatableNotificationViewBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ActivatableNotificationViewBinder.access$registerListenersWhileAttached(this.this$0, null, null, this);
    }
}
