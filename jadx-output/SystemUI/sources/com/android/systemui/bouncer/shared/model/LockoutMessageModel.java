package com.android.systemui.bouncer.shared.model;

import android.R;
import android.content.res.Resources;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockoutMessageModel {
    public final long count;
    public final int primaryMessage;
    public final int secondaryMessage;

    public LockoutMessageModel(int i, int i2, long j) {
        this.primaryMessage = i;
        this.count = j;
        this.secondaryMessage = i2;
    }

    public final LockoutMessageModel copy(int i, long j, int i2) {
        return new LockoutMessageModel(i, i2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LockoutMessageModel)) {
            return false;
        }
        LockoutMessageModel lockoutMessageModel = (LockoutMessageModel) obj;
        return this.primaryMessage == lockoutMessageModel.primaryMessage && this.count == lockoutMessageModel.count && this.secondaryMessage == lockoutMessageModel.secondaryMessage;
    }

    public final long getCount() {
        return this.count;
    }

    public final int getPrimaryMessage() {
        return this.primaryMessage;
    }

    public final int getSecondaryMessage() {
        return this.secondaryMessage;
    }

    public final int hashCode() {
        return Integer.hashCode(this.secondaryMessage) + ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.primaryMessage) * 31, 31, this.count);
    }

    public final Map<String, Object> primaryFormatterArgs() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("count", Long.valueOf(this.count)));
    }

    public final Map<String, Object> secondaryFormatterArgs(Resources resources) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("shortlink", resources.getString(R.string.csd_momentary_exposure_warning)));
    }

    public String toString() {
        return "LockoutMessageModel(primaryMessage=" + this.primaryMessage + ", count=" + this.count + ", secondaryMessage=" + this.secondaryMessage + ")";
    }
}
