package com.oplus.systemui.statusbar.seeding.anim;

import android.os.Bundle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarAnimationData {
    public static final Companion Companion = new Companion();
    private final long[] durations;
    public final long id;
    public final boolean isLockscreen;
    private final StatusBarAnimationType type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final StatusBarAnimationData fromBundle(Bundle bundle) {
            StatusBarAnimationType statusBarAnimationTypeValueOf;
            long[] longArray;
            try {
                long j = bundle.getLong("animationId");
                String string = bundle.getString("animationType");
                if (string != null && (statusBarAnimationTypeValueOf = StatusBarAnimationType.valueOf(string)) != null && (longArray = bundle.getLongArray("animationDurations")) != null) {
                    return new StatusBarAnimationData(j, statusBarAnimationTypeValueOf, longArray, bundle.getBoolean("isLockscreen", false));
                }
                return null;
            } catch (IllegalArgumentException e) {
                LogUtil.e$default(LogUtil.TAG_STATUSBAR, "StatusBarAnimationData", FileProvider$$ExternalSyntheticOutline0.m("fromBundle Exception occurred: ", e.getMessage()), null, 8);
                return null;
            }
        }
    }

    public StatusBarAnimationData(long j, StatusBarAnimationType statusBarAnimationType, long[] jArr, boolean z) {
        this.id = j;
        this.type = statusBarAnimationType;
        this.durations = jArr;
        this.isLockscreen = z;
    }

    public final StatusBarAnimationType component2() {
        return this.type;
    }

    public final long[] component3() {
        return this.durations;
    }

    public final StatusBarAnimationData copy(long j, StatusBarAnimationType statusBarAnimationType, long[] jArr, boolean z) {
        return new StatusBarAnimationData(j, statusBarAnimationType, jArr, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!StatusBarAnimationData.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        StatusBarAnimationData statusBarAnimationData = (StatusBarAnimationData) obj;
        return this.id == statusBarAnimationData.id && this.type == statusBarAnimationData.type && Arrays.equals(this.durations, statusBarAnimationData.durations) && this.isLockscreen == statusBarAnimationData.isLockscreen;
    }

    public final long[] getDurations() {
        return this.durations;
    }

    public final long getId() {
        return this.id;
    }

    public final StatusBarAnimationType getType() {
        return this.type;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isLockscreen) + ((Arrays.hashCode(this.durations) + ((this.type.hashCode() + (Long.hashCode(this.id) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "StatusBarAnimationData(id=" + this.id + ", type=" + this.type + ", durations=" + Arrays.toString(this.durations) + ", isLockscreen=" + this.isLockscreen + ")";
    }
}
