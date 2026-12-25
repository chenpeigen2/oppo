package com.android.keyguard;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ConnectedDisplayConstraintLayoutKeyguardPresentation$mMoveTextRunnable$1 implements Runnable {
    public /* synthetic */ ConnectedDisplayConstraintLayoutKeyguardPresentation this$0;

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.this$0.clock;
        if (view != null) {
            ConnectedDisplayConstraintLayoutKeyguardPresentation connectedDisplayConstraintLayoutKeyguardPresentation = this.this$0;
            int iHandleMoveTextRunnableX = ((OplusKeyguardDisplayManagerEx) connectedDisplayConstraintLayoutKeyguardPresentation.oplusKeyguardDisplayManagerExLazy.get()).handleMoveTextRunnableX(view, connectedDisplayConstraintLayoutKeyguardPresentation.mUsableWidth, connectedDisplayConstraintLayoutKeyguardPresentation.mMarginLeft);
            int iHandleMoveTextRunnableY = ((OplusKeyguardDisplayManagerEx) connectedDisplayConstraintLayoutKeyguardPresentation.oplusKeyguardDisplayManagerExLazy.get()).handleMoveTextRunnableY(view, connectedDisplayConstraintLayoutKeyguardPresentation.mUsableHeight, connectedDisplayConstraintLayoutKeyguardPresentation.mMarginTop);
            ((OplusKeyguardDisplayManagerEx) connectedDisplayConstraintLayoutKeyguardPresentation.oplusKeyguardDisplayManagerExLazy.get()).handleMoveTextRunnable(view);
            view.setTranslationX(iHandleMoveTextRunnableX);
            view.setTranslationY(iHandleMoveTextRunnableY);
            view.postDelayed(this, 10000L);
        }
    }
}
