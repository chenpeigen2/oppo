package com.android.systemui.dreams.ui.viewmodel;

import android.content.ComponentName;
import com.android.systemui.dreams.shared.model.DreamItemModel;
import com.android.systemui.dreams.shared.model.DreamPlaylistModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DreamEdgeSwipeViewModel$waitForDreamSwitch$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ComponentName $targetComponentName;
    int label;
    final /* synthetic */ DreamEdgeSwipeViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.ui.viewmodel.DreamEdgeSwipeViewModel$waitForDreamSwitch$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ComponentName $targetComponentName;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComponentName componentName, Continuation continuation) {
            super(2, continuation);
            this.$targetComponentName = componentName;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$targetComponentName, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((DreamPlaylistModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DreamPlaylistModel dreamPlaylistModel = (DreamPlaylistModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DreamItemModel activeDream = dreamPlaylistModel.getActiveDream();
            return Boxing.boxBoolean(Intrinsics.areEqual(activeDream != null ? activeDream.getComponentName() : null, this.$targetComponentName));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DreamEdgeSwipeViewModel$waitForDreamSwitch$2(DreamEdgeSwipeViewModel dreamEdgeSwipeViewModel, ComponentName componentName, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dreamEdgeSwipeViewModel;
        this.$targetComponentName = componentName;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DreamEdgeSwipeViewModel$waitForDreamSwitch$2(this.this$0, this.$targetComponentName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DreamEdgeSwipeViewModel$waitForDreamSwitch$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Flow dreamState = this.this$0.interactor.getDreamState();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$targetComponentName, null);
        this.label = 1;
        Object objFirst = FlowKt.first(dreamState, anonymousClass1, this);
        return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
    }
}
