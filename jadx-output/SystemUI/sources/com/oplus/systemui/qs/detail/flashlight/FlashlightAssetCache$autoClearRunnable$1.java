package com.oplus.systemui.qs.detail.flashlight;

import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightAssetCache$autoClearRunnable$1 implements Runnable {
    public static final FlashlightAssetCache$autoClearRunnable$1 INSTANCE = new FlashlightAssetCache$autoClearRunnable$1();

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.i$default(LogUtil.TAG_QS, "FlashlightAssetCache", "autoClearRunnable: clear caches after delay", null, 8);
        FlashlightAssetCache.INSTANCE.getClass();
        FlashlightAssetCache.clearLiteBitmap();
        FlashlightAssetCache.clearFullEffectCache();
    }
}
