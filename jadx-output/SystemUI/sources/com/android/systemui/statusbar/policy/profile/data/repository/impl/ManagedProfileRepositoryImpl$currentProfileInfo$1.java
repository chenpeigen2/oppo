package com.android.systemui.statusbar.policy.profile.data.repository.impl;

import android.app.IActivityTaskManager;
import android.os.RemoteException;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class ManagedProfileRepositoryImpl$currentProfileInfo$1 extends SuspendLambda implements Function4 {
    final /* synthetic */ IActivityTaskManager $activityTaskManager;
    int label;
    final /* synthetic */ ManagedProfileRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManagedProfileRepositoryImpl$currentProfileInfo$1(ManagedProfileRepositoryImpl managedProfileRepositoryImpl, IActivityTaskManager iActivityTaskManager, Continuation continuation) {
        super(4, continuation);
        this.this$0 = managedProfileRepositoryImpl;
        this.$activityTaskManager = iActivityTaskManager;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return new ManagedProfileRepositoryImpl$currentProfileInfo$1(this.this$0, this.$activityTaskManager, (Continuation) obj4).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        try {
            return ManagedProfileRepositoryImpl.access$getProfileInfo(this.this$0, this.$activityTaskManager.getLastResumedActivityUserId());
        } catch (RemoteException e) {
            Log.e("ManagedProfileRepository", "Failed to get last resumed activity user id", e);
            return null;
        }
    }
}
