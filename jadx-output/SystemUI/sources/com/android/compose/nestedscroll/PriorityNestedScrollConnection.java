package com.android.compose.nestedscroll;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import com.android.compose.ui.util.SpaceVectorConverter;
import com.android.compose.ui.util.SpaceVectorConverterKt;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PriorityNestedScrollConnection implements NestedScrollConnection, SpaceVectorConverter {
    public final /* synthetic */ SpaceVectorConverter $$delegate_0;
    private final Function3 canStartPostScroll;
    private final Function3 canStartPreScroll;
    private ScrollController currentController;
    public float offsetScrolledBeforePriorityMode;
    private final Function1 onStart;
    private Deferred stoppingJob;

    public PriorityNestedScrollConnection(Orientation orientation, Function3 function3, Function3 function32, Function1 function1) {
        this.$$delegate_0 = SpaceVectorConverterKt.SpaceVectorConverter(orientation);
        this.canStartPreScroll = function3;
        this.canStartPostScroll = function32;
        this.onStart = function1;
    }

    public final boolean isStopping() {
        Deferred deferred = this.stoppingJob;
        if (deferred != null) {
            return deferred.isActive();
        }
        return false;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        if (isStopping()) {
            return Velocity.m4600boximpl(Velocity.Companion.m4609getZero9UxMQ8M());
        }
        float fMo4866toFloatTH1AsA0$1 = this.$$delegate_0.mo4866toFloatTH1AsA0$1(j2);
        if (this.currentController != null) {
            return m4976stopOhffZ5M(fMo4866toFloatTH1AsA0$1, continuation);
        }
        this.offsetScrolledBeforePriorityMode = 0.0f;
        return Velocity.m4600boximpl(Velocity.Companion.m4609getZero9UxMQ8M());
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
        if (this.currentController != null) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        float fMo4867toFloatk4lQ0M$1 = this.$$delegate_0.mo4867toFloatk4lQ0M$1(j2);
        float f = this.offsetScrolledBeforePriorityMode - fMo4867toFloatk4lQ0M$1;
        Function3 function3 = this.canStartPostScroll;
        Float fValueOf = Float.valueOf(fMo4867toFloatk4lQ0M$1);
        Float fValueOf2 = Float.valueOf(f);
        NestedScrollSource nestedScrollSource = new NestedScrollSource();
        nestedScrollSource.value = i;
        VarHandle.storeStoreFence();
        if (!((Boolean) function3.invoke(fValueOf, fValueOf2, nestedScrollSource)).booleanValue()) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        start(fMo4867toFloatk4lQ0M$1);
        return m4975scrollIfQCOGI(fMo4867toFloatk4lQ0M$1, i);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        if (!isStopping() && this.currentController == null) {
            return Velocity.m4600boximpl(Velocity.Companion.m4609getZero9UxMQ8M());
        }
        return Velocity.m4600boximpl(Velocity.Companion.m4609getZero9UxMQ8M());
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public final long mo605onPreScrollOzD1aCk(int i, long j) {
        if (isStopping()) {
            requireController(true);
            Deferred deferred = this.stoppingJob;
            if (deferred != null) {
                Job.Key key = Job.Key;
                deferred.cancel(null);
            }
            this.currentController = null;
        }
        ScrollController scrollController = this.currentController;
        SpaceVectorConverter spaceVectorConverter = this.$$delegate_0;
        if (scrollController != null) {
            return m4975scrollIfQCOGI(spaceVectorConverter.mo4867toFloatk4lQ0M$1(j), i);
        }
        float fMo4867toFloatk4lQ0M$1 = spaceVectorConverter.mo4867toFloatk4lQ0M$1(j);
        Function3 function3 = this.canStartPreScroll;
        Float fValueOf = Float.valueOf(fMo4867toFloatk4lQ0M$1);
        Float fValueOf2 = Float.valueOf(this.offsetScrolledBeforePriorityMode);
        NestedScrollSource nestedScrollSource = new NestedScrollSource();
        nestedScrollSource.value = i;
        VarHandle.storeStoreFence();
        if (((Boolean) function3.invoke(fValueOf, fValueOf2, nestedScrollSource)).booleanValue()) {
            start(fMo4867toFloatk4lQ0M$1);
            return m4975scrollIfQCOGI(fMo4867toFloatk4lQ0M$1, i);
        }
        this.offsetScrolledBeforePriorityMode += fMo4867toFloatk4lQ0M$1;
        return Offset.Companion.m2843getZeroF1C5BW0();
    }

    public final ScrollController requireController(boolean z) {
        if (isStopping() != z) {
            Path$$ExternalSyntheticBUOutline0.m((Object) PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("isStopping is ", ", instead of ", isStopping(), z));
            return null;
        }
        float f = this.offsetScrolledBeforePriorityMode;
        if (f != 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m((Object) Protection$$ExternalSyntheticOutline0.m(f, "offset scrolled should be zero, but it was "));
            return null;
        }
        ScrollController scrollController = this.currentController;
        if (scrollController != null) {
            return scrollController;
        }
        Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) scrollController, "The controller is ");
        return null;
    }

    /* renamed from: scroll-IfQCOGI, reason: not valid java name */
    public final long m4975scrollIfQCOGI(float f, int i) {
        float fMo4977onScrollCXx0G_w = requireController(false).mo4977onScrollCXx0G_w(f);
        if (fMo4977onScrollCXx0G_w == 0.0f) {
            requireController(false).onCancel();
            this.currentController = null;
            this.offsetScrolledBeforePriorityMode = f - fMo4977onScrollCXx0G_w;
        }
        return this.$$delegate_0.mo4869toOffsettuRUvjQ$1(fMo4977onScrollCXx0G_w);
    }

    public final void start(float f) {
        ScrollController scrollController = this.currentController;
        if (scrollController != null) {
            Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) scrollController, "Another controller is active: ");
        } else {
            this.offsetScrolledBeforePriorityMode = 0.0f;
            this.currentController = (ScrollController) this.onStart.invoke(Float.valueOf(f));
        }
    }

    /* renamed from: stop-OhffZ5M, reason: not valid java name */
    public final Object m4976stopOhffZ5M(float f, Continuation continuation) {
        return isStopping() ? Velocity.m4600boximpl(Velocity.Companion.m4609getZero9UxMQ8M()) : CoroutineScopeKt.coroutineScope(new PriorityNestedScrollConnection$stop$2(this, requireController(false), f, null), continuation);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toFloat-TH1AsA0$1 */
    public final float mo4866toFloatTH1AsA0$1(long j) {
        return this.$$delegate_0.mo4866toFloatTH1AsA0$1(j);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toFloat-k-4lQ0M$1 */
    public final float mo4867toFloatk4lQ0M$1(long j) {
        return this.$$delegate_0.mo4867toFloatk4lQ0M$1(j);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toIntOffset-Bjo55l4 */
    public final long mo4868toIntOffsetBjo55l4(int i) {
        return this.$$delegate_0.mo4868toIntOffsetBjo55l4(i);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toOffset-tuRUvjQ$1 */
    public final long mo4869toOffsettuRUvjQ$1(float f) {
        return this.$$delegate_0.mo4869toOffsettuRUvjQ$1(f);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toVelocity-adjELrA$1 */
    public final long mo4870toVelocityadjELrA$1(float f) {
        return this.$$delegate_0.mo4870toVelocityadjELrA$1(f);
    }
}
