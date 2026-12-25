package com.android.systemui.screenshot.policy;

import android.app.ActivityTaskManager;
import com.android.systemui.screenshot.data.model.ChildTaskModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RootTaskInfoExtKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ActivityTaskManager.RootTaskInfo f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ActivityTaskManager.RootTaskInfo rootTaskInfo = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        return new ChildTaskModel(rootTaskInfo.childTaskIds[iIntValue], rootTaskInfo.childTaskNames[iIntValue], rootTaskInfo.childTaskBounds[iIntValue], rootTaskInfo.childTaskUserIds[iIntValue]);
    }
}
