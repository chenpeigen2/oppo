package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class ActionButtonsPreference extends Preference {
    public final List mBtnBackgroundStyle1;
    public final List mBtnBackgroundStyle2;
    public final List mBtnBackgroundStyle3;
    public final List mBtnBackgroundStyle4;
    public final ButtonInfo mButton1Info;
    public final ButtonInfo mButton2Info;
    public final ButtonInfo mButton3Info;
    public final ButtonInfo mButton4Info;
    public View mDivider1;
    public View mDivider2;
    public View mDivider3;
    public final List mVisibleButtonInfos;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ButtonInfo {
        public LinearLayout mActionLayout;
        public Button mButton;
        public CharSequence mContentDescription;
        public Drawable mIcon;
        public View.OnClickListener mListener;
        public CharSequence mText;
        public TextView mTextView;
        public boolean mIsEnabled = true;
        public boolean mIsVisible = true;
        public boolean mIsExpressive = false;

        public final boolean isVisible() {
            return this.mButton.getVisibility() == 0;
        }

        public final void setUpButton() {
            if (this.mIsExpressive) {
                this.mTextView.setText(this.mText);
                Button button = this.mButton;
                if (button instanceof MaterialButton) {
                    ((MaterialButton) button).setIcon(this.mIcon);
                }
                this.mButton.setEnabled(this.mIsEnabled);
                this.mButton.setOnClickListener(this.mListener);
                this.mButton.setFocusable(true);
                this.mButton.setImportantForAccessibility(1);
                this.mTextView.setFocusable(false);
                this.mTextView.setImportantForAccessibility(2);
                this.mActionLayout.setEnabled(this.mIsEnabled);
                this.mActionLayout.setFocusable(false);
                this.mActionLayout.setImportantForAccessibility(2);
                this.mActionLayout.setOnClickListener(this.mListener);
                this.mButton.setContentDescription(TextUtils.isEmpty(this.mContentDescription) ? this.mText : this.mContentDescription);
            } else {
                this.mButton.setText(this.mText);
                this.mButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, this.mIcon, (Drawable) null, (Drawable) null);
                this.mButton.setOnClickListener(this.mListener);
                this.mButton.setEnabled(this.mIsEnabled);
                this.mButton.setContentDescription(TextUtils.isEmpty(this.mContentDescription) ? this.mText : this.mContentDescription);
            }
            if (!this.mIsVisible || (TextUtils.isEmpty(this.mText) && this.mIcon == null)) {
                this.mButton.setVisibility(8);
                if (this.mIsExpressive) {
                    this.mTextView.setVisibility(8);
                    this.mActionLayout.setVisibility(8);
                    return;
                }
                return;
            }
            this.mButton.setVisibility(0);
            if (this.mIsExpressive) {
                this.mTextView.setVisibility(0);
                this.mActionLayout.setVisibility(0);
            }
        }
    }

    public ActionButtonsPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mButton1Info = new ButtonInfo();
        this.mButton2Info = new ButtonInfo();
        this.mButton3Info = new ButtonInfo();
        this.mButton4Info = new ButtonInfo();
        this.mVisibleButtonInfos = new ArrayList(4);
        this.mBtnBackgroundStyle1 = new ArrayList(1);
        this.mBtnBackgroundStyle2 = new ArrayList(2);
        this.mBtnBackgroundStyle3 = new ArrayList(3);
        this.mBtnBackgroundStyle4 = new ArrayList(4);
        init$8();
    }

    public static void setupBackgrounds(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list2;
            if (i >= arrayList.size()) {
                return;
            }
            ((ButtonInfo) ((ArrayList) list).get(i)).mButton.setBackground((Drawable) arrayList.get(i));
            i++;
        }
    }

    public static void setupRtlBackgrounds(List list, List list2) {
        ArrayList arrayList = (ArrayList) list2;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ButtonInfo) ((ArrayList) list).get((arrayList.size() - 1) - size)).mButton.setBackground((Drawable) arrayList.get(size));
        }
    }

    public final void fetchDrawableArray(List list, TypedArray typedArray) {
        for (int i = 0; i < typedArray.length(); i++) {
            list.add(getContext().getDrawable(typedArray.getResourceId(i, 0)));
        }
    }

    public final void init$8() {
        setLayoutResource(SettingsThemeHelper.isExpressiveTheme(getContext()) ? R.layout.settingslib_expressive_action_buttons : R.layout.settingslib_action_buttons);
        setSelectable(false);
        Resources resources = getContext().getResources();
        fetchDrawableArray(this.mBtnBackgroundStyle1, resources.obtainTypedArray(R.array.background_style1));
        fetchDrawableArray(this.mBtnBackgroundStyle2, resources.obtainTypedArray(R.array.background_style2));
        fetchDrawableArray(this.mBtnBackgroundStyle3, resources.obtainTypedArray(R.array.background_style3));
        fetchDrawableArray(this.mBtnBackgroundStyle4, resources.obtainTypedArray(R.array.background_style4));
    }

    @Override // androidx.preference.Preference
    public final void notifyChanged() {
        super.notifyChanged();
        if (this.mVisibleButtonInfos.isEmpty()) {
            return;
        }
        this.mVisibleButtonInfos.clear();
        updateLayout();
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedAbove(false);
        preferenceViewHolder.setDividerAllowedBelow(false);
        this.mButton1Info.mButton = (Button) preferenceViewHolder.findViewById(R.id.button1);
        this.mButton2Info.mButton = (Button) preferenceViewHolder.findViewById(R.id.button2);
        this.mButton3Info.mButton = (Button) preferenceViewHolder.findViewById(R.id.button3);
        this.mButton4Info.mButton = (Button) preferenceViewHolder.findViewById(R.id.button4);
        if (SettingsThemeHelper.isExpressiveTheme(getContext())) {
            ButtonInfo buttonInfo = this.mButton1Info;
            buttonInfo.mIsExpressive = true;
            buttonInfo.mTextView = (TextView) preferenceViewHolder.findViewById(R.id.text1);
            this.mButton1Info.mActionLayout = (LinearLayout) preferenceViewHolder.findViewById(R.id.action1);
            ButtonInfo buttonInfo2 = this.mButton2Info;
            buttonInfo2.mIsExpressive = true;
            buttonInfo2.mTextView = (TextView) preferenceViewHolder.findViewById(R.id.text2);
            this.mButton2Info.mActionLayout = (LinearLayout) preferenceViewHolder.findViewById(R.id.action2);
            ButtonInfo buttonInfo3 = this.mButton3Info;
            buttonInfo3.mIsExpressive = true;
            buttonInfo3.mTextView = (TextView) preferenceViewHolder.findViewById(R.id.text3);
            this.mButton3Info.mActionLayout = (LinearLayout) preferenceViewHolder.findViewById(R.id.action3);
            ButtonInfo buttonInfo4 = this.mButton4Info;
            buttonInfo4.mIsExpressive = true;
            buttonInfo4.mTextView = (TextView) preferenceViewHolder.findViewById(R.id.text4);
            this.mButton4Info.mActionLayout = (LinearLayout) preferenceViewHolder.findViewById(R.id.action4);
        }
        this.mDivider1 = preferenceViewHolder.findViewById(R.id.divider1);
        this.mDivider2 = preferenceViewHolder.findViewById(R.id.divider2);
        this.mDivider3 = preferenceViewHolder.findViewById(R.id.divider3);
        this.mButton1Info.setUpButton();
        this.mButton2Info.setUpButton();
        this.mButton3Info.setUpButton();
        this.mButton4Info.setUpButton();
        if (!this.mVisibleButtonInfos.isEmpty()) {
            this.mVisibleButtonInfos.clear();
        }
        updateLayout();
    }

    public ActionButtonsPreference setButton1Description(int i) {
        String string = getContext().getString(i);
        if (!TextUtils.equals(string, this.mButton1Info.mContentDescription)) {
            this.mButton1Info.mContentDescription = string;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton1Enabled(boolean z) {
        ButtonInfo buttonInfo = this.mButton1Info;
        if (z != buttonInfo.mIsEnabled) {
            buttonInfo.mIsEnabled = z;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton1Icon(int i) {
        if (i == 0) {
            return this;
        }
        try {
            this.mButton1Info.mIcon = getContext().getDrawable(i);
            notifyChanged();
            return this;
        } catch (Resources.NotFoundException unused) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Resource does not exist: ", "ActionButtonPreference");
            return this;
        }
    }

    public ActionButtonsPreference setButton1OnClickListener(View.OnClickListener onClickListener) {
        ButtonInfo buttonInfo = this.mButton1Info;
        if (onClickListener != buttonInfo.mListener) {
            buttonInfo.mListener = onClickListener;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton1Text(int i) {
        String string = getContext().getString(i);
        if (!TextUtils.equals(string, this.mButton1Info.mText)) {
            this.mButton1Info.mText = string;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton1Visible(boolean z) {
        ButtonInfo buttonInfo = this.mButton1Info;
        if (z != buttonInfo.mIsVisible) {
            buttonInfo.mIsVisible = z;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton2Description(int i) {
        String string = getContext().getString(i);
        if (!TextUtils.equals(string, this.mButton2Info.mContentDescription)) {
            this.mButton2Info.mContentDescription = string;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton2Enabled(boolean z) {
        ButtonInfo buttonInfo = this.mButton2Info;
        if (z != buttonInfo.mIsEnabled) {
            buttonInfo.mIsEnabled = z;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton2Icon(int i) {
        if (i == 0) {
            return this;
        }
        try {
            this.mButton2Info.mIcon = getContext().getDrawable(i);
            notifyChanged();
            return this;
        } catch (Resources.NotFoundException unused) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Resource does not exist: ", "ActionButtonPreference");
            return this;
        }
    }

    public ActionButtonsPreference setButton2OnClickListener(View.OnClickListener onClickListener) {
        ButtonInfo buttonInfo = this.mButton2Info;
        if (onClickListener != buttonInfo.mListener) {
            buttonInfo.mListener = onClickListener;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton2Text(int i) {
        String string = getContext().getString(i);
        if (!TextUtils.equals(string, this.mButton2Info.mText)) {
            this.mButton2Info.mText = string;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton2Visible(boolean z) {
        ButtonInfo buttonInfo = this.mButton2Info;
        if (z != buttonInfo.mIsVisible) {
            buttonInfo.mIsVisible = z;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton3Description(int i) {
        String string = getContext().getString(i);
        if (!TextUtils.equals(string, this.mButton3Info.mContentDescription)) {
            this.mButton3Info.mContentDescription = string;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton3Enabled(boolean z) {
        ButtonInfo buttonInfo = this.mButton3Info;
        if (z != buttonInfo.mIsEnabled) {
            buttonInfo.mIsEnabled = z;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton3Icon(int i) {
        if (i == 0) {
            return this;
        }
        try {
            this.mButton3Info.mIcon = getContext().getDrawable(i);
            notifyChanged();
            return this;
        } catch (Resources.NotFoundException unused) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Resource does not exist: ", "ActionButtonPreference");
            return this;
        }
    }

    public ActionButtonsPreference setButton3OnClickListener(View.OnClickListener onClickListener) {
        ButtonInfo buttonInfo = this.mButton3Info;
        if (onClickListener != buttonInfo.mListener) {
            buttonInfo.mListener = onClickListener;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton3Text(int i) {
        String string = getContext().getString(i);
        if (!TextUtils.equals(string, this.mButton3Info.mText)) {
            this.mButton3Info.mText = string;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton3Visible(boolean z) {
        ButtonInfo buttonInfo = this.mButton3Info;
        if (z != buttonInfo.mIsVisible) {
            buttonInfo.mIsVisible = z;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton4Description(int i) {
        String string = getContext().getString(i);
        if (!TextUtils.equals(string, this.mButton4Info.mContentDescription)) {
            this.mButton4Info.mContentDescription = string;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton4Enabled(boolean z) {
        ButtonInfo buttonInfo = this.mButton4Info;
        if (z != buttonInfo.mIsEnabled) {
            buttonInfo.mIsEnabled = z;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton4Icon(int i) {
        if (i == 0) {
            return this;
        }
        try {
            this.mButton4Info.mIcon = getContext().getDrawable(i);
            notifyChanged();
            return this;
        } catch (Resources.NotFoundException unused) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Resource does not exist: ", "ActionButtonPreference");
            return this;
        }
    }

    public ActionButtonsPreference setButton4OnClickListener(View.OnClickListener onClickListener) {
        ButtonInfo buttonInfo = this.mButton4Info;
        if (onClickListener != buttonInfo.mListener) {
            buttonInfo.mListener = onClickListener;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton4Text(int i) {
        String string = getContext().getString(i);
        if (!TextUtils.equals(string, this.mButton4Info.mText)) {
            this.mButton4Info.mText = string;
            notifyChanged();
        }
        return this;
    }

    public ActionButtonsPreference setButton4Visible(boolean z) {
        ButtonInfo buttonInfo = this.mButton4Info;
        if (z != buttonInfo.mIsVisible) {
            buttonInfo.mIsVisible = z;
            notifyChanged();
        }
        return this;
    }

    public final void updateLayout() {
        if (this.mButton1Info.isVisible()) {
            this.mVisibleButtonInfos.add(this.mButton1Info);
        }
        if (this.mButton2Info.isVisible()) {
            this.mVisibleButtonInfos.add(this.mButton2Info);
        }
        if (this.mButton3Info.isVisible()) {
            this.mVisibleButtonInfos.add(this.mButton3Info);
        }
        if (this.mButton4Info.isVisible()) {
            this.mVisibleButtonInfos.add(this.mButton4Info);
        }
        if (SettingsThemeHelper.isExpressiveTheme(getContext())) {
            return;
        }
        boolean z = getContext().getResources().getConfiguration().getLayoutDirection() == 1;
        int size = ((ArrayList) this.mVisibleButtonInfos).size();
        if (size == 1) {
            List list = this.mVisibleButtonInfos;
            List list2 = this.mBtnBackgroundStyle1;
            if (z) {
                setupRtlBackgrounds(list, list2);
            } else {
                setupBackgrounds(list, list2);
            }
        } else if (size == 2) {
            List list3 = this.mVisibleButtonInfos;
            List list4 = this.mBtnBackgroundStyle2;
            if (z) {
                setupRtlBackgrounds(list3, list4);
            } else {
                setupBackgrounds(list3, list4);
            }
        } else if (size == 3) {
            List list5 = this.mVisibleButtonInfos;
            List list6 = this.mBtnBackgroundStyle3;
            if (z) {
                setupRtlBackgrounds(list5, list6);
            } else {
                setupBackgrounds(list5, list6);
            }
        } else if (size != 4) {
            Log.e("ActionButtonPreference", "No visible buttons info, skip background settings.");
        } else {
            List list7 = this.mVisibleButtonInfos;
            List list8 = this.mBtnBackgroundStyle4;
            if (z) {
                setupRtlBackgrounds(list7, list8);
            } else {
                setupBackgrounds(list7, list8);
            }
        }
        if (this.mDivider1 != null && this.mButton1Info.isVisible() && this.mButton2Info.isVisible()) {
            this.mDivider1.setVisibility(0);
        }
        if (this.mDivider2 != null && this.mButton3Info.isVisible() && (this.mButton1Info.isVisible() || this.mButton2Info.isVisible())) {
            this.mDivider2.setVisibility(0);
        }
        if (this.mDivider3 == null || ((ArrayList) this.mVisibleButtonInfos).size() <= 1 || !this.mButton4Info.isVisible()) {
            return;
        }
        this.mDivider3.setVisibility(0);
    }

    public ActionButtonsPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mButton1Info = new ButtonInfo();
        this.mButton2Info = new ButtonInfo();
        this.mButton3Info = new ButtonInfo();
        this.mButton4Info = new ButtonInfo();
        this.mVisibleButtonInfos = new ArrayList(4);
        this.mBtnBackgroundStyle1 = new ArrayList(1);
        this.mBtnBackgroundStyle2 = new ArrayList(2);
        this.mBtnBackgroundStyle3 = new ArrayList(3);
        this.mBtnBackgroundStyle4 = new ArrayList(4);
        init$8();
    }

    public ActionButtonsPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mButton1Info = new ButtonInfo();
        this.mButton2Info = new ButtonInfo();
        this.mButton3Info = new ButtonInfo();
        this.mButton4Info = new ButtonInfo();
        this.mVisibleButtonInfos = new ArrayList(4);
        this.mBtnBackgroundStyle1 = new ArrayList(1);
        this.mBtnBackgroundStyle2 = new ArrayList(2);
        this.mBtnBackgroundStyle3 = new ArrayList(3);
        this.mBtnBackgroundStyle4 = new ArrayList(4);
        init$8();
    }

    public ActionButtonsPreference(Context context) {
        super(context);
        this.mButton1Info = new ButtonInfo();
        this.mButton2Info = new ButtonInfo();
        this.mButton3Info = new ButtonInfo();
        this.mButton4Info = new ButtonInfo();
        this.mVisibleButtonInfos = new ArrayList(4);
        this.mBtnBackgroundStyle1 = new ArrayList(1);
        this.mBtnBackgroundStyle2 = new ArrayList(2);
        this.mBtnBackgroundStyle3 = new ArrayList(3);
        this.mBtnBackgroundStyle4 = new ArrayList(4);
        init$8();
    }
}
