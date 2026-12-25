package com.oplus.systemui.keyguard.wallpaper;

import android.graphics.Bitmap;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class PubResource {
    public static final Set RECYCLED_BITMAPS = Collections.synchronizedSet(new HashSet(1));

    public static Bitmap fetchOneFromRecycleBin() {
        Bitmap bitmap;
        Set set = RECYCLED_BITMAPS;
        synchronized (set) {
            try {
                if (set.isEmpty()) {
                    bitmap = null;
                } else {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        bitmap = (Bitmap) ((SoftReference) it.next()).get();
                        if (bitmap != null && bitmap.isMutable()) {
                            it.remove();
                            break;
                        }
                        it.remove();
                    }
                    bitmap = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bitmap;
    }
}
