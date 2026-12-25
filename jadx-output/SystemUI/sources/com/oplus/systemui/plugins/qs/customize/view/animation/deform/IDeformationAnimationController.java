package com.oplus.systemui.plugins.qs.customize.view.animation.deform;

import android.util.Size;
import android.view.ViewGroup;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanSize;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IDeformationAnimationController {
    ComputeResult calculateAnimationStartAndEndView(int i, int i2, int i3, int i4);

    void onFlingStarted(ViewGroup viewGroup, SpanSize spanSize);

    void prepare(ViewGroup viewGroup, Map<SpanSize, ? extends ViewGroup> map, Map<SpanSize, Size> map2, boolean z, boolean z2);

    void squeezeOrStretch(int i, int i2, int i3);

    void stop(Function1 function1);

    default void transferFrom(IDeformationAnimationController iDeformationAnimationController, ViewGroup viewGroup, Map<SpanSize, ? extends ViewGroup> map, Map<SpanSize, Size> map2) {
    }

    void updateFrame(ComputeResult computeResult);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ComputeResult {
        private ViewGroup endHost;
        private ViewGroup startHost;
        public float xProgress;
        public float xProgressFromCurr;
        public float yProgress;
        public float yProgressFromCurr;

        public ComputeResult(ViewGroup viewGroup, ViewGroup viewGroup2, float f, float f2, float f3, float f4) {
            this.startHost = viewGroup;
            this.endHost = viewGroup2;
            this.xProgressFromCurr = f;
            this.yProgressFromCurr = f2;
            this.xProgress = f3;
            this.yProgress = f4;
        }

        public final ViewGroup component1() {
            return this.startHost;
        }

        public final ViewGroup component2() {
            return this.endHost;
        }

        public final ComputeResult copy(ViewGroup viewGroup, ViewGroup viewGroup2, float f, float f2, float f3, float f4) {
            return new ComputeResult(viewGroup, viewGroup2, f, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ComputeResult)) {
                return false;
            }
            ComputeResult computeResult = (ComputeResult) obj;
            return Intrinsics.areEqual(this.startHost, computeResult.startHost) && Intrinsics.areEqual(this.endHost, computeResult.endHost) && Float.compare(this.xProgressFromCurr, computeResult.xProgressFromCurr) == 0 && Float.compare(this.yProgressFromCurr, computeResult.yProgressFromCurr) == 0 && Float.compare(this.xProgress, computeResult.xProgress) == 0 && Float.compare(this.yProgress, computeResult.yProgress) == 0;
        }

        public final ViewGroup getEndHost() {
            return this.endHost;
        }

        public final ViewGroup getStartHost() {
            return this.startHost;
        }

        public final float getXProgress() {
            return this.xProgress;
        }

        public final float getXProgressFromCurr() {
            return this.xProgressFromCurr;
        }

        public final float getYProgress() {
            return this.yProgress;
        }

        public final float getYProgressFromCurr() {
            return this.yProgressFromCurr;
        }

        public final int hashCode() {
            ViewGroup viewGroup = this.startHost;
            int iHashCode = (viewGroup == null ? 0 : viewGroup.hashCode()) * 31;
            ViewGroup viewGroup2 = this.endHost;
            return Float.hashCode(this.yProgress) + ChangeSize$$ExternalSyntheticOutline0.m(this.xProgress, ChangeSize$$ExternalSyntheticOutline0.m(this.yProgressFromCurr, ChangeSize$$ExternalSyntheticOutline0.m(this.xProgressFromCurr, (iHashCode + (viewGroup2 != null ? viewGroup2.hashCode() : 0)) * 31, 31), 31), 31);
        }

        public final void reset() {
            this.startHost = null;
            this.endHost = null;
            this.xProgressFromCurr = -1.0f;
            this.yProgressFromCurr = -1.0f;
            this.xProgress = -1.0f;
            this.yProgress = -1.0f;
        }

        public final void setEndHost(ViewGroup viewGroup) {
            this.endHost = viewGroup;
        }

        public final void setStartHost(ViewGroup viewGroup) {
            this.startHost = viewGroup;
        }

        public final void setXProgress(float f) {
            this.xProgress = f;
        }

        public final void setXProgressFromCurr(float f) {
            this.xProgressFromCurr = f;
        }

        public final void setYProgress(float f) {
            this.yProgress = f;
        }

        public final void setYProgressFromCurr(float f) {
            this.yProgressFromCurr = f;
        }

        public String toString() {
            ViewGroup viewGroup = this.startHost;
            String strSimpleNameAndHash = viewGroup != null ? ShareTransitionProperty.Companion.simpleNameAndHash(viewGroup) : null;
            ViewGroup viewGroup2 = this.endHost;
            String strSimpleNameAndHash2 = viewGroup2 != null ? ShareTransitionProperty.Companion.simpleNameAndHash(viewGroup2) : null;
            float f = this.xProgressFromCurr;
            float f2 = this.yProgressFromCurr;
            float f3 = this.xProgress;
            float f4 = this.yProgress;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ComputeResult[startHost=", strSimpleNameAndHash, ",endHost=", strSimpleNameAndHash2, ", xProgressFromCurr=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f, ", yProgressFromCurr=", f2, ", xProgress=");
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(sbM, f3, ", yProgress=", f4, "]");
        }

        public /* synthetic */ ComputeResult() {
            this(null, null, -1.0f, -1.0f, -1.0f, -1.0f);
        }
    }
}
