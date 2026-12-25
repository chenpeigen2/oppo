package com.android.wm.shell.compatui.letterbox;

import android.graphics.Color;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LetterboxCommandHandler$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LetterboxCommandHandler f$0;

    public /* synthetic */ LetterboxCommandHandler$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        LetterboxCommandHandler letterboxCommandHandler = this.f$0;
        switch (i) {
            case 0:
                return LetterboxCommandHandler.onSingleParamCommand$lambda$0(letterboxCommandHandler, (Color) obj);
            case 1:
                return LetterboxCommandHandler.onSingleParamCommand$lambda$2(letterboxCommandHandler, ((Integer) obj).intValue());
            default:
                return LetterboxCommandHandler.onSingleParamCommand$lambda$5(letterboxCommandHandler, ((Integer) obj).intValue());
        }
    }
}
