package com.oplus.splitscreen.applock;

import android.content.Intent;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PendingStartInfo {
    public Intent mainIntent;
    public Intent sideIntent;
    public int enterSplitType = -1;
    public int toType = 0;
    public int sidePosition = 0;
    public int mainTaskId = -1;
    public int sideTaskId = -1;
    public int mainUser = 0;
    public int sideUser = 0;
    public int splitRatio = 0;

    public final String toString() {
        StringBuilder sb = new StringBuilder("(PendingStartInfo ,enterSplitType=");
        sb.append(this.enterSplitType);
        sb.append(",toType=");
        sb.append(this.toType);
        if (this.mainIntent != null) {
            sb.append(",mainIntent=");
            sb.append(this.mainIntent.toShortString(true, true, true, false));
        }
        sb.append(",mainTaskId=");
        sb.append(this.mainTaskId);
        sb.append(",mainUser=");
        sb.append(this.mainUser);
        if (this.sideIntent != null) {
            sb.append(",sideIntent=");
            sb.append(this.sideIntent.toShortString(true, true, true, false));
        }
        sb.append(",sideTaskId=");
        sb.append(this.sideTaskId);
        sb.append(",sideUser=");
        sb.append(this.sideUser);
        sb.append(",sidePosition=");
        sb.append(this.sidePosition);
        sb.append(",splitRatio=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.splitRatio, ")", sb);
    }
}
