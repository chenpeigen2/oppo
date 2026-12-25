package com.android.settingslib.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class SettingsSpinnerPreference extends Preference implements Preference.OnPreferenceClickListener {
    public SettingsSpinnerAdapter mAdapter;
    public CharSequence mContentDescription;
    public AdapterView.OnItemSelectedListener mListener;
    public int mOffset;
    public final AnonymousClass2 mOnSelectedListener;
    public int mPosition;
    public boolean mShouldPerformClick;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.widget.SettingsSpinnerPreference$1, reason: invalid class name */
    public final class AnonymousClass1 extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEvent(View view, int i) {
            if (i == 4) {
                return;
            }
            super.sendAccessibilityEvent(view, i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.settingslib.widget.SettingsSpinnerPreference$2] */
    public SettingsSpinnerPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOnSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: com.android.settingslib.widget.SettingsSpinnerPreference.2
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
                SettingsSpinnerPreference settingsSpinnerPreference = SettingsSpinnerPreference.this;
                if (settingsSpinnerPreference.mPosition == i) {
                    return;
                }
                settingsSpinnerPreference.mPosition = i;
                settingsSpinnerPreference.mAdapter.setSelectedPosition(i);
                AdapterView.OnItemSelectedListener onItemSelectedListener = SettingsSpinnerPreference.this.mListener;
                if (onItemSelectedListener != null) {
                    onItemSelectedListener.onItemSelected(adapterView, view, i, j);
                }
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public final void onNothingSelected(AdapterView adapterView) {
                AdapterView.OnItemSelectedListener onItemSelectedListener = SettingsSpinnerPreference.this.mListener;
                if (onItemSelectedListener != null) {
                    onItemSelectedListener.onNothingSelected(adapterView);
                }
            }
        };
        initAttributes(context, attributeSet, 0);
        setOnPreferenceClickListener(this);
    }

    public Object getSelectedItem() {
        SettingsSpinnerAdapter settingsSpinnerAdapter = this.mAdapter;
        if (settingsSpinnerAdapter == null) {
            return null;
        }
        return settingsSpinnerAdapter.getItem(this.mPosition);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initAttributes(android.content.Context r6, android.util.AttributeSet r7, int r8) {
        /*
            r5 = this;
            int[] r0 = com.android.settingslib.widget.spinner.R$styleable.SettingsSpinnerPreference
            r1 = 0
            android.content.res.TypedArray r7 = r6.obtainStyledAttributes(r7, r0, r8, r1)
            int r8 = r7.getInteger(r1, r1)
            r0 = 5
            r1 = 4
            r2 = 2
            if (r8 == r2) goto L22
            r3 = 3
            r4 = 2131559601(0x7f0d04b1, float:1.874455E38)
            if (r8 == r3) goto L25
            if (r8 == r1) goto L25
            if (r8 == r0) goto L1e
            r4 = 2131559609(0x7f0d04b9, float:1.8744567E38)
            goto L25
        L1e:
            r4 = 2131559600(0x7f0d04b0, float:1.8744549E38)
            goto L25
        L22:
            r4 = 2131559599(0x7f0d04af, float:1.8744547E38)
        L25:
            r5.setLayoutResource(r4)
            r3 = 1
            if (r8 == r3) goto L39
            if (r8 == r2) goto L35
            if (r8 == r1) goto L39
            if (r8 == r0) goto L35
            r8 = 2131172603(0x7f071cfb, float:1.7959625E38)
            goto L3c
        L35:
            r8 = 2131172601(0x7f071cf9, float:1.7959621E38)
            goto L3c
        L39:
            r8 = 2131172602(0x7f071cfa, float:1.7959623E38)
        L3c:
            android.content.res.Resources r6 = r6.getResources()
            int r6 = r6.getDimensionPixelSize(r8)
            r5.mOffset = r6
            r7.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.widget.SettingsSpinnerPreference.initAttributes(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        Spinner spinner = (Spinner) preferenceViewHolder.findViewById(R.id.spinner);
        if (spinner == null) {
            return;
        }
        SettingsSpinnerAdapter settingsSpinnerAdapter = this.mAdapter;
        if (settingsSpinnerAdapter != null) {
            settingsSpinnerAdapter.setSelectedPosition(this.mPosition);
        }
        spinner.setAdapter((SpinnerAdapter) this.mAdapter);
        spinner.setSelection(this.mPosition);
        spinner.setOnItemSelectedListener(this.mOnSelectedListener);
        spinner.setLongClickable(false);
        spinner.setDropDownVerticalOffset(this.mOffset);
        spinner.setAccessibilityDelegate(new AnonymousClass1());
        if (this.mShouldPerformClick) {
            this.mShouldPerformClick = false;
            spinner.performClick();
        }
        if (TextUtils.isEmpty(this.mContentDescription)) {
            return;
        }
        spinner.setContentDescription(this.mContentDescription);
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final void onPreferenceClick(Preference preference) {
        this.mShouldPerformClick = true;
        notifyChanged();
    }

    public <T extends SettingsSpinnerAdapter> void setAdapter(T t) {
        this.mAdapter = t;
        notifyChanged();
    }

    public void setContentDescription(CharSequence charSequence) {
        this.mContentDescription = charSequence;
        notifyChanged();
    }

    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.mListener = onItemSelectedListener;
    }

    public void setSelection(int i) {
        if (this.mPosition == i) {
            return;
        }
        this.mPosition = i;
        notifyChanged();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.settingslib.widget.SettingsSpinnerPreference$2] */
    public SettingsSpinnerPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOnSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: com.android.settingslib.widget.SettingsSpinnerPreference.2
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public final void onItemSelected(AdapterView adapterView, View view, int i2, long j) {
                SettingsSpinnerPreference settingsSpinnerPreference = SettingsSpinnerPreference.this;
                if (settingsSpinnerPreference.mPosition == i2) {
                    return;
                }
                settingsSpinnerPreference.mPosition = i2;
                settingsSpinnerPreference.mAdapter.setSelectedPosition(i2);
                AdapterView.OnItemSelectedListener onItemSelectedListener = SettingsSpinnerPreference.this.mListener;
                if (onItemSelectedListener != null) {
                    onItemSelectedListener.onItemSelected(adapterView, view, i2, j);
                }
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public final void onNothingSelected(AdapterView adapterView) {
                AdapterView.OnItemSelectedListener onItemSelectedListener = SettingsSpinnerPreference.this.mListener;
                if (onItemSelectedListener != null) {
                    onItemSelectedListener.onNothingSelected(adapterView);
                }
            }
        };
        initAttributes(context, attributeSet, i);
        setOnPreferenceClickListener(this);
    }

    public SettingsSpinnerPreference(Context context) {
        this(context, null);
        initAttributes(context, null, 0);
    }
}
