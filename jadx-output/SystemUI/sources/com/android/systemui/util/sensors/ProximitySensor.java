package com.android.systemui.util.sensors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ProximitySensor extends ThresholdSensor {
    @Override // com.android.systemui.util.sensors.ThresholdSensor
    /* synthetic */ String getName();

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    /* synthetic */ String getType();

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    /* synthetic */ void setDelay(int i);

    void setSecondarySafe(boolean z);

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    /* synthetic */ void setTag(String str);
}
