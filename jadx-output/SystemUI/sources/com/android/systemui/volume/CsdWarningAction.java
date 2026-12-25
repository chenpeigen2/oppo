package com.android.systemui.volume;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CsdWarningAction {
    private final Intent intent;
    public final boolean isActivity;
    private final String label;

    public CsdWarningAction(String str, Intent intent, boolean z) {
        this.label = str;
        this.intent = intent;
        this.isActivity = z;
    }

    public final String component1() {
        return this.label;
    }

    public final Intent component2() {
        return this.intent;
    }

    public final CsdWarningAction copy(String str, Intent intent, boolean z) {
        return new CsdWarningAction(str, intent, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CsdWarningAction)) {
            return false;
        }
        CsdWarningAction csdWarningAction = (CsdWarningAction) obj;
        return Intrinsics.areEqual(this.label, csdWarningAction.label) && Intrinsics.areEqual(this.intent, csdWarningAction.intent) && this.isActivity == csdWarningAction.isActivity;
    }

    public final Intent getIntent() {
        return this.intent;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Intent intent = this.intent;
        return Boolean.hashCode(this.isActivity) + ((iHashCode + (intent != null ? intent.hashCode() : 0)) * 31);
    }

    public final PendingIntent toPendingIntent(Context context) {
        Intent intent;
        if (this.label == null || (intent = this.intent) == null) {
            return null;
        }
        return this.isActivity ? PendingIntent.getActivity(context, 0, intent, 201326592) : PendingIntent.getBroadcast(context, 0, intent, 67108864);
    }

    public String toString() {
        String str = this.label;
        Intent intent = this.intent;
        StringBuilder sb = new StringBuilder("CsdWarningAction(label=");
        sb.append(str);
        sb.append(", intent=");
        sb.append(intent);
        sb.append(", isActivity=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.isActivity);
    }
}
