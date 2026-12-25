package com.android.systemui.recordissue;

import android.widget.CompoundButton;
import android.widget.TextView;
import kotlin.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTraceSettingsDialogDelegate$onCreate$1$4$1 implements CompoundButton.OnCheckedChangeListener {
    public /* synthetic */ Lazy $disabledAlpha$delegate;
    public /* synthetic */ TextView $longTraceDurationText;
    public /* synthetic */ TextView $longTraceSizeText;
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.this$0.builder.longTrace = z;
        this.$longTraceDurationText.setEnabled(z);
        this.$longTraceSizeText.setEnabled(z);
        float fFloatValue = z ? 1.0f : ((Number) this.$disabledAlpha$delegate.getValue()).floatValue();
        this.$longTraceDurationText.setAlpha(fFloatValue);
        this.$longTraceSizeText.setAlpha(fFloatValue);
    }
}
