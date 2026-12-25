package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.unit.Density;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyLayoutScrollDeltaBetweenPasses {
    private AnimationState _scrollDeltaBetweenPasses;
    private Job job;

    public LazyLayoutScrollDeltaBetweenPasses() {
        TwoWayConverter vectorConverter = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        Float fValueOf = Float.valueOf(0.0f);
        this._scrollDeltaBetweenPasses = AnimationStateKt.AnimationState(vectorConverter, fValueOf, fValueOf, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public final Job getJob$foundation() {
        return this.job;
    }

    public final float getScrollDeltaBetweenPasses$foundation() {
        return ((Number) this._scrollDeltaBetweenPasses.getValue()).floatValue();
    }

    public final boolean isActive$foundation() {
        return !(((Number) this._scrollDeltaBetweenPasses.getValue()).floatValue() == 0.0f);
    }

    public final void setJob$foundation(Job job) {
        this.job = job;
    }

    public final void stop$foundation() {
        Job job = this.job;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this._scrollDeltaBetweenPasses = new AnimationState(VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE), Float.valueOf(0.0f), null, 60);
    }

    public final void updateScrollDeltaForApproach$foundation(float f, Density density, CoroutineScope coroutineScope) {
        if (f <= density.mo239toPx0680j_4(LazyLayoutScrollDeltaBetweenPassesKt.DeltaThresholdForScrollAnimation)) {
            return;
        }
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            float fFloatValue = ((Number) this._scrollDeltaBetweenPasses.getValue()).floatValue();
            Job job = this.job;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            AnimationState animationState = this._scrollDeltaBetweenPasses;
            if (animationState.isRunning) {
                this._scrollDeltaBetweenPasses = AnimationStateKt.copy$default(animationState, fFloatValue - f, 0.0f, 30);
            } else {
                this._scrollDeltaBetweenPasses = new AnimationState(VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE), Float.valueOf(-f), null, 60);
            }
            this.job = BuildersKt.launch$default(coroutineScope, null, null, new LazyLayoutScrollDeltaBetweenPasses$updateScrollDeltaForApproach$2$1(this, null), 3);
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        } catch (Throwable th) {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }
}
