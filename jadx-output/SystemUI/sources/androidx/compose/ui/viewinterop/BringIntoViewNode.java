package androidx.compose.ui.viewinterop;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.relocation.BringIntoViewModifierNodeKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BringIntoViewNode extends Modifier.Node {
    private Function1 onRequesterReady;
    private final Function1 requester = new Function1() { // from class: androidx.compose.ui.viewinterop.BringIntoViewNode$requester$1

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.ui.viewinterop.BringIntoViewNode$requester$1$1, reason: invalid class name */
        /* loaded from: classes5.dex */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Rect $rect;
            int label;
            final /* synthetic */ BringIntoViewNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(BringIntoViewNode bringIntoViewNode, Rect rect, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bringIntoViewNode;
                this.$rect = rect;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$rect, continuation);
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
                    BringIntoViewNode bringIntoViewNode = this.this$0;
                    final Rect rect = this.$rect;
                    Function0 function0 = new Function0() { // from class: androidx.compose.ui.viewinterop.BringIntoViewNode.requester.1.1.1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return rect;
                        }
                    };
                    this.label = 1;
                    if (BringIntoViewModifierNodeKt.bringIntoView(bringIntoViewNode, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Rect rect = (Rect) obj;
            BringIntoViewNode bringIntoViewNode = this.this$0;
            if (bringIntoViewNode.isAttached) {
                BuildersKt.launch$default(bringIntoViewNode.getCoroutineScope(), null, null, new AnonymousClass1(this.this$0, rect, null), 3);
            }
            return Unit.INSTANCE;
        }
    };

    public BringIntoViewNode(Function1 function1) {
        this.onRequesterReady = function1;
    }

    public final Function1 getOnRequesterReady() {
        return this.onRequesterReady;
    }

    public final Function1 getRequester() {
        return this.requester;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.onRequesterReady.invoke(this.requester);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.onRequesterReady.invoke(null);
    }

    public final void setOnRequesterReady(Function1 function1) {
        this.onRequesterReady = function1;
    }

    public final void update(Function1 function1) {
        this.onRequesterReady = function1;
        if (this.isAttached) {
            function1.invoke(this.requester);
        }
    }
}
