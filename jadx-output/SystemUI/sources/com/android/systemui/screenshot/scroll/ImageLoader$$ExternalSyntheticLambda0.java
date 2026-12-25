package com.android.systemui.screenshot.scroll;

import android.graphics.BitmapFactory;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.scroll.ImageLoader;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ImageLoader$$ExternalSyntheticLambda0 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ File f$0;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) throws IOException {
        File file = this.f$0;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                ImageLoader.Result result = new ImageLoader.Result();
                result.mFilename = file;
                result.mBitmap = BitmapFactory.decodeStream(bufferedInputStream);
                completer.set(result);
                bufferedInputStream.close();
                return "BitmapFactory#decodeStream";
            } finally {
            }
        } catch (IOException e) {
            completer.setException(e);
            return "BitmapFactory#decodeStream";
        }
    }
}
