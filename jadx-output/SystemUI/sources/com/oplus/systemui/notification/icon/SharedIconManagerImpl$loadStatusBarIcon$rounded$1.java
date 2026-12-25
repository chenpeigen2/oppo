package com.oplus.systemui.notification.icon;

import android.graphics.drawable.Drawable;
import com.oplus.systemui.statusbar.notification.util.RoundRectDrawableUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class SharedIconManagerImpl$loadStatusBarIcon$rounded$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ float $radius;
    final /* synthetic */ Drawable $source;
    int label;
    final /* synthetic */ SharedIconManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedIconManagerImpl$loadStatusBarIcon$rounded$1(Drawable drawable, float f, SharedIconManagerImpl sharedIconManagerImpl, Continuation continuation) {
        super(2, continuation);
        this.$source = drawable;
        this.$radius = f;
        this.this$0 = sharedIconManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SharedIconManagerImpl$loadStatusBarIcon$rounded$1(this.$source, this.$radius, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SharedIconManagerImpl$loadStatusBarIcon$rounded$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return RoundRectDrawableUtil.getRoundRectDrawable(this.$source, this.$radius, this.this$0.getStatusBarIconSize(), this.this$0.getStatusBarIconSize(), this.this$0.context, true);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
