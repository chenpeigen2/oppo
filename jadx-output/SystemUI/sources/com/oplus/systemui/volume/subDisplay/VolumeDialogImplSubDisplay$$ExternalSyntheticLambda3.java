package com.oplus.systemui.volume.subDisplay;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VolumeDialogImplSubDisplay$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ VolumeDialogImplSubDisplay f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.f$0;
        Boolean bool = (Boolean) obj;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", "mBlurEnabledListener: " + bool);
        }
        volumeDialogImplSubDisplay.mCrossWindowBlurEnabled = bool.booleanValue();
        boolean zBooleanValue = bool.booleanValue();
        Context context = volumeDialogImplSubDisplay.mWindowContext;
        int color = zBooleanValue ? context.getColor(R.color.volume_dragonfly_seekbar_bg_color) : context.getColor(R.color.volume_dragonfly_seekbar_bg_color_no_blur);
        Iterator it = volumeDialogImplSubDisplay.mRows.iterator();
        while (it.hasNext()) {
            ((VolumeDialogImplSubDisplay.VolumeRow) it.next()).slider.resetBackgroundColor(color);
        }
    }
}
