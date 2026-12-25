package com.android.systemui.topwindoweffects;

import android.view.Choreographer;
import com.android.wm.shell.appzoomout.AppZoomOut;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TopLevelWindowEffects$squeezeProgress$1 implements Consumer {
    public /* synthetic */ TopLevelWindowEffects this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((AppZoomOut) obj).setTopLevelProgress(this.this$0.squeezeProgress, Choreographer.getInstance().getVsyncId(), this.this$0.mainHandler);
    }
}
