package com.android.systemui.notifications.intelligence.rules.shared.model;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ActionModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Block implements ActionModel {
        public static final Block INSTANCE = new Block();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Block);
        }

        public final int hashCode() {
            return -1247739451;
        }

        public String toString() {
            return "Block";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Bundle implements ActionModel {
        private final String emojiIcon;
        private final String name;

        public Bundle(String str, String str2) {
            this.name = str;
            this.emojiIcon = str2;
        }

        public final String component1() {
            return this.name;
        }

        public final String component2() {
            return this.emojiIcon;
        }

        public final Bundle copy(String str, String str2) {
            return new Bundle(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bundle)) {
                return false;
            }
            Bundle bundle = (Bundle) obj;
            return Intrinsics.areEqual(this.name, bundle.name) && Intrinsics.areEqual(this.emojiIcon, bundle.emojiIcon);
        }

        public final String getEmojiIcon() {
            return this.emojiIcon;
        }

        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.emojiIcon;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return CarZone$$ExternalSyntheticOutline0.m("Bundle(name=", this.name, ", emojiIcon=", this.emojiIcon, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Highlight implements ActionModel {
        public static final Highlight INSTANCE = new Highlight();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Highlight);
        }

        public final int hashCode() {
            return -1180865044;
        }

        public String toString() {
            return "Highlight";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HighlightAndAlert implements ActionModel {
        public static final HighlightAndAlert INSTANCE = new HighlightAndAlert();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof HighlightAndAlert);
        }

        public final int hashCode() {
            return 1752945617;
        }

        public String toString() {
            return "HighlightAndAlert";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Silence implements ActionModel {
        public static final Silence INSTANCE = new Silence();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Silence);
        }

        public final int hashCode() {
            return 1332331481;
        }

        public String toString() {
            return "Silence";
        }
    }
}
