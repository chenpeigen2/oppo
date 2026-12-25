package com.coui.appcompat.seekbar.olivelink;

import com.coui.iola.SpringData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIIntentSeekBarParams {
    public static final Companion Companion = new Companion();
    private SpringData bufferingSpring;
    private SpringData initialLoadingSpring;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public COUIIntentSeekBarParams(SpringData springData, SpringData springData2) {
        this.initialLoadingSpring = springData;
        this.bufferingSpring = springData2;
    }

    public static /* synthetic */ void getBufferingSpring$annotations() {
    }

    public static /* synthetic */ void getInitialLoadingSpring$annotations() {
    }

    public final SpringData component1() {
        return this.initialLoadingSpring;
    }

    public final SpringData component2() {
        return this.bufferingSpring;
    }

    public final COUIIntentSeekBarParams copy(SpringData springData, SpringData springData2) {
        return new COUIIntentSeekBarParams(springData, springData2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof COUIIntentSeekBarParams)) {
            return false;
        }
        COUIIntentSeekBarParams cOUIIntentSeekBarParams = (COUIIntentSeekBarParams) obj;
        return Intrinsics.areEqual(this.initialLoadingSpring, cOUIIntentSeekBarParams.initialLoadingSpring) && Intrinsics.areEqual(this.bufferingSpring, cOUIIntentSeekBarParams.bufferingSpring);
    }

    public final SpringData getBufferingSpring() {
        return this.bufferingSpring;
    }

    public final SpringData getInitialLoadingSpring() {
        return this.initialLoadingSpring;
    }

    public final int hashCode() {
        return this.bufferingSpring.hashCode() + (this.initialLoadingSpring.hashCode() * 31);
    }

    public final void setBufferingSpring(SpringData springData) {
        this.bufferingSpring = springData;
    }

    public final void setInitialLoadingSpring(SpringData springData) {
        this.initialLoadingSpring = springData;
    }

    public String toString() {
        return "COUIIntentSeekBarParams(initialLoadingSpring=" + this.initialLoadingSpring + ", bufferingSpring=" + this.bufferingSpring + ')';
    }
}
