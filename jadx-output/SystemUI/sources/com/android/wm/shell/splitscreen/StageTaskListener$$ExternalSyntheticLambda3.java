package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import com.android.wm.shell.bubbles.BubbleController;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StageTaskListener$$ExternalSyntheticLambda3 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ StageTaskListener$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return StageTaskListener.lambda$getAllVisibleChildTaskIds$4((ActivityManager.RunningTaskInfo) obj);
            default:
                return ((BubbleController) obj).getBubbleHelper();
        }
    }
}
