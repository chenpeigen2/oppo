package com.oplus.keyguard.config;

import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class WidgetsDataConfig extends Config {
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_CONTAINER_COLS = 4;
    public static final int DEFAULT_CONTAINER_ROWS = 1;
    private final Pair<Integer, Integer> containerSize;
    private final String gridDataString;

    public /* synthetic */ WidgetsDataConfig(Pair pair, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Pair(1, 4) : pair, (i & 2) != 0 ? "" : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WidgetsDataConfig copy$default(WidgetsDataConfig widgetsDataConfig, Pair pair, String str, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: copy");
            return null;
        }
        if ((i & 1) != 0) {
            pair = widgetsDataConfig.containerSize;
        }
        if ((i & 2) != 0) {
            str = widgetsDataConfig.gridDataString;
        }
        return widgetsDataConfig.copy(pair, str);
    }

    public final WidgetsDataConfig copy(Pair<Integer, Integer> pair, String str) {
        return new WidgetsDataConfig(pair, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WidgetsDataConfig)) {
            return false;
        }
        WidgetsDataConfig widgetsDataConfig = (WidgetsDataConfig) obj;
        return Intrinsics.areEqual(this.containerSize, widgetsDataConfig.containerSize) && Intrinsics.areEqual(this.gridDataString, widgetsDataConfig.gridDataString);
    }

    public final Pair<Integer, Integer> getContainerSize() {
        return this.containerSize;
    }

    public final String getGridDataString() {
        return this.gridDataString;
    }

    public int hashCode() {
        int iHashCode = this.containerSize.hashCode() * 31;
        String str = this.gridDataString;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "containerRows=" + this.containerSize.getFirst() + ", containerCols=" + this.containerSize.getSecond() + ", gridDataString=" + this.gridDataString;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WidgetsDataConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public WidgetsDataConfig(Pair<Integer, Integer> pair, String str) {
        this.containerSize = pair;
        this.gridDataString = str;
    }
}
