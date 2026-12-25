package com.android.systemui.screenshot.scroll;

import android.graphics.Rect;
import android.widget.ImageView;
import com.android.systemui.screenshot.ScreenshotController$reloadAssets$1;
import com.android.systemui.screenshot.scroll.LongScreenshotData;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LongScreenshotActivity$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LongScreenshotActivity f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    public /* synthetic */ LongScreenshotActivity$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                LongScreenshotActivity longScreenshotActivity = this.f$0;
                float f = this.f$1;
                float f2 = this.f$2;
                int i = LongScreenshotActivity.$r8$clinit;
                longScreenshotActivity.updateImageDimensions();
                ImageView imageView = longScreenshotActivity.mEnterTransitionView;
                LongScreenshotActivity$$ExternalSyntheticLambda4 longScreenshotActivity$$ExternalSyntheticLambda4 = new LongScreenshotActivity$$ExternalSyntheticLambda4(2);
                longScreenshotActivity$$ExternalSyntheticLambda4.f$0 = longScreenshotActivity;
                longScreenshotActivity$$ExternalSyntheticLambda4.f$1 = f;
                longScreenshotActivity$$ExternalSyntheticLambda4.f$2 = f2;
                VarHandle.storeStoreFence();
                imageView.post(longScreenshotActivity$$ExternalSyntheticLambda4);
                break;
            case 1:
                LongScreenshotActivity.m6645$r8$lambda$sGWhX7UshiwRG1oGixE288Epm8(this.f$0, this.f$1, this.f$2);
                break;
            default:
                LongScreenshotActivity longScreenshotActivity2 = this.f$0;
                float f3 = this.f$1;
                float f4 = this.f$2;
                int i2 = LongScreenshotActivity.$r8$clinit;
                Rect rect = new Rect();
                longScreenshotActivity2.mEnterTransitionView.getBoundsOnScreen(rect);
                LongScreenshotData.TransitionDestination transitionDestination = (LongScreenshotData.TransitionDestination) longScreenshotActivity2.mLongScreenshotHolder.mTransitionDestinationCallback.getAndSet(null);
                LongScreenshotActivity$$ExternalSyntheticLambda4 longScreenshotActivity$$ExternalSyntheticLambda42 = new LongScreenshotActivity$$ExternalSyntheticLambda4(1);
                longScreenshotActivity$$ExternalSyntheticLambda42.f$0 = longScreenshotActivity2;
                longScreenshotActivity$$ExternalSyntheticLambda42.f$1 = f3;
                longScreenshotActivity$$ExternalSyntheticLambda42.f$2 = f4;
                VarHandle.storeStoreFence();
                ScrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1 scrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1 = (ScrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1) transitionDestination;
                ((ScreenshotController$reloadAssets$1) scrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1.$transition).onTransitionReady(rect, longScreenshotActivity$$ExternalSyntheticLambda42, scrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1.$it);
                break;
        }
    }
}
