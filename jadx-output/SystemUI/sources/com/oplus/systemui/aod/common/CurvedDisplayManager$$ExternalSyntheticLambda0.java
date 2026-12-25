package com.oplus.systemui.aod.common;

import android.animation.Animator;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.surface.OplusAodCurvedDisplayView;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CurvedDisplayManager$$ExternalSyntheticLambda0 implements OplusAodCurvedDisplayView.AnimationEndListener {
    public /* synthetic */ CurvedDisplayManager f$0;

    @Override // com.oplus.systemui.aod.surface.OplusAodCurvedDisplayView.AnimationEndListener
    public final void onAnimationEnd(Animator animator) {
        CurvedDisplayManager curvedDisplayManager = this.f$0;
        curvedDisplayManager.getClass();
        LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "onAnimationEnd");
        curvedDisplayManager.mCurvedDisplayView.invalidate();
        DreamHelper dreamHelper = DreamHelper.getInstance();
        OplusAodCurvedDisplayView oplusAodCurvedDisplayView = curvedDisplayManager.mCurvedDisplayView;
        ChildHelper$$ExternalSyntheticOutline0.m("DreamHelper", new StringBuilder("removeCurvedDisplayView mDreamPolicy "), dreamHelper.mDreamPolicy == null);
        IDreamPolicy iDreamPolicy = dreamHelper.mDreamPolicy;
        if (iDreamPolicy != null) {
            iDreamPolicy.removeCurvedDisplayView(oplusAodCurvedDisplayView);
        }
        curvedDisplayManager.mHandler.removeCallbacksAndMessages(null);
        curvedDisplayManager.mCurvedDisplayView = null;
        curvedDisplayManager.mCurvedDisplayRecordMap = null;
    }
}
