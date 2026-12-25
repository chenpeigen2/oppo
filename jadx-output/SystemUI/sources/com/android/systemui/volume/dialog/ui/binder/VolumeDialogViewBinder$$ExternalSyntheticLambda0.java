package com.android.systemui.volume.dialog.ui.binder;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogViewBinder$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Resources.NotFoundException {
        int dimensionPixelSize;
        int i = this.$r8$classId;
        Context context = this.f$0;
        switch (i) {
            case 0:
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.volume_dialog_slider_vertical_margin);
                break;
            case 1:
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.volume_dialog_slider_horizontal_margin);
                break;
            case 2:
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.volume_dialog_slider_vertical_margin_with_captions_toggle);
                break;
            case 3:
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.volume_dialog_slider_horizontal_margin_with_captions_toggle);
                break;
            case 4:
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.volume_dialog_horizontal_slider_width);
                break;
            default:
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.volume_dialog_horizontal_slider_width_with_captions);
                break;
        }
        return Integer.valueOf(dimensionPixelSize);
    }
}
