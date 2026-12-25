package com.oplus.systemui.media.seedling.utils;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FileUtil$saveBitmapToFile$1$2 implements Callable {
    public /* synthetic */ Object $e;
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$r8$classId) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("FileNotFoundException: ", ((FileNotFoundException) this.$e).getMessage());
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("save bitmap to file: ", ((File) this.$e).getAbsolutePath());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("IOException: ", ((IOException) this.$e).getMessage());
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("SecurityException: ", ((SecurityException) this.$e).getMessage());
        }
    }
}
