package com.android.wm.shell.recents;

import android.window.TransitionInfo;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import java.util.function.ToIntFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda9 implements ToIntFunction {
    public /* synthetic */ TransitionInfo f$0;

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        return RecentsTransitionHandler.RecentsController.lambda$start$5(this.f$0, (TransitionInfo.Change) obj);
    }
}
