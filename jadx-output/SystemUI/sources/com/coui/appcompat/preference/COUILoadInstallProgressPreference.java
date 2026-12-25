package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.coui.appcompat.progressbar.COUILoadProgress;
import com.coui.appcompat.statelistutil.COUIStateListUtil;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.support.preference.R$styleable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUILoadInstallProgressPreference extends COUIPreference {
    public final int mDisabledColor;
    public ColorStateList mInstallBackgroundColorStateList;
    public int mInstallProgressTextColor;
    public final AnonymousClass1 mListener;
    public COUIInstallLoadProgress mLoadProgress;
    public int mMax;
    public int mProgress;
    public ColorStateList mProgressBackgroundColorStateList;
    public CharSequence mProgressText;
    public ColorStateList mProgressTextColorStateList;
    public int mProgressTextSize;
    public int mState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUILoadInstallProgressPreference$1, reason: invalid class name */
    public final class AnonymousClass1 implements COUILoadProgress.OnStateChangeListener {
        public /* synthetic */ COUILoadInstallProgressPreference this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnStateChangeListener {
    }

    public COUILoadInstallProgressPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mListener = anonymousClass1;
        this.mProgressText = "";
        int color = getContext().getColor(R.color.coui_color_disabled_neutral);
        this.mDisabledColor = color;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadInstallProgressPreference, i, i2);
        this.mProgressText = typedArrayObtainStyledAttributes.getText(3);
        this.mProgressTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, context.getResources().getDimensionPixelSize(R.dimen.coui_install_download_progress_textsize));
        this.mProgressTextSize = (int) COUIChangeTextUtil.getSuitableFontSize(this.mProgressTextSize, context.getResources().getConfiguration().fontScale, 2);
        int color2 = typedArrayObtainStyledAttributes.getColor(4, 0);
        int color3 = typedArrayObtainStyledAttributes.getColor(0, 0);
        int color4 = typedArrayObtainStyledAttributes.getColor(1, 0);
        this.mInstallProgressTextColor = typedArrayObtainStyledAttributes.getColor(2, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (color2 != 0) {
            this.mProgressTextColorStateList = COUIStateListUtil.createColorStateList(color2, color);
        }
        if (color3 != 0) {
            this.mProgressBackgroundColorStateList = COUIStateListUtil.createColorStateList(color3, color);
        }
        if (color4 != 0) {
            this.mInstallBackgroundColorStateList = COUIStateListUtil.createColorStateList(color4, color);
        }
    }

    private int getInstallProgressTextColor() {
        return this.mInstallProgressTextColor;
    }

    public COUIInstallLoadProgress getLoadProgressView() {
        return this.mLoadProgress;
    }

    public int getMax() {
        COUIInstallLoadProgress cOUIInstallLoadProgress = this.mLoadProgress;
        if (cOUIInstallLoadProgress != null) {
            return cOUIInstallLoadProgress.getMax();
        }
        return 0;
    }

    public int getProgress() {
        COUIInstallLoadProgress cOUIInstallLoadProgress = this.mLoadProgress;
        if (cOUIInstallLoadProgress != null) {
            return cOUIInstallLoadProgress.getProgress();
        }
        return 0;
    }

    public CharSequence getProgressText() {
        return this.mProgressText;
    }

    public int getProgressTextSize() {
        return this.mProgressTextSize;
    }

    public int getState() {
        COUIInstallLoadProgress cOUIInstallLoadProgress = this.mLoadProgress;
        if (cOUIInstallLoadProgress != null) {
            return cOUIInstallLoadProgress.getState();
        }
        return 0;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        COUIInstallLoadProgress cOUIInstallLoadProgress = (COUIInstallLoadProgress) preferenceViewHolder.findViewById(R.id.coui_load_progress);
        this.mLoadProgress = cOUIInstallLoadProgress;
        if (cOUIInstallLoadProgress != null) {
            cOUIInstallLoadProgress.setText(getProgressText().toString());
            this.mLoadProgress.setDefaultTextSize(getProgressTextSize());
            ColorStateList colorStateList = this.mProgressTextColorStateList;
            if (colorStateList != null) {
                this.mLoadProgress.setBtnTextColorStateList(colorStateList);
            }
            ColorStateList colorStateList2 = this.mProgressBackgroundColorStateList;
            if (colorStateList2 != null) {
                this.mLoadProgress.setThemeSecondaryColorStateList(colorStateList2);
            }
            ColorStateList colorStateList3 = this.mInstallBackgroundColorStateList;
            if (colorStateList3 != null) {
                this.mLoadProgress.setThemeColorStateList(colorStateList3);
            }
            if (getInstallProgressTextColor() != 0) {
                this.mLoadProgress.setBtnTextColorBySurpassProgress(getInstallProgressTextColor());
            }
            int i = this.mMax;
            if (i != 0) {
                this.mLoadProgress.setMax(i);
            }
            this.mLoadProgress.setProgress(this.mProgress);
            this.mLoadProgress.setState(this.mState);
            this.mLoadProgress.setOnStateChangeListener(this.mListener);
        }
    }

    public void setBackgroundColor(int i) {
        this.mProgressBackgroundColorStateList = COUIStateListUtil.createColorStateList(i, this.mDisabledColor);
        notifyChanged();
    }

    public void setInstallBackgroundColor(int i) {
        this.mInstallBackgroundColorStateList = COUIStateListUtil.createColorStateList(i, this.mDisabledColor);
        notifyChanged();
    }

    public void setInstallProgressTextColor(int i) {
        if (this.mInstallProgressTextColor != i) {
            this.mInstallProgressTextColor = i;
            notifyChanged();
        }
    }

    public void setMax(int i) {
        if (this.mMax != i) {
            this.mMax = i;
            notifyChanged();
        }
    }

    public void setOnStateChangeListener(OnStateChangeListener onStateChangeListener) {
    }

    public void setProgress(int i) {
        this.mProgress = i;
        COUIInstallLoadProgress cOUIInstallLoadProgress = this.mLoadProgress;
        if (cOUIInstallLoadProgress != null) {
            cOUIInstallLoadProgress.setProgress(i);
        }
    }

    public void setProgressText(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.mProgressText)) {
            return;
        }
        this.mProgressText = charSequence;
        COUIInstallLoadProgress cOUIInstallLoadProgress = this.mLoadProgress;
        if (cOUIInstallLoadProgress != null) {
            cOUIInstallLoadProgress.setText(charSequence.toString());
        }
    }

    public void setProgressTextColor(int i) {
        this.mProgressTextColorStateList = COUIStateListUtil.createColorStateList(i, this.mDisabledColor);
        notifyChanged();
    }

    public void setProgressTextSize(int i) {
        if (this.mProgressTextSize != i) {
            this.mProgressTextSize = i;
            notifyChanged();
        }
    }

    public void setState(int i) {
        this.mState = i;
        COUIInstallLoadProgress cOUIInstallLoadProgress = this.mLoadProgress;
        if (cOUIInstallLoadProgress != null) {
            cOUIInstallLoadProgress.setState(i);
        }
    }

    public COUILoadInstallProgressPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiLoadInstallProgressPreferenceStyle);
    }

    public COUILoadInstallProgressPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Preference_COUI_COUILoadInstallProgressPreference);
    }

    public COUILoadInstallProgressPreference(Context context) {
        this(context, null);
    }
}
