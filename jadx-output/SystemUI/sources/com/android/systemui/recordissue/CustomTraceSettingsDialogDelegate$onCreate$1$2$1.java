package com.android.systemui.recordissue;

import android.widget.CompoundButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTraceSettingsDialogDelegate$onCreate$1$2$1 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    public /* synthetic */ CustomTraceSettingsDialogDelegate$onCreate$1$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.builder.attachToBugreport = z;
                break;
            case 1:
                this.this$0.builder.winscope = z;
                break;
            default:
                this.this$0.builder.apps = z;
                break;
        }
    }
}
