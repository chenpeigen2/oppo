package com.android.wm.shell.windowdecor;

import android.view.MotionEvent;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda2 implements DesktopModeWindowDecorViewModel.AppHandleMotionEventHandler {
    public /* synthetic */ DesktopModeWindowDecorViewModel f$0;

    @Override // com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel.AppHandleMotionEventHandler
    public final void onMotionEvent(MotionEvent motionEvent, WindowDecorationWrapper windowDecorationWrapper, Runnable runnable) {
        this.f$0.handleCaptionThroughStatusBar(motionEvent, windowDecorationWrapper, runnable);
    }
}
