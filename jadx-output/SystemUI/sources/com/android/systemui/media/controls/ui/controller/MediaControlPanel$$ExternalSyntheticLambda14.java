package com.android.systemui.media.controls.ui.controller;

import android.content.Intent;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.android.systemui.media.controls.shared.model.MediaData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda14 implements Function0 {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ TextView f$1;
    public /* synthetic */ MediaData f$2;
    public /* synthetic */ TextView f$3;
    public /* synthetic */ ConstraintSet f$4;
    public /* synthetic */ ConstraintSet f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaControlPanel mediaControlPanel = this.f$0;
        TextView textView = this.f$1;
        MediaData mediaData = this.f$2;
        TextView textView2 = this.f$3;
        ConstraintSet constraintSet = this.f$4;
        ConstraintSet constraintSet2 = this.f$5;
        Intent intent = MediaControlPanel.SETTINGS_INTENT;
        textView.setText(mediaData.getSong());
        textView2.setText(mediaData.getArtist());
        boolean z = mediaData.isExplicit;
        MediaControlPanel.setVisibleAndAlpha(constraintSet, R.id.media_explicit_indicator, z);
        MediaControlPanel.setVisibleAndAlpha(constraintSet2, R.id.media_explicit_indicator, z);
        mediaControlPanel.mMediaViewController.refreshState();
        return Unit.INSTANCE;
    }
}
