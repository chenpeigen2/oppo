package com.android.systemui.animation;

import android.window.TransitionInfo;
import com.android.wm.shell.shared.TransitionUtil;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OplusQsRemoteAnimationTargetCompat$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ boolean f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean z = this.f$0;
        TransitionInfo.Change change = (TransitionInfo.Change) obj;
        if (change.getActivityComponent() != null) {
            return false;
        }
        return z ? TransitionUtil.isWallpaper(change) : TransitionUtil.isNonApp(change);
    }
}
