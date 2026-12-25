package com.android.systemui.recordissue;

import android.content.DialogInterface;
import com.android.traceur.TraceConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTraceSettingsDialogDelegate$beforeCreate$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.this$0.onSave.run();
        CustomTraceState customTraceState = this.this$0.customTraceState;
        TraceConfig.Builder builder = this.this$0.builder;
        builder.getClass();
        customTraceState.setTraceConfig(new TraceConfig(builder.bufferSizeKb, builder.winscope, builder.apps, builder.longTrace, builder.attachToBugreport, builder.maxLongTraceSizeMb, builder.maxLongTraceDurationMinutes, builder.tags));
    }
}
