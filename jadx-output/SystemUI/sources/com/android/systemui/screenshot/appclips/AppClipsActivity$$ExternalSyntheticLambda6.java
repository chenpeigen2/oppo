package com.android.systemui.screenshot.appclips;

import android.widget.CompoundButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsActivity$$ExternalSyntheticLambda6 implements CompoundButton.OnCheckedChangeListener {
    public /* synthetic */ AppClipsActivity f$0;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.f$0.mBacklinksDataTextView.setVisibility(z ? 0 : 8);
    }
}
