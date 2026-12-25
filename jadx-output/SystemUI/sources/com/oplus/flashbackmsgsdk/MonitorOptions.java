package com.oplus.flashbackmsgsdk;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MonitorOptions {
    public boolean mIgnoreMedia;
    public String mMonitorPackage;
    public int mMonitorSize;
    public int mMonitorTag;
    public int mMonitorTarget;

    public String getMonitorPackage() {
        return this.mMonitorPackage;
    }

    public int getMonitorSize() {
        return this.mMonitorSize;
    }

    public int getMonitorTag() {
        return this.mMonitorTag;
    }

    public int getMonitorTarget() {
        return this.mMonitorTarget;
    }

    public void setIgnoreMedia(boolean z) {
        this.mIgnoreMedia = z;
    }

    public void setMonitorPackage(String str) {
        this.mMonitorPackage = str;
    }

    public void setMonitorSize(int i) {
        this.mMonitorSize = i;
    }

    public void setMonitorTag(int i) {
        this.mMonitorTag = i;
    }

    public void setMonitorTarget(int i) {
        this.mMonitorTarget = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MonitorOptions{monitorSize=");
        sb.append(this.mMonitorSize);
        sb.append(", ignoreMedia=");
        sb.append(this.mIgnoreMedia);
        sb.append(", monitorTarget=");
        sb.append(this.mMonitorTarget);
        sb.append(", monitorTag=");
        sb.append(this.mMonitorTag);
        sb.append(", monitorPackage='");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, this.mMonitorPackage, "'}");
    }
}
