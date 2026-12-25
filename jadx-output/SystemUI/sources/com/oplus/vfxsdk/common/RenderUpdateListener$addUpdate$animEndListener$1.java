package com.oplus.vfxsdk.common;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RenderUpdateListener$addUpdate$animEndListener$1 implements AnimEndListener {
    public /* synthetic */ Animator $listener;
    public /* synthetic */ RenderUpdateListener this$0;

    @Override // com.oplus.vfxsdk.common.AnimEndListener
    public final void onEnd() {
        RenderUpdateListener renderUpdateListener = this.this$0;
        String str = renderUpdateListener.TAG;
        Animator animator = this.$listener;
        Log.d(str, "AnimEndListener onEnd: " + animator.getData().getName() + " end");
        renderUpdateListener.getPlayingAnim().remove(animator);
        renderUpdateListener.getAnimEndListenerMap().remove(animator.getData().getName());
        animator.removeAnimEndListener(this);
    }
}
