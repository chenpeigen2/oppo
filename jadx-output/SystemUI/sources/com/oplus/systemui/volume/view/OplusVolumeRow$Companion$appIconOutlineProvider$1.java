package com.oplus.systemui.volume.view;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.android.systemui.R;
import com.oplus.systemui.volume.utils.material.VolumeBlurManager;
import com.oplusos.systemui.common.util.GlobalActionsUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusVolumeRow$Companion$appIconOutlineProvider$1 extends ViewOutlineProvider {
    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        VolumeBlurManager.INSTANCE.setOutlineRect(outline, new Rect(0, 0, view.getWidth(), view.getHeight()), GlobalActionsUtils.dp2px(view.getContext(), 5.5f), view.getResources().getFloat(R.dimen.volume_app_icon_radius_weight));
    }
}
