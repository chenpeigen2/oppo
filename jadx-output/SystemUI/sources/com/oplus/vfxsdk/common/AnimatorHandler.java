package com.oplus.vfxsdk.common;

import android.view.Choreographer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AnimatorHandler {
    private final AnimatorHandler$frameCallback$1 frameCallback;
    public long lastTime;
    public boolean playing;
    private final String TAG = "AnimatorHandler";
    private ArrayList<FrameListener> frameListeners = new ArrayList<>();

    public AnimatorHandler() {
        AnimatorHandler$frameCallback$1 animatorHandler$frameCallback$1 = new AnimatorHandler$frameCallback$1();
        animatorHandler$frameCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.frameCallback = animatorHandler$frameCallback$1;
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDrawFrame(long r23) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.vfxsdk.common.AnimatorHandler.onDrawFrame(long):void");
    }

    public final void play() {
        this.playing = true;
        this.lastTime = System.currentTimeMillis();
        Choreographer.getInstance().postFrameCallback(this.frameCallback);
    }

    public final void registerFrameListener(FrameListener frameListener) {
        this.frameListeners.add(frameListener);
    }

    public final void stop() {
        this.playing = false;
        this.frameListeners.clear();
        Choreographer.getInstance().removeFrameCallback(this.frameCallback);
    }

    public final void unregisterFrameListener(FrameListener frameListener) {
        this.frameListeners.remove(frameListener);
    }
}
