package com.android.systemui.qs.tiles.impl.battery.domain.model;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface BatterySaverTileModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Standard implements BatterySaverTileModel {
        public final boolean isPluggedIn;
        public final boolean isPowerSaving;

        public Standard(boolean z, boolean z2) {
            this.isPluggedIn = z;
            this.isPowerSaving = z2;
        }

        public final Standard copy(boolean z, boolean z2) {
            return new Standard(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Standard)) {
                return false;
            }
            Standard standard = (Standard) obj;
            return this.isPluggedIn == standard.isPluggedIn && this.isPowerSaving == standard.isPowerSaving;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isPowerSaving) + (Boolean.hashCode(this.isPluggedIn) * 31);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("Standard(isPluggedIn=", ", isPowerSaving=", ")", this.isPluggedIn, this.isPowerSaving);
        }
    }
}
