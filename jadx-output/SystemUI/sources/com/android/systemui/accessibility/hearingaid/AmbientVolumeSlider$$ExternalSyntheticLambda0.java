package com.android.systemui.accessibility.hearingaid;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AmbientVolumeSlider$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ AmbientVolumeSlider f$0;
    public /* synthetic */ View.OnClickListener f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AmbientVolumeSlider ambientVolumeSlider = this.f$0;
        View.OnClickListener onClickListener = this.f$1;
        int i = ambientVolumeSlider.mMuteState;
        if (i == 2) {
            return;
        }
        ambientVolumeSlider.setMuteState(i == 1 ? 0 : 1);
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
