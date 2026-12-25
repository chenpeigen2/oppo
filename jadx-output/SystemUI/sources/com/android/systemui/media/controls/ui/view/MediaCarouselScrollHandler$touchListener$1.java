package com.android.systemui.media.controls.ui.view;

import android.view.MotionEvent;
import com.android.systemui.Gefingerpoken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaCarouselScrollHandler$touchListener$1 implements Gefingerpoken {
    public /* synthetic */ MediaCarouselScrollHandler this$0;

    @Override // com.android.systemui.Gefingerpoken
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MediaCarouselScrollHandler mediaCarouselScrollHandler = this.this$0;
        motionEvent.getClass();
        return mediaCarouselScrollHandler.gestureDetector.onTouchEvent(motionEvent);
    }

    @Override // com.android.systemui.Gefingerpoken
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        MediaCarouselScrollHandler mediaCarouselScrollHandler = this.this$0;
        motionEvent.getClass();
        return MediaCarouselScrollHandler.access$onTouch(mediaCarouselScrollHandler, motionEvent);
    }
}
