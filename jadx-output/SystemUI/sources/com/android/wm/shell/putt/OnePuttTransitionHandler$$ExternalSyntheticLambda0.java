package com.android.wm.shell.putt;

import android.os.IBinder;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.transition.WindowAnimation;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OnePuttTransitionHandler$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ OnePuttTransitionHandler f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ IBinder f$2;
    public /* synthetic */ Transitions.TransitionFinishCallback f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$startAnimation$0(this.f$1, this.f$2, this.f$3, (WindowAnimation) obj);
    }
}
