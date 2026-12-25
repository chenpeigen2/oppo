package com.oplus.systemui.keyguard.anim;

import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.oplus.systemui.keyguard.anim.OplusKeyguardAppearAnimControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardAppearAnimControllerImpl$runRunnableAfterGlobalLayoutOrAlreadyShown$globalLayoutListener$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2 $runnable;
    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl.AnonymousClass1 $timeoutRunnable;
    public /* synthetic */ ViewGroup $view;
    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl this$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->runRunnableAlreadyShown - onGlobalLayout");
        }
        this.$view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.this$0.mainHandler.removeCallbacks(this.$timeoutRunnable);
        this.$runnable.run();
    }
}
