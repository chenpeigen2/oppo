package com.android.systemui.screenshot;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.ImageExporter;
import java.io.FileNotFoundException;
import java.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ImageExporter$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ CallbackToFutureAdapter.Completer f$0;
    public /* synthetic */ ImageExporter.Task f$1;

    @Override // java.lang.Runnable
    public final void run() {
        CallbackToFutureAdapter.Completer completer = this.f$0;
        ImageExporter.Task task = this.f$1;
        Duration duration = ImageExporter.PENDING_ENTRY_TTL;
        Thread.currentThread().setPriority(10);
        try {
            completer.set(task.execute());
        } catch (ImageExporter.ImageExportException | FileNotFoundException | InterruptedException e) {
            completer.setException(e);
        }
    }
}
