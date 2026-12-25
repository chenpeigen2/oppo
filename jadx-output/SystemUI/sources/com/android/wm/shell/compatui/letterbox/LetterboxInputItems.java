package com.android.wm.shell.compatui.letterbox;

import com.android.wm.shell.compatui.letterbox.events.ReachabilityGestureListener;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxInputItems {
    private final ReachabilityGestureListener gestureListener;
    private final LetterboxInputDetector inputDetector;

    public LetterboxInputItems(LetterboxInputDetector letterboxInputDetector, ReachabilityGestureListener reachabilityGestureListener) {
        this.inputDetector = letterboxInputDetector;
        this.gestureListener = reachabilityGestureListener;
    }

    public static /* synthetic */ LetterboxInputItems copy$default(LetterboxInputItems letterboxInputItems, LetterboxInputDetector letterboxInputDetector, ReachabilityGestureListener reachabilityGestureListener, int i, Object obj) {
        if ((i & 1) != 0) {
            letterboxInputDetector = letterboxInputItems.inputDetector;
        }
        if ((i & 2) != 0) {
            reachabilityGestureListener = letterboxInputItems.gestureListener;
        }
        return letterboxInputItems.copy(letterboxInputDetector, reachabilityGestureListener);
    }

    public final LetterboxInputDetector component1() {
        return this.inputDetector;
    }

    public final ReachabilityGestureListener component2() {
        return this.gestureListener;
    }

    public final LetterboxInputItems copy(LetterboxInputDetector letterboxInputDetector, ReachabilityGestureListener reachabilityGestureListener) {
        return new LetterboxInputItems(letterboxInputDetector, reachabilityGestureListener);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LetterboxInputItems)) {
            return false;
        }
        LetterboxInputItems letterboxInputItems = (LetterboxInputItems) obj;
        return Intrinsics.areEqual(this.inputDetector, letterboxInputItems.inputDetector) && Intrinsics.areEqual(this.gestureListener, letterboxInputItems.gestureListener);
    }

    public final ReachabilityGestureListener getGestureListener() {
        return this.gestureListener;
    }

    public final LetterboxInputDetector getInputDetector() {
        return this.inputDetector;
    }

    public int hashCode() {
        return this.gestureListener.hashCode() + (this.inputDetector.hashCode() * 31);
    }

    public String toString() {
        return "LetterboxInputItems(inputDetector=" + this.inputDetector + ", gestureListener=" + this.gestureListener + ")";
    }
}
