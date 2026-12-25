package com.android.systemui.communal.ui.viewmodel;

import android.appwidget.AppWidgetHostView;
import android.os.Bundle;
import android.util.SizeF;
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
final class CommunalAppWidgetViewModel$handleUpdateSize$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ SizeF $size;
    final /* synthetic */ AppWidgetHostView $view;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalAppWidgetViewModel$handleUpdateSize$2(AppWidgetHostView appWidgetHostView, SizeF sizeF, Continuation continuation) {
        super(2, continuation);
        this.$view = appWidgetHostView;
        this.$size = sizeF;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunalAppWidgetViewModel$handleUpdateSize$2(this.$view, this.$size, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalAppWidgetViewModel$handleUpdateSize$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.$view.updateAppWidgetSize(new Bundle(), (int) this.$size.getWidth(), (int) this.$size.getHeight(), (int) this.$size.getWidth(), (int) this.$size.getHeight(), true);
        return Unit.INSTANCE;
    }
}
