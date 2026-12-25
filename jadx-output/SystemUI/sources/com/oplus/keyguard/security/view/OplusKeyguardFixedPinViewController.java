package com.oplus.keyguard.security.view;

import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.text.TextUtils;
import android.view.View;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.widget.NumericKeyboardWidget;
import com.oplus.keyguard.security.widget.PinSimpleLockInputWidget;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.systemui.media.seedling.utils.StatisticsManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusKeyguardFixedPinViewController extends OplusKeyguardPinBaseInputViewController {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    private final ReadWriteProperty entry$delegate;
    private final View.OnKeyListener onKeyListener;
    private final PinSimpleLockInputWidget pinSimpleLockInputWidget;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KeyguardSecurityModel.SecurityMode.values().length];
            try {
                iArr[8] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(OplusKeyguardFixedPinViewController.class, StatisticsManager.UPLOAD_KEY_ENTRY, "getEntry()Ljava/lang/String;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        Companion = new Companion();
    }

    public OplusKeyguardFixedPinViewController(OplusKeyguardFixedPinView oplusKeyguardFixedPinView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardFixedPinView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.pinSimpleLockInputWidget = (PinSimpleLockInputWidget) oplusKeyguardFixedPinView.findViewById(R.id.colorSimpleLock);
        OplusKeyguardFixedPinViewController$onKeyListener$1 oplusKeyguardFixedPinViewController$onKeyListener$1 = new OplusKeyguardFixedPinViewController$onKeyListener$1();
        oplusKeyguardFixedPinViewController$onKeyListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onKeyListener = oplusKeyguardFixedPinViewController$onKeyListener$1;
        this.entry$delegate = new ObservableProperty() { // from class: com.oplus.keyguard.security.view.OplusKeyguardFixedPinViewController$special$$inlined$observable$1
            {
                super("");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty kProperty, Object obj, Object obj2) throws Resources.NotFoundException {
                String str = (String) obj2;
                String str2 = (String) obj;
                OplusKeyguardFixedPinViewController oplusKeyguardFixedPinViewController = this.this$0;
                int maxEntryLength = oplusKeyguardFixedPinViewController.getMaxEntryLength();
                int length = str.length();
                if (length < 0 || length > maxEntryLength) {
                    return;
                }
                if (!TextUtils.isEmpty(str) && str.length() == 1) {
                    oplusKeyguardFixedPinViewController.displayDefaultSecurityMessage(false);
                }
                int length2 = str.length() - str2.length();
                if (length2 == -1) {
                    if (oplusKeyguardFixedPinViewController.getEntryLength() == 0) {
                        View keyboardWidget = oplusKeyguardFixedPinViewController.getKeyboardWidget();
                        if (keyboardWidget instanceof COUIPasswordDial) {
                            ((COUIPasswordDial) keyboardWidget).setRightStyle(null, true);
                        } else if (keyboardWidget instanceof NumericKeyboardWidget) {
                            ((NumericKeyboardWidget) keyboardWidget).setRightStyle(null, true);
                        }
                    }
                    PinSimpleLockInputWidget pinSimpleLockInputWidget = oplusKeyguardFixedPinViewController.getPinSimpleLockInputWidget();
                    if (pinSimpleLockInputWidget != null) {
                        pinSimpleLockInputWidget.setDeleteLast(true);
                        return;
                    }
                    return;
                }
                if (length2 != 1) {
                    return;
                }
                View keyboardWidget2 = oplusKeyguardFixedPinViewController.getKeyboardWidget();
                if (keyboardWidget2 instanceof COUIPasswordDial) {
                    COUIPasswordDial cOUIPasswordDial = (COUIPasswordDial) keyboardWidget2;
                    cOUIPasswordDial.setRightStyle(cOUIPasswordDial.mDeleteStyle, true);
                } else if (keyboardWidget2 instanceof NumericKeyboardWidget) {
                    NumericKeyboardWidget numericKeyboardWidget = (NumericKeyboardWidget) keyboardWidget2;
                    numericKeyboardWidget.setRightStyle(numericKeyboardWidget.mDeleteStyle, true);
                }
                PinSimpleLockInputWidget pinSimpleLockInputWidget2 = oplusKeyguardFixedPinViewController.getPinSimpleLockInputWidget();
                if (pinSimpleLockInputWidget2 != null) {
                    pinSimpleLockInputWidget2.setOneCode(str.length());
                }
            }
        };
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public LockscreenCredential getEnteredCredential() {
        getChecker().setEntry(getEntry());
        return LockscreenCredential.createPinOrNone(getEntry());
    }

    public final String getEntry() {
        return (String) this.entry$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public int getEntryLength() {
        return getEntry().length();
    }

    public int getMaxEntryLength() {
        KeyguardSecurityModel.SecurityMode securityMode = getSecurityMode();
        return (securityMode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[securityMode.ordinal()]) == 1 ? 6 : 4;
    }

    public PinSimpleLockInputWidget getPinSimpleLockInputWidget() {
        return this.pinSimpleLockInputWidget;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public OplusKsSwitchable getSwitchable() {
        return ((OplusKeyguardFixedPinView) this.mView).getSwitchable();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController
    public final void onDeleteClick() {
        String entry = getEntry();
        int maxEntryLength = getMaxEntryLength();
        int length = entry.length();
        if (1 > length || length >= maxEntryLength) {
            return;
        }
        setEntry(entry.substring(0, entry.length() - 1));
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public final void onNumberClick(int i) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        PinSimpleLockInputWidget pinSimpleLockInputWidget = getPinSimpleLockInputWidget();
        if (pinSimpleLockInputWidget == null || !pinSimpleLockInputWidget.isEnabled()) {
            return;
        }
        onUserInput();
        if (getEntry().length() == 0) {
            setUserInputStartTime(System.currentTimeMillis());
            KeyguardPasswordUtils.triggerPasswordChannelOpen();
        }
        setEntry(getEntry() + i);
        KgdLogUtil.i(OplusKeyguardAbsKeyInputViewController.TAG, "entry.length" + getEntry().length());
        if (getEntry().length() == getMaxEntryLength()) {
            sendInputTotalTimeWhenCheckCredential(System.currentTimeMillis());
            verifyPasswordAndUnlock();
            setEntry("");
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewAttached() {
        super.onViewAttached();
        KgdLogUtil.i(OplusKeyguardAbsKeyInputViewController.TAG, "onViewAttached pinSimpleLockInputWidget: " + getPinSimpleLockInputWidget());
        PinSimpleLockInputWidget pinSimpleLockInputWidget = getPinSimpleLockInputWidget();
        if (pinSimpleLockInputWidget != null) {
            pinSimpleLockInputWidget.setOnKeyListener(this.onKeyListener);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public void resetPasswordForBiometricFail(BiometricSourceType biometricSourceType) {
        super.resetPasswordForBiometricFail(biometricSourceType);
        if (biometricSourceType == BiometricSourceType.FACE) {
            setEntry("");
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public final void resetState$1() {
        super.resetState$1();
        setEntry("");
    }

    public final void setEntry(String str) {
        this.entry$delegate.setValue(this, $$delegatedProperties[0], str);
    }
}
