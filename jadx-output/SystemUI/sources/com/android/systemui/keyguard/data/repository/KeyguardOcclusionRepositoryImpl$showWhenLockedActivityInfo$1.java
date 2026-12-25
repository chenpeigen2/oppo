package com.android.systemui.keyguard.data.repository;

import com.android.systemui.keyguard.data.model.OcclusionEventModel;
import com.android.systemui.keyguard.data.model.ShowWhenLockedActivityInfoModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyguardOcclusionRepositoryImpl$showWhenLockedActivityInfo$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ KeyguardOcclusionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardOcclusionRepositoryImpl$showWhenLockedActivityInfo$1(KeyguardOcclusionRepositoryImpl keyguardOcclusionRepositoryImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = keyguardOcclusionRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardOcclusionRepositoryImpl$showWhenLockedActivityInfo$1 keyguardOcclusionRepositoryImpl$showWhenLockedActivityInfo$1 = new KeyguardOcclusionRepositoryImpl$showWhenLockedActivityInfo$1(this.this$0, (Continuation) obj3);
        keyguardOcclusionRepositoryImpl$showWhenLockedActivityInfo$1.L$0 = (ShowWhenLockedActivityInfoModel) obj;
        keyguardOcclusionRepositoryImpl$showWhenLockedActivityInfo$1.L$1 = (OcclusionEventModel) obj2;
        return keyguardOcclusionRepositoryImpl$showWhenLockedActivityInfo$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ShowWhenLockedActivityInfoModel showWhenLockedActivityInfoModel;
        ShowWhenLockedActivityInfoModel showWhenLockedActivityInfoModel2 = (ShowWhenLockedActivityInfoModel) this.L$0;
        OcclusionEventModel occlusionEventModel = (OcclusionEventModel) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (occlusionEventModel instanceof OcclusionEventModel.OccludedFromWm) {
            showWhenLockedActivityInfoModel = ((OcclusionEventModel.OccludedFromWm) occlusionEventModel).isOccluded ? ShowWhenLockedActivityInfoModel.copy$default(showWhenLockedActivityInfoModel2, null, 2) : showWhenLockedActivityInfoModel2.copy(false, null);
        } else if (occlusionEventModel instanceof OcclusionEventModel.OccludingTaskChanged) {
            showWhenLockedActivityInfoModel = (showWhenLockedActivityInfoModel2.isOnTop && ((OcclusionEventModel.OccludingTaskChanged) occlusionEventModel).getTaskInfo() == null) ? showWhenLockedActivityInfoModel2 : ShowWhenLockedActivityInfoModel.copy$default(showWhenLockedActivityInfoModel2, ((OcclusionEventModel.OccludingTaskChanged) occlusionEventModel).getTaskInfo(), 1);
        } else {
            if (!(occlusionEventModel instanceof OcclusionEventModel.StartedRemoteAnimation)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            OcclusionEventModel.StartedRemoteAnimation startedRemoteAnimation = (OcclusionEventModel.StartedRemoteAnimation) occlusionEventModel;
            showWhenLockedActivityInfoModel = new ShowWhenLockedActivityInfoModel(startedRemoteAnimation.getOnTop(), startedRemoteAnimation.getTaskInfo());
        }
        if (!Intrinsics.areEqual(showWhenLockedActivityInfoModel2, showWhenLockedActivityInfoModel)) {
            this.this$0.getLogger().logOcclusionStateChange(occlusionEventModel, showWhenLockedActivityInfoModel2, showWhenLockedActivityInfoModel);
        }
        return showWhenLockedActivityInfoModel;
    }
}
