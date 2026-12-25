package com.coui.animatekit.progressive.internal;

import android.os.SystemClock;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ProgressiveGestureSession {
    public long generation;
    public boolean hasSession;
    public int lastOffsetX;
    public float releaseVelocityPxPerSecond;
    public float rubberbandOffset;
    private Float touchY;
    public int triggerIndex;
    private View triggerView;
    private AnimationPhase phase = AnimationPhase.IDLE;
    private final OffsetVelocityTracker velocityTracker = new OffsetVelocityTracker();

    public final void begin(Float f, int i) {
        this.generation++;
        this.touchY = f;
        this.lastOffsetX = i;
        this.releaseVelocityPxPerSecond = 0.0f;
        OffsetVelocityTracker offsetVelocityTracker = this.velocityTracker;
        offsetVelocityTracker.lastOffset = i;
        offsetVelocityTracker.lastTimeMs = SystemClock.uptimeMillis();
        offsetVelocityTracker.velocityPxPerSecond = 0.0f;
        offsetVelocityTracker.hasLast = true;
        this.phase = AnimationPhase.IDLE;
        this.triggerView = null;
        this.triggerIndex = 0;
        this.rubberbandOffset = 0.0f;
    }

    public final int beginRelease(int i) {
        int i2 = this.lastOffsetX;
        OffsetVelocityTracker offsetVelocityTracker = this.velocityTracker;
        offsetVelocityTracker.getClass();
        this.releaseVelocityPxPerSecond = Math.abs((!offsetVelocityTracker.hasLast || SystemClock.uptimeMillis() - offsetVelocityTracker.lastTimeMs > 80) ? 0.0f : offsetVelocityTracker.velocityPxPerSecond);
        this.lastOffsetX = i;
        OffsetVelocityTracker offsetVelocityTracker2 = this.velocityTracker;
        offsetVelocityTracker2.lastOffset = i;
        offsetVelocityTracker2.lastTimeMs = SystemClock.uptimeMillis();
        offsetVelocityTracker2.velocityPxPerSecond = 0.0f;
        offsetVelocityTracker2.hasLast = true;
        this.rubberbandOffset = 0.0f;
        this.phase = AnimationPhase.RELEASE;
        return i2;
    }

    public final void beginRubberbandDrag(float f, int i) {
        this.rubberbandOffset = f;
        this.lastOffsetX = i;
        this.velocityTracker.addMovement(i);
        this.phase = AnimationPhase.RUBBERBAND_DRAG;
    }

    public final int beginRubberbandRelease() {
        int i = this.lastOffsetX;
        this.rubberbandOffset = 0.0f;
        this.phase = AnimationPhase.RUBBERBAND_RELEASE;
        return i;
    }

    public final void bindTrigger(ProgressiveParameterSnapshot progressiveParameterSnapshot) {
        this.triggerView = progressiveParameterSnapshot.getTriggerView();
        this.triggerIndex = progressiveParameterSnapshot.getTriggerIndex();
    }

    public final void clearGestureCaches() {
        this.triggerView = null;
        this.triggerIndex = 0;
        this.hasSession = false;
    }

    public final void finishPhase() {
        this.phase = AnimationPhase.IDLE;
    }

    public final long getGeneration() {
        return this.generation;
    }

    public final boolean getHasSession() {
        return this.hasSession;
    }

    public final int getLastOffsetX() {
        return this.lastOffsetX;
    }

    public final AnimationPhase getPhase() {
        return this.phase;
    }

    public final float getReleaseVelocityPxPerSecond() {
        return this.releaseVelocityPxPerSecond;
    }

    public final float getRubberbandOffset() {
        return this.rubberbandOffset;
    }

    public final Float getTouchY() {
        return this.touchY;
    }

    public final int getTriggerIndex() {
        return this.triggerIndex;
    }

    public final View getTriggerView() {
        return this.triggerView;
    }

    public final OffsetVelocityTracker getVelocityTracker() {
        return this.velocityTracker;
    }

    public final void onMove(int i) {
        this.velocityTracker.addMovement(i);
        this.lastOffsetX = i;
        this.phase = AnimationPhase.DRAG;
    }

    public final void reset() {
        clearGestureCaches();
        this.lastOffsetX = 0;
        this.releaseVelocityPxPerSecond = 0.0f;
        OffsetVelocityTracker offsetVelocityTracker = this.velocityTracker;
        offsetVelocityTracker.lastOffset = 0;
        offsetVelocityTracker.lastTimeMs = 0L;
        offsetVelocityTracker.velocityPxPerSecond = 0.0f;
        offsetVelocityTracker.hasLast = false;
        this.rubberbandOffset = 0.0f;
        this.touchY = null;
        this.phase = AnimationPhase.IDLE;
    }

    public final void setHasSession(boolean z) {
        this.hasSession = z;
    }

    public final void setLastOffsetX(int i) {
        this.lastOffsetX = i;
    }

    public final void setPhase(AnimationPhase animationPhase) {
        this.phase = animationPhase;
    }

    public final void setRubberbandOffset(float f) {
        this.rubberbandOffset = f;
    }

    public final void setTriggerIndex(int i) {
        this.triggerIndex = i;
    }

    public final void setTriggerView(View view) {
        this.triggerView = view;
    }
}
