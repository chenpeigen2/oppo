package com.oplus.deviceplugin.sdk.ui.view;

import com.oplus.deviceplugin.sdk.entity.ImageState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class c extends SuspendLambda implements Function2 {
    public final /* synthetic */ d a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ImageState c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, String str, ImageState imageState, Continuation continuation) {
        super(2, continuation);
        this.a = dVar;
        this.b = str;
        this.c = imageState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.a, this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.a.i.setVisibility(0);
        if (this.a.a(this.b)) {
            d dVar = this.a;
            dVar.i.setImageDrawable(dVar.getFallbackImageDrawable());
            this.a.f = this.c;
        }
        return Unit.INSTANCE;
    }
}
