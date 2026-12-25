package com.android.app.displaylib;

import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayRepositoryImpl$mapElementsLazily$State {
    public final Set previousSet;
    public final Set resultSet;
    public final Map valueMap;

    public DisplayRepositoryImpl$mapElementsLazily$State(Set set, Map map, Set set2) {
        this.previousSet = set;
        this.valueMap = map;
        this.resultSet = set2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayRepositoryImpl$mapElementsLazily$State)) {
            return false;
        }
        DisplayRepositoryImpl$mapElementsLazily$State displayRepositoryImpl$mapElementsLazily$State = (DisplayRepositoryImpl$mapElementsLazily$State) obj;
        return Intrinsics.areEqual(this.previousSet, displayRepositoryImpl$mapElementsLazily$State.previousSet) && Intrinsics.areEqual(this.valueMap, displayRepositoryImpl$mapElementsLazily$State.valueMap) && Intrinsics.areEqual(this.resultSet, displayRepositoryImpl$mapElementsLazily$State.resultSet);
    }

    public final Set<Object> getPreviousSet() {
        return this.previousSet;
    }

    public final Set<Object> getResultSet() {
        return this.resultSet;
    }

    public final Map<Object, Object> getValueMap() {
        return this.valueMap;
    }

    public final int hashCode() {
        return this.resultSet.hashCode() + ((this.valueMap.hashCode() + (this.previousSet.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "State(previousSet=" + this.previousSet + ", valueMap=" + this.valueMap + ", resultSet=" + this.resultSet + ")";
    }
}
