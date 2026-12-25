package com.oplus.systemui.notification.lockscreen.notification;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class CapsuleNotificationDataController$getIconData$7$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $iconKey;
    final /* synthetic */ Drawable $it;
    int label;
    final /* synthetic */ CapsuleNotificationDataController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleNotificationDataController$getIconData$7$1(Context context, Drawable drawable, CapsuleNotificationDataController capsuleNotificationDataController, String str, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
        this.$it = drawable;
        this.this$0 = capsuleNotificationDataController;
        this.$iconKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CapsuleNotificationDataController$getIconData$7$1(this.$context, this.$it, this.this$0, this.$iconKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CapsuleNotificationDataController$getIconData$7$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Integer numBoxInt = Boxing.boxInt(CapsuleNotificationUtils.getIconColor(this.$context, this.$it));
        CapsuleNotificationDataController capsuleNotificationDataController = this.this$0;
        capsuleNotificationDataController.iconInfoCache.put(this.$iconKey, Boxing.boxInt(numBoxInt.intValue()));
        return numBoxInt;
    }
}
