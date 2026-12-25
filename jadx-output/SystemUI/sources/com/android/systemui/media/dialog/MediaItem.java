package com.android.systemui.media.dialog;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.MediaDevice;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MediaItem {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeviceGroupMediaItem extends MediaItem {
        public static final DeviceGroupMediaItem INSTANCE = new DeviceGroupMediaItem();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof DeviceGroupMediaItem);
        }

        public final int hashCode() {
            return -116148254;
        }

        public String toString() {
            return "DeviceGroupMediaItem";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeviceMediaItem extends MediaItem {
        private final MediaDevice mediaDevice;

        public DeviceMediaItem(MediaDevice mediaDevice) {
            this.mediaDevice = mediaDevice;
        }

        public final MediaDevice component1() {
            return this.mediaDevice;
        }

        public final DeviceMediaItem copy(MediaDevice mediaDevice) {
            return new DeviceMediaItem(mediaDevice);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DeviceMediaItem) && Intrinsics.areEqual(this.mediaDevice, ((DeviceMediaItem) obj).mediaDevice);
        }

        public final MediaDevice getMediaDevice() {
            return this.mediaDevice;
        }

        public final int hashCode() {
            return this.mediaDevice.hashCode();
        }

        public String toString() {
            return "DeviceMediaItem(mediaDevice=" + this.mediaDevice + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PairMediaItem extends MediaItem {
        public static final PairMediaItem INSTANCE = new PairMediaItem();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PairMediaItem);
        }

        public final int hashCode() {
            return -520366263;
        }

        public String toString() {
            return "PairMediaItem";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GroupDividerMediaItem extends MediaItem {
        public final boolean hasTopSeparator;
        public final boolean isExpandable;
        private final String title;

        public /* synthetic */ GroupDividerMediaItem(String str, int i) {
            this(str, (i & 2) == 0, false);
        }

        public final String component1() {
            return this.title;
        }

        public final GroupDividerMediaItem copy(String str, boolean z, boolean z2) {
            return new GroupDividerMediaItem(str, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GroupDividerMediaItem)) {
                return false;
            }
            GroupDividerMediaItem groupDividerMediaItem = (GroupDividerMediaItem) obj;
            return Intrinsics.areEqual(this.title, groupDividerMediaItem.title) && this.isExpandable == groupDividerMediaItem.isExpandable && this.hasTopSeparator == groupDividerMediaItem.hasTopSeparator;
        }

        public final boolean getHasTopSeparator() {
            return this.hasTopSeparator;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.hasTopSeparator) + ChangeSize$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.isExpandable);
        }

        public String toString() {
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", KeyguardLogger$$ExternalSyntheticOutline0.m("GroupDividerMediaItem(title=", this.title, ", isExpandable=", this.isExpandable, ", hasTopSeparator="), this.hasTopSeparator);
        }

        public GroupDividerMediaItem(String str, boolean z, boolean z2) {
            this.title = str;
            this.isExpandable = z;
            this.hasTopSeparator = z2;
        }
    }
}
