package com.android.systemui.qs.tiles.impl.wifi.domain.model;

import com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiTileIconModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface WifiTileModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Active implements WifiTileModel {
        private final WifiTileIconModel icon;
        private final CharSequence secondaryLabel;

        public Active(WifiTileIconModel wifiTileIconModel, CharSequence charSequence) {
            this.icon = wifiTileIconModel;
            this.secondaryLabel = charSequence;
        }

        public final WifiTileIconModel component1() {
            return this.icon;
        }

        public final CharSequence component2() {
            return this.secondaryLabel;
        }

        public final Active copy(WifiTileIconModel wifiTileIconModel, CharSequence charSequence) {
            return new Active(wifiTileIconModel, charSequence);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return Intrinsics.areEqual(this.icon, active.icon) && Intrinsics.areEqual(this.secondaryLabel, active.secondaryLabel);
        }

        @Override // com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel
        public WifiTileIconModel getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel
        public CharSequence getSecondaryLabel() {
            return this.secondaryLabel;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.icon.resId) * 31;
            CharSequence charSequence = this.secondaryLabel;
            return iHashCode + (charSequence == null ? 0 : charSequence.hashCode());
        }

        public String toString() {
            return "Active(icon=" + this.icon + ", secondaryLabel=" + ((Object) this.secondaryLabel) + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Inactive implements WifiTileModel {
        private final WifiTileIconModel icon;
        private final CharSequence secondaryLabel;

        public Inactive(WifiTileIconModel wifiTileIconModel, CharSequence charSequence) {
            this.icon = wifiTileIconModel;
            this.secondaryLabel = charSequence;
        }

        public final WifiTileIconModel component1() {
            return this.icon;
        }

        public final CharSequence component2() {
            return this.secondaryLabel;
        }

        public final Inactive copy(WifiTileIconModel wifiTileIconModel, CharSequence charSequence) {
            return new Inactive(wifiTileIconModel, charSequence);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Inactive)) {
                return false;
            }
            Inactive inactive = (Inactive) obj;
            return Intrinsics.areEqual(this.icon, inactive.icon) && Intrinsics.areEqual(this.secondaryLabel, inactive.secondaryLabel);
        }

        @Override // com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel
        public WifiTileIconModel getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel
        public CharSequence getSecondaryLabel() {
            return this.secondaryLabel;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.icon.resId) * 31;
            CharSequence charSequence = this.secondaryLabel;
            return iHashCode + (charSequence == null ? 0 : charSequence.hashCode());
        }

        public String toString() {
            return "Inactive(icon=" + this.icon + ", secondaryLabel=" + ((Object) this.secondaryLabel) + ")";
        }
    }

    WifiTileIconModel getIcon();

    CharSequence getSecondaryLabel();
}
