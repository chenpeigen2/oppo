package com.oplus.keyguard.config;

import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BaseUiStyleConfig extends Config {
    private final AffordanceConfig slotEndAffordanceConfig;
    private final AffordanceConfig slotStartAffordanceConfig;

    public /* synthetic */ BaseUiStyleConfig(AffordanceConfig affordanceConfig, AffordanceConfig affordanceConfig2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : affordanceConfig, (i & 2) != 0 ? null : affordanceConfig2);
    }

    public static /* synthetic */ BaseUiStyleConfig copy$default(BaseUiStyleConfig baseUiStyleConfig, AffordanceConfig affordanceConfig, AffordanceConfig affordanceConfig2, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: copy");
            return null;
        }
        if ((i & 1) != 0) {
            affordanceConfig = baseUiStyleConfig.slotStartAffordanceConfig;
        }
        if ((i & 2) != 0) {
            affordanceConfig2 = baseUiStyleConfig.slotEndAffordanceConfig;
        }
        return baseUiStyleConfig.copy(affordanceConfig, affordanceConfig2);
    }

    public final BaseUiStyleConfig copy(AffordanceConfig affordanceConfig, AffordanceConfig affordanceConfig2) {
        return new BaseUiStyleConfig(affordanceConfig, affordanceConfig2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseUiStyleConfig)) {
            return false;
        }
        BaseUiStyleConfig baseUiStyleConfig = (BaseUiStyleConfig) obj;
        return Intrinsics.areEqual(this.slotStartAffordanceConfig, baseUiStyleConfig.slotStartAffordanceConfig) && Intrinsics.areEqual(this.slotEndAffordanceConfig, baseUiStyleConfig.slotEndAffordanceConfig);
    }

    public final AffordanceConfig getSlotEndAffordanceConfig() {
        return this.slotEndAffordanceConfig;
    }

    public final AffordanceConfig getSlotStartAffordanceConfig() {
        return this.slotStartAffordanceConfig;
    }

    public int hashCode() {
        AffordanceConfig affordanceConfig = this.slotStartAffordanceConfig;
        int iHashCode = (affordanceConfig != null ? affordanceConfig.hashCode() : 0) * 31;
        AffordanceConfig affordanceConfig2 = this.slotEndAffordanceConfig;
        return iHashCode + (affordanceConfig2 != null ? affordanceConfig2.hashCode() : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseUiStyleConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public BaseUiStyleConfig(AffordanceConfig affordanceConfig, AffordanceConfig affordanceConfig2) {
        this.slotStartAffordanceConfig = affordanceConfig;
        this.slotEndAffordanceConfig = affordanceConfig2;
    }
}
