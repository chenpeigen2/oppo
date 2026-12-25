package com.effects.lingguang.sysfx;

import android.graphics.Canvas;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SysFXEffect {
    void onDraw(Canvas canvas);

    void onSizeChanged(int i, int i2, int i3, int i4);

    void release();

    void updateAnimations(float[] fArr, boolean z);
}
