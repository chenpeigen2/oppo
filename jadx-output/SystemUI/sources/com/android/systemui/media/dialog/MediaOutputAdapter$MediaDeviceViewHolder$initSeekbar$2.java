package com.android.systemui.media.dialog;

import android.graphics.drawable.Drawable;
import com.android.systemui.media.dialog.MediaOutputAdapter;
import com.google.android.material.slider.Slider;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2 implements Slider.OnChangeListener {
    public /* synthetic */ int $currentVolume;
    public /* synthetic */ Drawable $deviceDrawable;
    public /* synthetic */ Drawable $muteDrawable;
    public /* synthetic */ Function1 $volumeChangeCallback;
    public /* synthetic */ MediaOutputAdapter.MediaDeviceViewHolder this$0;

    @Override // com.google.android.material.slider.Slider.OnChangeListener
    public final void onValueChange(Slider slider, float f, boolean z) {
        MediaOutputAdapter.MediaDeviceViewHolder mediaDeviceViewHolder = this.this$0;
        mediaDeviceViewHolder.getMSlider().setStateDescription(mediaDeviceViewHolder.getSliderStateDescription());
        if (z) {
            int i = (int) f;
            mediaDeviceViewHolder.updateSliderIconsVisibility(this.$deviceDrawable, this.$muteDrawable, i);
            if (i != this.$currentVolume) {
                mediaDeviceViewHolder.setLatestVolumeRequest(i);
                this.$volumeChangeCallback.invoke(Integer.valueOf(i));
            }
        }
    }
}
