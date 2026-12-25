package com.android.systemui.statusbar.quickactions.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class QuickActionChipId {
    private final String value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AssistantIcon extends QuickActionChipId {
        public static final AssistantIcon INSTANCE = new AssistantIcon("AssistantIcon");

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AssistantIcon);
        }

        public final int hashCode() {
            return -712549225;
        }

        public String toString() {
            return "AssistantIcon";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AvControlsIndicator extends QuickActionChipId {
        public static final AvControlsIndicator INSTANCE = new AvControlsIndicator("AvControlsIndicator");

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AvControlsIndicator);
        }

        public final int hashCode() {
            return 2007271524;
        }

        public String toString() {
            return "AvControlsIndicator";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ImeIndicator extends QuickActionChipId {
        public static final ImeIndicator INSTANCE = new ImeIndicator("ImeIndicator");

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ImeIndicator);
        }

        public final int hashCode() {
            return -330230994;
        }

        public String toString() {
            return "ImeIndicator";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaControl extends QuickActionChipId {
        public static final MediaControl INSTANCE = new MediaControl("MediaControl");

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MediaControl);
        }

        public final int hashCode() {
            return -352696135;
        }

        public String toString() {
            return "MediaControl";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScreenRecording extends QuickActionChipId {
        public static final ScreenRecording INSTANCE = new ScreenRecording("ScreenRecording");

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ScreenRecording);
        }

        public final int hashCode() {
            return 1084155653;
        }

        public String toString() {
            return "ScreenRecording";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShareScreenPrivacyIndicator extends QuickActionChipId {
        public static final ShareScreenPrivacyIndicator INSTANCE = new ShareScreenPrivacyIndicator("ShareScreenPrivacyIndicator");

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ShareScreenPrivacyIndicator);
        }

        public final int hashCode() {
            return -1517536558;
        }

        public String toString() {
            return "ShareScreenPrivacyIndicator";
        }
    }

    public QuickActionChipId(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
