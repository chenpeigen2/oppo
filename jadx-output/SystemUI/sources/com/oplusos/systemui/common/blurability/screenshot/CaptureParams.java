package com.oplusos.systemui.common.blurability.screenshot;

import android.os.IBinder;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CaptureParams {
    public final float compressRatioOfScreenSize;
    private final IBinder[] excludedWindowTokens;
    private final Function0 requireDefaultDrawable;

    public CaptureParams(float f, IBinder[] iBinderArr, Function0 function0) {
        this.compressRatioOfScreenSize = f;
        this.excludedWindowTokens = iBinderArr;
        this.requireDefaultDrawable = function0;
    }

    public final float getCompressRatioOfScreenSize() {
        return this.compressRatioOfScreenSize;
    }

    public final IBinder[] getExcludedWindowTokens() {
        return this.excludedWindowTokens;
    }

    public final Function0 getRequireDefaultDrawable() {
        return this.requireDefaultDrawable;
    }
}
