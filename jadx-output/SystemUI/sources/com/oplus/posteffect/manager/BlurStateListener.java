package com.oplus.posteffect.manager;

import android.graphics.Rect;
import com.oplus.posteffect.image.ContentImage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BlurStateListener {
    void onBlurComplete(int i, ContentImage contentImage, int i2, float f, Rect rect);

    void onBlurReleased();

    void onBlurRemoved(int i);
}
