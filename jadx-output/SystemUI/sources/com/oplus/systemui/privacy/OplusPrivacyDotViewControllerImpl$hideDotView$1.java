package com.oplus.systemui.privacy;

import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.statusbar.events.SystemStatusAnimationCallback;
import com.android.systemui.statusbar.events.SystemStatusAnimationScheduler;
import com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPrivacyDotViewControllerImpl$hideDotView$1 implements Runnable {
    public /* synthetic */ Object $dot;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusPrivacyDotViewControllerImpl$hideDotView$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException, SecurityException, IllegalArgumentException {
        switch (this.$r8$classId) {
            case 0:
                View viewFindViewById = ((View) this.$dot).findViewById(R.id.privacy_dot);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(4);
                    break;
                }
                break;
            case 1:
                SystemStatusAnimationScheduler systemStatusAnimationScheduler = ((OplusPrivacyDotViewControllerImpl) this.$dot).animationScheduler;
                SystemStatusAnimationCallback systemStatusAnimationCallback = ((OplusPrivacyDotViewControllerImpl) this.$dot).systemStatusAnimationCallback;
                SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = (SystemStatusAnimationSchedulerImpl) systemStatusAnimationScheduler;
                systemStatusAnimationSchedulerImpl.getClass();
                systemStatusAnimationSchedulerImpl.addCallback(systemStatusAnimationCallback);
                break;
            case 2:
                OplusPrivacyDotViewControllerImpl oplusPrivacyDotViewControllerImpl = (OplusPrivacyDotViewControllerImpl) this.$dot;
                if (oplusPrivacyDotViewControllerImpl.displayConfigPending) {
                    int i = oplusPrivacyDotViewControllerImpl.pendingTargetRotation;
                    int i2 = oplusPrivacyDotViewControllerImpl.pendingTargetWidth;
                    int i3 = oplusPrivacyDotViewControllerImpl.pendingTargetHeight;
                    StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("applyDisplayConfig by timeout targetRot=", i, i2, " targetSize=", SurfaceAnimValueHolder.PROPERTY_X);
                    sbM.append(i3);
                    Log.w("OplusPrivacyDotViewController", sbM.toString());
                    ((OplusPrivacyDotViewControllerImpl) this.$dot).applyDisplayConfig("timeout");
                    break;
                }
                break;
            default:
                OplusPrivacyDotViewControllerImpl.access$processNextViewState((OplusPrivacyDotViewControllerImpl) this.$dot);
                break;
        }
    }
}
