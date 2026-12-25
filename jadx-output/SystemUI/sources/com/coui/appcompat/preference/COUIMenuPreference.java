package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.view.View;
import android.widget.AdapterView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.poplist.COUIClickSelectMenu;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.poplist.PreciseClickHelper;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.preference.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIMenuPreference extends COUIPreference {
    public AnimLevel mBlurMinAnimLevel;
    public COUIClickSelectMenu mCouiClickSelectMenu;
    public boolean mEnableAddExtraWdith;
    public CharSequence[] mEntries;
    public CharSequence[] mEntryValues;
    public final int[] mGroupIds;
    public boolean mHelperEnabled;
    public final AnonymousClass1 mItemClickListener;
    public PreciseClickHelper.OnPreciseClickListener mListener;
    public int mMaxShowItemCount;
    public int mPopInputMethod;
    public final ArrayList mPopupListItems;
    public boolean mReuseMenuWhenOffsetChanged;
    public ColorStateList mSelectItemColor;
    public String mSummary;
    public boolean mUseBackgroundBlur;
    public String mValue;
    public boolean mValueSet;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIMenuPreference$1, reason: invalid class name */
    public final class AnonymousClass1 implements AdapterView.OnItemClickListener {
        public /* synthetic */ COUIMenuPreference this$0;

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
            COUIMenuPreference cOUIMenuPreference;
            CharSequence[] charSequenceArr;
            PopupListItem popupListItem;
            int itemType;
            COUIMenuPreference cOUIMenuPreference2 = this.this$0;
            ArrayList arrayList = cOUIMenuPreference2.mPopupListItems;
            int i2 = -1;
            if (arrayList != null && i >= 0 && i < arrayList.size() && (popupListItem = (PopupListItem) cOUIMenuPreference2.mPopupListItems.get(i)) != null) {
                int i3 = -1;
                for (int i4 = 0; i4 <= i && i4 < cOUIMenuPreference2.mPopupListItems.size(); i4++) {
                    PopupListItem popupListItem2 = (PopupListItem) cOUIMenuPreference2.mPopupListItems.get(i4);
                    if (popupListItem2 != null && (itemType = popupListItem2.getItemType()) != 4 && itemType != 3 && itemType != 2) {
                        i3++;
                    }
                }
                int itemType2 = popupListItem.getItemType();
                if (itemType2 != 4 && itemType2 != 3 && itemType2 != 2) {
                    i2 = i3;
                }
            }
            if (i2 < 0 || (charSequenceArr = (cOUIMenuPreference = this.this$0).mEntryValues) == null || i2 >= charSequenceArr.length) {
                COUILog.d("COUIMenuPreference", "OnItemClick: skip value update, position=" + i + ", valueIndex=" + i2);
            } else if (cOUIMenuPreference.callChangeListener(charSequenceArr[i2].toString())) {
                COUIMenuPreference cOUIMenuPreference3 = this.this$0;
                cOUIMenuPreference3.setValue(cOUIMenuPreference3.mEntryValues[i2].toString());
            }
            this.this$0.mCouiClickSelectMenu.mPopup.dismiss();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIMenuPreference$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnAttachStateChangeListener {
        public /* synthetic */ COUIMenuPreference this$0;
        public /* synthetic */ PreferenceViewHolder val$holder;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.val$holder.itemView.removeOnAttachStateChangeListener(this);
            COUIClickSelectMenu cOUIClickSelectMenu = this.this$0.mCouiClickSelectMenu;
            if (cOUIClickSelectMenu == null || !cOUIClickSelectMenu.getPopup().isShowing()) {
                return;
            }
            this.this$0.mCouiClickSelectMenu.getPopup().dismiss();
        }
    }

    public COUIMenuPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mItemClickListener = anonymousClass1;
        this.mPopupListItems = new ArrayList();
        this.mHelperEnabled = true;
        this.mEnableAddExtraWdith = true;
        this.mMaxShowItemCount = -1;
        this.mUseBackgroundBlur = false;
        this.mBlurMinAnimLevel = AnimLevel.MID_END;
        this.mReuseMenuWhenOffsetChanged = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMenuPreference, i, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.mEntryValues = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(2) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(1);
        this.mEntries = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
        this.mMaxShowItemCount = typedArrayObtainStyledAttributes.getInteger(4, -1);
        this.mPopInputMethod = typedArrayObtainStyledAttributes.getInt(5, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        if (resourceId != 0) {
            this.mGroupIds = context.getResources().getIntArray(resourceId);
        }
        this.mValue = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
        setEntryValues(this.mEntryValues);
        setEntries(this.mEntries);
        setValue(this.mValue);
    }

    private int getValueIndex() {
        return findIndexOfValue(this.mValue);
    }

    public final int findIndexOfValue(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.mEntryValues) == null) {
            return 0;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (!TextUtils.isEmpty(this.mEntryValues[length]) && this.mEntryValues[length].equals(str)) {
                return length;
            }
        }
        return 0;
    }

    public CharSequence[] getEntries() {
        return this.mEntries;
    }

    public CharSequence[] getEntryValues() {
        return this.mEntryValues;
    }

    @Override // androidx.preference.Preference
    public CharSequence getSummary() {
        if (getSummaryProvider() != null) {
            return getSummaryProvider().provideSummary(this);
        }
        String value = getValue();
        CharSequence summary = super.getSummary();
        String str = this.mSummary;
        if (str != null) {
            if (value == null) {
                value = "";
            }
            String str2 = String.format(str, value);
            if (!TextUtils.equals(str2, summary)) {
                Log.w("COUIMenuPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return str2;
            }
        }
        return summary;
    }

    public String getValue() {
        return this.mValue;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        if (this.mCouiClickSelectMenu == null) {
            this.mCouiClickSelectMenu = new COUIClickSelectMenu(getContext(), preferenceViewHolder.itemView);
        }
        setReusePopup(this.mReuseMenuWhenOffsetChanged);
        this.mCouiClickSelectMenu.getPopup().setUseBackgroundBlur(this.mUseBackgroundBlur, this.mBlurMinAnimLevel);
        this.mCouiClickSelectMenu.getPopup().setInputMethodMode(this.mPopInputMethod);
        ColorStateList colorStateList = this.mSelectItemColor;
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        View view = preferenceViewHolder.itemView;
        if (colorStateList != null) {
            ArrayList arrayList = this.mPopupListItems;
            int defaultColor = colorStateList.getDefaultColor();
            cOUIClickSelectMenu.registerForClickSelectItems(view, arrayList);
            cOUIClickSelectMenu.mPopup.setSelectItemColor(defaultColor);
        } else {
            cOUIClickSelectMenu.registerForClickSelectItems(view, this.mPopupListItems);
        }
        this.mCouiClickSelectMenu.setEnableAddExtraWidth(this.mEnableAddExtraWdith);
        this.mCouiClickSelectMenu.setHelperEnabled(this.mHelperEnabled);
        PreciseClickHelper.OnPreciseClickListener onPreciseClickListener = this.mListener;
        if (onPreciseClickListener != null) {
            this.mCouiClickSelectMenu.setOnPreciseClickListener(onPreciseClickListener);
        }
        this.mCouiClickSelectMenu.setOnItemClickListener(this.mItemClickListener);
        this.mCouiClickSelectMenu.setMaxShowItemCount(this.mMaxShowItemCount);
        View view2 = preferenceViewHolder.itemView;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.val$holder = preferenceViewHolder;
        VarHandle.storeStoreFence();
        view2.addOnAttachStateChangeListener(anonymousClass2);
    }

    @Override // androidx.preference.Preference
    public final Object onGetDefaultValue(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    @Override // androidx.preference.Preference
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!parcelable.getClass().equals(SavedState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (this.mValueSet) {
            return;
        }
        setValue(savedState.mValue);
    }

    @Override // androidx.preference.Preference
    public final Parcelable onSaveInstanceState() {
        super.onSaveInstanceState();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.mPersistent) {
            return absSavedState;
        }
        SavedState savedState = new SavedState();
        savedState.mValue = getValue();
        return savedState;
    }

    @Override // androidx.preference.Preference
    public final void onSetInitialValue(Object obj) {
        setValue(getPersistedString((String) obj));
    }

    public void setBlurMinAnimLevel(AnimLevel animLevel) {
        this.mBlurMinAnimLevel = animLevel;
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        if (cOUIClickSelectMenu != null) {
            cOUIClickSelectMenu.getPopup().setUseBackgroundBlur(this.mUseBackgroundBlur, this.mBlurMinAnimLevel);
        }
    }

    public void setEnableAddExtraWidth(boolean z) {
        this.mEnableAddExtraWdith = z;
    }

    @Override // androidx.preference.Preference
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setMenuShowEnabled(z);
    }

    public void setEntries(CharSequence[] charSequenceArr) {
        this.mEntries = charSequenceArr;
        this.mValueSet = false;
        if (charSequenceArr == null || charSequenceArr.length <= 0) {
            return;
        }
        this.mPopupListItems.clear();
        PopupListItem.Builder builder = new PopupListItem.Builder();
        for (int i = 0; i < charSequenceArr.length; i++) {
            CharSequence charSequence = charSequenceArr[i];
            builder.reset();
            PopupListItem.Builder title = builder.setTitle((String) charSequence);
            int[] iArr = this.mGroupIds;
            title.setGroupId(iArr != null ? iArr[i] : -1);
            this.mPopupListItems.add(builder.build());
        }
    }

    public void setEntryValues(CharSequence[] charSequenceArr) {
        this.mEntryValues = charSequenceArr;
        this.mValueSet = false;
        if (this.mEntries != null || charSequenceArr == null || charSequenceArr.length <= 0) {
            return;
        }
        this.mPopupListItems.clear();
        PopupListItem.Builder builder = new PopupListItem.Builder();
        for (int i = 0; i < charSequenceArr.length; i++) {
            CharSequence charSequence = charSequenceArr[i];
            builder.reset();
            PopupListItem.Builder title = builder.setTitle((String) charSequence);
            int[] iArr = this.mGroupIds;
            title.setGroupId(iArr != null ? iArr[i] : -1);
            this.mPopupListItems.add(builder.build());
        }
    }

    public void setMaxShowItemCount(int i) {
        if (this.mMaxShowItemCount != i) {
            this.mMaxShowItemCount = i;
            notifyChanged();
        }
    }

    public void setMenuItemSelectColor(ColorStateList colorStateList) {
        this.mSelectItemColor = colorStateList;
    }

    public void setMenuShow(boolean z) throws Resources.NotFoundException {
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        if (cOUIClickSelectMenu != null) {
            cOUIClickSelectMenu.setPopupState(z);
        }
    }

    public void setMenuShowEnabled(boolean z) {
        this.mHelperEnabled = z;
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        if (cOUIClickSelectMenu != null) {
            cOUIClickSelectMenu.setHelperEnabled(z);
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference
    public void setOnPreciseClickListener(PreciseClickHelper.OnPreciseClickListener onPreciseClickListener) {
        this.mListener = onPreciseClickListener;
    }

    public void setPopInputMethod(int i) {
        this.mPopInputMethod = i;
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        if (cOUIClickSelectMenu != null) {
            cOUIClickSelectMenu.getPopup().setInputMethodMode(this.mPopInputMethod);
        }
    }

    public void setPopupList(ArrayList<PopupListItem> arrayList) {
        this.mPopupListItems.clear();
        this.mPopupListItems.addAll(arrayList);
    }

    public void setReusePopup(boolean z) {
        this.mReuseMenuWhenOffsetChanged = z;
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        if (cOUIClickSelectMenu != null) {
            cOUIClickSelectMenu.getPopup().mReuseMenuWhenOffsetChanged = z;
        }
    }

    @Override // androidx.preference.Preference
    public void setSummary(CharSequence charSequence) {
        super.setSummary(charSequence);
        if (charSequence == null && this.mSummary != null) {
            this.mSummary = null;
        } else {
            if (charSequence == null || charSequence.equals(this.mSummary)) {
                return;
            }
            this.mSummary = charSequence.toString();
        }
    }

    public void setUseBackgroundBlur(boolean z) {
        this.mUseBackgroundBlur = z;
        COUIClickSelectMenu cOUIClickSelectMenu = this.mCouiClickSelectMenu;
        if (cOUIClickSelectMenu != null) {
            cOUIClickSelectMenu.getPopup().setUseBackgroundBlur(this.mUseBackgroundBlur, this.mBlurMinAnimLevel);
        }
    }

    public void setValue(String str) {
        if (TextUtils.equals(this.mValue, str) && this.mValueSet) {
            return;
        }
        this.mValue = str;
        this.mValueSet = true;
        if (this.mPopupListItems.size() > 0 && !TextUtils.isEmpty(str)) {
            for (int i = 0; i < this.mPopupListItems.size(); i++) {
                PopupListItem popupListItem = (PopupListItem) this.mPopupListItems.get(i);
                String title = popupListItem.getTitle();
                CharSequence[] charSequenceArr = this.mEntries;
                if (TextUtils.equals(title, charSequenceArr != null ? charSequenceArr[findIndexOfValue(str)] : str)) {
                    popupListItem.setChecked(true);
                } else {
                    popupListItem.setChecked(false);
                }
            }
        }
        persistString(str);
        notifyChanged();
    }

    public void setValueIndex(int i) {
        CharSequence[] charSequenceArr = this.mEntryValues;
        if (charSequenceArr != null) {
            setValue(charSequenceArr[i].toString());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public String mValue;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.preference.COUIMenuPreference$SavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.mValue = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.mValue);
        }

        public SavedState() {
            super(AbsSavedState.EMPTY_STATE);
        }
    }

    public void setEntries(int i) {
        setEntries(getContext().getResources().getTextArray(i));
    }

    public void setEntryValues(int i) {
        setEntryValues(getContext().getResources().getTextArray(i));
    }

    public COUIMenuPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUIMenuPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiMenuPreferenceStyle);
    }

    public COUIMenuPreference(Context context) {
        this(context, null);
    }
}
