package com.oplus.systemui.keyguard.presentation.controller;

import android.os.OplusKeyEventManager;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.KeyEvent;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.ViewMediatorCallback;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.widget.NumericKeyboardWidget;
import com.oplus.keyguard.security.widget.PinSimpleLockInputWidget;
import com.oplus.systemui.keyguard.OplusExtPromptController;
import com.oplus.systemui.keyguard.presentation.view.PresentationFixedPinView;
import com.oplus.systemui.keyguard.presentation.view.PresentationInputView;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.presentation.wrapper.KeyguardSecurityModelWrapper;
import com.oplus.systemui.media.seedling.utils.StatisticsManager;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class PresentationFixedPinViewController extends PresentationInputViewController {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final ReadWriteProperty entry$delegate;
    private final OplusKeyEventManager.OnKeyEventObserver keyEventCallBack;
    private final PresentationFixedPinViewController$keyboardClickItemListener$1 keyboardClickItemListener;
    private NumericKeyboardWidget keyboardWidget;
    private final PinSimpleLockInputWidget pinSimpleLockInputWidget;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PresentationFixedPinViewController.class, StatisticsManager.UPLOAD_KEY_ENTRY, "getEntry()Ljava/lang/String;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
    }

    public PresentationFixedPinViewController(PresentationFixedPinView presentationFixedPinView, KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode, Lazy lazy, Lazy lazy2, KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, ViewMediatorCallback viewMediatorCallback, KeyguardMessageAreaController.Factory factory, OplusExtPromptController oplusExtPromptController, PresentationLockIconView presentationLockIconView) {
        super(presentationFixedPinView, presentationSecurityMode, lazy, lazy2, keyguardUpdateMonitor, lockPatternUtils, viewMediatorCallback, factory, oplusExtPromptController, presentationLockIconView);
        this.pinSimpleLockInputWidget = (PinSimpleLockInputWidget) presentationFixedPinView.findViewById(R.id.colorSimpleLock);
        PresentationFixedPinViewController$keyboardClickItemListener$1 presentationFixedPinViewController$keyboardClickItemListener$1 = new PresentationFixedPinViewController$keyboardClickItemListener$1();
        presentationFixedPinViewController$keyboardClickItemListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyboardClickItemListener = presentationFixedPinViewController$keyboardClickItemListener$1;
        this.entry$delegate = new ObservableProperty() { // from class: com.oplus.systemui.keyguard.presentation.controller.PresentationFixedPinViewController$special$$inlined$observable$1
            {
                super("");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty kProperty, Object obj, Object obj2) {
                NumericKeyboardWidget keyboardWidget;
                String str = (String) obj2;
                String str2 = (String) obj;
                PresentationFixedPinViewController presentationFixedPinViewController = this.this$0;
                int maxEntryLength = presentationFixedPinViewController.getMaxEntryLength();
                int length = str.length();
                if (length < 0 || length > maxEntryLength) {
                    return;
                }
                if (!TextUtils.isEmpty(str) && str.length() == 1) {
                    presentationFixedPinViewController.displayDefaultSecurityMessage(false);
                }
                int length2 = str.length() - str2.length();
                if (length2 == -1) {
                    if (presentationFixedPinViewController.getEntryLength() == 0 && (keyboardWidget = presentationFixedPinViewController.getKeyboardWidget()) != null) {
                        keyboardWidget.setRightStyle(null);
                    }
                    PinSimpleLockInputWidget pinSimpleLockInputWidget = presentationFixedPinViewController.getPinSimpleLockInputWidget();
                    if (pinSimpleLockInputWidget != null) {
                        pinSimpleLockInputWidget.setDeleteLast(true);
                        return;
                    }
                    return;
                }
                if (length2 != 1) {
                    return;
                }
                NumericKeyboardWidget keyboardWidget2 = presentationFixedPinViewController.getKeyboardWidget();
                if (keyboardWidget2 != null) {
                    keyboardWidget2.setRightStyle(keyboardWidget2.mDeleteStyle);
                }
                PinSimpleLockInputWidget pinSimpleLockInputWidget2 = presentationFixedPinViewController.getPinSimpleLockInputWidget();
                if (pinSimpleLockInputWidget2 != null) {
                    pinSimpleLockInputWidget2.setOneCode(str.length());
                }
            }
        };
        PresentationFixedPinViewController$keyEventCallBack$1 presentationFixedPinViewController$keyEventCallBack$1 = new PresentationFixedPinViewController$keyEventCallBack$1();
        presentationFixedPinViewController$keyEventCallBack$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyEventCallBack = presentationFixedPinViewController$keyEventCallBack$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getEntryLength() {
        return getEntry().length();
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public LockscreenCredential getEnteredCredential() {
        getChecker().setEntry(getEntry());
        return LockscreenCredential.createPinOrNone(getEntry());
    }

    public final String getEntry() {
        return (String) this.entry$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public int getInitialMessageResId() {
        int initialMessageResId = super.getInitialMessageResId();
        return initialMessageResId == 0 ? R.string.keyguard_unlock_with_password : initialMessageResId;
    }

    public final NumericKeyboardWidget getKeyboardWidget() {
        return this.keyboardWidget;
    }

    public abstract int getMaxEntryLength();

    public final PinSimpleLockInputWidget getPinSimpleLockInputWidget() {
        return this.pinSimpleLockInputWidget;
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public OplusKsSwitchable getSwitchable() {
        return ((PresentationFixedPinView) this.mView).getSwitchable();
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onInit() {
        super.onInit();
        KgdLogUtil.i(PresentationInputViewController.TAG, "PresentationFixedPinViewController onInit");
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 67) {
            this.keyboardClickItemListener.onClickRight();
            return true;
        }
        if (i >= 7 && i <= 16) {
            this.keyboardClickItemListener.onClickNumber(i - 7);
            return true;
        }
        if (i < 144 || i > 153) {
            return this.mView.onKeyDown(i, keyEvent);
        }
        this.keyboardClickItemListener.onClickNumber(i - SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP);
        return true;
    }

    public final void onNumberClick(int i) {
        PinSimpleLockInputWidget pinSimpleLockInputWidget = this.pinSimpleLockInputWidget;
        if (pinSimpleLockInputWidget == null || !pinSimpleLockInputWidget.isEnabled()) {
            KgdLogUtil.i(PresentationInputViewController.TAG, "PresentationFixedPinViewController onNumberClick：pinSimpleLockInputWidget.isEnabled=false, skip");
            return;
        }
        setEntry(getEntry() + i);
        if (getEntry().length() == getMaxEntryLength()) {
            verifyPasswordAndUnlock();
            setEntry("");
        }
    }

    @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OnCheckCallback
    public final void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("PresentationFixedPinViewController onPasswordChecked: userId=", i, ", matched=", ", timeoutMs: ", z);
        sbM.append(i2);
        sbM.append(", isValidPassword: ");
        sbM.append(z2);
        KgdLogUtil.i(PresentationInputViewController.TAG, sbM.toString());
        if (z) {
            SynergyUnLockUtils.notifyUnLockScreenStateToOp(getContext(), true);
            ((KeyguardViewMediator.AnonymousClass5) getViewMediatorCallback()).keyguardDone(i);
            startUnlockAnimation();
            return;
        }
        SynergyUnLockUtils.notifyUnLockScreenStateToOp(getContext(), false);
        if (z2) {
            if (i2 > 0) {
                Duration lockoutEndTime = getLockPatternUtils().getLockoutEndTime(i);
                lockoutEndTime.getClass();
                handleAttemptLockout(lockoutEndTime, true);
                KgdLogUtil.i(PresentationInputViewController.TAG, "PresentationFixedPinViewController onPasswordChecked: failCount=" + getLockPatternUtils().getCurrentFailedPasswordAttempts(i) + ", deadline=" + lockoutEndTime);
            } else {
                KeyguardMessageAreaController messageAreaController = getMessageAreaController();
                if (messageAreaController != null) {
                    messageAreaController.setOplusBouncerMessage(2, getFailMessage(R.string.keyguard_security_wrong_tips), false);
                }
            }
        }
        if (i2 == 0) {
            PresentationInputView presentationInputView = (PresentationInputView) this.mView;
            int i3 = PresentationInputView.$r8$clinit;
            presentationInputView.setPasswordEntryEnabled(true, false);
        }
        ((PresentationFixedPinView) this.mView).resetPasswordText(true);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        KgdLogUtil.i(PresentationInputViewController.TAG, "PresentationFixedPinViewController onViewAttached");
        PresentationFixedPinView presentationFixedPinView = (PresentationFixedPinView) this.mView;
        NumericKeyboardWidget numericKeyboardWidget = presentationFixedPinView != null ? (NumericKeyboardWidget) presentationFixedPinView.findViewById(R.id.pinColorNumericKeyboard) : null;
        this.keyboardWidget = numericKeyboardWidget;
        if (numericKeyboardWidget != null) {
            numericKeyboardWidget.setOnClickItemListener(this.keyboardClickItemListener);
        }
        NumericKeyboardWidget numericKeyboardWidget2 = this.keyboardWidget;
        if (numericKeyboardWidget2 != null) {
            numericKeyboardWidget2.setFocusable(false);
        }
        NumericKeyboardWidget numericKeyboardWidget3 = this.keyboardWidget;
        if (numericKeyboardWidget3 != null) {
            numericKeyboardWidget3.setFocusableInTouchMode(false);
        }
        KgdLogUtil.i(PresentationInputViewController.TAG, "PresentationFixedPinViewController registerKeyEventInterceptor");
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(67, 0);
        arrayMap.put(7, 0);
        arrayMap.put(8, 0);
        arrayMap.put(9, 0);
        arrayMap.put(10, 0);
        arrayMap.put(11, 0);
        arrayMap.put(12, 0);
        arrayMap.put(13, 0);
        arrayMap.put(14, 0);
        arrayMap.put(15, 0);
        arrayMap.put(16, 0);
        arrayMap.put(Integer.valueOf(SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP), 0);
        arrayMap.put(145, 0);
        arrayMap.put(146, 0);
        arrayMap.put(147, 0);
        arrayMap.put(148, 0);
        arrayMap.put(149, 0);
        arrayMap.put(150, 0);
        arrayMap.put(151, 0);
        arrayMap.put(152, 0);
        arrayMap.put(Integer.valueOf(ThemeUtilsKt.OPACITY_60), 0);
        OplusKeyEventManager oplusKeyEventManager = OplusKeyEventManager.getInstance();
        PresentationFixedPinView presentationFixedPinView2 = (PresentationFixedPinView) this.mView;
        oplusKeyEventManager.registerKeyEventInterceptor(presentationFixedPinView2 != null ? presentationFixedPinView2.getContext() : null, PresentationInputViewController.TAG, this.keyEventCallBack, arrayMap);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        KgdLogUtil.i(PresentationInputViewController.TAG, "PresentationFixedPinViewController onViewDetached");
        KgdLogUtil.i(PresentationInputViewController.TAG, "PresentationFixedPinViewController unregisterKeyEventInterceptor");
        OplusKeyEventManager oplusKeyEventManager = OplusKeyEventManager.getInstance();
        PresentationFixedPinView presentationFixedPinView = (PresentationFixedPinView) this.mView;
        oplusKeyEventManager.unregisterKeyEventInterceptor(presentationFixedPinView != null ? presentationFixedPinView.getContext() : null, PresentationInputViewController.TAG, this.keyEventCallBack);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public final void resetState$1() {
        PresentationInputView presentationInputView = (PresentationInputView) this.mView;
        int i = PresentationInputView.$r8$clinit;
        presentationInputView.setPasswordEntryEnabled(true, false);
        setEntry("");
    }

    public final void setEntry(String str) {
        this.entry$delegate.setValue(this, $$delegatedProperties[0], str);
    }

    public final void setKeyboardWidget(NumericKeyboardWidget numericKeyboardWidget) {
        this.keyboardWidget = numericKeyboardWidget;
    }
}
