package com.android.systemui.accessibility.hearingaid;

import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AmbientVolumeLayout$$ExternalSyntheticLambda1 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AmbientVolumeLayout f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.$r8$classId;
        AmbientVolumeLayout ambientVolumeLayout = this.f$0;
        Integer num = (Integer) obj;
        AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) obj2;
        switch (i) {
            case 0:
                int i2 = AmbientVolumeLayout.$r8$clinit;
                int iIntValue = num.intValue();
                boolean z = ambientVolumeLayout.mExpanded;
                if (iIntValue != 999) {
                    ambientVolumeSlider.setVisibility(z ? 0 : 8);
                    break;
                } else {
                    ambientVolumeSlider.setVisibility(z ? 8 : 0);
                    break;
                }
            default:
                int i3 = AmbientVolumeLayout.$r8$clinit;
                if (num.intValue() != 999) {
                    ambientVolumeSlider.setMuteState(ambientVolumeLayout.getSliderMuteState(999));
                    break;
                }
                break;
        }
    }
}
