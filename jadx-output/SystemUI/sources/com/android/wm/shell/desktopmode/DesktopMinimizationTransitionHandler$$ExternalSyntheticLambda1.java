package com.android.wm.shell.desktopmode;

import android.window.TransitionInfo;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopMinimizationTransitionHandler$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ TransitionInfo f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(DesktopMinimizationTransitionHandler.startAnimation$lambda$1(this.f$0, (TransitionInfo.Change) obj));
    }
}
