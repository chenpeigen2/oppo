package com.android.wm.shell.compatui.letterbox;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LetterboxCommandHandler$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LetterboxCommandHandler$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return LetterboxCommandHandler.invokeWhenValid$lambda$16((String) obj);
            case 1:
                return Boolean.valueOf(LetterboxCommandHandler.strToFloat$lambda$20(((Float) obj).floatValue()));
            case 2:
                return Boolean.valueOf(LetterboxCommandHandler.strToInt$lambda$18(((Integer) obj).intValue()));
            case 3:
                return LetterboxCommandHandler.onSingleParamCommand$lambda$1((String) obj);
            case 4:
                return LetterboxCommandHandler.onSingleParamCommand$lambda$3((String) obj);
            case 5:
                return Boolean.valueOf(LetterboxCommandHandler.onSingleParamCommand$lambda$4(((Integer) obj).intValue()));
            default:
                return LetterboxCommandHandler.onSingleParamCommand$lambda$6((String) obj);
        }
    }
}
