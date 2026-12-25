package com.android.systemui.qs.pipeline.domain.upgrade;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CustomTileAddedRepositoryUpgrader$upgradeUser$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CustomTileAddedRepositoryUpgrader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTileAddedRepositoryUpgrader$upgradeUser$1(CustomTileAddedRepositoryUpgrader customTileAddedRepositoryUpgrader, Continuation continuation) {
        super(continuation);
        this.this$0 = customTileAddedRepositoryUpgrader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CustomTileAddedRepositoryUpgrader.access$upgradeUser(this.this$0, 0, this);
    }
}
