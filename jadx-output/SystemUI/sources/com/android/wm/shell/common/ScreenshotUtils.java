package com.android.wm.shell.common;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.ScreenCaptureInternal;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ScreenshotUtils {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class BufferConsumer implements Consumer<ScreenCaptureInternal.ScreenshotHardwareBuffer> {
        int mLayer;
        SurfaceControl mParentSurfaceControl;
        SurfaceControl mScreenshot = null;
        SurfaceControl mSurfaceControl;
        SurfaceControl.Transaction mTransaction;

        public BufferConsumer(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, int i) {
            this.mTransaction = transaction;
            this.mSurfaceControl = surfaceControl;
            this.mParentSurfaceControl = surfaceControl2;
            this.mLayer = i;
        }

        @Override // java.util.function.Consumer
        public void accept(ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer) {
            if (screenshotHardwareBuffer == null || screenshotHardwareBuffer.getHardwareBuffer() == null) {
                return;
            }
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName("ScreenshotUtils screenshot").setFormat(-3).setSecure(screenshotHardwareBuffer.containsSecureLayers()).setCallsite("ScreenshotUtils.takeScreenshot").setBLASTLayer().build();
            this.mScreenshot = surfaceControlBuild;
            this.mTransaction.setBuffer(surfaceControlBuild, screenshotHardwareBuffer.getHardwareBuffer());
            this.mTransaction.setColorSpace(this.mScreenshot, screenshotHardwareBuffer.getColorSpace());
            this.mTransaction.reparent(this.mScreenshot, this.mParentSurfaceControl);
            this.mTransaction.setLayer(this.mScreenshot, this.mLayer);
            if (screenshotHardwareBuffer.containsHdrLayers()) {
                this.mTransaction.setDimmingEnabled(this.mScreenshot, false);
            }
            this.mTransaction.show(this.mScreenshot);
            this.mTransaction.apply();
        }
    }

    public static void captureLayer(SurfaceControl surfaceControl, Rect rect, Consumer<ScreenCaptureInternal.ScreenshotHardwareBuffer> consumer) {
        consumer.accept(ScreenCaptureInternal.captureLayers(new ScreenCaptureInternal.LayerCaptureArgs.Builder(surfaceControl).setSourceCrop(rect).setSecureContentPolicy(1).setProtectedContentPolicy(1).setPreserveDisplayColors(true).build()));
    }

    public static SurfaceControl takeScreenshot(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, Rect rect, int i) {
        if (surfaceControl == null || !surfaceControl.isValid() || surfaceControl2 == null || !surfaceControl2.isValid()) {
            return null;
        }
        BufferConsumer bufferConsumer = new BufferConsumer(transaction, surfaceControl, surfaceControl2, i);
        captureLayer(surfaceControl, rect, bufferConsumer);
        return bufferConsumer.mScreenshot;
    }

    public static SurfaceControl takeScreenshot(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, int i) {
        return takeScreenshot(transaction, surfaceControl, surfaceControl, rect, i);
    }
}
