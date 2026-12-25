package com.android.systemui.notifications.intelligence.rules.shared.model;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppModel {
    private final Drawable icon;
    private final String label;
    private final String packageName;
    public final int uid;
    private final String uniqueId;

    public AppModel(int i, String str, Drawable drawable, String str2) {
        this.uid = i;
        this.label = str;
        this.icon = drawable;
        this.packageName = str2;
        this.uniqueId = i + "-" + str2;
    }

    public final String component2() {
        return this.label;
    }

    public final Drawable component3() {
        return this.icon;
    }

    public final String component4() {
        return this.packageName;
    }

    public final AppModel copy(int i, String str, Drawable drawable, String str2) {
        return new AppModel(i, str, drawable, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppModel)) {
            return false;
        }
        AppModel appModel = (AppModel) obj;
        return this.uid == appModel.uid && Intrinsics.areEqual(this.label, appModel.label) && Intrinsics.areEqual(this.icon, appModel.icon) && Intrinsics.areEqual(this.packageName, appModel.packageName);
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getUid() {
        return this.uid;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final int hashCode() {
        return this.packageName.hashCode() + ((this.icon.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.uid) * 31, 31, this.label)) * 31);
    }

    public String toString() {
        String str = this.label;
        Drawable drawable = this.icon;
        String str2 = this.packageName;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(this.uid, "AppModel(uid=", ", label=", str, ", icon=");
        sbM.append(drawable);
        sbM.append(", packageName=");
        sbM.append(str2);
        sbM.append(")");
        return sbM.toString();
    }
}
