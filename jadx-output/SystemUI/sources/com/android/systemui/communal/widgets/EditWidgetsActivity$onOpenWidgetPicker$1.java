package com.android.systemui.communal.widgets;

import android.content.res.Resources;
import com.android.systemui.communal.ui.viewmodel.CommunalEditModeViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class EditWidgetsActivity$onOpenWidgetPicker$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ EditWidgetsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditWidgetsActivity$onOpenWidgetPicker$1(EditWidgetsActivity editWidgetsActivity, Continuation continuation) {
        super(2, continuation);
        this.this$0 = editWidgetsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditWidgetsActivity$onOpenWidgetPicker$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditWidgetsActivity$onOpenWidgetPicker$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CommunalEditModeViewModel communalEditModeViewModel = this.this$0.communalViewModel;
            Resources resources = this.this$0.getResources();
            EditWidgetsActivity editWidgetsActivity = this.this$0;
            EditWidgetsActivity$onOpenWidgetPicker$1$$ExternalSyntheticLambda0 editWidgetsActivity$onOpenWidgetPicker$1$$ExternalSyntheticLambda0 = new EditWidgetsActivity$onOpenWidgetPicker$1$$ExternalSyntheticLambda0();
            editWidgetsActivity$onOpenWidgetPicker$1$$ExternalSyntheticLambda0.f$0 = editWidgetsActivity;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (communalEditModeViewModel.onOpenWidgetPicker(resources, editWidgetsActivity$onOpenWidgetPicker$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
