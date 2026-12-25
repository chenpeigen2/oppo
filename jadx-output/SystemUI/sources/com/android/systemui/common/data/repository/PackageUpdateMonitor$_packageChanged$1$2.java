package com.android.systemui.common.data.repository;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class PackageUpdateMonitor$_packageChanged$1$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ PackageUpdateMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageUpdateMonitor$_packageChanged$1$2(PackageUpdateMonitor packageUpdateMonitor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = packageUpdateMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PackageUpdateMonitor$_packageChanged$1$2 packageUpdateMonitor$_packageChanged$1$2 = new PackageUpdateMonitor$_packageChanged$1$2(this.this$0, continuation);
        packageUpdateMonitor$_packageChanged$1$2.Z$0 = ((Boolean) obj).booleanValue();
        return packageUpdateMonitor$_packageChanged$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((PackageUpdateMonitor$_packageChanged$1$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        PackageUpdateMonitor packageUpdateMonitor = this.this$0;
        if (z) {
            packageUpdateMonitor.register(packageUpdateMonitor.context, this.this$0.user, this.this$0.bgHandler);
        } else if (packageUpdateMonitor.isActive) {
            packageUpdateMonitor.unregister();
        }
        this.this$0.isActive = z;
        return Unit.INSTANCE;
    }
}
