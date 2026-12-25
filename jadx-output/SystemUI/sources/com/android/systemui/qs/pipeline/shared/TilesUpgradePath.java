package com.android.systemui.qs.pipeline.shared;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TilesUpgradePath {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultSet implements TilesUpgradePath {
        public static final DefaultSet INSTANCE = new DefaultSet();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof DefaultSet);
        }

        public final int hashCode() {
            return 316940361;
        }

        public String toString() {
            return "DefaultSet";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReadFromSettings implements UpgradeWithTiles {
        private final Set<TileSpec> value;

        /* renamed from: constructor-impl, reason: not valid java name */
        public static Set<? extends TileSpec> m6514constructorimpl(Set<? extends TileSpec> set) {
            return set;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof ReadFromSettings) && Intrinsics.areEqual(this.value, ((ReadFromSettings) obj).value);
        }

        @Override // com.android.systemui.qs.pipeline.shared.TilesUpgradePath.UpgradeWithTiles
        public Set<TileSpec> getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return "ReadFromSettings(value=" + this.value + ")";
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ Set m6515unboximpl() {
            return this.value;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class RestoreFromBackup implements UpgradeWithTiles {
        private final Set<TileSpec> value;

        /* renamed from: constructor-impl, reason: not valid java name */
        public static Set<? extends TileSpec> m6516constructorimpl(Set<? extends TileSpec> set) {
            return set;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof RestoreFromBackup) && Intrinsics.areEqual(this.value, ((RestoreFromBackup) obj).value);
        }

        @Override // com.android.systemui.qs.pipeline.shared.TilesUpgradePath.UpgradeWithTiles
        public Set<TileSpec> getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return "RestoreFromBackup(value=" + this.value + ")";
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ Set m6517unboximpl() {
            return this.value;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface UpgradeWithTiles extends TilesUpgradePath {
        Set<TileSpec> getValue();
    }
}
