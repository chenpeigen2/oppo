package com.android.systemui.actioncorner.data.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ActionCornerState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ActiveActionCorner extends ActionCornerState {
        public final int displayId;
        private final ActionCornerRegion region;

        public ActiveActionCorner(ActionCornerRegion actionCornerRegion, int i) {
            this.region = actionCornerRegion;
            this.displayId = i;
        }

        public final ActionCornerRegion component1() {
            return this.region;
        }

        public final ActiveActionCorner copy(ActionCornerRegion actionCornerRegion, int i) {
            return new ActiveActionCorner(actionCornerRegion, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActiveActionCorner)) {
                return false;
            }
            ActiveActionCorner activeActionCorner = (ActiveActionCorner) obj;
            return this.region == activeActionCorner.region && this.displayId == activeActionCorner.displayId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final ActionCornerRegion getRegion() {
            return this.region;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayId) + (this.region.hashCode() * 31);
        }

        public String toString() {
            return "ActiveActionCorner(region=" + this.region + ", displayId=" + this.displayId + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InactiveActionCorner extends ActionCornerState {
        public static final InactiveActionCorner INSTANCE = new InactiveActionCorner();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof InactiveActionCorner);
        }

        public final int hashCode() {
            return 180413603;
        }

        public String toString() {
            return "InactiveActionCorner";
        }
    }
}
