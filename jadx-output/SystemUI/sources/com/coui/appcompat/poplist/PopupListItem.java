package com.coui.appcompat.poplist;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PopupListItem {
    public View mCustomHintView;
    public View mCustomItemView;
    public String mDescription;
    public String mDescriptionContentDescription;
    public int mForceTint;
    public int mGroupId;
    public int mGroupState;
    public int mHintType;
    public Drawable mIcon;
    public int mIconId;
    public int mId;
    public boolean mIsChecked;
    public boolean mIsEnable;
    public int mItemType;
    public int mRedDotAmount;
    public String mRedDotText;
    public boolean mSharedPressedStateEnabled;
    public Drawable mStateIcon;
    public int mStateIconId;
    public ArrayList mSubMenuItemList;
    public String mTitle;
    public ColorStateList mTitleColor;
    public String mTitleContentDescription;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Builder {
        public String mDescription;
        public String mDescriptionContentDescription;
        public String mRedDotText;
        public String mTitle;
        public String mTitleContentDescription;
        public int mId = -1;
        public int mIconId = 0;
        public int mGroupId = 0;
        public int mStateIconId = 0;
        public int mRedDotAmount = -1;
        public int mForceTint = 7;
        public int mItemType = 0;
        public int mHintType = -1;
        public boolean mIsEnable = true;
        public boolean mIsChecked = false;
        public Drawable mIcon = null;
        public Drawable mStateIcon = null;
        public ColorStateList mTitleColor = null;
        public ArrayList mSubMenuItemList = null;
        public View mCustomHintView = null;
        public View mCustomItemView = null;
        public boolean mSharedPressedStateEnabled = true;

        public final PopupListItem build() {
            PopupListItem popupListItem = new PopupListItem();
            popupListItem.mGroupId = 0;
            popupListItem.mGroupState = 0;
            popupListItem.mSharedPressedStateEnabled = true;
            popupListItem.mId = this.mId;
            popupListItem.mIconId = this.mIconId;
            popupListItem.mIcon = this.mIcon;
            popupListItem.mIsEnable = this.mIsEnable;
            popupListItem.mTitle = this.mTitle;
            popupListItem.mTitleContentDescription = this.mTitleContentDescription;
            popupListItem.mDescriptionContentDescription = this.mDescriptionContentDescription;
            popupListItem.mDescription = this.mDescription;
            popupListItem.mItemType = this.mItemType;
            popupListItem.mIsChecked = this.mIsChecked;
            popupListItem.mStateIconId = this.mStateIconId;
            popupListItem.mStateIcon = this.mStateIcon;
            int i = this.mHintType;
            popupListItem.mHintType = i;
            popupListItem.mRedDotText = this.mRedDotText;
            popupListItem.mRedDotAmount = this.mRedDotAmount;
            int i2 = this.mForceTint;
            popupListItem.mForceTint = i2;
            ColorStateList colorStateList = this.mTitleColor;
            popupListItem.mTitleColor = colorStateList;
            if (colorStateList != null) {
                popupListItem.mForceTint = i2 & (-3);
            }
            if (i == 1) {
                popupListItem.mCustomHintView = this.mCustomHintView;
                this.mCustomHintView = null;
            }
            popupListItem.mGroupId = this.mGroupId;
            ArrayList arrayList = this.mSubMenuItemList;
            if (arrayList != null) {
                popupListItem.mSubMenuItemList = arrayList;
                this.mSubMenuItemList = null;
            }
            popupListItem.mCustomItemView = this.mCustomItemView;
            popupListItem.mSharedPressedStateEnabled = this.mSharedPressedStateEnabled;
            return popupListItem;
        }

        public final void reset() {
            this.mId = -1;
            this.mIconId = 0;
            this.mIcon = null;
            this.mIsEnable = true;
            this.mTitle = null;
            this.mDescription = null;
            this.mItemType = 0;
            this.mTitleColor = null;
            this.mIsChecked = false;
            this.mStateIconId = 0;
            this.mStateIcon = null;
            this.mHintType = -1;
            this.mRedDotText = null;
            this.mRedDotAmount = -1;
            this.mForceTint = 7;
            this.mCustomHintView = null;
            this.mGroupId = 0;
            this.mSubMenuItemList = null;
            this.mCustomItemView = null;
            this.mSharedPressedStateEnabled = true;
        }

        public Builder setCustomHintView(View view) {
            this.mCustomHintView = view;
            return this;
        }

        public Builder setCustomItemView(View view) {
            this.mCustomItemView = view;
            return this;
        }

        public Builder setDescription(String str) {
            this.mDescription = str;
            return this;
        }

        public Builder setDescriptionContentDescription(String str) {
            this.mDescriptionContentDescription = str;
            return this;
        }

        public Builder setForceTint(int i) {
            this.mForceTint = i;
            return this;
        }

        public Builder setGroupId(int i) {
            this.mGroupId = i;
            return this;
        }

        @Deprecated
        public Builder setHasSubArray(boolean z) {
            return this;
        }

        public Builder setHintType(int i) {
            this.mHintType = i;
            return this;
        }

        public Builder setIcon(Drawable drawable) {
            this.mIcon = drawable;
            return this;
        }

        public Builder setIconId(int i) {
            this.mIconId = i;
            return this;
        }

        public Builder setId(int i) {
            this.mId = i;
            return this;
        }

        @Deprecated
        public Builder setIsCheckable(boolean z) {
            return this;
        }

        public Builder setIsChecked(boolean z) {
            this.mIsChecked = z;
            return this;
        }

        @Deprecated
        public Builder setIsClickSubArray(boolean z) {
            return this;
        }

        public Builder setIsEnable(boolean z) {
            this.mIsEnable = z;
            return this;
        }

        @Deprecated
        public Builder setItemColorSpecial(int i) {
            return this;
        }

        public Builder setItemType(int i) {
            this.mItemType = i;
            return this;
        }

        @Deprecated
        public Builder setOperateIcon(Drawable drawable) {
            this.mStateIcon = drawable;
            return this;
        }

        public Builder setRedDotAmount(int i) {
            this.mRedDotAmount = i;
            return this;
        }

        public Builder setRedDotText(String str) {
            this.mRedDotText = str;
            return this;
        }

        public Builder setSharedPressedStateEnabled(boolean z) {
            this.mSharedPressedStateEnabled = z;
            return this;
        }

        public Builder setStateIcon(Drawable drawable) {
            this.mStateIcon = drawable;
            return this;
        }

        public Builder setStateIconId(int i) {
            this.mStateIconId = i;
            return this;
        }

        @Deprecated
        public Builder setSubArray(ArrayList<PopupListItem> arrayList) {
            this.mSubMenuItemList = arrayList;
            return this;
        }

        public Builder setSubMenuItemList(ArrayList<PopupListItem> arrayList) {
            this.mSubMenuItemList = arrayList;
            return this;
        }

        public Builder setTitle(String str) {
            this.mTitle = str;
            return this;
        }

        @Deprecated
        public Builder setTitleColorInt(int i) {
            return this;
        }

        public Builder setTitleColorList(ColorStateList colorStateList) {
            this.mTitleColor = colorStateList;
            return this;
        }

        public Builder setTitleContentDescription(String str) {
            this.mTitleContentDescription = str;
            return this;
        }
    }

    public PopupListItem(Drawable drawable, String str, boolean z, int i, boolean z2) {
        this.mId = -1;
        this.mItemType = 0;
        this.mHintType = -1;
        this.mGroupState = 0;
        this.mForceTint = 7;
        this.mIconId = 0;
        this.mStateIconId = 0;
        this.mSharedPressedStateEnabled = true;
        this.mIcon = drawable;
        this.mTitle = str;
        this.mIsChecked = z;
        this.mIsEnable = z2;
        this.mRedDotAmount = i;
        this.mSubMenuItemList = null;
        this.mRedDotText = null;
        this.mStateIcon = null;
        this.mGroupId = 0;
    }

    public View getCustomHintView() {
        return this.mCustomHintView;
    }

    public View getCustomItemView() {
        return this.mCustomItemView;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public String getDescriptionContentDescription() {
        return this.mDescriptionContentDescription;
    }

    public int getForceTint() {
        return this.mForceTint;
    }

    public int getGroupId() {
        return this.mGroupId;
    }

    public int getGroupState() {
        return this.mGroupState;
    }

    public int getHintType() {
        return this.mHintType;
    }

    public Drawable getIcon() {
        return this.mIcon;
    }

    public int getIconId() {
        return this.mIconId;
    }

    public int getId() {
        return this.mId;
    }

    @Deprecated
    public int getItemColorSpecial() {
        return -1;
    }

    public int getItemType() {
        return this.mItemType;
    }

    @Deprecated
    public Drawable getOperateIcon() {
        return this.mStateIcon;
    }

    public int getRedDotAmount() {
        return this.mRedDotAmount;
    }

    public String getRedDotText() {
        return this.mRedDotText;
    }

    public Drawable getStateIcon() {
        return this.mStateIcon;
    }

    public int getStateIconId() {
        return this.mStateIconId;
    }

    @Deprecated
    public ArrayList<PopupListItem> getSubArray() {
        return this.mSubMenuItemList;
    }

    public ArrayList<PopupListItem> getSubMenuItemList() {
        return this.mSubMenuItemList;
    }

    public String getTitle() {
        return this.mTitle;
    }

    @Deprecated
    public int getTitleColorInt() {
        return -1;
    }

    public ColorStateList getTitleColorList() {
        return this.mTitleColor;
    }

    public String getTitleContentDescription() {
        return this.mTitleContentDescription;
    }

    public final boolean hasSubMenu() {
        ArrayList arrayList = this.mSubMenuItemList;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    @Deprecated
    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
        this.mIsChecked = z;
    }

    public void setCustomHintView(View view) {
        this.mCustomHintView = view;
    }

    public void setCustomItemView(View view) {
        this.mCustomItemView = view;
    }

    public void setDescription(String str) {
        this.mDescription = str;
    }

    public void setDescriptionContentDescription(String str) {
        this.mTitleContentDescription = str;
    }

    public void setEnable(boolean z) {
        this.mIsEnable = z;
    }

    public void setForceTint(int i) {
        this.mForceTint = i;
    }

    public void setGroupId(int i) {
        this.mGroupId = i;
    }

    public void setGroupState(int i) {
        this.mGroupState = i;
    }

    @Deprecated
    public void setHasSubArray(boolean z) {
    }

    public void setHintType(int i) {
        this.mHintType = i;
    }

    public void setIcon(Drawable drawable) {
        this.mIcon = drawable;
    }

    public void setIconId(int i) {
        this.mIconId = i;
    }

    public void setId(int i) {
        this.mId = i;
    }

    @Deprecated
    public void setItemColorSpecial(int i) {
    }

    public void setItemType(int i) {
        this.mItemType = i;
    }

    @Deprecated
    public void setOperateIcon(Drawable drawable) {
        this.mStateIcon = drawable;
    }

    public void setRedDotAmount(int i) {
        this.mRedDotAmount = i;
    }

    public void setRedDotText(String str) {
        this.mRedDotText = str;
    }

    public void setSharedPressedStateEnabled(boolean z) {
        this.mSharedPressedStateEnabled = z;
    }

    public void setStateIcon(Drawable drawable) {
        this.mStateIcon = drawable;
    }

    public void setStateIconId(int i) {
        this.mStateIconId = i;
    }

    @Deprecated
    public void setSubArray(ArrayList<PopupListItem> arrayList) {
        this.mSubMenuItemList = arrayList;
    }

    public void setSubMenuItemList(ArrayList<PopupListItem> arrayList) {
        this.mSubMenuItemList = arrayList;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    @Deprecated
    public void setTitleColorInt(int i) {
    }

    public void setTitleColorList(ColorStateList colorStateList) {
        this.mTitleColor = colorStateList;
    }

    public void setTitleContentDescription(String str) {
        this.mTitleContentDescription = str;
    }

    public PopupListItem(int i, String str, boolean z) {
        this.mId = -1;
        this.mGroupId = 0;
        this.mItemType = 0;
        this.mHintType = -1;
        this.mGroupState = 0;
        this.mForceTint = 7;
        this.mRedDotAmount = -1;
        this.mStateIconId = 0;
        this.mSharedPressedStateEnabled = true;
        this.mIconId = i;
        this.mTitle = str;
        this.mIsEnable = z;
    }
}
