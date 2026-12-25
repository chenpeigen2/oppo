package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class RingerViewModelState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Available extends RingerViewModelState {
        public final int orientation;
        private final RingerViewModel uiModel;

        public Available(RingerViewModel ringerViewModel, int i) {
            this.uiModel = ringerViewModel;
            this.orientation = i;
        }

        public final RingerViewModel component1() {
            return this.uiModel;
        }

        public final Available copy(RingerViewModel ringerViewModel, int i) {
            return new Available(ringerViewModel, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Available)) {
                return false;
            }
            Available available = (Available) obj;
            return Intrinsics.areEqual(this.uiModel, available.uiModel) && this.orientation == available.orientation;
        }

        public final int getOrientation() {
            return this.orientation;
        }

        public final RingerViewModel getUiModel() {
            return this.uiModel;
        }

        public final int hashCode() {
            return Integer.hashCode(this.orientation) + (this.uiModel.hashCode() * 31);
        }

        public String toString() {
            return "Available(uiModel=" + this.uiModel + ", orientation=" + this.orientation + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Unavailable extends RingerViewModelState {
        public static final Unavailable INSTANCE = new Unavailable();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Unavailable);
        }

        public final int hashCode() {
            return 1154574160;
        }

        public String toString() {
            return WifiNetworkModelKt.TYPE_UNAVAILABLE;
        }
    }
}
