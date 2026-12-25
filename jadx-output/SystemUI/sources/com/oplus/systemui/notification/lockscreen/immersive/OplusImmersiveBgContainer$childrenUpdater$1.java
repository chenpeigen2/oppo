package com.oplus.systemui.notification.lockscreen.immersive;

import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusImmersiveBgContainer$childrenUpdater$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ OplusImmersiveBgContainer this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        OplusImmersiveBgContainer oplusImmersiveBgContainer = this.this$0;
        oplusImmersiveBgContainer.startAnimationToStateBarrier = false;
        OplusImmersiveBgContainer.access$updateChildren(oplusImmersiveBgContainer);
        OplusImmersiveBgContainer oplusImmersiveBgContainer2 = this.this$0;
        oplusImmersiveBgContainer2.childrenUpdateRequested = false;
        oplusImmersiveBgContainer2.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}
