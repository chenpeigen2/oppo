package com.android.systemui.accessibility;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MagnificationImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ PrintWriter f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PrintWriter printWriter = this.f$0;
        WindowMagnificationController windowMagnificationController = (WindowMagnificationController) obj;
        printWriter.println("WindowMagnificationController (displayId=" + windowMagnificationController.mDisplayId + "):");
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("      mOverlapWithGestureInsets:"), windowMagnificationController.mOverlapWithGestureInsets, printWriter, "      canOverlapWithBottomGestureInsets:"), windowMagnificationController.mIsMouseOrKeyboardConnected, printWriter, "      mScale:"), windowMagnificationController.mScale, printWriter, "      mWindowBounds:");
        sbM.append(windowMagnificationController.mWindowBounds);
        printWriter.println(sbM.toString());
        StringBuilder sb = new StringBuilder("      mMirrorViewBounds:");
        sb.append(windowMagnificationController.isActivated() ? windowMagnificationController.mMirrorViewBounds : "empty");
        printWriter.println(sb.toString());
        StringBuilder sb2 = new StringBuilder("      mMagnificationFrameBoundary:");
        sb2.append(windowMagnificationController.isActivated() ? windowMagnificationController.mMagnificationFrameBoundary : "empty");
        printWriter.println(sb2.toString());
        StringBuilder sb3 = new StringBuilder("      mMagnificationFrame:");
        sb3.append(windowMagnificationController.isActivated() ? windowMagnificationController.mMagnificationFrame : "empty");
        printWriter.println(sb3.toString());
        StringBuilder sb4 = new StringBuilder("      mSourceBounds:");
        sb4.append(windowMagnificationController.mSourceBounds.isEmpty() ? "empty" : windowMagnificationController.mSourceBounds);
        printWriter.println(sb4.toString());
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("      mSystemGestureTop:"), windowMagnificationController.mSystemGestureTop, printWriter, "      mMagnificationFrameOffsetX:"), windowMagnificationController.mMagnificationFrameOffsetX, printWriter, "      mMagnificationFrameOffsetY:"), windowMagnificationController.mMagnificationFrameOffsetY, printWriter);
    }
}
