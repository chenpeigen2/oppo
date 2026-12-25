package com.android.systemui.screenshot;

import android.graphics.Bitmap;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ImageExporter$$ExternalSyntheticLambda2 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ ImageExporter f$0;
    public /* synthetic */ Executor f$1;
    public /* synthetic */ File f$2;
    public /* synthetic */ Bitmap f$3;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        ImageExporter imageExporter = this.f$0;
        Executor executor = this.f$1;
        File file = this.f$2;
        Bitmap bitmap = this.f$3;
        Duration duration = ImageExporter.PENDING_ENTRY_TTL;
        imageExporter.getClass();
        ImageExporter$$ExternalSyntheticLambda3 imageExporter$$ExternalSyntheticLambda3 = new ImageExporter$$ExternalSyntheticLambda3();
        imageExporter$$ExternalSyntheticLambda3.f$0 = imageExporter;
        imageExporter$$ExternalSyntheticLambda3.f$1 = file;
        imageExporter$$ExternalSyntheticLambda3.f$2 = bitmap;
        imageExporter$$ExternalSyntheticLambda3.f$3 = completer;
        VarHandle.storeStoreFence();
        executor.execute(imageExporter$$ExternalSyntheticLambda3);
        return "Bitmap#compress";
    }
}
