package com.android.systemui.bluetooth.ui.viewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class AudioSharingButtonState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Gone extends AudioSharingButtonState {
        public static final Gone INSTANCE = new Gone();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Visible extends AudioSharingButtonState {
        public final boolean isActive;
        public final int resId;

        public Visible(int i, boolean z) {
            this.resId = i;
            this.isActive = z;
        }

        public final Visible copy(int i, boolean z) {
            return new Visible(i, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Visible)) {
                return false;
            }
            Visible visible = (Visible) obj;
            return this.resId == visible.resId && this.isActive == visible.isActive;
        }

        public final int getResId() {
            return this.resId;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isActive) + (Integer.hashCode(this.resId) * 31);
        }

        public String toString() {
            return "Visible(resId=" + this.resId + ", isActive=" + this.isActive + ")";
        }
    }
}
