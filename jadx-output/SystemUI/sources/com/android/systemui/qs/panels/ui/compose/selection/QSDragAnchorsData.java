package com.android.systemui.qs.panels.ui.compose.selection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSDragAnchorsData {
    public final boolean isIcon;
    public final int width;

    public QSDragAnchorsData(boolean z, int i) {
        this.isIcon = z;
        this.width = i;
    }

    public final QSDragAnchorsData copy(boolean z, int i) {
        return new QSDragAnchorsData(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QSDragAnchorsData)) {
            return false;
        }
        QSDragAnchorsData qSDragAnchorsData = (QSDragAnchorsData) obj;
        return this.isIcon == qSDragAnchorsData.isIcon && this.width == qSDragAnchorsData.width;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        return Integer.hashCode(this.width) + (Boolean.hashCode(this.isIcon) * 31);
    }

    public String toString() {
        return "QSDragAnchorsData(isIcon=" + this.isIcon + ", width=" + this.width + ")";
    }
}
