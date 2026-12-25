package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class EditTileKt$TileGridCell$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $onResize;
    final /* synthetic */ ResizingState $resizingState;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$1$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onResize;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$onResize = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onResize, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((ResizingState.ResizeOperation.TemporaryResizeOperation) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResizingState.ResizeOperation.TemporaryResizeOperation temporaryResizeOperation = (ResizingState.ResizeOperation.TemporaryResizeOperation) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.$onResize.invoke(temporaryResizeOperation);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$1$1$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onResize;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$onResize = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$onResize, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((ResizingState.ResizeOperation.FinalResizeOperation) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResizingState.ResizeOperation.FinalResizeOperation finalResizeOperation = (ResizingState.ResizeOperation.FinalResizeOperation) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.$onResize.invoke(finalResizeOperation);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTileKt$TileGridCell$1$1(ResizingState resizingState, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$resizingState = resizingState;
        this.$onResize = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EditTileKt$TileGridCell$1$1 editTileKt$TileGridCell$1$1 = new EditTileKt$TileGridCell$1$1(this.$resizingState, this.$onResize, continuation);
        editTileKt$TileGridCell$1$1.L$0 = obj;
        return editTileKt$TileGridCell$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditTileKt$TileGridCell$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ResizingState resizingState = this.$resizingState;
        EditTileKt$TileGridCell$1$1$$ExternalSyntheticLambda0 editTileKt$TileGridCell$1$1$$ExternalSyntheticLambda0 = new EditTileKt$TileGridCell$1$1$$ExternalSyntheticLambda0(0);
        editTileKt$TileGridCell$1$1$$ExternalSyntheticLambda0.f$0 = resizingState;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(SnapshotStateKt.snapshotFlow(editTileKt$TileGridCell$1$1$$ExternalSyntheticLambda0), new AnonymousClass2(this.$onResize, null)), coroutineScope);
        ResizingState resizingState2 = this.$resizingState;
        EditTileKt$TileGridCell$1$1$$ExternalSyntheticLambda0 editTileKt$TileGridCell$1$1$$ExternalSyntheticLambda02 = new EditTileKt$TileGridCell$1$1$$ExternalSyntheticLambda0(1);
        editTileKt$TileGridCell$1$1$$ExternalSyntheticLambda02.f$0 = resizingState2;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(SnapshotStateKt.snapshotFlow(editTileKt$TileGridCell$1$1$$ExternalSyntheticLambda02), new AnonymousClass4(this.$onResize, null)), coroutineScope);
        return Unit.INSTANCE;
    }
}
