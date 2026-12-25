package com.android.systemui.screenshot.scroll;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.media.Image;
import android.util.Log;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.screenshot.ScreenshotEvent;
import com.android.systemui.screenshot.scroll.ScrollCaptureClient;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ScrollCaptureController {
    public final Executor mBgExecutor;
    public volatile boolean mCancelled;
    public CallbackToFutureAdapter.Completer mCaptureCompleter;
    public final ScrollCaptureClient mClient;
    public final Context mContext;
    public final UiEventLogger mEventLogger;
    public boolean mFinishOnBoundary;
    public final ImageTileSet mImageTileSet;
    public boolean mScrollingUp = true;
    public ScrollCaptureClient.Session mSession;
    public CallbackToFutureAdapter.SafeFuture mSessionFuture;
    public ListenableFuture mTileFuture;
    public String mWindowOwner;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LongScreenshot {
        public ImageTileSet mImageTileSet;
        public ScrollCaptureClient.Session mSession;

        public int getBottom() {
            return this.mImageTileSet.getBottom();
        }

        public Drawable getDrawable() {
            return this.mImageTileSet.getDrawable();
        }

        public int getHeight() {
            return this.mImageTileSet.getHeight();
        }

        public int getLeft() {
            return this.mImageTileSet.getLeft();
        }

        public int getPageHeight() {
            return this.mSession.getPageHeight();
        }

        public int getTop() {
            return this.mImageTileSet.getTop();
        }

        public int getWidth() {
            return this.mImageTileSet.getWidth();
        }

        public final Bitmap toBitmap() {
            ImageTileSet imageTileSet = this.mImageTileSet;
            imageTileSet.getClass();
            Rect rect = new Rect(0, 0, imageTileSet.getWidth(), imageTileSet.getHeight());
            if (imageTileSet.mTiles.isEmpty()) {
                return null;
            }
            RenderNode renderNode = new RenderNode("Bitmap Export");
            renderNode.setPosition(0, 0, rect.width(), rect.height());
            RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
            Drawable drawable = imageTileSet.getDrawable();
            drawable.setBounds(rect);
            drawable.draw(recordingCanvasBeginRecording);
            renderNode.endRecording();
            return HardwareRenderer.createHardwareBitmap(renderNode, rect.width(), rect.height());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LongScreenshot{l=");
            ImageTileSet imageTileSet = this.mImageTileSet;
            sb.append(imageTileSet.getLeft());
            sb.append(", t=");
            sb.append(imageTileSet.getTop());
            sb.append(", r=");
            sb.append(imageTileSet.getRight());
            sb.append(", b=");
            sb.append(imageTileSet.getBottom());
            sb.append(", w=");
            sb.append(imageTileSet.getWidth());
            sb.append(", h=");
            sb.append(imageTileSet.getHeight());
            sb.append("}");
            return sb.toString();
        }
    }

    public ScrollCaptureController(Context context, Executor executor, ScrollCaptureClient scrollCaptureClient, ImageTileSet imageTileSet, UiEventLogger uiEventLogger) {
        this.mContext = context;
        this.mBgExecutor = executor;
        this.mClient = scrollCaptureClient;
        this.mImageTileSet = imageTileSet;
        this.mEventLogger = uiEventLogger;
    }

    public final void finishCapture() {
        int height = this.mImageTileSet.getHeight();
        UiEventLogger uiEventLogger = this.mEventLogger;
        if (height > 0) {
            uiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_COMPLETED, 0, this.mWindowOwner);
        } else {
            uiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_FAILURE, 0, this.mWindowOwner);
        }
        ListenableFuture listenableFutureEnd = this.mSession.end();
        ScrollCaptureController$$ExternalSyntheticLambda1 scrollCaptureController$$ExternalSyntheticLambda1 = new ScrollCaptureController$$ExternalSyntheticLambda1(3);
        scrollCaptureController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        listenableFutureEnd.addListener(this.mContext.getMainExecutor(), scrollCaptureController$$ExternalSyntheticLambda1);
    }

    @VisibleForTesting
    public float getTargetTopSizeRatio() {
        return 0.4f;
    }

    public final void onCaptureResult(ScrollCaptureClient.CaptureResult captureResult) {
        int bottom;
        int top;
        int tileHeight;
        boolean z = captureResult.captured.height() == 0;
        ImageTileSet imageTileSet = this.mImageTileSet;
        if (z) {
            if (this.mFinishOnBoundary) {
                finishCapture();
                return;
            } else {
                imageTileSet.clear();
                this.mFinishOnBoundary = true;
                this.mScrollingUp = !this.mScrollingUp;
            }
        } else if (((ArrayList) imageTileSet.mTiles).size() + 1 >= this.mSession.getMaxTiles()) {
            finishCapture();
            return;
        } else if (this.mScrollingUp && !this.mFinishOnBoundary) {
            if (captureResult.captured.height() + imageTileSet.getHeight() >= this.mSession.getTargetHeight() * 0.4f) {
                imageTileSet.clear();
                this.mScrollingUp = false;
            }
        }
        if (!z) {
            Image image = captureResult.image;
            Rect rect = captureResult.captured;
            ImageTile imageTile = new ImageTile();
            Objects.requireNonNull(image, "image");
            imageTile.mImage = image;
            Objects.requireNonNull(rect);
            imageTile.mLocation = rect;
            Objects.requireNonNull(image.getHardwareBuffer(), "image must be a hardware image");
            VarHandle.storeStoreFence();
            imageTileSet.addTile(imageTile);
        }
        Rect gaps = imageTileSet.getGaps();
        if (!gaps.isEmpty()) {
            requestNextTile(gaps.top);
            return;
        }
        if (imageTileSet.getHeight() >= this.mSession.getTargetHeight()) {
            finishCapture();
            return;
        }
        boolean z2 = this.mScrollingUp;
        if (z) {
            Rect rect2 = captureResult.requested;
            if (z2) {
                top = rect2.top;
                tileHeight = this.mSession.getTileHeight();
                bottom = top - tileHeight;
            } else {
                bottom = rect2.bottom;
            }
        } else if (z2) {
            top = imageTileSet.getTop();
            tileHeight = this.mSession.getTileHeight();
            bottom = top - tileHeight;
        } else {
            bottom = imageTileSet.getBottom();
        }
        requestNextTile(bottom);
    }

    public final void requestNextTile(int i) {
        if (this.mCancelled) {
            Log.d("Screenshot", "requestNextTile: CANCELLED");
            return;
        }
        ListenableFuture listenableFutureRequestTile = this.mSession.requestTile(i);
        this.mTileFuture = listenableFutureRequestTile;
        ScrollCaptureController$$ExternalSyntheticLambda1 scrollCaptureController$$ExternalSyntheticLambda1 = new ScrollCaptureController$$ExternalSyntheticLambda1(2);
        scrollCaptureController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        listenableFutureRequestTile.addListener(this.mBgExecutor, scrollCaptureController$$ExternalSyntheticLambda1);
    }
}
