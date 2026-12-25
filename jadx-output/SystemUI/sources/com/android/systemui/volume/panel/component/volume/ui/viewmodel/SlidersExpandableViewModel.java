package com.android.systemui.volume.panel.component.volume.ui.viewmodel;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SlidersExpandableViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Expandable implements SlidersExpandableViewModel {
        public final boolean isExpanded;

        public Expandable(boolean z) {
            this.isExpanded = z;
        }

        public final Expandable copy(boolean z) {
            return new Expandable(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Expandable) && this.isExpanded == ((Expandable) obj).isExpanded;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isExpanded);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("Expandable(isExpanded=", ")", this.isExpanded);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Fixed implements SlidersExpandableViewModel {
        public static final Fixed INSTANCE = new Fixed();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Fixed);
        }

        public final int hashCode() {
            return -1830679804;
        }

        public String toString() {
            return "Fixed";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Unavailable implements SlidersExpandableViewModel {
        public static final Unavailable INSTANCE = new Unavailable();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Unavailable);
        }

        public final int hashCode() {
            return 1187254240;
        }

        public String toString() {
            return WifiNetworkModelKt.TYPE_UNAVAILABLE;
        }
    }
}
