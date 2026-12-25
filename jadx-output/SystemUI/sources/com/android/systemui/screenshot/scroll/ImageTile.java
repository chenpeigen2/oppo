package com.android.systemui.screenshot.scroll;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.media.Image;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ImageTile implements AutoCloseable {
    public static final ColorSpace COLOR_SPACE = ColorSpace.get(ColorSpace.Named.SRGB);
    public Image mImage;
    public Rect mLocation;
    public RenderNode mNode;

    @Override // java.lang.AutoCloseable
    public final synchronized void close() {
        this.mImage.close();
        RenderNode renderNode = this.mNode;
        if (renderNode != null) {
            renderNode.discardDisplayList();
        }
    }

    public int getBottom() {
        return this.mLocation.bottom;
    }

    public synchronized RenderNode getDisplayList() {
        try {
            if (this.mNode == null) {
                this.mNode = new RenderNode("Tile{" + Integer.toHexString(this.mImage.hashCode()) + "}");
            }
            if (this.mNode.hasDisplayList()) {
                return this.mNode;
            }
            int iMin = Math.min(this.mImage.getWidth(), this.mLocation.width());
            int iMin2 = Math.min(this.mImage.getHeight(), this.mLocation.height());
            this.mNode.setPosition(0, 0, iMin, iMin2);
            RecordingCanvas recordingCanvasBeginRecording = this.mNode.beginRecording(iMin, iMin2);
            recordingCanvasBeginRecording.save();
            recordingCanvasBeginRecording.clipRect(0, 0, this.mLocation.width(), this.mLocation.height());
            recordingCanvasBeginRecording.drawBitmap(Bitmap.wrapHardwareBuffer(this.mImage.getHardwareBuffer(), COLOR_SPACE), 0.0f, 0.0f, (Paint) null);
            recordingCanvasBeginRecording.restore();
            this.mNode.endRecording();
            return this.mNode;
        } catch (Throwable th) {
            throw th;
        }
    }

    public int getLeft() {
        return this.mLocation.left;
    }

    public Rect getLocation() {
        return this.mLocation;
    }

    public int getRight() {
        return this.mLocation.right;
    }

    public int getTop() {
        return this.mLocation.top;
    }

    public final String toString() {
        return "{location=" + this.mLocation + ", source=" + this.mImage + ", buffer=" + this.mImage.getHardwareBuffer() + "}";
    }
}
