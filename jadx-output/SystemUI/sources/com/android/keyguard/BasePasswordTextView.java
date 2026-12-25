package com.android.keyguard;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BasePasswordTextView extends FrameLayout {
    public boolean mIsPinHinting;
    public PinShapeInput mPinShapeInput;
    public boolean mShowPassword;
    public String mText;
    public boolean mUsePinShapes;
    public UserActivityListener mUserActivityListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface UserActivityListener {
        void onUserActivity();
    }

    public BasePasswordTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mText = "";
        this.mShowPassword = true;
        this.mUsePinShapes = false;
    }

    public String getText() {
        return this.mText;
    }

    public CharSequence getTransformedText() {
        return String.valueOf((char) 8226).repeat(this.mText.length());
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public abstract PinShapeInput inflatePinShapeInput(boolean z);

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(TextView.class.getName());
        accessibilityEvent.setPassword(true);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(TextView.class.getName());
        accessibilityNodeInfo.setPassword(true);
        accessibilityNodeInfo.setText(getTransformedText());
        accessibilityNodeInfo.setSelected(false);
        accessibilityNodeInfo.setEditable(false);
        accessibilityNodeInfo.setInputType(16);
    }

    public void onReset(boolean z) {
    }

    public final void reset(boolean z, boolean z2) {
        UserActivityListener userActivityListener;
        CharSequence transformedText = getTransformedText();
        this.mText = "";
        onReset(z);
        if (z && (userActivityListener = this.mUserActivityListener) != null) {
            userActivityListener.onUserActivity();
        }
        PinShapeInput pinShapeInput = this.mPinShapeInput;
        if (pinShapeInput != null) {
            pinShapeInput.reset();
        }
        if (z2) {
            sendAccessibilityEventTypeViewTextChanged(0, transformedText.length(), 0, transformedText);
        }
    }

    public final void sendAccessibilityEventTypeViewTextChanged(int i, int i2, int i3, CharSequence charSequence) {
        if (AccessibilityManager.getInstance(((FrameLayout) this).mContext).isEnabled() && shouldSendAccessibilityEvent()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16);
            accessibilityEventObtain.setFromIndex(i);
            accessibilityEventObtain.setRemovedCount(i2);
            accessibilityEventObtain.setAddedCount(i3);
            accessibilityEventObtain.setBeforeText(charSequence);
            CharSequence transformedText = getTransformedText();
            if (!TextUtils.isEmpty(transformedText)) {
                accessibilityEventObtain.getText().add(transformedText);
            }
            accessibilityEventObtain.setPassword(true);
            sendAccessibilityEventUnchecked(accessibilityEventObtain);
        }
    }

    public void setIsPinHinting(boolean z) {
        PinShapeInput pinShapeInput = this.mPinShapeInput;
        if (pinShapeInput == null || this.mIsPinHinting != z) {
            this.mIsPinHinting = z;
            if (pinShapeInput != null) {
                removeView(pinShapeInput.getView());
                this.mPinShapeInput = null;
            }
            PinShapeInput pinShapeInputInflatePinShapeInput = inflatePinShapeInput(z);
            this.mPinShapeInput = pinShapeInputInflatePinShapeInput;
            addView(pinShapeInputInflatePinShapeInput.getView());
        }
    }

    public void setShowPassword(boolean z) {
        this.mShowPassword = z;
    }

    public void setUsePinShapes(boolean z) {
        this.mUsePinShapes = z;
    }

    public void setUserActivityListener(UserActivityListener userActivityListener) {
        this.mUserActivityListener = userActivityListener;
    }

    public abstract boolean shouldSendAccessibilityEvent();

    public BasePasswordTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BasePasswordTextView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BasePasswordTextView(Context context) {
        this(context, null);
    }
}
