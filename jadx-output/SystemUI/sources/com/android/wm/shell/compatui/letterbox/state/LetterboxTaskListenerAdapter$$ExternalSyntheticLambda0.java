package com.android.wm.shell.compatui.letterbox.state;

import android.app.ActivityManager;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class LetterboxTaskListenerAdapter$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return LetterboxTaskListenerAdapter.onTaskInfoChanged$lambda$0(this.f$0, (LetterboxTaskInfoState) obj);
    }
}
