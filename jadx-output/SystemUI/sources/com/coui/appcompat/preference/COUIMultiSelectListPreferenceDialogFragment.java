package com.coui.appcompat.preference;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import androidx.preference.MultiSelectListPreferenceDialogFragmentCompat;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.adapter.ChoiceListAdapter;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.uiutil.AnimLevel;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIMultiSelectListPreferenceDialogFragment extends MultiSelectListPreferenceDialogFragmentCompat {
    public AnonymousClass1 mAdapter;
    public COUIAlertDialogBuilder mBuilder;
    public boolean[] mCheckboxStates;
    public CharSequence mDialogMessage;
    public CharSequence mDialogTitle;
    public CharSequence[] mEntries;
    public CharSequence[] mEntryValues;
    public CharSequence mNegativeButtonText;
    public CharSequence mPositiveButtonText;
    public COUIMultiSelectListPreference mPreference;
    public CharSequence[] mSummaries;
    public boolean mIfFollowHand = true;
    public boolean mBlurBackground = false;
    public AnimLevel mBlurMinAnimLevel = AnimLevel.MID_END;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIMultiSelectListPreferenceDialogFragment$1, reason: invalid class name */
    public final class AnonymousClass1 extends ChoiceListAdapter {
        @Override // com.coui.appcompat.dialog.adapter.ChoiceListAdapter, android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
            View view2 = super.getView(i, view, viewGroup);
            View viewFindViewById = view2.findViewById(R.id.item_divider);
            int count = getCount();
            if (viewFindViewById != null) {
                if (count != 1 && i != count - 1) {
                    viewFindViewById.setVisibility(0);
                    return view2;
                }
                viewFindViewById.setVisibility(8);
            }
            return view2;
        }
    }

    private Set<String> getSelectedValues() {
        HashSet hashSet = new HashSet();
        boolean[] checkBoxStates = this.mAdapter.getCheckBoxStates();
        for (int i = 0; i < checkBoxStates.length; i++) {
            CharSequence[] charSequenceArr = this.mEntryValues;
            if (i >= charSequenceArr.length) {
                break;
            }
            if (checkBoxStates[i]) {
                hashSet.add(charSequenceArr[i].toString());
            }
        }
        return hashSet;
    }

    @Override // androidx.preference.MultiSelectListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && getPreference() == null) {
            this.mDialogTitle = bundle.getString("COUIMultiSelectListPreferenceDialogFragment.title");
            this.mDialogMessage = bundle.getString("COUIMultiSelectListPreferenceDialogFragment.message");
            this.mEntries = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.mEntryValues = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            this.mSummaries = bundle.getCharSequenceArray("COUIMultiSelectListPreferenceDialogFragment.summarys");
            this.mPositiveButtonText = bundle.getString("COUIMultiSelectListPreferenceDialogFragment.positiveButtonText");
            this.mNegativeButtonText = bundle.getString("COUIMultiSelectListPreferenceDialogFragment.negativeButtonTextitle");
            this.mCheckboxStates = bundle.getBooleanArray("COUIMultiSelectListPreferenceDialogFragment.values");
            this.mIfFollowHand = bundle.getBoolean("ListPreferenceDialogFragment.SAVE_STATE_FOLLOWHAND");
            this.mBlurBackground = bundle.getBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND");
            this.mBlurMinAnimLevel = AnimLevel.valueOf(bundle.getInt("ListPreferenceDialogFragment.SAVE_STATE_BLUR_ANIM_LAVEL", AnimLevel.MID_END.getIntValue()));
            COUILog.e("COUIMultiDialogFragment", "OnCreate, mPreference == null");
            return;
        }
        COUIMultiSelectListPreference cOUIMultiSelectListPreference = (COUIMultiSelectListPreference) getPreference();
        this.mPreference = cOUIMultiSelectListPreference;
        if (cOUIMultiSelectListPreference.getEntries() == null || this.mPreference.getEntryValues() == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("MultiSelectListPreference requires an entries array and an entryValues array.");
            return;
        }
        this.mDialogTitle = this.mPreference.getDialogTitle();
        this.mDialogMessage = this.mPreference.getDialogMessage();
        this.mEntries = this.mPreference.getEntries();
        this.mEntryValues = this.mPreference.getEntryValues();
        this.mSummaries = this.mPreference.getSummaries();
        this.mPositiveButtonText = this.mPreference.getPositiveButtonText();
        this.mNegativeButtonText = this.mPreference.getNegativeButtonText();
        Set<String> values = this.mPreference.getValues();
        boolean[] zArr = new boolean[this.mEntries.length];
        int i = 0;
        while (true) {
            CharSequence[] charSequenceArr = this.mEntries;
            if (i >= charSequenceArr.length) {
                this.mCheckboxStates = zArr;
                COUIMultiSelectListPreference cOUIMultiSelectListPreference2 = this.mPreference;
                this.mIfFollowHand = cOUIMultiSelectListPreference2.mIfFollowHand;
                this.mBlurBackground = cOUIMultiSelectListPreference2.mBlurBackground;
                this.mBlurMinAnimLevel = cOUIMultiSelectListPreference2.getBlurMinAnimLevel();
                return;
            }
            zArr[i] = values.contains(charSequenceArr[i].toString());
            i++;
        }
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Point lastTouchPoint;
        View preferenceView;
        this.mAdapter = new AnonymousClass1(getContext(), R.layout.coui_select_dialog_multichoice, this.mEntries, this.mSummaries, this.mCheckboxStates, null, true);
        Context context = getContext();
        Objects.requireNonNull(context);
        COUIAlertDialogBuilder message = new COUIAlertDialogBuilder(context, R.style.COUIAlertDialog_BottomAssignment).setTitle(this.mDialogTitle).setMessage(this.mDialogMessage);
        message.m8896setAdapter((ListAdapter) this.mAdapter, (DialogInterface.OnClickListener) this);
        message.m8902setPositiveButton(this.mPositiveButtonText, (DialogInterface.OnClickListener) this);
        message.m8898setNegativeButton(this.mNegativeButtonText, (DialogInterface.OnClickListener) this);
        message.mBackgroundBlurBuilder.setUseBackgroundBlur(this.mBlurBackground, this.mBlurMinAnimLevel);
        this.mBuilder = message;
        if (!this.mIfFollowHand) {
            return message.create();
        }
        Point point = new Point();
        COUIMultiSelectListPreference cOUIMultiSelectListPreference = this.mPreference;
        if (cOUIMultiSelectListPreference != null) {
            preferenceView = cOUIMultiSelectListPreference.getPreferenceView();
            lastTouchPoint = this.mPreference.getLastTouchPoint();
        } else {
            lastTouchPoint = point;
            preferenceView = null;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.mBuilder;
        return preferenceView == null ? cOUIAlertDialogBuilder.create() : cOUIAlertDialogBuilder.create(preferenceView, lastTouchPoint);
    }

    @Override // androidx.preference.MultiSelectListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat
    public final void onDialogClosed(boolean z) {
        COUIMultiSelectListPreference cOUIMultiSelectListPreference;
        super.onDialogClosed(z);
        if (z) {
            Set<String> selectedValues = getSelectedValues();
            if (getPreference() == null || (cOUIMultiSelectListPreference = (COUIMultiSelectListPreference) getPreference()) == null || !cOUIMultiSelectListPreference.callChangeListener(selectedValues)) {
                return;
            }
            cOUIMultiSelectListPreference.setValues(selectedValues);
        }
    }

    @Override // androidx.preference.MultiSelectListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBooleanArray("COUIMultiSelectListPreferenceDialogFragment.values", this.mAdapter.getCheckBoxStates());
        CharSequence charSequence = this.mDialogTitle;
        if (charSequence != null) {
            bundle.putString("COUIMultiSelectListPreferenceDialogFragment.title", String.valueOf(charSequence));
        }
        CharSequence charSequence2 = this.mDialogMessage;
        if (charSequence2 != null) {
            bundle.putString("COUIMultiSelectListPreferenceDialogFragment.message", String.valueOf(charSequence2));
        }
        bundle.putString("COUIMultiSelectListPreferenceDialogFragment.positiveButtonText", String.valueOf(this.mPositiveButtonText));
        bundle.putString("COUIMultiSelectListPreferenceDialogFragment.negativeButtonTextitle", String.valueOf(this.mNegativeButtonText));
        bundle.putCharSequenceArray("COUIMultiSelectListPreferenceDialogFragment.summarys", this.mSummaries);
        bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_FOLLOWHAND", this.mIfFollowHand);
        bundle.putBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND", this.mBlurBackground);
        bundle.putInt("ListPreferenceDialogFragment.SAVE_STATE_BLUR_ANIM_LAVEL", this.mBlurMinAnimLevel.getIntValue());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (getPreference() == null) {
            dismissInternal(false, false, false);
            return;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.mBuilder;
        if (cOUIAlertDialogBuilder != null) {
            cOUIAlertDialogBuilder.updateViewAfterShown();
        }
    }
}
