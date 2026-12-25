package com.android.compose.gesture;

import com.android.compose.gesture.NestedDraggableNode;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class NestedDraggableNode$NestedScrollController$flingWithOverscroll$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NestedDraggableNode.NestedScrollController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedDraggableNode$NestedScrollController$flingWithOverscroll$1(NestedDraggableNode.NestedScrollController nestedScrollController, Continuation continuation) {
        super(continuation);
        this.this$0 = nestedScrollController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m4945flingWithOverscrollQWom1Mo(0L, this);
    }
}
