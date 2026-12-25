package com.android.wm.shell.transition;

import android.window.TransitionInfo;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DefaultMixedTransition$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ DefaultMixedTransition f$0;
    public /* synthetic */ TransitionInfo f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.f$0.lambda$tryAnimateOpenIntentWithRemoteAndPipOrDesktop$1(this.f$1, (TransitionInfo.Change) obj);
    }
}
