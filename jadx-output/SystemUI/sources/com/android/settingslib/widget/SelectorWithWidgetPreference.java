package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.preference.CheckBoxPreference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.preference.selector.R$styleable;
import com.android.systemui.R;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class SelectorWithWidgetPreference extends CheckBoxPreference {
    static final int DEFAULT_MAX_LINES = 2;
    public View mAppendix;
    public int mAppendixVisibility;
    public ImageView mExtraWidget;
    public View mExtraWidgetContainer;
    public String mExtraWidgetContentDescription;
    public Consumer mExtraWidgetOnBindConsumer;
    public View.OnClickListener mExtraWidgetOnClickListener;
    public int mTitleMaxLines;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnClickListener {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectorWithWidgetPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.expressiveSelectorWithWidgetPreferenceTheme});
        if (typedArrayObtainStyledAttributes.getResourceId(0, 0) == 0) {
            context.getTheme().applyStyle(R.style.ThemeOverlay_ExpressiveSelectorWithWidgetPreference, false);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.mAppendixVisibility = -1;
        init$1$1(context, attributeSet, 0);
    }

    public View getExtraWidget() {
        return this.mExtraWidget;
    }

    public final void init$1$1(Context context, AttributeSet attributeSet, int i) {
        setWidgetLayoutResource(R.layout.settingslib_preference_widget_radiobutton);
        setLayoutResource(R.layout.settingslib_preference_selector_with_widget);
        setIconSpaceReserved(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SelectorWithWidgetPreference, i, 0);
        this.mTitleMaxLines = typedArrayObtainStyledAttributes.getInt(0, 2);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        int i;
        super.onBindViewHolder(preferenceViewHolder);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.summary_container);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(TextUtils.isEmpty(getSummary()) ? 8 : 0);
            View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.appendix);
            this.mAppendix = viewFindViewById2;
            if (viewFindViewById2 != null && (i = this.mAppendixVisibility) != -1) {
                viewFindViewById2.setVisibility(i);
            }
        }
        this.mExtraWidget = (ImageView) preferenceViewHolder.findViewById(R.id.selector_extra_widget);
        this.mExtraWidgetContainer = preferenceViewHolder.findViewById(R.id.selector_extra_widget_container);
        setExtraWidgetOnClickListener(this.mExtraWidgetOnClickListener);
        ImageView imageView = this.mExtraWidget;
        if (imageView != null) {
            String string = this.mExtraWidgetContentDescription;
            if (string == null) {
                string = getContext().getString(R.string.settings_label);
            }
            imageView.setContentDescription(string);
            Consumer consumer = this.mExtraWidgetOnBindConsumer;
            if (consumer != null) {
                consumer.accept(this.mExtraWidget);
            }
        }
        ((TextView) preferenceViewHolder.findViewById(android.R.id.title)).setMaxLines(this.mTitleMaxLines);
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    public final void onClick() {
    }

    public void setAppendixVisibility(int i) {
        View view = this.mAppendix;
        if (view != null) {
            view.setVisibility(i);
        }
        this.mAppendixVisibility = i;
    }

    public void setExtraWidgetContentDescription(String str) {
        if (TextUtils.equals(this.mExtraWidgetContentDescription, str)) {
            return;
        }
        this.mExtraWidgetContentDescription = str;
        notifyChanged();
    }

    public void setExtraWidgetOnBindConsumer(Consumer<ImageView> consumer) {
        if (consumer.equals(this.mExtraWidgetOnBindConsumer)) {
            return;
        }
        this.mExtraWidgetOnBindConsumer = consumer;
    }

    public void setExtraWidgetOnClickListener(View.OnClickListener onClickListener) {
        this.mExtraWidgetOnClickListener = onClickListener;
        ImageView imageView = this.mExtraWidget;
        if (imageView == null || this.mExtraWidgetContainer == null) {
            return;
        }
        imageView.setOnClickListener(onClickListener);
        this.mExtraWidgetContainer.setVisibility(this.mExtraWidgetOnClickListener != null ? 0 : 8);
    }

    public void setOnClickListener(OnClickListener onClickListener) {
    }

    public void setTitleMaxLines(int i) {
        if (i != this.mTitleMaxLines) {
            this.mTitleMaxLines = i;
            notifyChanged();
        }
    }

    public SelectorWithWidgetPreference(Context context) {
        this(context, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectorWithWidgetPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.expressiveSelectorWithWidgetPreferenceTheme});
        if (typedArrayObtainStyledAttributes.getResourceId(0, 0) == 0) {
            context.getTheme().applyStyle(R.style.ThemeOverlay_ExpressiveSelectorWithWidgetPreference, false);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.mAppendixVisibility = -1;
        init$1$1(context, attributeSet, i);
    }
}
