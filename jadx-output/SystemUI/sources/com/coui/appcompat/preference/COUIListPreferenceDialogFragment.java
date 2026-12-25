package com.coui.appcompat.preference;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import androidx.preference.ListPreferenceDialogFragmentCompat;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.adapter.ChoiceListAdapter;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.uiutil.AnimLevel;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIListPreferenceDialogFragment extends ListPreferenceDialogFragmentCompat {
    public COUIAlertDialogBuilder mBuilder;
    public CharSequence mDialogMessage;
    public CharSequence mDialogTitle;
    public CharSequence[] mEntries;
    public CharSequence[] mEntryValues;
    public COUIListPreference mPreference;
    public CharSequence[] mSummaries;
    public int mClickedDialogEntryIndex = -1;
    public boolean mIfFollowHand = true;
    public boolean mBlurBackground = false;
    public AnimLevel mBlurMinAnimLevel = AnimLevel.MID_END;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIListPreferenceDialogFragment$1, reason: invalid class name */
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIListPreferenceDialogFragment$2, reason: invalid class name */
    public final class AnonymousClass2 implements DialogInterface.OnClickListener {
        public /* synthetic */ COUIListPreferenceDialogFragment this$0;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            COUIListPreferenceDialogFragment cOUIListPreferenceDialogFragment = this.this$0;
            cOUIListPreferenceDialogFragment.mClickedDialogEntryIndex = i;
            cOUIListPreferenceDialogFragment.onClick(dialogInterface, -1);
            dialogInterface.dismiss();
        }
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && getPreference() == null) {
            this.mClickedDialogEntryIndex = bundle.getInt("COUIListPreferenceDialogFragment.index", -1);
            this.mDialogTitle = bundle.getString("COUIListPreferenceDialogFragment.title");
            this.mDialogMessage = bundle.getString("COUIListPreferenceDialogFragment.message");
            this.mEntries = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.mEntryValues = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            this.mSummaries = bundle.getCharSequenceArray("COUListPreferenceDialogFragment.summarys");
            this.mIfFollowHand = bundle.getBoolean("ListPreferenceDialogFragment.SAVE_STATE_FOLLOWHAND");
            this.mBlurBackground = bundle.getBoolean("ListPreferenceDialogFragment.SAVE_STATE_BLUR_BACKGROUND");
            this.mBlurMinAnimLevel = AnimLevel.valueOf(bundle.getInt("ListPreferenceDialogFragment.SAVE_STATE_BLUR_ANIM_LAVEL", AnimLevel.MID_END.getIntValue()));
            COUILog.e("COUIListDialogFragment", "OnCreate, mPreference == null");
            return;
        }
        COUIListPreference cOUIListPreference = (COUIListPreference) getPreference();
        this.mPreference = cOUIListPreference;
        if (cOUIListPreference.getEntries() == null || this.mPreference.getEntryValues() == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("ListPreference requires an entries array and an entryValues array.");
            return;
        }
        this.mDialogTitle = this.mPreference.getDialogTitle();
        this.mDialogMessage = this.mPreference.getDialogMessage();
        this.mSummaries = this.mPreference.getSummaries();
        COUIListPreference cOUIListPreference2 = this.mPreference;
        this.mClickedDialogEntryIndex = cOUIListPreference2.findIndexOfValue(cOUIListPreference2.getValue());
        this.mEntries = this.mPreference.getEntries();
        this.mEntryValues = this.mPreference.getEntryValues();
        COUIListPreference cOUIListPreference3 = this.mPreference;
        this.mIfFollowHand = cOUIListPreference3.mIfFollowHand;
        this.mBlurBackground = cOUIListPreference3.mBlurBackground;
        this.mBlurMinAnimLevel = cOUIListPreference3.getBlurMinAnimLevel();
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        boolean[] zArr;
        int i;
        CharSequence[] charSequenceArr = this.mEntries;
        View preferenceView = null;
        if (charSequenceArr == null || (i = this.mClickedDialogEntryIndex) < 0 || i >= charSequenceArr.length) {
            zArr = null;
        } else {
            boolean[] zArr2 = new boolean[charSequenceArr.length];
            zArr2[i] = true;
            zArr = zArr2;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(getContext(), R.layout.coui_select_dialog_singlechoice, this.mEntries, this.mSummaries, zArr, null, false);
        COUIAlertDialogBuilder message = new COUIAlertDialogBuilder(requireContext(), R.style.COUIAlertDialog_BottomAssignment).setTitle(this.mDialogTitle).setMessage(this.mDialogMessage);
        message.m8897setNegativeButton(R.string.dialog_cancel, (DialogInterface.OnClickListener) null);
        message.mBackgroundBlurBuilder.setUseBackgroundBlur(this.mBlurBackground, this.mBlurMinAnimLevel);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        message.m8896setAdapter((ListAdapter) anonymousClass1, (DialogInterface.OnClickListener) anonymousClass2);
        this.mBuilder = message;
        if (!this.mIfFollowHand) {
            return message.create();
        }
        Point point = new Point();
        COUIListPreference cOUIListPreference = this.mPreference;
        if (cOUIListPreference != null) {
            preferenceView = cOUIListPreference.getPreferenceView();
            point = this.mPreference.getLastTouchPoint();
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = this.mBuilder;
        return preferenceView == null ? cOUIAlertDialogBuilder.create() : cOUIAlertDialogBuilder.create(preferenceView, point);
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat
    public final void onDialogClosed(boolean z) {
        int i;
        if (!z || this.mEntries == null || (i = this.mClickedDialogEntryIndex) < 0) {
            return;
        }
        CharSequence[] charSequenceArr = this.mEntryValues;
        if (i < charSequenceArr.length) {
            String string = charSequenceArr[i].toString();
            if (getPreference() != null) {
                COUIListPreference cOUIListPreference = (COUIListPreference) getPreference();
                if (cOUIListPreference.callChangeListener(string)) {
                    cOUIListPreference.setValue(string);
                }
            }
        }
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("COUIListPreferenceDialogFragment.index", this.mClickedDialogEntryIndex);
        CharSequence charSequence = this.mDialogTitle;
        if (charSequence != null) {
            bundle.putString("COUIListPreferenceDialogFragment.title", String.valueOf(charSequence));
        }
        CharSequence charSequence2 = this.mDialogMessage;
        if (charSequence2 != null) {
            bundle.putString("COUIListPreferenceDialogFragment.message", String.valueOf(charSequence2));
        }
        bundle.putCharSequenceArray("COUListPreferenceDialogFragment.summarys", this.mSummaries);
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
