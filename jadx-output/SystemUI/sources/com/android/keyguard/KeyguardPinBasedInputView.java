package com.android.keyguard;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.internal.widget.LockscreenCredential;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.bouncer.shared.constants.PinBouncerConstants;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KeyguardPinBasedInputView extends KeyguardAbsKeyInputView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final NumPadKey[] mButtons;
    public NumPadButton mDeleteButton;
    public NumPadButton mOkButton;
    public PasswordTextView mPasswordEntry;

    public KeyguardPinBasedInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mButtons = new NumPadKey[10];
    }

    private void setNumPadButtonsEnabled(boolean z) {
        NumPadButton numPadButton = this.mOkButton;
        numPadButton.setEnabled(z);
        numPadButton.setClickable(z);
        numPadButton.setFocusable(z);
        NumPadButton numPadButton2 = this.mDeleteButton;
        numPadButton2.setEnabled(z);
        numPadButton2.setClickable(z);
        numPadButton2.setFocusable(z);
        for (NumPadKey numPadKey : this.mButtons) {
            numPadKey.setEnabled(z);
            numPadKey.setClickable(z);
            numPadKey.setFocusable(z);
        }
    }

    public NumPadKey[] getButtons() {
        return this.mButtons;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public LockscreenCredential getEnteredCredential() {
        return LockscreenCredential.createPinOrNone(this.mPasswordEntry.getText());
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public int getPromptReasonStringRes(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return R.string.kg_prompt_reason_restart_pin;
        }
        if (i == 2) {
            return R.string.kg_prompt_reason_timeout_pin;
        }
        if (i == 3) {
            return R.string.kg_prompt_reason_device_admin;
        }
        if (i == 4) {
            return R.string.kg_prompt_after_user_lockdown_pin;
        }
        if (i == 16) {
            return R.string.kg_prompt_after_update_pin;
        }
        switch (i) {
        }
        return R.string.kg_prompt_reason_timeout_pin;
    }

    @Override // com.android.keyguard.KeyguardInputView
    public CharSequence getTitle() {
        return getContext().getString(android.R.string.mediasize_japanese_l);
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        PasswordTextView passwordTextView = (PasswordTextView) findViewById(getPasswordTextViewId());
        this.mPasswordEntry = passwordTextView;
        passwordTextView.setSelected(true);
        NumPadButton numPadButton = (NumPadButton) findViewById(R.id.key_enter);
        this.mOkButton = numPadButton;
        numPadButton.setImageResource(R.drawable.pin_bouncer_confirm);
        NumPadButton numPadButton2 = (NumPadButton) findViewById(R.id.delete_button);
        this.mDeleteButton = numPadButton2;
        numPadButton2.setDrawableForTransparentMode(R.drawable.pin_bouncer_delete_filled);
        this.mDeleteButton.setDefaultDrawable(R.drawable.pin_bouncer_delete_outline);
        this.mDeleteButton.setImageResource(R.drawable.pin_bouncer_delete_outline);
        this.mDeleteButton.setVisibility(0);
        this.mDeleteButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.keyguard.KeyguardPinBasedInputView.1
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK.getId(), KeyguardPinBasedInputView.this.getContext().getResources().getString(R.string.keyguard_accessibility_pin_delete_long_click)));
                accessibilityNodeInfo.setTextEntryKey(true);
            }
        });
        this.mButtons[0] = (NumPadKey) findViewById(R.id.key0);
        this.mButtons[1] = (NumPadKey) findViewById(R.id.key1);
        this.mButtons[2] = (NumPadKey) findViewById(R.id.key2);
        this.mButtons[3] = (NumPadKey) findViewById(R.id.key3);
        this.mButtons[4] = (NumPadKey) findViewById(R.id.key4);
        this.mButtons[5] = (NumPadKey) findViewById(R.id.key5);
        this.mButtons[6] = (NumPadKey) findViewById(R.id.key6);
        this.mButtons[7] = (NumPadKey) findViewById(R.id.key7);
        this.mButtons[8] = (NumPadKey) findViewById(R.id.key8);
        this.mButtons[9] = (NumPadKey) findViewById(R.id.key9);
        this.mPasswordEntry.requestFocus();
        super.onFinishInflate();
        reloadColors();
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 67) {
            this.mDeleteButton.performClick();
            return true;
        }
        if (i >= 7 && i <= 16) {
            int i2 = i - 7;
            if (i2 >= 0 && i2 <= 9) {
                this.mButtons[i2].performClick();
                return true;
            }
        } else {
            if (i < 144 || i > 153) {
                super.onKeyDown(i, keyEvent);
                return false;
            }
            int i3 = i - SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP;
            if (i3 >= 0 && i3 <= 9) {
                this.mButtons[i3].performClick();
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!KeyEvent.isConfirmKey(i)) {
            return super.onKeyUp(i, keyEvent);
        }
        this.mOkButton.performClick();
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        return this.mPasswordEntry.requestFocus(i, rect);
    }

    public void reloadColors() {
        for (NumPadKey numPadKey : this.mButtons) {
            int color = numPadKey.getContext().getColor(PinBouncerConstants.Color.digit);
            int defaultColor = Utils.getColorAttr(android.R.attr.textColorSecondary, numPadKey.getContext()).getDefaultColor();
            numPadKey.mDigitText.setTextColor(color);
            numPadKey.mKlondikeText.setTextColor(defaultColor);
            NumPadAnimator numPadAnimator = numPadKey.mAnimator;
            if (numPadAnimator != null) {
                numPadAnimator.reloadColors(numPadKey.getContext());
            }
        }
        PasswordTextView passwordTextView = this.mPasswordEntry;
        int defaultColor2 = Utils.getColorAttr(android.R.attr.textColorPrimary, passwordTextView.getContext()).getDefaultColor();
        passwordTextView.mDrawColor = defaultColor2;
        passwordTextView.mDrawPaint.setColor(defaultColor2);
        PinShapeInput pinShapeInput = passwordTextView.mPinShapeInput;
        if (pinShapeInput != null) {
            pinShapeInput.setDrawColor(passwordTextView.mDrawColor);
        }
        this.mDeleteButton.reloadColors();
        this.mOkButton.reloadColors();
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public final void resetPasswordText(boolean z, boolean z2) {
        this.mPasswordEntry.reset(z, z2);
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public void setPasswordEntryEnabled(boolean z) {
        this.mPasswordEntry.setEnabled(z);
        setNumPadButtonsEnabled(z);
        if (!z || this.mPasswordEntry.hasFocus()) {
            return;
        }
        this.mPasswordEntry.requestFocus();
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputView
    public void setPasswordEntryInputEnabled(boolean z) {
        this.mPasswordEntry.setEnabled(z);
        setNumPadButtonsEnabled(z);
        if (z) {
            this.mPasswordEntry.requestFocus();
        }
    }

    public KeyguardPinBasedInputView(Context context) {
        this(context, null);
    }
}
