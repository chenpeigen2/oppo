package com.android.systemui.keyguard.clockstyle;

import android.view.View;
import android.widget.ImageView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.shared.model.ClockSize;
import java.io.PrintWriter;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IOplusKeyguardStyleBaseUIController {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    default void dump(PrintWriter printWriter, String[] strArr) {
    }

    default View getAffordanceContainer() {
        return null;
    }

    default Flow getBaseUIStateFlow() {
        return FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(0));
    }

    default int getCapsuleFingerprintInterval() {
        return 0;
    }

    default ImageView getEndButton() {
        return null;
    }

    default ImageView getStartButton() {
        return null;
    }

    default Boolean isPluginAvailable() {
        return null;
    }

    default void setClockSize(ClockSize clockSize) {
    }

    default void startSpringAnim(float f, float f2, float f3, int i) {
    }

    default void updateDraggableState(DraggableState draggableState) {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class DraggableState {
        public final int action;
        public float dampingRatio;
        public int direction;
        public float progress;
        public float startVelocity;
        public float stiffness;

        public /* synthetic */ DraggableState(int i, int i2, float f, int i3) {
            this(i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? 0.0f : f, 800.0f, 300.0f, 0.6f);
        }

        public final DraggableState copy(int i, int i2, float f, float f2, float f3, float f4) {
            return new DraggableState(i, i2, f, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DraggableState)) {
                return false;
            }
            DraggableState draggableState = (DraggableState) obj;
            return this.action == draggableState.action && this.direction == draggableState.direction && Float.compare(this.progress, draggableState.progress) == 0 && Float.compare(this.startVelocity, draggableState.startVelocity) == 0 && Float.compare(this.stiffness, draggableState.stiffness) == 0 && Float.compare(this.dampingRatio, draggableState.dampingRatio) == 0;
        }

        public final int getAction() {
            return this.action;
        }

        public final float getDampingRatio() {
            return this.dampingRatio;
        }

        public final int getDirection() {
            return this.direction;
        }

        public final float getProgress() {
            return this.progress;
        }

        public final float getStartVelocity() {
            return this.startVelocity;
        }

        public final float getStiffness() {
            return this.stiffness;
        }

        public final int hashCode() {
            return Float.hashCode(this.dampingRatio) + ChangeSize$$ExternalSyntheticOutline0.m(this.stiffness, ChangeSize$$ExternalSyntheticOutline0.m(this.startVelocity, ChangeSize$$ExternalSyntheticOutline0.m(this.progress, MonoSpline$$ExternalSyntheticOutline0.m(this.direction, Integer.hashCode(this.action) * 31, 31), 31), 31), 31);
        }

        public final void setDampingRatio(float f) {
            this.dampingRatio = f;
        }

        public final void setDirection(int i) {
            this.direction = i;
        }

        public final void setProgress(float f) {
            this.progress = f;
        }

        public final void setStartVelocity(float f) {
            this.startVelocity = f;
        }

        public final void setStiffness(float f) {
            this.stiffness = f;
        }

        public String toString() {
            int i = this.direction;
            float f = this.progress;
            float f2 = this.startVelocity;
            float f3 = this.stiffness;
            float f4 = this.dampingRatio;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("DraggableState(action=", this.action, i, ", direction=", ", progress=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f, ", startVelocity=", f2, ", stiffness=");
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(sbM, f3, ", dampingRatio=", f4, ")");
        }

        public DraggableState(int i, int i2, float f, float f2, float f3, float f4) {
            this.action = i;
            this.direction = i2;
            this.progress = f;
            this.startVelocity = f2;
            this.stiffness = f3;
            this.dampingRatio = f4;
        }
    }
}
