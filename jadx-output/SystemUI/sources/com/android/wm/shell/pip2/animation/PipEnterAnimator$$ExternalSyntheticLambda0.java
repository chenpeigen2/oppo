package com.android.wm.shell.pip2.animation;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Rect;
import com.android.wm.shell.pip2.animation.PipEnterAnimator;
import com.android.wm.shell.pip2.phone.PipAppIconOverlay;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipEnterAnimator$$ExternalSyntheticLambda0 implements PipEnterAnimator.PipAppIconOverlaySupplier {
    public /* synthetic */ PipEnterAnimator f$0;

    @Override // com.android.wm.shell.pip2.animation.PipEnterAnimator.PipAppIconOverlaySupplier
    public final PipAppIconOverlay get(Context context, Rect rect, Rect rect2, ActivityInfo activityInfo, int i) {
        return this.f$0.getAppIconOverlay(context, rect, rect2, activityInfo, i);
    }
}
