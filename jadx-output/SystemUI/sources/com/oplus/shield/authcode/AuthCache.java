package com.oplus.shield.authcode;

import android.content.Context;
import android.util.LruCache;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class AuthCache {
    public final LruCache mCache = new LruCache(40);
    public final Context mContext;
    public String mPlatformSignature;

    public AuthCache(Context context) {
        this.mContext = context;
    }
}
