package com.android.wm.shell.compatui.letterbox;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LetterboxCommandHandler$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;

    public /* synthetic */ LetterboxCommandHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function1 function1 = this.f$0;
        String str = (String) obj;
        switch (i) {
            case 0:
                return LetterboxCommandHandler.strToInt$lambda$19(function1, str);
            default:
                return LetterboxCommandHandler.strToFloat$lambda$21(function1, str);
        }
    }
}
