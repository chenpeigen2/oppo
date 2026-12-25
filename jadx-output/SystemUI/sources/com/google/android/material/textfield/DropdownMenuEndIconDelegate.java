package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.R;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DropdownMenuEndIconDelegate extends EndIconDelegate {
    public AccessibilityManager accessibilityManager;
    public int animationFadeInDuration;
    public TimeInterpolator animationFadeInterpolator;
    public int animationFadeOutDuration;
    public AutoCompleteTextView autoCompleteTextView;
    public long dropdownPopupActivatedAt;
    public boolean dropdownPopupDirty;
    public boolean editTextHasFocus;
    public ValueAnimator fadeInAnim;
    public ValueAnimator fadeOutAnim;
    public boolean isEndIconChecked;
    public DropdownMenuEndIconDelegate$$ExternalSyntheticLambda4 onEditTextFocusChangeListener;
    public DropdownMenuEndIconDelegate$$ExternalSyntheticLambda3 onIconClickListener;
    public DropdownMenuEndIconDelegate$$ExternalSyntheticLambda5 touchExplorationStateChangeListener;

    /* renamed from: $r8$lambda$-y8fy3mWjKkDKEPGKU3W34ch_Uw, reason: not valid java name */
    public static /* synthetic */ void m8956$r8$lambda$y8fy3mWjKkDKEPGKU3W34ch_Uw(DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate) {
        boolean zIsPopupShowing = dropdownMenuEndIconDelegate.autoCompleteTextView.isPopupShowing();
        dropdownMenuEndIconDelegate.setEndIconChecked(zIsPopupShowing);
        dropdownMenuEndIconDelegate.dropdownPopupDirty = zIsPopupShowing;
    }

    public static /* synthetic */ void $r8$lambda$nNUP5cjMWoIMzjM1rxTH_Aso8Io(DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate, boolean z) {
        dropdownMenuEndIconDelegate.editTextHasFocus = z;
        dropdownMenuEndIconDelegate.refreshIconState();
        if (z) {
            return;
        }
        dropdownMenuEndIconDelegate.setEndIconChecked(false);
        dropdownMenuEndIconDelegate.dropdownPopupDirty = false;
    }

    /* renamed from: $r8$lambda$scsW-sP1aqfljH19IzwcrEYD_Bo, reason: not valid java name */
    public static void m8957$r8$lambda$scsWsP1aqfljH19IzwcrEYD_Bo(DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate) {
        dropdownMenuEndIconDelegate.dropdownPopupDirty = true;
        dropdownMenuEndIconDelegate.dropdownPopupActivatedAt = SystemClock.uptimeMillis();
        dropdownMenuEndIconDelegate.setEndIconChecked(false);
    }

    private void setEndIconChecked(boolean z) {
        if (this.isEndIconChecked != z) {
            this.isEndIconChecked = z;
            this.fadeInAnim.cancel();
            this.fadeOutAnim.start();
        }
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final void afterEditTextChanged() {
        if (this.accessibilityManager.isTouchExplorationEnabled() && this.autoCompleteTextView.getInputType() != 0 && !this.endIconView.hasFocus()) {
            this.autoCompleteTextView.dismissDropDown();
        }
        AutoCompleteTextView autoCompleteTextView = this.autoCompleteTextView;
        DropdownMenuEndIconDelegate$$ExternalSyntheticLambda6 dropdownMenuEndIconDelegate$$ExternalSyntheticLambda6 = new DropdownMenuEndIconDelegate$$ExternalSyntheticLambda6();
        dropdownMenuEndIconDelegate$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        autoCompleteTextView.post(dropdownMenuEndIconDelegate$$ExternalSyntheticLambda6);
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public int getIconContentDescriptionResId() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public int getIconDrawableResId() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public View.OnFocusChangeListener getOnEditTextFocusChangeListener() {
        return this.onEditTextFocusChangeListener;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public View.OnClickListener getOnIconClickListener() {
        return this.onIconClickListener;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public AccessibilityManager.TouchExplorationStateChangeListener getTouchExplorationStateChangeListener() {
        return this.touchExplorationStateChangeListener;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final boolean isBoxBackgroundModeSupported(int i) {
        return i != 0;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final boolean isIconChecked() {
        return this.isEndIconChecked;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final void onEditTextAttached(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            a$$ExternalSyntheticBUOutline0.m("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            return;
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.autoCompleteTextView = autoCompleteTextView;
        DropdownMenuEndIconDelegate$$ExternalSyntheticLambda1 dropdownMenuEndIconDelegate$$ExternalSyntheticLambda1 = new DropdownMenuEndIconDelegate$$ExternalSyntheticLambda1();
        dropdownMenuEndIconDelegate$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        autoCompleteTextView.setOnTouchListener(dropdownMenuEndIconDelegate$$ExternalSyntheticLambda1);
        AutoCompleteTextView autoCompleteTextView2 = this.autoCompleteTextView;
        DropdownMenuEndIconDelegate$$ExternalSyntheticLambda2 dropdownMenuEndIconDelegate$$ExternalSyntheticLambda2 = new DropdownMenuEndIconDelegate$$ExternalSyntheticLambda2();
        dropdownMenuEndIconDelegate$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        autoCompleteTextView2.setOnDismissListener(dropdownMenuEndIconDelegate$$ExternalSyntheticLambda2);
        this.autoCompleteTextView.setThreshold(0);
        TextInputLayout textInputLayout = this.textInputLayout;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.accessibilityManager.isTouchExplorationEnabled()) {
            this.endIconView.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (this.autoCompleteTextView.getInputType() == 0) {
            accessibilityNodeInfoCompat.setClassName(Spinner.class.getName());
        }
        if (accessibilityNodeInfoCompat.mInfo.isShowingHintText()) {
            accessibilityNodeInfoCompat.setHintText(null);
        }
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (this.accessibilityManager.isEnabled() && this.autoCompleteTextView.getInputType() == 0) {
            boolean z = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.isEndIconChecked && !this.autoCompleteTextView.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z) {
                showHideDropdown();
                this.dropdownPopupDirty = true;
                this.dropdownPopupActivatedAt = SystemClock.uptimeMillis();
            }
        }
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final void setUp() {
        int i = this.animationFadeInDuration;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.animationFadeInterpolator);
        valueAnimatorOfFloat.setDuration(i);
        DropdownMenuEndIconDelegate$$ExternalSyntheticLambda0 dropdownMenuEndIconDelegate$$ExternalSyntheticLambda0 = new DropdownMenuEndIconDelegate$$ExternalSyntheticLambda0();
        dropdownMenuEndIconDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(dropdownMenuEndIconDelegate$$ExternalSyntheticLambda0);
        this.fadeInAnim = valueAnimatorOfFloat;
        int i2 = this.animationFadeOutDuration;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(this.animationFadeInterpolator);
        valueAnimatorOfFloat2.setDuration(i2);
        DropdownMenuEndIconDelegate$$ExternalSyntheticLambda0 dropdownMenuEndIconDelegate$$ExternalSyntheticLambda02 = new DropdownMenuEndIconDelegate$$ExternalSyntheticLambda0();
        dropdownMenuEndIconDelegate$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(dropdownMenuEndIconDelegate$$ExternalSyntheticLambda02);
        this.fadeOutAnim = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                DropdownMenuEndIconDelegate.this.refreshIconState();
                DropdownMenuEndIconDelegate.this.fadeInAnim.start();
            }
        });
        this.accessibilityManager = (AccessibilityManager) this.context.getSystemService("accessibility");
    }

    public final void showHideDropdown() {
        if (this.autoCompleteTextView == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.dropdownPopupActivatedAt;
        if (jUptimeMillis < 0 || jUptimeMillis > 300) {
            this.dropdownPopupDirty = false;
        }
        if (this.dropdownPopupDirty) {
            this.dropdownPopupDirty = false;
            return;
        }
        setEndIconChecked(!this.isEndIconChecked);
        boolean z = this.isEndIconChecked;
        AutoCompleteTextView autoCompleteTextView = this.autoCompleteTextView;
        if (!z) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            this.autoCompleteTextView.showDropDown();
        }
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public final void tearDown() {
        AutoCompleteTextView autoCompleteTextView = this.autoCompleteTextView;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.autoCompleteTextView.setOnDismissListener(null);
        }
    }
}
