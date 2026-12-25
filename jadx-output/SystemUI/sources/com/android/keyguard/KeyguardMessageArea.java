package com.android.keyguard;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class KeyguardMessageArea extends TextView implements SecurityMessageDisplay {
    public ViewGroup mContainer;
    public boolean mIsDisabled;
    public boolean mIsVisible;
    public CharSequence mMessage;
    public final int mStyleResId;
    public int mTopMargin;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardMessageArea$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setSelected(false);
        }
    }

    public KeyguardMessageArea(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsDisabled = false;
        setLayerType(2, null);
        if (attributeSet != null) {
            this.mStyleResId = attributeSet.getStyleAttribute();
        } else {
            this.mStyleResId = R.style.Keyguard_TextView;
        }
        onThemeChanged();
        setAccessibilityDelegate(new AnonymousClass1());
    }

    public int getStyleResId() {
        return this.mStyleResId;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mContainer = (ViewGroup) getRootView().findViewById(R.id.keyguard_message_area_container);
    }

    public void onDensityOrFontScaleChanged() throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = ((TextView) this).mContext.obtainStyledAttributes(getStyleResId(), new int[]{android.R.attr.textSize});
        setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void onThemeChanged() {
        update();
    }

    public void setIsVisible(boolean z) {
        if (this.mIsVisible != z) {
            this.mIsVisible = z;
            update();
        }
    }

    public void setMessage(CharSequence charSequence, boolean z) {
        if (TextUtils.isEmpty(charSequence)) {
            this.mMessage = null;
            update();
        } else {
            this.mMessage = charSequence;
            update();
        }
    }

    public /* bridge */ /* synthetic */ void setNextMessageColor(ColorStateList colorStateList) {
        super.setNextMessageColor(colorStateList);
    }

    public void setOplusBouncerMessage(int i, String str, boolean z) {
    }

    public void update() {
        if (this.mIsDisabled) {
            setVisibility(8);
            return;
        }
        CharSequence charSequence = this.mMessage;
        setVisibility((TextUtils.isEmpty(charSequence) || !this.mIsVisible) ? 4 : 0);
        setText(charSequence);
        updateTextColor();
    }

    public abstract void updateTextColor();
}
