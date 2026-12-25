package com.oplus.systemui.notification.row.oplusgroup;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class GroupIconManager$loadUseAppIconInfo$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GroupIconManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupIconManager$loadUseAppIconInfo$1(GroupIconManager groupIconManager, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = groupIconManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return GroupIconManager.access$loadUseAppIconInfo(this.this$0, null, null, this);
    }
}
