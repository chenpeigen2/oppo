package com.oplus.systemui.volume.utils.material;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.view.OplusVolumeDialogView$initODICaptionsH$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class VolumePlatformBlurHostHelper$assignVolumeBarBackground$assign$1 implements Runnable {
    public /* synthetic */ View $rootView;
    public /* synthetic */ OplusVolumeSeekBar $slider;
    public /* synthetic */ int $stream;
    public /* synthetic */ VolumePlatformBlurHostHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$slider.isAttachedToWindow()) {
            Drawable drawable = (Drawable) this.this$0.barBackgroundMap.get(Integer.valueOf(this.$stream));
            if (drawable == null || !this.this$0.isKeepablePlatformBackground(drawable)) {
                this.this$0.barBackgroundMap.put(Integer.valueOf(this.$stream), VolumeBlurManager.INSTANCE.getVolumeBarBackground(this.this$0.getContext(), this.$rootView, this.$slider, ((OplusVolumeDialogView$initODICaptionsH$1) this.this$0.host).this$0.getCornerRadius(), ((OplusVolumeDialogView$initODICaptionsH$1) this.this$0.host).this$0.getMIsDefaultVolumeTheme()));
            }
            this.$slider.setBackground((Drawable) this.this$0.barBackgroundMap.get(Integer.valueOf(this.$stream)));
            this.$slider.assignProgressPlatformBlur();
        }
    }
}
