package com.android.systemui.qs.tiles.base.shared.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTilePolicy;
import com.heytap.accessory.constant.AFConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSTileConfig {
    public final boolean autoRemoveOnUnavailable;
    private final TileCategory category;
    private final InstanceId instanceId;
    private final String metricsSpec;
    private final QSTilePolicy policy;
    private final TileSpec tileSpec;
    private final QSTileUIConfig uiConfig;

    public /* synthetic */ QSTileConfig(TileSpec tileSpec, QSTileUIConfig qSTileUIConfig, InstanceId instanceId, TileCategory tileCategory, String str, QSTilePolicy qSTilePolicy, int i) {
        this(tileSpec, qSTileUIConfig, instanceId, tileCategory, (i & 16) != 0 ? tileSpec.getSpec() : str, (i & 32) != 0 ? QSTilePolicy.NoRestrictions.INSTANCE : qSTilePolicy, (i & 64) != 0);
    }

    public final TileSpec component1() {
        return this.tileSpec;
    }

    public final QSTileUIConfig component2() {
        return this.uiConfig;
    }

    public final InstanceId component3() {
        return this.instanceId;
    }

    public final TileCategory component4() {
        return this.category;
    }

    public final String component5() {
        return this.metricsSpec;
    }

    public final QSTilePolicy component6() {
        return this.policy;
    }

    public final QSTileConfig copy(TileSpec tileSpec, QSTileUIConfig qSTileUIConfig, InstanceId instanceId, TileCategory tileCategory, String str, QSTilePolicy qSTilePolicy, boolean z) {
        return new QSTileConfig(tileSpec, qSTileUIConfig, instanceId, tileCategory, str, qSTilePolicy, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QSTileConfig)) {
            return false;
        }
        QSTileConfig qSTileConfig = (QSTileConfig) obj;
        return Intrinsics.areEqual(this.tileSpec, qSTileConfig.tileSpec) && Intrinsics.areEqual(this.uiConfig, qSTileConfig.uiConfig) && Intrinsics.areEqual(this.instanceId, qSTileConfig.instanceId) && this.category == qSTileConfig.category && Intrinsics.areEqual(this.metricsSpec, qSTileConfig.metricsSpec) && Intrinsics.areEqual(this.policy, qSTileConfig.policy) && this.autoRemoveOnUnavailable == qSTileConfig.autoRemoveOnUnavailable;
    }

    public final boolean getAutoRemoveOnUnavailable() {
        return this.autoRemoveOnUnavailable;
    }

    public final TileCategory getCategory() {
        return this.category;
    }

    public final InstanceId getInstanceId() {
        return this.instanceId;
    }

    public final String getMetricsSpec() {
        return this.metricsSpec;
    }

    public final QSTilePolicy getPolicy() {
        return this.policy;
    }

    public final TileSpec getTileSpec() {
        return this.tileSpec;
    }

    public final QSTileUIConfig getUiConfig() {
        return this.uiConfig;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.autoRemoveOnUnavailable) + ((this.policy.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.category.hashCode() + ((this.instanceId.hashCode() + ((this.uiConfig.hashCode() + (this.tileSpec.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.metricsSpec)) * 31);
    }

    public String toString() {
        TileSpec tileSpec = this.tileSpec;
        QSTileUIConfig qSTileUIConfig = this.uiConfig;
        InstanceId instanceId = this.instanceId;
        TileCategory tileCategory = this.category;
        String str = this.metricsSpec;
        QSTilePolicy qSTilePolicy = this.policy;
        StringBuilder sb = new StringBuilder("QSTileConfig(tileSpec=");
        sb.append(tileSpec);
        sb.append(", uiConfig=");
        sb.append(qSTileUIConfig);
        sb.append(", instanceId=");
        sb.append(instanceId);
        sb.append(", category=");
        sb.append(tileCategory);
        sb.append(", metricsSpec=");
        sb.append(str);
        sb.append(", policy=");
        sb.append(qSTilePolicy);
        sb.append(", autoRemoveOnUnavailable=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.autoRemoveOnUnavailable);
    }

    public QSTileConfig(TileSpec tileSpec, QSTileUIConfig qSTileUIConfig, InstanceId instanceId, TileCategory tileCategory, String str) {
        this(tileSpec, qSTileUIConfig, instanceId, tileCategory, str, (QSTilePolicy) null, 96);
    }

    public QSTileConfig(TileSpec tileSpec, QSTileUIConfig qSTileUIConfig, InstanceId instanceId, TileCategory tileCategory, String str, QSTilePolicy qSTilePolicy) {
        this(tileSpec, qSTileUIConfig, instanceId, tileCategory, str, qSTilePolicy, 64);
    }

    public QSTileConfig(TileSpec tileSpec, QSTileUIConfig qSTileUIConfig, InstanceId instanceId, TileCategory tileCategory, String str, QSTilePolicy qSTilePolicy, boolean z) {
        this.tileSpec = tileSpec;
        this.uiConfig = qSTileUIConfig;
        this.instanceId = instanceId;
        this.category = tileCategory;
        this.metricsSpec = str;
        this.policy = qSTilePolicy;
        this.autoRemoveOnUnavailable = z;
    }

    public QSTileConfig(TileSpec tileSpec, QSTileUIConfig qSTileUIConfig, InstanceId instanceId, TileCategory tileCategory) {
        this(tileSpec, qSTileUIConfig, instanceId, tileCategory, (String) null, (QSTilePolicy) null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
    }
}
