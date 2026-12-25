package com.android.systemui.accessibility;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.ViewPropertyAnimator;
import java.lang.invoke.VarHandle;
import java.util.Collections;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MagnificationModeSwitch$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MagnificationModeSwitch f$0;

    public /* synthetic */ MagnificationModeSwitch$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int i = this.$r8$classId;
        MagnificationModeSwitch magnificationModeSwitch = this.f$0;
        switch (i) {
            case 0:
                ViewPropertyAnimator duration = magnificationModeSwitch.mImageView.animate().alpha(0.0f).setDuration(300L);
                MagnificationModeSwitch$$ExternalSyntheticLambda5 magnificationModeSwitch$$ExternalSyntheticLambda5 = new MagnificationModeSwitch$$ExternalSyntheticLambda5(4);
                magnificationModeSwitch$$ExternalSyntheticLambda5.f$0 = magnificationModeSwitch;
                VarHandle.storeStoreFence();
                duration.withEndAction(magnificationModeSwitch$$ExternalSyntheticLambda5).start();
                magnificationModeSwitch.mIsFadeOutAnimating = true;
                break;
            case 1:
                magnificationModeSwitch.mImageView.setSystemGestureExclusionRects(Collections.singletonList(new Rect(0, 0, magnificationModeSwitch.mImageView.getWidth(), magnificationModeSwitch.mImageView.getHeight())));
                break;
            case 2:
                MagnificationModeSwitch.$r8$lambda$mtNrNgE2my8A8hNQtyhcORqH51w(magnificationModeSwitch);
                break;
            case 3:
                magnificationModeSwitch.mImageView.animate().alpha(1.0f).setDuration(300L).start();
                break;
            default:
                magnificationModeSwitch.removeButton();
                break;
        }
    }
}
