package com.android.wm.shell.compatui.letterbox.lifecycle;

import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoState;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class TaskIdResolver$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(TaskIdResolver.getLetterboxTaskId$lambda$1(this.f$0, ((Integer) obj).intValue(), (LetterboxTaskInfoState) obj2));
    }
}
