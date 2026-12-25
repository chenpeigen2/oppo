package com.oplus.systemui.notification.lockscreen.stack.algorithm;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StaticStackEvaluation {
    public boolean canStaticStack;
    private StaticStackDebugMetrics debugMetrics;
    public float gapBetweenSeedlingAndNotif;

    public StaticStackEvaluation(boolean z, float f, StaticStackDebugMetrics staticStackDebugMetrics) {
        this.canStaticStack = z;
        this.gapBetweenSeedlingAndNotif = f;
        this.debugMetrics = staticStackDebugMetrics;
    }

    public final StaticStackDebugMetrics component3() {
        return this.debugMetrics;
    }

    public final StaticStackEvaluation copy(boolean z, float f, StaticStackDebugMetrics staticStackDebugMetrics) {
        return new StaticStackEvaluation(z, f, staticStackDebugMetrics);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StaticStackEvaluation)) {
            return false;
        }
        StaticStackEvaluation staticStackEvaluation = (StaticStackEvaluation) obj;
        return this.canStaticStack == staticStackEvaluation.canStaticStack && Float.compare(this.gapBetweenSeedlingAndNotif, staticStackEvaluation.gapBetweenSeedlingAndNotif) == 0 && Intrinsics.areEqual(this.debugMetrics, staticStackEvaluation.debugMetrics);
    }

    public final boolean getCanStaticStack() {
        return this.canStaticStack;
    }

    public final StaticStackDebugMetrics getDebugMetrics() {
        return this.debugMetrics;
    }

    public final float getGapBetweenSeedlingAndNotif() {
        return this.gapBetweenSeedlingAndNotif;
    }

    public final int hashCode() {
        return this.debugMetrics.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.gapBetweenSeedlingAndNotif, Boolean.hashCode(this.canStaticStack) * 31, 31);
    }

    public final void setCanStaticStack(boolean z) {
        this.canStaticStack = z;
    }

    public final void setDebugMetrics(StaticStackDebugMetrics staticStackDebugMetrics) {
        this.debugMetrics = staticStackDebugMetrics;
    }

    public final void setGapBetweenSeedlingAndNotif(float f) {
        this.gapBetweenSeedlingAndNotif = f;
    }

    public String toString() {
        boolean z = this.canStaticStack;
        float f = this.gapBetweenSeedlingAndNotif;
        StaticStackDebugMetrics staticStackDebugMetrics = this.debugMetrics;
        StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("StaticStackEvaluation(canStaticStack=", z, ", gapBetweenSeedlingAndNotif=", f, ", debugMetrics=");
        sbM.append(staticStackDebugMetrics);
        sbM.append(")");
        return sbM.toString();
    }
}
