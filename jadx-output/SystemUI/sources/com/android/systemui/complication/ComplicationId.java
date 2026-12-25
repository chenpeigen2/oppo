package com.android.systemui.complication;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ComplicationId {
    public int mId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory {
        public int mNextId;

        public ComplicationId getNextId() {
            int i = this.mNextId;
            this.mNextId = i + 1;
            ComplicationId complicationId = new ComplicationId();
            complicationId.mId = i;
            return complicationId;
        }
    }

    public final String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.mId, "}", new StringBuilder("ComplicationId{mId="));
    }
}
