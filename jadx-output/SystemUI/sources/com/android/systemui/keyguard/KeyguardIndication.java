package com.android.systemui.keyguard;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardIndication {
    public Drawable mBackground;
    public boolean mForceAccessibilityLiveRegionAssertive;
    public Drawable mIcon;
    public CharSequence mMessage;
    public Long mMinVisibilityMillis;
    public boolean mNeedResetMinHeight;
    public View.OnClickListener mOnClickListener;
    public ColorStateList mTextColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public Drawable mBackground;
        public boolean mForceAccessibilityLiveRegionAssertive;
        public Drawable mIcon;
        public CharSequence mMessage;
        public Long mMinVisibilityMillis;
        public boolean mNeedResetMinHeight;
        public View.OnClickListener mOnClickListener;
        public ColorStateList mTextColor;

        public final KeyguardIndication build() {
            if (TextUtils.isEmpty(this.mMessage) && this.mIcon == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("message or icon must be set");
                return null;
            }
            ColorStateList colorStateList = this.mTextColor;
            if (colorStateList == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("text color must be set");
                return null;
            }
            KeyguardIndication keyguardIndication = new KeyguardIndication();
            keyguardIndication.mMessage = this.mMessage;
            keyguardIndication.mTextColor = colorStateList;
            keyguardIndication.mIcon = this.mIcon;
            keyguardIndication.mOnClickListener = this.mOnClickListener;
            keyguardIndication.mBackground = this.mBackground;
            keyguardIndication.mMinVisibilityMillis = this.mMinVisibilityMillis;
            keyguardIndication.mForceAccessibilityLiveRegionAssertive = this.mForceAccessibilityLiveRegionAssertive;
            keyguardIndication.mNeedResetMinHeight = this.mNeedResetMinHeight;
            VarHandle.storeStoreFence();
            return keyguardIndication;
        }

        public Builder setBackground(Drawable drawable) {
            this.mBackground = drawable;
            return this;
        }

        public Builder setClickListener(View.OnClickListener onClickListener) {
            this.mOnClickListener = onClickListener;
            return this;
        }

        public Builder setIcon(Drawable drawable) {
            this.mIcon = drawable;
            return this;
        }

        public Builder setMessage(@NonNull CharSequence charSequence) {
            this.mMessage = charSequence;
            return this;
        }

        public Builder setMinVisibilityMillis(Long l) {
            this.mMinVisibilityMillis = l;
            return this;
        }

        public Builder setNeedResetMinHeight(Boolean bool) {
            this.mNeedResetMinHeight = bool.booleanValue();
            return this;
        }

        public Builder setTextColor(@NonNull ColorStateList colorStateList) {
            this.mTextColor = colorStateList;
            return this;
        }
    }

    @Nullable
    public Drawable getBackground() {
        return this.mBackground;
    }

    @Nullable
    public View.OnClickListener getClickListener() {
        return this.mOnClickListener;
    }

    public boolean getForceAssertiveAccessibilityLiveRegion() {
        return this.mForceAccessibilityLiveRegionAssertive;
    }

    @Nullable
    public Drawable getIcon() {
        return this.mIcon;
    }

    @Nullable
    public CharSequence getMessage() {
        return this.mMessage;
    }

    @Nullable
    public Long getMinVisibilityMillis() {
        return this.mMinVisibilityMillis;
    }

    public boolean getNeedResetMinHeight() {
        return this.mNeedResetMinHeight;
    }

    @NonNull
    public ColorStateList getTextColor() {
        return this.mTextColor;
    }

    public final String toString() {
        String strConcat;
        Long l = this.mMinVisibilityMillis;
        if (TextUtils.isEmpty(this.mMessage)) {
            strConcat = "KeyguardIndication{";
        } else {
            strConcat = "KeyguardIndication{mMessage=" + ((Object) this.mMessage);
        }
        if (this.mIcon != null) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strConcat, " mIcon=");
            sbM16m.append(this.mIcon);
            strConcat = sbM16m.toString();
        }
        if (this.mOnClickListener != null) {
            StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(strConcat, " mOnClickListener=");
            sbM16m2.append(this.mOnClickListener);
            strConcat = sbM16m2.toString();
        }
        if (this.mBackground != null) {
            StringBuilder sbM16m3 = Bundler$$ExternalSyntheticOutline0.m16m(strConcat, " mBackground=");
            sbM16m3.append(this.mBackground);
            strConcat = sbM16m3.toString();
        }
        if (l != null) {
            strConcat = strConcat + " mMinVisibilityMillis=" + l;
        }
        if (this.mForceAccessibilityLiveRegionAssertive) {
            strConcat = strConcat.concat("mForceAccessibilityLiveRegionAssertive");
        }
        return strConcat.concat("}");
    }
}
