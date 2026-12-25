package com.android.systemui.controls;

import android.util.StatsEvent;
import android.util.StatsLog;
import com.android.internal.logging.InstanceIdSequence;
import com.android.systemui.controls.ui.ControlViewHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ControlsMetricsLoggerImpl implements ControlsMetricsLogger {
    public static final Companion Companion = new Companion();
    public int instanceId;
    private final InstanceIdSequence instanceIdSequence = new InstanceIdSequence(8192);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final void assignInstanceId() {
        this.instanceId = this.instanceIdSequence.newInstanceId().getId();
    }

    @Override // com.android.systemui.controls.ControlsMetricsLogger
    public /* bridge */ /* synthetic */ void drag(ControlViewHolder controlViewHolder, boolean z) {
        super.drag(controlViewHolder, z);
    }

    public final void log(int i, int i2, int i3, boolean z) {
        int i4 = this.instanceId;
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(349);
        builderNewBuilder.writeInt(i);
        builderNewBuilder.writeInt(i4);
        builderNewBuilder.writeInt(i2);
        builderNewBuilder.writeInt(i3);
        builderNewBuilder.addBooleanAnnotation((byte) 1, true);
        builderNewBuilder.writeBoolean(z);
        builderNewBuilder.usePooledBuffer();
        StatsLog.write(builderNewBuilder.build());
    }

    @Override // com.android.systemui.controls.ControlsMetricsLogger
    public /* bridge */ /* synthetic */ void longPress(ControlViewHolder controlViewHolder, boolean z) {
        super.longPress(controlViewHolder, z);
    }

    @Override // com.android.systemui.controls.ControlsMetricsLogger
    public /* bridge */ /* synthetic */ void refreshEnd(ControlViewHolder controlViewHolder, boolean z) {
        super.refreshEnd(controlViewHolder, z);
    }

    @Override // com.android.systemui.controls.ControlsMetricsLogger
    public /* bridge */ /* synthetic */ void touch(ControlViewHolder controlViewHolder, boolean z) {
        super.touch(controlViewHolder, z);
    }
}
