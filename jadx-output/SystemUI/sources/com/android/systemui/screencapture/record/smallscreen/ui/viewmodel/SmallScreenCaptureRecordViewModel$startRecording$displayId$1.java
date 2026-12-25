package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import android.app.ActivityManager;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureTarget;
import java.util.List;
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
/* loaded from: classes6.dex */
final class SmallScreenCaptureRecordViewModel$startRecording$displayId$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScreenCaptureTarget $target;
    int label;
    final /* synthetic */ SmallScreenCaptureRecordViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallScreenCaptureRecordViewModel$startRecording$displayId$1(SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel, ScreenCaptureTarget screenCaptureTarget, Continuation continuation) {
        super(2, continuation);
        this.this$0 = smallScreenCaptureRecordViewModel;
        this.$target = screenCaptureTarget;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SmallScreenCaptureRecordViewModel$startRecording$displayId$1(this.this$0, this.$target, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SmallScreenCaptureRecordViewModel$startRecording$displayId$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ActivityManager.RunningTaskInfo runningTaskInfo = null;
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        List tasks = this.this$0.activityManager.mAtm.getTasks(3, false, false, -1);
        ActivityManager.RunningTaskInfo[] runningTaskInfoArr = (ActivityManager.RunningTaskInfo[]) tasks.toArray(new ActivityManager.RunningTaskInfo[tasks.size()]);
        runningTaskInfoArr.getClass();
        ScreenCaptureTarget screenCaptureTarget = this.$target;
        int length = runningTaskInfoArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfoArr[i];
            if (runningTaskInfo2.taskId == ((ScreenCaptureTarget.App) screenCaptureTarget).getTaskId()) {
                runningTaskInfo = runningTaskInfo2;
                break;
            }
            i++;
        }
        return Boxing.boxInt(runningTaskInfo != null ? runningTaskInfo.displayId : 0);
    }
}
