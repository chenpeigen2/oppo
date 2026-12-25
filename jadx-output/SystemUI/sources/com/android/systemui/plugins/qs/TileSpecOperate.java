package com.android.systemui.plugins.qs;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TileSpecOperate {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final TileFilter createTileFilter(String str) {
            return new TileFilter(str);
        }

        public final TileMapper createTileMapper(String str, String str2) {
            return new TileMapper(str, str2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TileFilter implements TileSpecOperate {
        public static final int $stable = 0;
        private final String fromSpec;

        public TileFilter(String str) {
            this.fromSpec = str;
        }

        public static /* synthetic */ TileFilter copy$vendor__oplus__packages__apps__systemui__plugin__android_common__SystemUIPluginLib$default(TileFilter tileFilter, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tileFilter.fromSpec;
            }
            return tileFilter.copy$vendor__oplus__packages__apps__systemui__plugin__android_common__SystemUIPluginLib(str);
        }

        public final String component1() {
            return this.fromSpec;
        }

        public final TileFilter copy$vendor__oplus__packages__apps__systemui__plugin__android_common__SystemUIPluginLib(String str) {
            return new TileFilter(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TileFilter) && Intrinsics.areEqual(this.fromSpec, ((TileFilter) obj).fromSpec);
        }

        @Override // com.android.systemui.plugins.qs.TileSpecOperate
        public String getFromSpec() {
            return this.fromSpec;
        }

        public int hashCode() {
            return this.fromSpec.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("TileFilter(fromSpec=", this.fromSpec, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TileMapper implements TileSpecOperate {
        public static final int $stable = 0;
        private final String fromSpec;
        private final String toSpec;

        public TileMapper(String str, String str2) {
            this.fromSpec = str;
            this.toSpec = str2;
        }

        public static /* synthetic */ TileMapper copy$vendor__oplus__packages__apps__systemui__plugin__android_common__SystemUIPluginLib$default(TileMapper tileMapper, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tileMapper.fromSpec;
            }
            if ((i & 2) != 0) {
                str2 = tileMapper.toSpec;
            }
            return tileMapper.copy$vendor__oplus__packages__apps__systemui__plugin__android_common__SystemUIPluginLib(str, str2);
        }

        public final String component1() {
            return this.fromSpec;
        }

        public final String component2() {
            return this.toSpec;
        }

        public final TileMapper copy$vendor__oplus__packages__apps__systemui__plugin__android_common__SystemUIPluginLib(String str, String str2) {
            return new TileMapper(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TileMapper)) {
                return false;
            }
            TileMapper tileMapper = (TileMapper) obj;
            return Intrinsics.areEqual(this.fromSpec, tileMapper.fromSpec) && Intrinsics.areEqual(this.toSpec, tileMapper.toSpec);
        }

        @Override // com.android.systemui.plugins.qs.TileSpecOperate
        public String getFromSpec() {
            return this.fromSpec;
        }

        public final String getToSpec() {
            return this.toSpec;
        }

        public int hashCode() {
            return this.toSpec.hashCode() + (this.fromSpec.hashCode() * 31);
        }

        public String toString() {
            return CarZone$$ExternalSyntheticOutline0.m("TileMapper(fromSpec=", this.fromSpec, ", toSpec=", this.toSpec, ")");
        }
    }

    static TileFilter createTileFilter(String str) {
        return Companion.createTileFilter(str);
    }

    static TileMapper createTileMapper(String str, String str2) {
        return Companion.createTileMapper(str, str2);
    }

    String getFromSpec();
}
