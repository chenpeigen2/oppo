package com.oplus.systemui.volume.view;

import android.content.DialogInterface;
import android.view.ViewGroup;
import com.oplus.systemui.volume.observer.AnimationScaleSettingsObserver;
import com.oplus.systemui.volume.utils.VolumeAnimUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusVolumeDialogView$setDialogListener$1 implements DialogInterface.OnShowListener {
    public /* synthetic */ OplusVolumeDialogView this$0;

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        VolumeAnimUtil.sAnimationScale = AnimationScaleSettingsObserver.Companion.getInstance().getAnimationScale();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolume-Anim", "resetAnimationScale : sAnimationScale:" + VolumeAnimUtil.sAnimationScale);
        }
        ViewGroup viewGroup = this.this$0.mDialogView;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        ViewGroup viewGroup2 = this.this$0.mDialogView;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
    }
}
