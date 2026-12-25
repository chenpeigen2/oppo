package com.oplus.vfxsdk.rsview;

import android.view.Choreographer;
import android.view.View;
import com.oplus.vfxsdk.rsview.COEShadowDrawable;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class COEShadowDrawable$frameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ COEShadowDrawable this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        View view;
        WeakReference weakReference = this.this$0.weakHostView;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        COEShadowDrawable cOEShadowDrawable = this.this$0;
        if (cOEShadowDrawable.fpsControl.needInvalidate()) {
            view.invalidate();
        }
        if (cOEShadowDrawable.runingStatus == COEShadowDrawable.StatusType.RUNNING) {
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
