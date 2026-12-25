package com.android.wm.shell.transition;

import android.window.TransitionInfo;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TransitionAnimationUtil$$ExternalSyntheticLambda1 implements Predicate {
    public /* synthetic */ OplusPanoramaWorkBranchAnimController f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.f$0.isForceCollectFlexible((TransitionInfo.Change) obj);
    }
}
