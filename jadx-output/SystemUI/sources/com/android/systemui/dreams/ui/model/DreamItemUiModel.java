package com.android.systemui.dreams.ui.model;

import android.content.ComponentName;
import android.graphics.drawable.Drawable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.dreams.shared.model.DreamAppModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamItemUiModel {
    public final boolean active;
    private final DreamAppModel appInfo;
    private final ComponentName componentName;
    private final CharSequence description;
    private final Drawable icon;
    private final Drawable previewImage;
    private final ComponentName settingsActivity;
    private final CharSequence title;

    public DreamItemUiModel(ComponentName componentName, CharSequence charSequence, CharSequence charSequence2, Drawable drawable, Drawable drawable2, ComponentName componentName2, boolean z, DreamAppModel dreamAppModel) {
        this.componentName = componentName;
        this.title = charSequence;
        this.description = charSequence2;
        this.icon = drawable;
        this.previewImage = drawable2;
        this.settingsActivity = componentName2;
        this.active = z;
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

    public final Drawable component4() {
        return this.icon;
    }

    public final Drawable component5() {
        return this.previewImage;
    }

    public final ComponentName component6() {
        return this.settingsActivity;
    }

    public final DreamAppModel component8() {
        return this.appInfo;
    }

    public final DreamItemUiModel copy(ComponentName componentName, CharSequence charSequence, CharSequence charSequence2, Drawable drawable, Drawable drawable2, ComponentName componentName2, boolean z, DreamAppModel dreamAppModel) {
        return new DreamItemUiModel(componentName, charSequence, charSequence2, drawable, drawable2, componentName2, z, dreamAppModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DreamItemUiModel)) {
            return false;
        }
        DreamItemUiModel dreamItemUiModel = (DreamItemUiModel) obj;
        return Intrinsics.areEqual(this.componentName, dreamItemUiModel.componentName) && Intrinsics.areEqual(this.title, dreamItemUiModel.title) && Intrinsics.areEqual(this.description, dreamItemUiModel.description) && Intrinsics.areEqual(this.icon, dreamItemUiModel.icon) && Intrinsics.areEqual(this.previewImage, dreamItemUiModel.previewImage) && Intrinsics.areEqual(this.settingsActivity, dreamItemUiModel.settingsActivity) && this.active == dreamItemUiModel.active && Intrinsics.areEqual(this.appInfo, dreamItemUiModel.appInfo);
    }

    public final boolean getActive() {
        return this.active;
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

    public final Drawable getIcon() {
        return this.icon;
    }

    public final Drawable getPreviewImage() {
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
        Drawable drawable = this.icon;
        int iHashCode4 = (iHashCode3 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.previewImage;
        int iHashCode5 = (iHashCode4 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        ComponentName componentName = this.settingsActivity;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode5 + (componentName == null ? 0 : componentName.hashCode())) * 31, 31, this.active);
        DreamAppModel dreamAppModel = this.appInfo;
        return iM + (dreamAppModel != null ? dreamAppModel.hashCode() : 0);
    }

    public String toString() {
        ComponentName componentName = this.componentName;
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.description;
        return "DreamItemUiModel(componentName=" + componentName + ", title=" + ((Object) charSequence) + ", description=" + ((Object) charSequence2) + ", icon=" + this.icon + ", previewImage=" + this.previewImage + ", settingsActivity=" + this.settingsActivity + ", active=" + this.active + ", appInfo=" + this.appInfo + ")";
    }
}
