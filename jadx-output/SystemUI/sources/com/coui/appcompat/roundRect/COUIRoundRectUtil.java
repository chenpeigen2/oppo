package com.coui.appcompat.roundRect;

import android.graphics.Path;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class COUIRoundRectUtil {
    public Path mPath;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class SInstanceHolder {
        public static final COUIRoundRectUtil sInstance;

        static {
            COUIRoundRectUtil cOUIRoundRectUtil = new COUIRoundRectUtil();
            cOUIRoundRectUtil.mPath = new Path();
            sInstance = cOUIRoundRectUtil;
        }
    }

    public static COUIRoundRectUtil getInstance() {
        return SInstanceHolder.sInstance;
    }
}
