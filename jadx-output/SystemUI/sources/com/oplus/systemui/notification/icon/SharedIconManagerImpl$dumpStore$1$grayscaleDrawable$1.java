package com.oplus.systemui.notification.icon;

import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.collection.NotificationResolverEx;
import com.oplus.systemui.notification.icon.SharedIconManagerImpl;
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
/* loaded from: classes8.dex */
final class SharedIconManagerImpl$dumpStore$1$grayscaleDrawable$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SharedIconManagerImpl.SharedIconKey $key;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedIconManagerImpl$dumpStore$1$grayscaleDrawable$1(SharedIconManagerImpl.SharedIconKey sharedIconKey, Continuation continuation) {
        super(2, continuation);
        this.$key = sharedIconKey;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SharedIconManagerImpl$dumpStore$1$grayscaleDrawable$1(this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SharedIconManagerImpl$dumpStore$1$grayscaleDrawable$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        NotificationResolverEx notificationResolverEx = (NotificationResolverEx) DependencyEx.sDependency.getDependency(NotificationResolverEx.class);
        String packageName = ((SharedIconManagerImpl.SharedIconKey.AppIcon) this.$key).getPackageName();
        Integer numBoxInt = Boxing.boxInt(((SharedIconManagerImpl.SharedIconKey.AppIcon) this.$key).getUserId());
        this.label = 1;
        Object packageIconWithUserId = notificationResolverEx.getPackageIconWithUserId(packageName, numBoxInt, this);
        return packageIconWithUserId == coroutine_suspended ? coroutine_suspended : packageIconWithUserId;
    }
}
