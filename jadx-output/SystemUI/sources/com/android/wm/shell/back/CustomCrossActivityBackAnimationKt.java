package com.android.wm.shell.back;

import android.graphics.Rect;
import android.view.animation.Animation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CustomCrossActivityBackAnimationKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeAnimation(Animation animation, Rect rect) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        animation.initialize(iWidth, iHeight, iWidth, iHeight);
    }
}
