package com.android.wm.shell.desktopai.api.config;

import com.android.wm.shell.desktopai.api.ContextQueryFactory;
import com.android.wm.shell.desktopai.api.CujHandlerId;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CujConfiguration {
    private final ContextQueryFactory contextQueryFactory;
    private final String cujId;
    private final List<CujHandlerId> handlerIds;
    private final TriggerStrategy triggerStrategy;

    /* JADX WARN: Multi-variable type inference failed */
    public CujConfiguration(String str, TriggerStrategy triggerStrategy, ContextQueryFactory contextQueryFactory, List<? extends CujHandlerId> list) {
        this.cujId = str;
        this.triggerStrategy = triggerStrategy;
        this.contextQueryFactory = contextQueryFactory;
        this.handlerIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CujConfiguration copy$default(CujConfiguration cujConfiguration, String str, TriggerStrategy triggerStrategy, ContextQueryFactory contextQueryFactory, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cujConfiguration.cujId;
        }
        if ((i & 2) != 0) {
            triggerStrategy = cujConfiguration.triggerStrategy;
        }
        if ((i & 4) != 0) {
            contextQueryFactory = cujConfiguration.contextQueryFactory;
        }
        if ((i & 8) != 0) {
            list = cujConfiguration.handlerIds;
        }
        return cujConfiguration.copy(str, triggerStrategy, contextQueryFactory, list);
    }

    public final String component1() {
        return this.cujId;
    }

    public final TriggerStrategy component2() {
        return this.triggerStrategy;
    }

    public final ContextQueryFactory component3() {
        return this.contextQueryFactory;
    }

    public final List<CujHandlerId> component4() {
        return this.handlerIds;
    }

    public final CujConfiguration copy(String str, TriggerStrategy triggerStrategy, ContextQueryFactory contextQueryFactory, List<? extends CujHandlerId> list) {
        return new CujConfiguration(str, triggerStrategy, contextQueryFactory, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CujConfiguration)) {
            return false;
        }
        CujConfiguration cujConfiguration = (CujConfiguration) obj;
        return Intrinsics.areEqual(this.cujId, cujConfiguration.cujId) && Intrinsics.areEqual(this.triggerStrategy, cujConfiguration.triggerStrategy) && Intrinsics.areEqual(this.contextQueryFactory, cujConfiguration.contextQueryFactory) && Intrinsics.areEqual(this.handlerIds, cujConfiguration.handlerIds);
    }

    public final ContextQueryFactory getContextQueryFactory() {
        return this.contextQueryFactory;
    }

    public final String getCujId() {
        return this.cujId;
    }

    public final List<CujHandlerId> getHandlerIds() {
        return this.handlerIds;
    }

    public final TriggerStrategy getTriggerStrategy() {
        return this.triggerStrategy;
    }

    public int hashCode() {
        return this.handlerIds.hashCode() + ((this.contextQueryFactory.hashCode() + ((this.triggerStrategy.hashCode() + (this.cujId.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "CujConfiguration(cujId=" + this.cujId + ", triggerStrategy=" + this.triggerStrategy + ", contextQueryFactory=" + this.contextQueryFactory + ", handlerIds=" + this.handlerIds + ")";
    }
}
