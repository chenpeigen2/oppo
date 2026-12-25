package com.android.systemui.recordissue;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTraceSettingsDialogDelegate$onCreate$1$3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    public /* synthetic */ CustomTraceSettingsDialogDelegate$onCreate$1$3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.builder.bufferSizeKb = ((Integer) obj).intValue();
                break;
            case 1:
                this.this$0.builder.maxLongTraceDurationMinutes = ((Integer) obj).intValue();
                break;
            default:
                this.this$0.builder.maxLongTraceSizeMb = ((Integer) obj).intValue();
                break;
        }
    }
}
