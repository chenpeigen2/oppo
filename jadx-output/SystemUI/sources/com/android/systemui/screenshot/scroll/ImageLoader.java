package com.android.systemui.screenshot.scroll;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ImageLoader {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Result {
        public Bitmap mBitmap;
        public File mFilename;

        public final String toString() {
            return "Result{uri=null, fileName=" + this.mFilename + ", bitmap=" + this.mBitmap + '}';
        }
    }

    public ImageLoader(ContentResolver contentResolver) {
    }
}
