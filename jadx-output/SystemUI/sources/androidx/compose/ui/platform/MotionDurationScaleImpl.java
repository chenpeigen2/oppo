package androidx.compose.ui.platform;

import android.content.Context;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.ui.MotionDurationScale;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MotionDurationScaleImpl implements MotionDurationScale {
    private final MutableFloatState _scaleFactor$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
    private final Context applicationContext;
    private CoroutineScope coroutineScope;
    private Job job;

    public MotionDurationScaleImpl(Context context) {
        this.applicationContext = context;
    }

    private final float get_scaleFactor() {
        return this._scaleFactor$delegate.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void set_scaleFactor(float f) {
        ((SnapshotMutableFloatStateImpl) this._scaleFactor$delegate).setFloatValue(f);
    }

    @Override // androidx.compose.ui.MotionDurationScale, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ <R> R fold(R r, Function2 function2) {
        return (R) MotionDurationScale.DefaultImpls.fold(this, r, function2);
    }

    @Override // androidx.compose.ui.MotionDurationScale, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ <E extends CoroutineContext.Element> E get(CoroutineContext.Key key) {
        return (E) MotionDurationScale.DefaultImpls.get(this, key);
    }

    public final CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    public final Job getJob() {
        return this.job;
    }

    @Override // androidx.compose.ui.MotionDurationScale, kotlin.coroutines.CoroutineContext.Element
    public /* bridge */ /* synthetic */ CoroutineContext.Key getKey() {
        return super.getKey();
    }

    @Override // androidx.compose.ui.MotionDurationScale
    public float getScaleFactor() {
        if (this.job == null) {
            StateFlow stateFlowAccess$getAnimationScaleFlowFor = WindowRecomposer_androidKt.access$getAnimationScaleFlowFor(this.applicationContext);
            set_scaleFactor(((Number) stateFlowAccess$getAnimationScaleFlowFor.getValue()).floatValue());
            CoroutineScope coroutineScope = this.coroutineScope;
            if (coroutineScope == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("MotionDurationScale scale factor requested before recomposer loop start");
                return 0.0f;
            }
            this.job = BuildersKt.launch$default(coroutineScope, null, null, new MotionDurationScaleImpl$startObservingSystemScaleFactor$1(stateFlowAccess$getAnimationScaleFlowFor, this, null), 3);
        }
        return get_scaleFactor();
    }

    @Override // androidx.compose.ui.MotionDurationScale, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ CoroutineContext minusKey(CoroutineContext.Key key) {
        return MotionDurationScale.DefaultImpls.minusKey(this, key);
    }

    @Override // androidx.compose.ui.MotionDurationScale, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ CoroutineContext plus(CoroutineContext coroutineContext) {
        return MotionDurationScale.DefaultImpls.plus(this, coroutineContext);
    }

    public final void setCoroutineScope(CoroutineScope coroutineScope) {
        this.coroutineScope = coroutineScope;
    }

    public final void setJob(Job job) {
        this.job = job;
    }
}
