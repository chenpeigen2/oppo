package com.android.systemui.statusbar.quickactions.media.shared.model;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.controls.shared.model.MediaAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MediaControlChipModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Compose implements MediaControlChipModel {
        private final Icon appIcon;
        private final String appName;
        private final MediaAction playOrPause;
        private final CharSequence songName;

        public Compose(Icon icon, String str, CharSequence charSequence, MediaAction mediaAction) {
            this.appIcon = icon;
            this.appName = str;
            this.songName = charSequence;
            this.playOrPause = mediaAction;
        }

        public final Icon component1() {
            return this.appIcon;
        }

        public final String component2() {
            return this.appName;
        }

        public final CharSequence component3() {
            return this.songName;
        }

        public final MediaAction component4() {
            return this.playOrPause;
        }

        public final Compose copy(Icon icon, String str, CharSequence charSequence, MediaAction mediaAction) {
            return new Compose(icon, str, charSequence, mediaAction);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Compose)) {
                return false;
            }
            Compose compose = (Compose) obj;
            return Intrinsics.areEqual(this.appIcon, compose.appIcon) && Intrinsics.areEqual(this.appName, compose.appName) && Intrinsics.areEqual(this.songName, compose.songName) && Intrinsics.areEqual(this.playOrPause, compose.playOrPause);
        }

        public final Icon getAppIcon() {
            return this.appIcon;
        }

        @Override // com.android.systemui.statusbar.quickactions.media.shared.model.MediaControlChipModel
        public String getAppName() {
            return this.appName;
        }

        @Override // com.android.systemui.statusbar.quickactions.media.shared.model.MediaControlChipModel
        public MediaAction getPlayOrPause() {
            return this.playOrPause;
        }

        @Override // com.android.systemui.statusbar.quickactions.media.shared.model.MediaControlChipModel
        public CharSequence getSongName() {
            return this.songName;
        }

        public final int hashCode() {
            int iHashCode = this.appIcon.hashCode() * 31;
            String str = this.appName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            CharSequence charSequence = this.songName;
            int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            MediaAction mediaAction = this.playOrPause;
            return iHashCode3 + (mediaAction != null ? mediaAction.hashCode() : 0);
        }

        public String toString() {
            Icon icon = this.appIcon;
            String str = this.appName;
            CharSequence charSequence = this.songName;
            return "Compose(appIcon=" + icon + ", appName=" + str + ", songName=" + ((Object) charSequence) + ", playOrPause=" + this.playOrPause + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Legacy implements MediaControlChipModel {
        private final android.graphics.drawable.Icon appIcon;
        private final String appName;
        private final MediaAction playOrPause;
        private final CharSequence songName;

        public Legacy(android.graphics.drawable.Icon icon, String str, CharSequence charSequence, MediaAction mediaAction) {
            this.appIcon = icon;
            this.appName = str;
            this.songName = charSequence;
            this.playOrPause = mediaAction;
        }

        public final android.graphics.drawable.Icon component1() {
            return this.appIcon;
        }

        public final String component2() {
            return this.appName;
        }

        public final CharSequence component3() {
            return this.songName;
        }

        public final MediaAction component4() {
            return this.playOrPause;
        }

        public final Legacy copy(android.graphics.drawable.Icon icon, String str, CharSequence charSequence, MediaAction mediaAction) {
            return new Legacy(icon, str, charSequence, mediaAction);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Legacy)) {
                return false;
            }
            Legacy legacy = (Legacy) obj;
            return Intrinsics.areEqual(this.appIcon, legacy.appIcon) && Intrinsics.areEqual(this.appName, legacy.appName) && Intrinsics.areEqual(this.songName, legacy.songName) && Intrinsics.areEqual(this.playOrPause, legacy.playOrPause);
        }

        public final android.graphics.drawable.Icon getAppIcon() {
            return this.appIcon;
        }

        @Override // com.android.systemui.statusbar.quickactions.media.shared.model.MediaControlChipModel
        public String getAppName() {
            return this.appName;
        }

        @Override // com.android.systemui.statusbar.quickactions.media.shared.model.MediaControlChipModel
        public MediaAction getPlayOrPause() {
            return this.playOrPause;
        }

        @Override // com.android.systemui.statusbar.quickactions.media.shared.model.MediaControlChipModel
        public CharSequence getSongName() {
            return this.songName;
        }

        public final int hashCode() {
            android.graphics.drawable.Icon icon = this.appIcon;
            int iHashCode = (icon == null ? 0 : icon.hashCode()) * 31;
            String str = this.appName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            CharSequence charSequence = this.songName;
            int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            MediaAction mediaAction = this.playOrPause;
            return iHashCode3 + (mediaAction != null ? mediaAction.hashCode() : 0);
        }

        public String toString() {
            android.graphics.drawable.Icon icon = this.appIcon;
            String str = this.appName;
            CharSequence charSequence = this.songName;
            return "Legacy(appIcon=" + icon + ", appName=" + str + ", songName=" + ((Object) charSequence) + ", playOrPause=" + this.playOrPause + ")";
        }
    }

    String getAppName();

    MediaAction getPlayOrPause();

    CharSequence getSongName();
}
