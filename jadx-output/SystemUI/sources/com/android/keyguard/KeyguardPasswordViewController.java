package com.android.keyguard;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.os.UserManager;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TextKeyListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.EditText;
import android.widget.ImageView;
import com.android.keyguard.domain.interactor.KeyguardKeyboardInteractor;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyguardPasswordViewController extends KeyguardAbsKeyInputViewController {
    public Drawable mDefaultPasswordFieldBackground;
    public Drawable mFocusedPasswordFieldBackground;
    public InputMethodManager mInputMethodManager;
    public KeyguardPasswordViewController$$ExternalSyntheticLambda6 mKeyListener;
    public KeyguardKeyboardInteractor mKeyguardKeyboardInteractor;
    public KeyguardSecurityCallback mKeyguardSecurityCallback;
    public KeyguardViewController mKeyguardViewController;
    public KeyguardPasswordViewController$$ExternalSyntheticLambda5 mOnEditorActionListener;
    public EditText mPasswordEntry;
    public boolean mPaused;
    public KeyguardPasswordViewController$$ExternalSyntheticLambda4 mPostureCallback;
    public DevicePostureController mPostureController;
    public boolean mShowImeAtScreenOn;
    public ImageView mSwitchImeButton;
    public AnonymousClass1 mTextWatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardPasswordViewController$1, reason: invalid class name */
    public final class AnonymousClass1 implements TextWatcher {
        public /* synthetic */ KeyguardPasswordViewController this$0;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                return;
            }
            this.this$0.onUserInput();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.this$0.mKeyguardSecurityCallback.userActivity();
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardPasswordViewController$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public boolean mAutomotiveAndVisibleBackgroundUsers;
        public /* synthetic */ KeyguardPasswordViewController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.mAutomotiveAndVisibleBackgroundUsers) {
                this.this$0.mInputMethodManager.restartInput(view);
            }
            this.this$0.mKeyguardSecurityCallback.userActivity();
        }
    }

    public static /* synthetic */ void $r8$lambda$0yzGhmNax5FDJjTsqjtuu0xEx8Q(KeyguardPasswordViewController keyguardPasswordViewController) {
        keyguardPasswordViewController.mPasswordEntry.clearFocus();
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPasswordFieldFocusBackground(boolean z) {
        EditText editText = this.mPasswordEntry;
        if (z) {
            editText.setBackground(this.mFocusedPasswordFieldBackground);
        } else {
            editText.setBackground(this.mDefaultPasswordFieldBackground);
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public int getInitialMessageResId() {
        return R.string.keyguard_enter_your_password;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onPause() {
        if (this.mPaused) {
            return;
        }
        this.mPaused = true;
        if (this.mPasswordEntry.isVisibleToUser()) {
            KeyguardPasswordView keyguardPasswordView = (KeyguardPasswordView) this.mView;
            KeyguardPasswordViewController$$ExternalSyntheticLambda3 keyguardPasswordViewController$$ExternalSyntheticLambda3 = new KeyguardPasswordViewController$$ExternalSyntheticLambda3();
            keyguardPasswordViewController$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            keyguardPasswordView.setOnFinishImeAnimationRunnable(keyguardPasswordViewController$$ExternalSyntheticLambda3);
        } else {
            super.onPause();
        }
        KeyguardPasswordView keyguardPasswordView2 = (KeyguardPasswordView) this.mView;
        keyguardPasswordView2.getClass();
        KeyguardPasswordView$$ExternalSyntheticLambda0 keyguardPasswordView$$ExternalSyntheticLambda0 = new KeyguardPasswordView$$ExternalSyntheticLambda0(1);
        keyguardPasswordView$$ExternalSyntheticLambda0.f$0 = keyguardPasswordView2;
        VarHandle.storeStoreFence();
        keyguardPasswordView2.post(keyguardPasswordView$$ExternalSyntheticLambda0);
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void onResume(int i) {
        this.mResumed = true;
        this.mPaused = false;
        if ((i != 1 || this.mShowImeAtScreenOn) && ((StatusBarKeyguardViewManager) this.mKeyguardViewController).isBouncerShowing() && ((KeyguardPasswordView) this.mView).isShown()) {
            KeyguardPasswordView keyguardPasswordView = (KeyguardPasswordView) this.mView;
            keyguardPasswordView.getClass();
            KeyguardPasswordView$$ExternalSyntheticLambda0 keyguardPasswordView$$ExternalSyntheticLambda0 = new KeyguardPasswordView$$ExternalSyntheticLambda0(0);
            keyguardPasswordView$$ExternalSyntheticLambda0.f$0 = keyguardPasswordView;
            VarHandle.storeStoreFence();
            keyguardPasswordView.post(keyguardPasswordView$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public final void onStartingToHide() {
        KeyguardPasswordView keyguardPasswordView = (KeyguardPasswordView) this.mView;
        keyguardPasswordView.getClass();
        KeyguardPasswordView$$ExternalSyntheticLambda0 keyguardPasswordView$$ExternalSyntheticLambda0 = new KeyguardPasswordView$$ExternalSyntheticLambda0(1);
        keyguardPasswordView$$ExternalSyntheticLambda0.f$0 = keyguardPasswordView;
        VarHandle.storeStoreFence();
        keyguardPasswordView.post(keyguardPasswordView$$ExternalSyntheticLambda0);
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.onViewAttached();
        EditText editText = this.mPasswordEntry;
        SelectedUserInteractor selectedUserInteractor = this.mSelectedUserInteractor;
        editText.setTextOperationUser(UserHandle.of(selectedUserInteractor.getSelectedUserId()));
        this.mPasswordEntry.setKeyListener(TextKeyListener.getInstance());
        this.mPasswordEntry.setInputType(129);
        KeyguardPasswordView keyguardPasswordView = (KeyguardPasswordView) this.mView;
        DevicePostureController devicePostureController = this.mPostureController;
        keyguardPasswordView.onDevicePostureChanged(devicePostureController.getDevicePosture());
        ((DevicePostureControllerImpl) devicePostureController).addCallback(this.mPostureCallback);
        boolean z = true;
        this.mPasswordEntry.setSelected(true);
        this.mPasswordEntry.setOnEditorActionListener(this.mOnEditorActionListener);
        this.mPasswordEntry.setOnKeyListener(this.mKeyListener);
        this.mPasswordEntry.addTextChangedListener(this.mTextWatcher);
        EditText editText2 = this.mPasswordEntry;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        Context context = getContext();
        anonymousClass2.mAutomotiveAndVisibleBackgroundUsers = context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") && UserManager.isVisibleBackgroundUsersEnabled() && context.getResources().getBoolean(android.R.bool.config_perDisplayFocusEnabled);
        VarHandle.storeStoreFence();
        editText2.setOnClickListener(anonymousClass2);
        ImageView imageView = this.mSwitchImeButton;
        KeyguardPasswordViewController$$ExternalSyntheticLambda0 keyguardPasswordViewController$$ExternalSyntheticLambda0 = new KeyguardPasswordViewController$$ExternalSyntheticLambda0(0);
        keyguardPasswordViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        imageView.setOnClickListener(keyguardPasswordViewController$$ExternalSyntheticLambda0);
        View viewFindViewById = ((KeyguardPasswordView) this.mView).findViewById(R.id.cancel_button);
        if (viewFindViewById != null) {
            KeyguardPasswordViewController$$ExternalSyntheticLambda0 keyguardPasswordViewController$$ExternalSyntheticLambda02 = new KeyguardPasswordViewController$$ExternalSyntheticLambda0(1);
            keyguardPasswordViewController$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            viewFindViewById.setOnClickListener(keyguardPasswordViewController$$ExternalSyntheticLambda02);
        }
        boolean z2 = this.mSwitchImeButton.getVisibility() == 0;
        InputMethodManager inputMethodManager = this.mInputMethodManager;
        Iterator it = inputMethodManager.getEnabledInputMethodListAsUser(UserHandle.of(selectedUserInteractor.getSelectedUserId())).iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                InputMethodInfo inputMethodInfo = (InputMethodInfo) it.next();
                if (i > 1) {
                    break;
                }
                List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true);
                if (!enabledInputMethodSubtypeList.isEmpty()) {
                    Iterator<InputMethodSubtype> it2 = enabledInputMethodSubtypeList.iterator();
                    int i2 = 0;
                    while (it2.hasNext()) {
                        if (it2.next().isAuxiliary()) {
                            i2++;
                        }
                    }
                    if (enabledInputMethodSubtypeList.size() - i2 <= 0) {
                    }
                }
                i++;
            } else if (i <= 1 && inputMethodManager.getEnabledInputMethodSubtypeList(null, false).size() <= 1) {
                z = false;
            }
        }
        if (z2 != z) {
            this.mSwitchImeButton.setVisibility(z ? 0 : 8);
        }
        if (this.mSwitchImeButton.getVisibility() != 0) {
            ViewGroup.LayoutParams layoutParams = this.mPasswordEntry.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(0);
                this.mPasswordEntry.setLayoutParams(layoutParams);
            }
        }
        EditText editText3 = this.mPasswordEntry;
        Flow flowIsAnyKeyboardConnected = this.mKeyguardKeyboardInteractor.isAnyKeyboardConnected();
        KeyguardPasswordViewController$$ExternalSyntheticLambda2 keyguardPasswordViewController$$ExternalSyntheticLambda2 = new KeyguardPasswordViewController$$ExternalSyntheticLambda2();
        keyguardPasswordViewController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(editText3, flowIsAnyKeyboardConnected, keyguardPasswordViewController$$ExternalSyntheticLambda2);
        ViewGroup.LayoutParams layoutParams2 = this.mPasswordEntry.getLayoutParams();
        layoutParams2.height = (int) getResources().getDimension(R.dimen.keyguard_password_field_height);
        layoutParams2.width = (int) getResources().getDimension(R.dimen.keyguard_password_field_width);
    }

    @Override // com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mPasswordEntry.setOnEditorActionListener(null);
        ((DevicePostureControllerImpl) this.mPostureController).removeCallback(this.mPostureCallback);
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController
    public final void resetState$1() {
        this.mPasswordEntry.setTextOperationUser(UserHandle.of(this.mSelectedUserInteractor.getSelectedUserId()));
        this.mMessageAreaController.setMessage(getInitialMessageResId());
        boolean zIsEnabled = this.mPasswordEntry.isEnabled();
        ((KeyguardPasswordView) this.mView).setPasswordEntryEnabled(true);
        ((KeyguardPasswordView) this.mView).setPasswordEntryInputEnabled(true);
        if (this.mResumed && this.mPasswordEntry.isVisibleToUser() && zIsEnabled && ((StatusBarKeyguardViewManager) this.mKeyguardViewController).isBouncerShowing() && ((KeyguardPasswordView) this.mView).isShown()) {
            KeyguardPasswordView keyguardPasswordView = (KeyguardPasswordView) this.mView;
            keyguardPasswordView.getClass();
            KeyguardPasswordView$$ExternalSyntheticLambda0 keyguardPasswordView$$ExternalSyntheticLambda0 = new KeyguardPasswordView$$ExternalSyntheticLambda0(0);
            keyguardPasswordView$$ExternalSyntheticLambda0.f$0 = keyguardPasswordView;
            VarHandle.storeStoreFence();
            keyguardPasswordView.post(keyguardPasswordView$$ExternalSyntheticLambda0);
        }
    }
}
