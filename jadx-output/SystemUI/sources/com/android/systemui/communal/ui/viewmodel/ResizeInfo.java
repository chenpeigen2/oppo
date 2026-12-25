package com.android.systemui.communal.ui.viewmodel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ResizeInfo {
    private final ResizeHandle fromHandle;
    public final boolean isExpanding;
    public final int spans;

    public ResizeInfo(int i, ResizeHandle resizeHandle) {
        this.spans = i;
        this.fromHandle = resizeHandle;
        this.isExpanding = i > 0;
    }

    public final ResizeHandle component2() {
        return this.fromHandle;
    }

    public final ResizeInfo copy(int i, ResizeHandle resizeHandle) {
        return new ResizeInfo(i, resizeHandle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResizeInfo)) {
            return false;
        }
        ResizeInfo resizeInfo = (ResizeInfo) obj;
        return this.spans == resizeInfo.spans && this.fromHandle == resizeInfo.fromHandle;
    }

    public final ResizeHandle getFromHandle() {
        return this.fromHandle;
    }

    public final int getSpans() {
        return this.spans;
    }

    public final int hashCode() {
        return this.fromHandle.hashCode() + (Integer.hashCode(this.spans) * 31);
    }

    public String toString() {
        return "ResizeInfo(spans=" + this.spans + ", fromHandle=" + this.fromHandle + ")";
    }
}
