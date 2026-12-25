package com.android.systemui.screenshot.appclips;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.ImageExporter;
import com.android.systemui.screenshot.ImageExporter$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.UUID;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ AppClipsViewModel f$0;
    public /* synthetic */ Drawable f$1;
    public /* synthetic */ Rect f$2;
    public /* synthetic */ UserHandle f$3;

    @Override // java.lang.Runnable
    public final void run() {
        AppClipsViewModel appClipsViewModel = this.f$0;
        Drawable drawable = this.f$1;
        Rect rect = this.f$2;
        UserHandle userHandle = this.f$3;
        appClipsViewModel.getClass();
        RenderNode renderNode = new RenderNode("Screenshot save");
        renderNode.setPosition(0, 0, rect.width(), rect.height());
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        recordingCanvasBeginRecording.translate(-rect.left, -rect.top);
        recordingCanvasBeginRecording.clipRect(rect);
        drawable.draw(recordingCanvasBeginRecording);
        renderNode.endRecording();
        Bitmap bitmapCreateHardwareBitmap = HardwareRenderer.createHardwareBitmap(renderNode, rect.width(), rect.height());
        ImageExporter imageExporter = appClipsViewModel.mImageExporter;
        Executor executor = appClipsViewModel.mBgExecutor;
        UUID uuidRandomUUID = UUID.randomUUID();
        imageExporter.getClass();
        ZonedDateTime zonedDateTimeNow = ZonedDateTime.now(ZoneId.systemDefault());
        ContentResolver contentResolver = imageExporter.mResolver;
        Bitmap.CompressFormat compressFormat = imageExporter.mCompressFormat;
        ImageExporter.Task task = new ImageExporter.Task(contentResolver, uuidRandomUUID, bitmapCreateHardwareBitmap, zonedDateTimeNow, compressFormat, imageExporter.mQuality, userHandle, ImageExporter.createFilename(zonedDateTimeNow, compressFormat, 0), null);
        ImageExporter$$ExternalSyntheticLambda0 imageExporter$$ExternalSyntheticLambda0 = new ImageExporter$$ExternalSyntheticLambda0();
        imageExporter$$ExternalSyntheticLambda0.f$0 = executor;
        imageExporter$$ExternalSyntheticLambda0.f$1 = task;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(imageExporter$$ExternalSyntheticLambda0);
        AppClipsViewModel$$ExternalSyntheticLambda3 appClipsViewModel$$ExternalSyntheticLambda3 = new AppClipsViewModel$$ExternalSyntheticLambda3(0);
        appClipsViewModel$$ExternalSyntheticLambda3.f$0 = appClipsViewModel;
        appClipsViewModel$$ExternalSyntheticLambda3.f$1 = future;
        VarHandle.storeStoreFence();
        future.delegate.addListener(appClipsViewModel.mMainExecutor, appClipsViewModel$$ExternalSyntheticLambda3);
    }
}
