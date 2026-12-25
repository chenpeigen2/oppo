package com.oplus.systemui.privacy.dialog;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSPrivacyDialogElement {
    private final Drawable appIcon;
    private final CharSequence applicationName;
    private final StringBuilder builder;
    private final Intent navigationIntent;
    private final String packageName;
    private final List<PrivacyGroupElement> permGroupNames;
    public final int userId;

    public QSPrivacyDialogElement(List<PrivacyGroupElement> list, Drawable drawable, String str, int i, CharSequence charSequence, Intent intent) {
        this.permGroupNames = list;
        this.appIcon = drawable;
        this.packageName = str;
        this.userId = i;
        this.applicationName = charSequence;
        this.navigationIntent = intent;
        StringBuilder sb = new StringBuilder("QSPrivacyElement(");
        this.builder = sb;
        sb.append("permGroupNames=" + list.size());
        sb.append(", appIcon=" + drawable);
        sb.append(", packageName=" + str);
        sb.append(", userId=" + i);
        sb.append(", appName=" + ((Object) charSequence));
        sb.append(", navigationIntent=" + intent);
    }

    public final List<PrivacyGroupElement> component1() {
        return this.permGroupNames;
    }

    public final Drawable component2() {
        return this.appIcon;
    }

    public final String component3() {
        return this.packageName;
    }

    public final CharSequence component5() {
        return this.applicationName;
    }

    public final Intent component6() {
        return this.navigationIntent;
    }

    public final QSPrivacyDialogElement copy(List<PrivacyGroupElement> list, Drawable drawable, String str, int i, CharSequence charSequence, Intent intent) {
        return new QSPrivacyDialogElement(list, drawable, str, i, charSequence, intent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QSPrivacyDialogElement)) {
            return false;
        }
        QSPrivacyDialogElement qSPrivacyDialogElement = (QSPrivacyDialogElement) obj;
        return Intrinsics.areEqual(this.permGroupNames, qSPrivacyDialogElement.permGroupNames) && Intrinsics.areEqual(this.appIcon, qSPrivacyDialogElement.appIcon) && Intrinsics.areEqual(this.packageName, qSPrivacyDialogElement.packageName) && this.userId == qSPrivacyDialogElement.userId && Intrinsics.areEqual(this.applicationName, qSPrivacyDialogElement.applicationName) && Intrinsics.areEqual(this.navigationIntent, qSPrivacyDialogElement.navigationIntent);
    }

    public final Drawable getAppIcon() {
        return this.appIcon;
    }

    public final CharSequence getApplicationName() {
        return this.applicationName;
    }

    public final Intent getNavigationIntent() {
        return this.navigationIntent;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final List<PrivacyGroupElement> getPermGroupNames() {
        return this.permGroupNames;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        int iHashCode = this.permGroupNames.hashCode() * 31;
        Drawable drawable = this.appIcon;
        int iM = KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.applicationName, MonoSpline$$ExternalSyntheticOutline0.m(this.userId, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31, 31, this.packageName), 31), 31);
        Intent intent = this.navigationIntent;
        return iM + (intent != null ? intent.hashCode() : 0);
    }

    public String toString() {
        return this.builder.toString();
    }
}
