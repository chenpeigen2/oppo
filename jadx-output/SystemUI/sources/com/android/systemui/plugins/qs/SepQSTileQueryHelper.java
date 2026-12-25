package com.android.systemui.plugins.qs;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.android.systemui.plugins.qs.QSTile;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes3.dex */
public abstract class SepQSTileQueryHelper {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TileInfo {
        public static final int $stable = 8;
        private final boolean isSystem;
        private final String spec;
        private final QSTile.State state;

        public TileInfo(String str, QSTile.State state, boolean z) {
            this.spec = str;
            this.state = state;
            this.isSystem = z;
        }

        public static /* synthetic */ TileInfo copy$default(TileInfo tileInfo, String str, QSTile.State state, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tileInfo.spec;
            }
            if ((i & 2) != 0) {
                state = tileInfo.state;
            }
            if ((i & 4) != 0) {
                z = tileInfo.isSystem;
            }
            return tileInfo.copy(str, state, z);
        }

        public final String component1() {
            return this.spec;
        }

        public final QSTile.State component2() {
            return this.state;
        }

        public final boolean component3() {
            return this.isSystem;
        }

        public final TileInfo copy(String str, QSTile.State state, boolean z) {
            return new TileInfo(str, state, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TileInfo)) {
                return false;
            }
            TileInfo tileInfo = (TileInfo) obj;
            return Intrinsics.areEqual(this.spec, tileInfo.spec) && Intrinsics.areEqual(this.state, tileInfo.state) && this.isSystem == tileInfo.isSystem;
        }

        public final String getSpec() {
            return this.spec;
        }

        public final QSTile.State getState() {
            return this.state;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSystem) + ((this.state.hashCode() + (this.spec.hashCode() * 31)) * 31);
        }

        public final boolean isSystem() {
            return this.isSystem;
        }

        public String toString() {
            String str = this.spec;
            QSTile.State state = this.state;
            boolean z = this.isSystem;
            StringBuilder sb = new StringBuilder("TileInfo(spec=");
            sb.append(str);
            sb.append(", state=");
            sb.append(state);
            sb.append(", isSystem=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z);
        }
    }

    public void querySepTile(List<String> list, List<String> list2, Function1 function1) {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
