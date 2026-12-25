package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.os.IBinder;
import com.android.wm.shell.transition.Transitions;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CloseDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CloseDesktopTaskTransitionHandler f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ IBinder f$2;
    public /* synthetic */ Transitions.TransitionFinishCallback f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return CloseDesktopTaskTransitionHandler.startAnimation$lambda$0(this.f$0, this.f$1, this.f$2, this.f$3, (Animator) obj);
    }
}
