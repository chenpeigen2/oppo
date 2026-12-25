package com.android.systemui.keyguard;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusBlackScreenGestureEvent {
    public static final Companion Companion = new Companion();
    public int gesture;
    public long time;
    public int x;
    public int y;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public OplusBlackScreenGestureEvent(int i, int i2, int i3, long j) {
        this.gesture = i;
        this.x = i2;
        this.y = i3;
        this.time = j;
    }

    public final OplusBlackScreenGestureEvent copy(int i, int i2, int i3, long j) {
        return new OplusBlackScreenGestureEvent(i, i2, i3, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusBlackScreenGestureEvent)) {
            return false;
        }
        OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent = (OplusBlackScreenGestureEvent) obj;
        return this.gesture == oplusBlackScreenGestureEvent.gesture && this.x == oplusBlackScreenGestureEvent.x && this.y == oplusBlackScreenGestureEvent.y && this.time == oplusBlackScreenGestureEvent.time;
    }

    public final int getGesture() {
        return this.gesture;
    }

    public final long getTime() {
        return this.time;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final int hashCode() {
        return Long.hashCode(this.time) + MonoSpline$$ExternalSyntheticOutline0.m(this.y, MonoSpline$$ExternalSyntheticOutline0.m(this.x, Integer.hashCode(this.gesture) * 31, 31), 31);
    }

    public final void setGesture(int i) {
        this.gesture = i;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    public final void setX(int i) {
        this.x = i;
    }

    public final void setY(int i) {
        this.y = i;
    }

    public String toString() {
        int i = this.gesture;
        int i2 = this.x;
        int i3 = this.y;
        long j = this.time;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("OplusBlackScreenGestureEvent(gesture=", i, i2, ", x=", ", y=");
        sbM.append(i3);
        sbM.append(", time=");
        sbM.append(j);
        sbM.append(")");
        return sbM.toString();
    }
}
