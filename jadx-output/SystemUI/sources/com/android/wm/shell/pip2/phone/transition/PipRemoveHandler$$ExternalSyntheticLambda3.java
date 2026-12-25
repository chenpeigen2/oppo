package com.android.wm.shell.pip2.phone.transition;

import android.window.TransitionInfo;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipRemoveHandler$$ExternalSyntheticLambda3 implements Predicate {
    public /* synthetic */ PipRemoveHandler f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.f$0.lambda$isPipClosing$2((TransitionInfo.Change) obj);
    }
}
