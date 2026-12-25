package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.support.preference.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUILoadingPreferenceCategory extends COUIPreferenceCategory {
    public String mLoadingText;
    public TextView mLoadingTextView;
    public LoadingType mLoadingType;
    public COUICompProgressIndicator mLoadingView;
    public int mWidgetLayoutAfterLoading;
    public final int mWidgetLayoutBeforeLoading;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LoadingType {
        public static final /* synthetic */ LoadingType[] $VALUES;
        public static final LoadingType AFTER_LOADING;
        public static final LoadingType BEFORE_LOADING;
        public static final LoadingType LOADING;

        static {
            LoadingType loadingType = new LoadingType("LOADING", 0);
            LOADING = loadingType;
            LoadingType loadingType2 = new LoadingType("PAUSE", 1);
            LoadingType loadingType3 = new LoadingType("INVISIBLE", 2);
            LoadingType loadingType4 = new LoadingType("AFTER_LOADING", 3);
            AFTER_LOADING = loadingType4;
            LoadingType loadingType5 = new LoadingType("BEFORE_LOADING", 4);
            BEFORE_LOADING = loadingType5;
            $VALUES = new LoadingType[]{loadingType, loadingType2, loadingType3, loadingType4, loadingType5};
        }

        public static LoadingType valueOf(String str) {
            return (LoadingType) Enum.valueOf(LoadingType.class, str);
        }

        public static LoadingType[] values() {
            return (LoadingType[]) $VALUES.clone();
        }
    }

    public COUILoadingPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLoadingType = LoadingType.LOADING;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadingPreferenceCategory, 0, 0);
        this.mWidgetLayoutAfterLoading = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        this.mWidgetLayoutBeforeLoading = resourceId;
        this.mLoadingText = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0) {
            this.mLoadingType = LoadingType.BEFORE_LOADING;
        }
    }

    public LoadingType getLoadingType() {
        return this.mLoadingType;
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceCategory, androidx.preference.PreferenceCategory, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        int iOrdinal = this.mLoadingType.ordinal();
        if (iOrdinal == 0) {
            setWidgetLayoutRes(R.layout.coui_preference_category_widget_layout_loading);
            super.onBindViewHolder(preferenceViewHolder);
            this.mLoadingView = (COUICompProgressIndicator) getWidgetLayout().findViewById(R.id.catagory_loading);
            this.mLoadingTextView = (TextView) getWidgetLayout().findViewById(R.id.text_in_loading);
            this.mLoadingView.setVisibility(0);
            if (this.mLoadingView.getAnimationView() != null) {
                this.mLoadingView.getAnimationView().playAnimation();
            }
            boolean zIsEmpty = TextUtils.isEmpty(this.mLoadingText);
            TextView textView = this.mLoadingTextView;
            if (zIsEmpty) {
                textView.setVisibility(8);
            } else {
                textView.setText(this.mLoadingText);
                this.mLoadingTextView.setVisibility(0);
            }
            if (TextUtils.isEmpty(this.mLoadingText)) {
                getWidgetLayout().setBackground(null);
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            COUICompProgressIndicator cOUICompProgressIndicator = this.mLoadingView;
            if (cOUICompProgressIndicator != null) {
                cOUICompProgressIndicator.setVisibility(0);
                this.mLoadingView.getAnimationView().pauseAnimation();
                return;
            }
            return;
        }
        if (iOrdinal == 2) {
            COUICompProgressIndicator cOUICompProgressIndicator2 = this.mLoadingView;
            if (cOUICompProgressIndicator2 != null) {
                cOUICompProgressIndicator2.setVisibility(8);
                return;
            }
            return;
        }
        if (iOrdinal == 3) {
            setWidgetLayoutRes(this.mWidgetLayoutAfterLoading);
            super.onBindViewHolder(preferenceViewHolder);
        } else {
            if (iOrdinal != 4) {
                return;
            }
            setWidgetLayoutRes(this.mWidgetLayoutBeforeLoading);
            super.onBindViewHolder(preferenceViewHolder);
        }
    }

    public void setLoadingText(String str) {
        if (TextUtils.equals(this.mLoadingText, str)) {
            return;
        }
        this.mLoadingText = str;
        notifyChanged();
    }

    public void setShowAfterView(int i) {
        this.mWidgetLayoutAfterLoading = i;
        this.mLoadingType = LoadingType.AFTER_LOADING;
        notifyChanged();
    }
}
