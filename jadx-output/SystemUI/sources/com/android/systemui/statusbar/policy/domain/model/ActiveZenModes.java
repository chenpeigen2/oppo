package com.android.systemui.statusbar.policy.domain.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ActiveZenModes {
    public final int count;
    private final ZenModeInfo main;
    private final List<String> names;

    public ActiveZenModes(List<String> list, ZenModeInfo zenModeInfo) {
        this.names = list;
        this.main = zenModeInfo;
        if (list.isEmpty() || zenModeInfo != null) {
            this.count = list.size();
        } else {
            Path$$ExternalSyntheticBUOutline0.m("If names is not empty, main mode must be non-null");
            throw null;
        }
    }

    public final List<String> component1() {
        return this.names;
    }

    public final ZenModeInfo component2() {
        return this.main;
    }

    public final ActiveZenModes copy(List<String> list, ZenModeInfo zenModeInfo) {
        return new ActiveZenModes(list, zenModeInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveZenModes)) {
            return false;
        }
        ActiveZenModes activeZenModes = (ActiveZenModes) obj;
        return Intrinsics.areEqual(this.names, activeZenModes.names) && Intrinsics.areEqual(this.main, activeZenModes.main);
    }

    public final int getCount() {
        return this.count;
    }

    public final ZenModeInfo getMain() {
        return this.main;
    }

    public final List<String> getNames() {
        return this.names;
    }

    public final int hashCode() {
        int iHashCode = this.names.hashCode() * 31;
        ZenModeInfo zenModeInfo = this.main;
        return iHashCode + (zenModeInfo == null ? 0 : zenModeInfo.hashCode());
    }

    public String toString() {
        return "ActiveZenModes(names=" + this.names + ", main=" + this.main + ")";
    }
}
