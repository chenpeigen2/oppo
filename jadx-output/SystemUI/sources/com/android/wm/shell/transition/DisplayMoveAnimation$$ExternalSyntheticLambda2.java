package com.android.wm.shell.transition;

import android.graphics.Point;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.common.ShellExecutor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DisplayMoveAnimation$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ DisplayMoveAnimation f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ SurfaceControl f$2;
    public /* synthetic */ TransitionInfo.Change f$3;
    public /* synthetic */ Point f$4;
    public /* synthetic */ ShellExecutor f$5;
    public /* synthetic */ Consumer f$6;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$startAnimation$2(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, (WindowAnimation) obj);
    }
}
