package com.oplus.splitscreen.util;

import android.window.TransitionInfo;
import com.android.wm.shell.shared.TransitionUtil;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitScreenUtils$$ExternalSyntheticLambda1 implements Predicate {
    public /* synthetic */ boolean f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        TransitionInfo.Change change = (TransitionInfo.Change) obj;
        return this.f$0 ? TransitionUtil.isWallpaper(change) : TransitionUtil.isNonApp(change);
    }
}
