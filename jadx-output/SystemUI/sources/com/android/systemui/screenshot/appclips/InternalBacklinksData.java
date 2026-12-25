package com.android.systemui.screenshot.appclips;

import android.content.ClipData;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class InternalBacklinksData {
    private final BacklinkDisplayInfo backlinkDisplayInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BacklinksData extends InternalBacklinksData {
        private final ClipData clipData;
        private final Drawable icon;

        public BacklinksData(ClipData clipData, Drawable drawable) {
            super(new BacklinkDisplayInfo(drawable, clipData.getDescription().getLabel().toString()));
            this.clipData = clipData;
            this.icon = drawable;
        }

        public final ClipData component1() {
            return this.clipData;
        }

        public final BacklinksData copy(ClipData clipData, Drawable drawable) {
            return new BacklinksData(clipData, drawable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BacklinksData)) {
                return false;
            }
            BacklinksData backlinksData = (BacklinksData) obj;
            return Intrinsics.areEqual(this.clipData, backlinksData.clipData) && Intrinsics.areEqual(this.icon, backlinksData.icon);
        }

        public final ClipData getClipData() {
            return this.clipData;
        }

        public final int hashCode() {
            return this.icon.hashCode() + (this.clipData.hashCode() * 31);
        }

        public String toString() {
            return "BacklinksData(clipData=" + this.clipData + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CrossProfileError extends InternalBacklinksData {
        private final Drawable icon;
        private String label;

        public CrossProfileError(Drawable drawable, String str) {
            super(new BacklinkDisplayInfo(drawable, str));
            this.icon = drawable;
            this.label = str;
        }

        public final CrossProfileError copy(Drawable drawable, String str) {
            return new CrossProfileError(drawable, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CrossProfileError)) {
                return false;
            }
            CrossProfileError crossProfileError = (CrossProfileError) obj;
            return Intrinsics.areEqual(this.icon, crossProfileError.icon) && Intrinsics.areEqual(this.label, crossProfileError.label);
        }

        public final int hashCode() {
            return this.label.hashCode() + (this.icon.hashCode() * 31);
        }

        public String toString() {
            return "CrossProfileError(icon=" + this.icon + ", label=" + this.label + ")";
        }
    }

    public InternalBacklinksData(BacklinkDisplayInfo backlinkDisplayInfo) {
        this.backlinkDisplayInfo = backlinkDisplayInfo;
    }

    public final Drawable getAppIcon() {
        return this.backlinkDisplayInfo.getAppIcon();
    }

    public final String getDisplayLabel() {
        return this.backlinkDisplayInfo.getDisplayLabel();
    }

    public final void setDisplayLabel(String str) {
        this.backlinkDisplayInfo.setDisplayLabel(str);
    }
}
