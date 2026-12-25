package com.oplus.keyguard.security.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TextKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.oplus.keyguard.settings.PassWordShowSettingsObserver;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class EditInputWidget extends LinearLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "EditInputWidget";
    private InputConnection inputConnection;
    private ImageView kgdSecurityNumericOk;
    private final Integer[] numKeyEvents;
    private COUILockScreenPwdInputLayout pwdInputLayout;
    private CheckBox securityEditCheckBox;
    private COUIEditText securityEditText;
    private final Lazy shakeAnimator$delegate;
    private final EditInputWidget$showPasswordSettingsChangedListener$1 showPasswordSettingsChangedListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class NoRevealPasswordTransformationMethod extends PasswordTransformationMethod {
        public static final NoRevealPasswordTransformationMethod INSTANCE = new NoRevealPasswordTransformationMethod();

        @Override // android.text.method.PasswordTransformationMethod, android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.widget.EditInputWidget$onFinishInflate$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ EditInputWidget this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CheckBox checkBox = this.this$0.securityEditCheckBox;
            KgdLogUtil.i(EditInputWidget.TAG, "securityEditCheckBox.isChecked=" + (checkBox != null ? Boolean.valueOf(checkBox.isChecked()) : null));
            this.this$0.updatePasswordTransformationBySetting();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.widget.EditInputWidget$setPasswordEntryEnabled$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC19842 implements Runnable {
        public /* synthetic */ EditInputWidget this$0;

        @Override // java.lang.Runnable
        public final void run() {
            COUIEditText securityEditText;
            if (this.this$0.isShown() && (securityEditText = this.this$0.getSecurityEditText()) != null && securityEditText.isEnabled()) {
                COUIEditText securityEditText2 = this.this$0.getSecurityEditText();
                if (securityEditText2 != null) {
                    securityEditText2.requestFocus();
                }
                COUIEditText securityEditText3 = this.this$0.getSecurityEditText();
                if (securityEditText3 != null) {
                    securityEditText3.findFocus();
                }
            }
        }
    }

    public static ObjectAnimator $r8$lambda$aFJvDxmwuAPeFlJNWEcxT8acF7A(final EditInputWidget editInputWidget) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(editInputWidget.securityEditText, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.keyguard.security.widget.EditInputWidget$initShakeAnimtor$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                COUIEditText securityEditText = this.this$0.getSecurityEditText();
                if (securityEditText != null) {
                    securityEditText.setAlpha(1.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                COUIEditText securityEditText = this.this$0.getSecurityEditText();
                if (securityEditText != null) {
                    securityEditText.setAlpha(1.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setStartDelay(150L);
        return objectAnimatorOfFloat;
    }

    public EditInputWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.numKeyEvents = new Integer[]{7, 8, 9, 10, 11, 12, 13, 14, 15, 16};
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        EditInputWidget$$ExternalSyntheticLambda0 editInputWidget$$ExternalSyntheticLambda0 = new EditInputWidget$$ExternalSyntheticLambda0();
        editInputWidget$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.shakeAnimator$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) editInputWidget$$ExternalSyntheticLambda0);
        EditInputWidget$showPasswordSettingsChangedListener$1 editInputWidget$showPasswordSettingsChangedListener$1 = new EditInputWidget$showPasswordSettingsChangedListener$1();
        editInputWidget$showPasswordSettingsChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.showPasswordSettingsChangedListener = editInputWidget$showPasswordSettingsChangedListener$1;
    }

    private final ObjectAnimator getShakeAnimator() {
        return (ObjectAnimator) this.shakeAnimator$delegate.getValue();
    }

    public final void addTextChangedListener(TextWatcher textWatcher) {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText != null) {
            cOUIEditText.addTextChangedListener(textWatcher);
        }
    }

    public final void appendOrInsert(String str) {
        COUIEditText cOUIEditText = this.securityEditText;
        Integer numValueOf = cOUIEditText != null ? Integer.valueOf(cOUIEditText.getSelectionStart()) : null;
        COUIEditText cOUIEditText2 = this.securityEditText;
        Editable editableText = cOUIEditText2 != null ? cOUIEditText2.getEditableText() : null;
        if (editableText != null && editableText.length() != 0) {
            int length = editableText.length();
            if (numValueOf == null || numValueOf.intValue() != length) {
                if (numValueOf != null) {
                    editableText.insert(numValueOf.intValue(), str);
                    return;
                }
                return;
            }
        }
        COUIEditText cOUIEditText3 = this.securityEditText;
        if (cOUIEditText3 != null) {
            cOUIEditText3.append(str);
        }
    }

    public final CharSequence getEntry() {
        return this.securityEditText.getText();
    }

    public final int getInputFilterLength$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic() {
        return 0;
    }

    public final ImageView getKgdSecurityNumericOk() {
        return this.kgdSecurityNumericOk;
    }

    public final COUILockScreenPwdInputLayout getPwdInputLayout() {
        return this.pwdInputLayout;
    }

    public final CheckBox getSecurityEditCheckBox() {
        return this.securityEditCheckBox;
    }

    public final COUIEditText getSecurityEditText() {
        return this.securityEditText;
    }

    public final void hideSecurityOkButton() {
        ImageView imageView = this.kgdSecurityNumericOk;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        PassWordShowSettingsObserver.Companion companion = PassWordShowSettingsObserver.Companion;
        companion.getInstance().registerForUserSwitch(getContext(), false);
        companion.getInstance().addListener(this.showPasswordSettingsChangedListener);
        updatePasswordTransformationBySetting();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        PassWordShowSettingsObserver.Companion.getInstance().removeListener(this.showPasswordSettingsChangedListener);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        Drawable drawable;
        COUILockScreenPwdInputView inputView;
        COUILockScreenPwdInputView inputView2;
        COUILockScreenPwdInputView inputView3;
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout;
        ViewGroup.LayoutParams layoutParams;
        super.onFinishInflate();
        this.pwdInputLayout = (COUILockScreenPwdInputLayout) findViewById(R.id.pwd_input_layout);
        LockDeadUtil.INSTANCE.getClass();
        if (LockDeadUtil.isLockDeadState && (cOUILockScreenPwdInputLayout = this.pwdInputLayout) != null && (layoutParams = cOUILockScreenPwdInputLayout.getLayoutParams()) != null) {
            layoutParams.width = -1;
        }
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout2 = this.pwdInputLayout;
        final int i = 1;
        if (cOUILockScreenPwdInputLayout2 != null && (inputView3 = cOUILockScreenPwdInputLayout2.getInputView()) != null) {
            inputView3.setPasswordType(1);
        }
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout3 = this.pwdInputLayout;
        if (cOUILockScreenPwdInputLayout3 != null) {
            cOUILockScreenPwdInputLayout3.setCOUIInputType(129);
        }
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout4 = this.pwdInputLayout;
        this.securityEditText = (cOUILockScreenPwdInputLayout4 == null || (inputView2 = cOUILockScreenPwdInputLayout4.getInputView()) == null) ? null : inputView2.getEditText();
        setInputFilterLength$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(16);
        COUIEditText cOUIEditText = this.securityEditText;
        final int i2 = 0;
        if (cOUIEditText != null) {
            cOUIEditText.setKeyListener(TextKeyListener.getInstance());
            COUIEditText cOUIEditText2 = this.securityEditText;
            if (cOUIEditText2 != null) {
                cOUIEditText2.setTextAlignment(5);
            }
            cOUIEditText.setInputType(129);
            cOUIEditText.setTransformationMethod(NoRevealPasswordTransformationMethod.INSTANCE);
            cOUIEditText.setSelected(true);
            cOUIEditText.setShowSoftInputOnFocus(false);
            this.inputConnection = cOUIEditText.onCreateInputConnection(new EditorInfo());
        }
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout5 = this.pwdInputLayout;
        CheckBox checkBox = (cOUILockScreenPwdInputLayout5 == null || (inputView = cOUILockScreenPwdInputLayout5.getInputView()) == null) ? null : (CheckBox) inputView.findViewById(R.id.checkbox_password);
        this.securityEditCheckBox = checkBox;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        COUIEditText cOUIEditText3 = this.securityEditText;
        if (cOUIEditText3 != null) {
            cOUIEditText3.setCustomInsertionActionModeCallback(new ActionMode.Callback() { // from class: com.oplus.keyguard.security.widget.EditInputWidget$disableShowActionMenu$1
                private final void onDestroyActionMode$com$oplus$keyguard$security$widget$EditInputWidget$disableShowActionMenu$1(ActionMode actionMode) {
                }

                private final void onDestroyActionMode$com$oplus$keyguard$security$widget$EditInputWidget$disableShowActionMenu$2(ActionMode actionMode) {
                }

                @Override // android.view.ActionMode.Callback
                public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                    switch (i2) {
                    }
                    return false;
                }

                @Override // android.view.ActionMode.Callback
                public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                    switch (i2) {
                    }
                    return false;
                }

                @Override // android.view.ActionMode.Callback
                public final void onDestroyActionMode(ActionMode actionMode) {
                    int i3 = i2;
                }

                @Override // android.view.ActionMode.Callback
                public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                    switch (i2) {
                    }
                    return false;
                }
            });
        }
        COUIEditText cOUIEditText4 = this.securityEditText;
        if (cOUIEditText4 != null) {
            cOUIEditText4.setCustomSelectionActionModeCallback(new ActionMode.Callback() { // from class: com.oplus.keyguard.security.widget.EditInputWidget$disableShowActionMenu$1
                private final void onDestroyActionMode$com$oplus$keyguard$security$widget$EditInputWidget$disableShowActionMenu$1(ActionMode actionMode) {
                }

                private final void onDestroyActionMode$com$oplus$keyguard$security$widget$EditInputWidget$disableShowActionMenu$2(ActionMode actionMode) {
                }

                @Override // android.view.ActionMode.Callback
                public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                    switch (i) {
                    }
                    return false;
                }

                @Override // android.view.ActionMode.Callback
                public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                    switch (i) {
                    }
                    return false;
                }

                @Override // android.view.ActionMode.Callback
                public final void onDestroyActionMode(ActionMode actionMode) {
                    int i3 = i;
                }

                @Override // android.view.ActionMode.Callback
                public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                    switch (i) {
                    }
                    return false;
                }
            });
        }
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout6 = this.pwdInputLayout;
        ImageView imageView = cOUILockScreenPwdInputLayout6 != null ? (ImageView) cOUILockScreenPwdInputLayout6.findViewById(R.id.iv_intput_next) : null;
        this.kgdSecurityNumericOk = imageView;
        if (imageView != null) {
            imageView.setContentDescription(getContext().getString(R.string.aod_confirm));
        }
        ImageView imageView2 = this.kgdSecurityNumericOk;
        if (imageView2 != null && (drawable = imageView2.getDrawable()) != null) {
            drawable.setAutoMirrored(true);
        }
        CheckBox checkBox2 = this.securityEditCheckBox;
        if (checkBox2 != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            checkBox2.setOnClickListener(anonymousClass2);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText != null) {
            return cOUIEditText.requestFocus(i, rect);
        }
        return false;
    }

    public final void removeTextChangedListener(TextWatcher textWatcher) {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText != null) {
            cOUIEditText.removeTextChangedListener(textWatcher);
        }
    }

    public final void resetPasswordText(boolean z) {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText != null) {
            cOUIEditText.setCouiEditTexttNoEllipsisText("");
        }
        if (z) {
            KgdLogUtil.i(TAG, "startWrongAnimator");
            getShakeAnimator().start();
        }
    }

    public final void sendKeyEvent(int i) {
        KeyEvent keyEvent = new KeyEvent(0, i);
        keyEvent.setFlags(4);
        InputConnection inputConnection = this.inputConnection;
        if (inputConnection != null) {
            inputConnection.sendKeyEvent(keyEvent);
        }
    }

    public final void sendNumKeyEvent(int i) {
        if (i >= 0) {
            Integer[] numArr = this.numKeyEvents;
            if (i < numArr.length) {
                sendKeyEvent(numArr[i].intValue());
            }
        }
    }

    public final void setInputFilterLength$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(int i) {
        COUIEditText cOUIEditText;
        if (i == 0 || (cOUIEditText = this.securityEditText) == null) {
            return;
        }
        cOUIEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
    }

    public final void setKgdSecurityNumericOk(ImageView imageView) {
        this.kgdSecurityNumericOk = imageView;
    }

    public final void setOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText != null) {
            cOUIEditText.setOnEditorActionListener(onEditorActionListener);
        }
    }

    @Override // android.view.View
    public void setOnKeyListener(View.OnKeyListener onKeyListener) {
        COUIEditText cOUIEditText = this.securityEditText;
        if (cOUIEditText != null) {
            cOUIEditText.setOnKeyListener(onKeyListener);
        }
    }

    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
        CheckBox checkBox;
        super.setEnabled(z);
        setEnabled(z);
        setFocusable(z);
        setFocusableInTouchMode(z);
        if (z) {
            RunnableC19842 runnableC19842 = new RunnableC19842();
            runnableC19842.this$0 = this;
            VarHandle.storeStoreFence();
            post(runnableC19842);
        } else {
            COUIEditText cOUIEditText = this.securityEditText;
            if (cOUIEditText != null) {
                cOUIEditText.clearFocus();
            }
        }
        CheckBox checkBox2 = this.securityEditCheckBox;
        if (checkBox2 != null && checkBox2.isShown() && (checkBox = this.securityEditCheckBox) != null) {
            checkBox.setEnabled(z);
        }
        if (z2) {
            getShakeAnimator().cancel();
        }
    }

    public final void setPwdCardWidth(int i) {
        COUILockScreenPwdInputView inputView;
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = this.pwdInputLayout;
        if (cOUILockScreenPwdInputLayout != null && (inputView = cOUILockScreenPwdInputLayout.getInputView()) != null) {
            inputView.setDefaultInputLockScreenPwdWidth(i);
        }
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout2 = this.pwdInputLayout;
        if (cOUILockScreenPwdInputLayout2 != null) {
            cOUILockScreenPwdInputLayout2.getInputView();
        }
    }

    public final void setSecurityEditText(COUIEditText cOUIEditText) {
        this.securityEditText = cOUIEditText;
    }

    public final void showSecurityEditCheckBox() {
        CheckBox checkBox = this.securityEditCheckBox;
        if (checkBox != null) {
            checkBox.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updatePasswordTransformationBySetting() {
        /*
            r7 = this;
            com.oplus.keyguard.settings.PassWordShowSettingsObserver$Companion r0 = com.oplus.keyguard.settings.PassWordShowSettingsObserver.Companion
            com.oplus.keyguard.settings.PassWordShowSettingsObserver r0 = r0.getInstance()
            boolean r0 = r0.showPasswordEnabled
            android.widget.CheckBox r1 = r7.securityEditCheckBox
            r2 = 0
            if (r1 == 0) goto L1f
            boolean r1 = r1.isShown()
            r3 = 1
            if (r1 != r3) goto L1f
            android.widget.CheckBox r1 = r7.securityEditCheckBox
            if (r1 == 0) goto L1f
            boolean r1 = r1.isChecked()
            if (r1 != r3) goto L1f
            goto L20
        L1f:
            r3 = r2
        L20:
            com.coui.appcompat.edittext.COUIEditText r1 = r7.securityEditText
            r4 = 0
            if (r1 == 0) goto L4b
            int r5 = r1.getSelectionEnd()
            if (r3 == 0) goto L2d
            r6 = r4
            goto L36
        L2d:
            if (r0 == 0) goto L34
            android.text.method.PasswordTransformationMethod r6 = android.text.method.PasswordTransformationMethod.getInstance()
            goto L36
        L34:
            com.oplus.keyguard.security.widget.EditInputWidget$NoRevealPasswordTransformationMethod r6 = com.oplus.keyguard.security.widget.EditInputWidget.NoRevealPasswordTransformationMethod.INSTANCE
        L36:
            r1.setTransformationMethod(r6)
            if (r5 < 0) goto L4b
            android.text.Editable r6 = r1.getText()
            if (r6 == 0) goto L45
            int r2 = r6.length()
        L45:
            if (r5 <= r2) goto L48
            r5 = r2
        L48:
            r1.setSelection(r5)
        L4b:
            android.widget.CheckBox r1 = r7.securityEditCheckBox
            if (r1 == 0) goto L58
            boolean r1 = r1.isShown()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L59
        L58:
            r1 = r4
        L59:
            android.widget.CheckBox r7 = r7.securityEditCheckBox
            if (r7 == 0) goto L65
            boolean r7 = r7.isChecked()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r7)
        L65:
            java.lang.String r7 = " revealFully="
            java.lang.String r2 = " checkBoxShown="
            java.lang.String r5 = "updatePasswordTransformationBySetting show_password="
            java.lang.StringBuilder r7 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r5, r7, r2, r0, r3)
            r7.append(r1)
            java.lang.String r0 = " checkBoxChecked="
            r7.append(r0)
            r7.append(r4)
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = "EditInputWidget"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.widget.EditInputWidget.updatePasswordTransformationBySetting():void");
    }
}
