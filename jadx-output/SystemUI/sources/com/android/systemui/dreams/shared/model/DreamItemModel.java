package com.android.systemui.dreams.shared.model;

import android.content.ComponentName;
import android.graphics.drawable.Icon;
import android.service.dreams.DreamItem;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamItemModel {
    public static final Companion Companion = new Companion();
    private final DreamAppModel appInfo;
    private final ComponentName componentName;
    private final CharSequence description;
    private final Icon icon;
    private final Icon previewImage;
    private final ComponentName settingsActivity;
    private final CharSequence title;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DreamItemModel from(DreamItem dreamItem) {
            return new DreamItemModel(dreamItem.componentName, dreamItem.title, dreamItem.description, dreamItem.icon, dreamItem.previewImage, dreamItem.settingsActivity, null);
        }
    }

    public DreamItemModel(ComponentName componentName, CharSequence charSequence, CharSequence charSequence2, Icon icon, Icon icon2, ComponentName componentName2, DreamAppModel dreamAppModel) {
        this.componentName = componentName;
        this.title = charSequence;
        this.description = charSequence2;
        this.icon = icon;
        this.previewImage = icon2;
        this.settingsActivity = componentName2;
        this.appInfo = dreamAppModel;
    }

    public final ComponentName component1() {
        return this.componentName;
    }

    public final CharSequence component2() {
        return this.title;
    }

    public final CharSequence component3() {
        return this.description;
    }

    public final Icon component4() {
        return this.icon;
    }

    public final Icon component5() {
        return this.previewImage;
    }

    public final ComponentName component6() {
        return this.settingsActivity;
    }

    public final DreamAppModel component7() {
        return this.appInfo;
    }

    public final DreamItemModel copy(ComponentName componentName, CharSequence charSequence, CharSequence charSequence2, Icon icon, Icon icon2, ComponentName componentName2, DreamAppModel dreamAppModel) {
        return new DreamItemModel(componentName, charSequence, charSequence2, icon, icon2, componentName2, dreamAppModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DreamItemModel)) {
            return false;
        }
        DreamItemModel dreamItemModel = (DreamItemModel) obj;
        return Intrinsics.areEqual(this.componentName, dreamItemModel.componentName) && Intrinsics.areEqual(this.title, dreamItemModel.title) && Intrinsics.areEqual(this.description, dreamItemModel.description) && Intrinsics.areEqual(this.icon, dreamItemModel.icon) && Intrinsics.areEqual(this.previewImage, dreamItemModel.previewImage) && Intrinsics.areEqual(this.settingsActivity, dreamItemModel.settingsActivity) && Intrinsics.areEqual(this.appInfo, dreamItemModel.appInfo);
    }

    public final DreamAppModel getAppInfo() {
        return this.appInfo;
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final CharSequence getDescription() {
        return this.description;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Icon getPreviewImage() {
        return this.previewImage;
    }

    public final ComponentName getSettingsActivity() {
        return this.settingsActivity;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int iHashCode = this.componentName.hashCode() * 31;
        CharSequence charSequence = this.title;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.description;
        int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode4 = (iHashCode3 + (icon == null ? 0 : icon.hashCode())) * 31;
        Icon icon2 = this.previewImage;
        int iHashCode5 = (iHashCode4 + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        ComponentName componentName = this.settingsActivity;
        int iHashCode6 = (iHashCode5 + (componentName == null ? 0 : componentName.hashCode())) * 31;
        DreamAppModel dreamAppModel = this.appInfo;
        return iHashCode6 + (dreamAppModel != null ? dreamAppModel.hashCode() : 0);
    }

    public String toString() {
        CharSequence charSequence = this.title;
        return ((Object) charSequence) + " (" + this.componentName.flattenToShortString() + ")";
    }
}
