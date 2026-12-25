package com.oplusos.systemui.common.view;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FrameInfo {
    public long frameNumber;
    private final Rect rect;

    public FrameInfo(Rect rect, long j) {
        this.rect = rect;
        this.frameNumber = j;
    }

    public final Rect component1() {
        return this.rect;
    }

    public final FrameInfo copy(Rect rect, long j) {
        return new FrameInfo(rect, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameInfo)) {
            return false;
        }
        FrameInfo frameInfo = (FrameInfo) obj;
        return Intrinsics.areEqual(this.rect, frameInfo.rect) && this.frameNumber == frameInfo.frameNumber;
    }

    public final long getFrameNumber() {
        return this.frameNumber;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public final int hashCode() {
        return Long.hashCode(this.frameNumber) + (this.rect.hashCode() * 31);
    }

    public final void setFrameNumber(long j) {
        this.frameNumber = j;
    }

    public String toString() {
        return "FrameInfo(rect=" + this.rect + ", frameNumber=" + this.frameNumber + ')';
    }
}
