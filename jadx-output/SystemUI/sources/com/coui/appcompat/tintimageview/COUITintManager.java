package com.coui.appcompat.tintimageview;

import android.graphics.PorterDuff;
import android.util.SparseArray;
import androidx.collection.LruCache;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUITintManager {
    public static final WeakHashMap INSTANCE_CACHE;
    public WeakReference mContextRef;
    public SparseArray mTintLists;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ColorFilterLruCache extends LruCache {
    }

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        INSTANCE_CACHE = new WeakHashMap();
        new ColorFilterLruCache(6);
    }
}
