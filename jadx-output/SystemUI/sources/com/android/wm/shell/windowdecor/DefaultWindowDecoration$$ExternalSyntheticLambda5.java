package com.android.wm.shell.windowdecor;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DefaultWindowDecoration$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultWindowDecoration f$0;

    public /* synthetic */ DefaultWindowDecoration$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DefaultWindowDecoration defaultWindowDecoration = this.f$0;
        switch (i) {
            case 0:
                return DefaultWindowDecoration.createOpenByDefaultFirstRunPrompt$lambda$16(defaultWindowDecoration);
            default:
                return DefaultWindowDecoration.createOpenByDefaultFirstRunPrompt$lambda$17(defaultWindowDecoration);
        }
    }
}
