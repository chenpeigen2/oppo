package com.android.systemui.qs.tiles;

import android.os.UserHandle;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.flashlight.domain.interactor.FlashlightTileUserActionInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class FlashlightTileWithLevel$handleAction$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ QSTileUserAction $action;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FlashlightTileWithLevel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashlightTileWithLevel$handleAction$1(FlashlightTileWithLevel flashlightTileWithLevel, QSTileUserAction qSTileUserAction, Continuation continuation) {
        super(2, continuation);
        this.this$0 = flashlightTileWithLevel;
        this.$action = qSTileUserAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FlashlightTileWithLevel$handleAction$1(this.this$0, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlashlightTileWithLevel$handleAction$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlashlightModel currentTileModel = this.this$0.dataInteractor.getCurrentTileModel();
            UserHandle userHandleOf = UserHandle.of(this.this$0.getCurrentTileUser());
            userHandleOf.getClass();
            QSTileInput qSTileInput = new QSTileInput(userHandleOf, this.$action, currentTileModel);
            FlashlightTileUserActionInteractor flashlightTileUserActionInteractor = this.this$0.userActionInteractor;
            this.L$0 = SpillingKt.nullOutSpilledVariable(currentTileModel);
            this.L$1 = SpillingKt.nullOutSpilledVariable(userHandleOf);
            this.L$2 = SpillingKt.nullOutSpilledVariable(qSTileInput);
            this.label = 1;
            if (flashlightTileUserActionInteractor.handleInput(qSTileInput, this) == coroutine_suspended) {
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
