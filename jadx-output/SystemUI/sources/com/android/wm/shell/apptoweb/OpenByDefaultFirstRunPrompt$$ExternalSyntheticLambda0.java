package com.android.wm.shell.apptoweb;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OpenByDefaultFirstRunPrompt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OpenByDefaultFirstRunPrompt f$0;

    public /* synthetic */ OpenByDefaultFirstRunPrompt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        OpenByDefaultFirstRunPrompt openByDefaultFirstRunPrompt = this.f$0;
        View view = (View) obj;
        switch (i) {
            case 0:
                return OpenByDefaultFirstRunPrompt.createDialog$lambda$0(openByDefaultFirstRunPrompt, view);
            case 1:
                return OpenByDefaultFirstRunPrompt.createDialog$lambda$1(openByDefaultFirstRunPrompt, view);
            case 2:
                return OpenByDefaultFirstRunPrompt.createDialog$lambda$2(openByDefaultFirstRunPrompt, view);
            default:
                return OpenByDefaultFirstRunPrompt.createDialog$lambda$3(openByDefaultFirstRunPrompt, view);
        }
    }
}
