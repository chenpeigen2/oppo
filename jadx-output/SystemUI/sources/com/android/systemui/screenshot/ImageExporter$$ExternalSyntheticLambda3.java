package com.android.systemui.screenshot;

import android.graphics.Bitmap;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ImageExporter$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ ImageExporter f$0;
    public /* synthetic */ File f$1;
    public /* synthetic */ Bitmap f$2;
    public /* synthetic */ CallbackToFutureAdapter.Completer f$3;

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        ImageExporter imageExporter = this.f$0;
        File file = this.f$1;
        Bitmap bitmap = this.f$2;
        CallbackToFutureAdapter.Completer completer = this.f$3;
        Duration duration = ImageExporter.PENDING_ENTRY_TTL;
        imageExporter.getClass();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(imageExporter.mCompressFormat, imageExporter.mQuality, fileOutputStream);
                completer.set(file);
                fileOutputStream.close();
            } finally {
            }
        } catch (IOException e) {
            if (file.exists()) {
                file.delete();
            }
            completer.setException(e);
        }
    }
}
