package com.android.systemui.dreams.shared.model;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamAppModel {
    private final CharSequence appName;
    private final Intent launchIntent;

    public DreamAppModel(CharSequence charSequence, Intent intent) {
        this.appName = charSequence;
        this.launchIntent = intent;
    }

    public final CharSequence component1() {
        return this.appName;
    }

    public final Intent component2() {
        return this.launchIntent;
    }

    public final DreamAppModel copy(CharSequence charSequence, Intent intent) {
        return new DreamAppModel(charSequence, intent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DreamAppModel)) {
            return false;
        }
        DreamAppModel dreamAppModel = (DreamAppModel) obj;
        return Intrinsics.areEqual(this.appName, dreamAppModel.appName) && Intrinsics.areEqual(this.launchIntent, dreamAppModel.launchIntent);
    }

    public final CharSequence getAppName() {
        return this.appName;
    }

    public final Intent getLaunchIntent() {
        return this.launchIntent;
    }

    public final int hashCode() {
        int iHashCode = this.appName.hashCode() * 31;
        Intent intent = this.launchIntent;
        return iHashCode + (intent == null ? 0 : intent.hashCode());
    }

    public String toString() {
        CharSequence charSequence = this.appName;
        return "DreamAppModel(appName=" + ((Object) charSequence) + ", launchIntent=" + this.launchIntent + ")";
    }
}
