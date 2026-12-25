package com.android.systemui.bluetooth.ui.viewModel;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class AudioSharingDialogState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Hide extends AudioSharingDialogState {
        public static final Hide INSTANCE = new Hide();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Hide);
        }

        public final int hashCode() {
            return 1046202866;
        }

        public String toString() {
            return "Hide";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Show extends AudioSharingDialogState {
        private final String subtitle;
        private final String switchButtonText;

        public Show(String str, String str2) {
            this.subtitle = str;
            this.switchButtonText = str2;
        }

        public final String component1() {
            return this.subtitle;
        }

        public final String component2() {
            return this.switchButtonText;
        }

        public final Show copy(String str, String str2) {
            return new Show(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Show)) {
                return false;
            }
            Show show = (Show) obj;
            return Intrinsics.areEqual(this.subtitle, show.subtitle) && Intrinsics.areEqual(this.switchButtonText, show.switchButtonText);
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getSwitchButtonText() {
            return this.switchButtonText;
        }

        public final int hashCode() {
            return this.switchButtonText.hashCode() + (this.subtitle.hashCode() * 31);
        }

        public String toString() {
            return CarZone$$ExternalSyntheticOutline0.m("Show(subtitle=", this.subtitle, ", switchButtonText=", this.switchButtonText, ")");
        }
    }
}
