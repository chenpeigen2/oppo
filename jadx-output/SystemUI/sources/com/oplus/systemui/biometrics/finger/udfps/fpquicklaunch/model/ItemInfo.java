package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model;

import android.content.ComponentName;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.internal.LinkedTreeMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ItemInfo implements Parcelable {
    public static final String KEY_CLASS_NAME = "className";
    public static final String KEY_PACKAGE_NAME = "packageName";
    public static final String KEY_POSITION = "position";
    public static final String KEY_SHORTCUT_ID = "shortcutId";
    public static final String KEY_TITLE = "title";
    public static final String KEY_USER_IDENTIFIER = "userIdentifier";
    public static final String KEY_VIEW_TYPE = "viewType";
    private Drawable appIcon;
    private String className;
    private ComponentName componentName;
    private Drawable iconDrawable;
    private Intent intent;
    private Boolean isClone;
    public boolean mayNotInstalled;
    private String packageName;
    public int previewPosition;
    private Drawable shortcutIcon;
    private String shortcutId;
    private String title;
    public int userId;
    public int viewAction;
    public int viewType;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<ItemInfo> CREATOR = new ItemInfo$Companion$CREATOR$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ItemInfo(Parcel parcel) {
        this(0, 0);
        this.packageName = parcel.readString();
        this.title = parcel.readString();
        this.className = parcel.readString();
        this.shortcutId = parcel.readString();
        this.userId = parcel.readInt();
        this.previewPosition = parcel.readInt();
        this.viewType = parcel.readInt();
    }

    public final ItemInfo copy() {
        ItemInfo itemInfo = new ItemInfo(0, 0);
        itemInfo.packageName = this.packageName;
        itemInfo.className = this.className;
        itemInfo.title = this.title;
        itemInfo.userId = this.userId;
        itemInfo.componentName = this.componentName;
        itemInfo.viewType = this.viewType;
        itemInfo.viewAction = this.viewAction;
        itemInfo.shortcutId = this.shortcutId;
        itemInfo.shortcutIcon = this.shortcutIcon;
        itemInfo.previewPosition = this.previewPosition;
        itemInfo.appIcon = this.appIcon;
        itemInfo.isClone = this.isClone;
        itemInfo.intent = this.intent;
        return itemInfo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ItemInfo)) {
            return false;
        }
        ItemInfo itemInfo = (ItemInfo) obj;
        if (TextUtils.equals(itemInfo.packageName, this.packageName) && TextUtils.equals(itemInfo.className, this.className) && itemInfo.userId == this.userId) {
            if (TextUtils.equals(itemInfo.shortcutId, this.shortcutId)) {
                return true;
            }
            if (TextUtils.isEmpty(itemInfo.shortcutId) && TextUtils.isEmpty(this.shortcutId)) {
                return true;
            }
        }
        return false;
    }

    public final Drawable getAppIcon() {
        return this.appIcon;
    }

    public final String getClassName() {
        return this.className;
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public final Intent getIntent() {
        return this.intent;
    }

    public final ItemInfoKey getItemKey() {
        String str;
        ComponentName componentName = this.componentName;
        if (componentName != null) {
            return new ItemInfoKey(componentName, Integer.valueOf(this.userId), this.shortcutId);
        }
        String str2 = this.packageName;
        ComponentName componentName2 = null;
        if (str2 != null && (str = this.className) != null) {
            componentName2 = new ComponentName(str2, str);
        }
        return new ItemInfoKey(componentName2, Integer.valueOf(this.userId), this.shortcutId);
    }

    public final boolean getMayNotInstalled() {
        return this.mayNotInstalled;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getPreviewPosition() {
        return this.previewPosition;
    }

    public final Drawable getShortcutIcon() {
        return this.shortcutIcon;
    }

    public final String getShortcutId() {
        return this.shortcutId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int getViewAction() {
        return this.viewAction;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public final Boolean isClone() {
        return this.isClone;
    }

    public final void setAppIcon(Drawable drawable) {
        this.appIcon = drawable;
    }

    public final void setClassName(String str) {
        this.className = str;
    }

    public final void setClone(Boolean bool) {
        this.isClone = bool;
    }

    public final void setComponentName(ComponentName componentName) {
        this.componentName = componentName;
    }

    public final void setIconDrawable(Drawable drawable) {
        this.iconDrawable = drawable;
    }

    public final void setIntent(Intent intent) {
        this.intent = intent;
    }

    public final void setMayNotInstalled(boolean z) {
        this.mayNotInstalled = z;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPreviewPosition(int i) {
        this.previewPosition = i;
    }

    public final void setShortcutIcon(Drawable drawable) {
        this.shortcutIcon = drawable;
    }

    public final void setShortcutId(String str) {
        this.shortcutId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUserId(int i) {
        this.userId = i;
    }

    public final void setViewAction(int i) {
        this.viewAction = i;
    }

    public final void setViewType(int i) {
        this.viewType = i;
    }

    public final JsonObject toJsonObject() {
        JsonObject jsonObject = new JsonObject();
        String str = this.packageName;
        if (str == null) {
            str = "";
        }
        jsonObject.addProperty("packageName", str);
        String str2 = this.title;
        if (str2 == null) {
            str2 = "";
        }
        jsonObject.addProperty(KEY_TITLE, str2);
        String str3 = this.className;
        if (str3 == null) {
            str3 = "";
        }
        jsonObject.addProperty(KEY_CLASS_NAME, str3);
        String str4 = this.shortcutId;
        jsonObject.addProperty(KEY_SHORTCUT_ID, str4 != null ? str4 : "");
        Integer numValueOf = Integer.valueOf(this.userId);
        JsonPrimitive jsonPrimitive = new JsonPrimitive();
        jsonPrimitive.value = numValueOf;
        LinkedTreeMap linkedTreeMap = jsonObject.members;
        linkedTreeMap.put(KEY_USER_IDENTIFIER, jsonPrimitive);
        Integer numValueOf2 = Integer.valueOf(this.previewPosition);
        JsonPrimitive jsonPrimitive2 = new JsonPrimitive();
        jsonPrimitive2.value = numValueOf2;
        linkedTreeMap.put(KEY_POSITION, jsonPrimitive2);
        Integer numValueOf3 = Integer.valueOf(this.viewType);
        JsonPrimitive jsonPrimitive3 = new JsonPrimitive();
        jsonPrimitive3.value = numValueOf3;
        linkedTreeMap.put(KEY_VIEW_TYPE, jsonPrimitive3);
        return jsonObject;
    }

    public String toString() {
        String str = this.packageName;
        String str2 = this.className;
        String str3 = this.title;
        int i = this.userId;
        int i2 = this.previewPosition;
        int i3 = this.viewType;
        int i4 = this.viewAction;
        String str4 = this.shortcutId;
        Boolean bool = this.isClone;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("packageName=", str, ", className=", str2, ", title=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(i, str3, ", userId=", ", previewPosition=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i2, i3, ", viewType=", ", viewAction=", sbM);
        BluetoothUtils$$ExternalSyntheticOutline0.m(i4, ", shortcutId=", str4, ", isClone=", sbM);
        sbM.append(bool);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.packageName);
        parcel.writeString(this.title);
        parcel.writeString(this.className);
        parcel.writeString(this.shortcutId);
        parcel.writeInt(this.userId);
        parcel.writeInt(this.previewPosition);
        parcel.writeInt(this.viewType);
    }

    public ItemInfo(int i, int i2) {
        this.packageName = "";
        this.className = "";
        this.shortcutId = "";
        this.title = "";
        this.isClone = Boolean.FALSE;
        this.viewType = i;
        this.previewPosition = i2;
    }
}
