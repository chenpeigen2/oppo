package com.android.systemui.qs.tiles.base.shared.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface QSTileUIConfig {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Empty implements QSTileUIConfig {
        public static final Empty INSTANCE = new Empty();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Empty);
        }

        @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig
        public int getIconRes() {
            return 0;
        }

        @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig
        public int getLabelRes() {
            return 0;
        }

        public final int hashCode() {
            return 968923756;
        }

        public String toString() {
            return "Empty";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Resource implements QSTileUIConfig {
        public final int iconRes;
        public final int labelRes;

        public Resource(int i, int i2) {
            this.iconRes = i;
            this.labelRes = i2;
        }

        public final Resource copy(int i, int i2) {
            return new Resource(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Resource)) {
                return false;
            }
            Resource resource = (Resource) obj;
            return this.iconRes == resource.iconRes && this.labelRes == resource.labelRes;
        }

        @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig
        public int getIconRes() {
            return this.iconRes;
        }

        @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig
        public int getLabelRes() {
            return this.labelRes;
        }

        public final int hashCode() {
            return Integer.hashCode(this.labelRes) + (Integer.hashCode(this.iconRes) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("Resource(iconRes=", this.iconRes, this.labelRes, ", labelRes=", ")");
        }
    }

    int getIconRes();

    int getLabelRes();
}
