package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.theme.R$styleable;
import com.android.systemui.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class TopIntroPreference extends Preference {
    public static final Companion Companion = new Companion();
    private View.OnClickListener hyperlinkListener;
    public boolean isCollapsable;
    private View.OnClickListener learnMoreListener;
    private CharSequence learnMoreText;
    public int minLines;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public TopIntroPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.minLines = 2;
        setLayoutResource(R.layout.settingslib_expressive_top_intro);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CollapsableTextView, i, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.isCollapsable = z;
        this.minLines = RangesKt___RangesKt.coerceIn(typedArrayObtainStyledAttributes.getInt(1, z ? 2 : 50), 1, 50);
        typedArrayObtainStyledAttributes.recycle();
        setSelectable(false);
        setPersistent(false);
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedAbove(false);
        preferenceViewHolder.setDividerAllowedBelow(false);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.collapsable_text_view);
        CollapsableTextView collapsableTextView = viewFindViewById instanceof CollapsableTextView ? (CollapsableTextView) viewFindViewById : null;
        if (collapsableTextView != null) {
            collapsableTextView.setCollapsable(this.isCollapsable);
            collapsableTextView.setMinLines(this.minLines);
            CharSequence title = getTitle();
            collapsableTextView.setVisibility((title == null || title.length() == 0) ? 8 : 0);
            CharSequence title2 = getTitle();
            if (title2 != null) {
                collapsableTextView.setText(title2.toString());
            }
            collapsableTextView.setHyperlinkListener(this.hyperlinkListener);
            collapsableTextView.setLearnMoreText(this.learnMoreText);
            collapsableTextView.setLearnMoreAction(this.learnMoreListener);
        }
    }

    public final void setCollapsable(boolean z) {
        this.isCollapsable = z;
        this.minLines = z ? 2 : 50;
        notifyChanged();
    }

    public final void setHyperlinkListener(View.OnClickListener onClickListener) {
        if (Intrinsics.areEqual(this.hyperlinkListener, onClickListener)) {
            return;
        }
        this.hyperlinkListener = onClickListener;
        notifyChanged();
    }

    public final void setLearnMoreAction(View.OnClickListener onClickListener) {
        if (Intrinsics.areEqual(this.learnMoreListener, onClickListener)) {
            return;
        }
        this.learnMoreListener = onClickListener;
        notifyChanged();
    }

    public final void setLearnMoreText(CharSequence charSequence) {
        if (TextUtils.equals(this.learnMoreText, charSequence)) {
            return;
        }
        this.learnMoreText = charSequence;
        notifyChanged();
    }

    public final void setMinLines(int i) {
        this.minLines = RangesKt___RangesKt.coerceIn(i, 1, 50);
        notifyChanged();
    }

    public TopIntroPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public TopIntroPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ TopIntroPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public TopIntroPreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
