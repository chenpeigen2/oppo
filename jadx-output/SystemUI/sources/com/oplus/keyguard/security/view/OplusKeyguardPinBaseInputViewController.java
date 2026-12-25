package com.oplus.keyguard.security.view;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView;
import com.oplus.keyguard.security.widget.NumericKeyboardWidget;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.subdisplay.security.SubNumericKeyboardWidget;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OplusKeyguardPinBaseInputViewController extends OplusKeyguardAbsKeyInputViewController {
    private final FalsingCollector falsingCollector;
    private View keyboardWidget;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final OplusKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1 mKeyboardClickItemListener;
    private final OplusKeyguardPinBaseInputViewController$passwordDialClickItemListener$1 passwordDialClickItemListener;
    private final OplusKeyguardPinBaseInputViewController$superPowerSaveCallback$1 superPowerSaveCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController$onViewAttached$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements View.OnTouchListener {
        public /* synthetic */ OplusKeyguardPinBaseInputViewController this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() != 0) {
                return false;
            }
            this.this$0.falsingCollector.avoidGesture();
            return false;
        }
    }

    public OplusKeyguardPinBaseInputViewController(OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardPinBaseInputView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.falsingCollector = falsingCollector;
        OplusKeyguardPinBaseInputViewController$superPowerSaveCallback$1 oplusKeyguardPinBaseInputViewController$superPowerSaveCallback$1 = new OplusKeyguardPinBaseInputViewController$superPowerSaveCallback$1();
        oplusKeyguardPinBaseInputViewController$superPowerSaveCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.superPowerSaveCallback = oplusKeyguardPinBaseInputViewController$superPowerSaveCallback$1;
        OplusKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1 oplusKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1 = new OplusKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1();
        oplusKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyboardClickItemListener = oplusKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1;
        OplusKeyguardPinBaseInputViewController$passwordDialClickItemListener$1 oplusKeyguardPinBaseInputViewController$passwordDialClickItemListener$1 = new OplusKeyguardPinBaseInputViewController$passwordDialClickItemListener$1();
        oplusKeyguardPinBaseInputViewController$passwordDialClickItemListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.passwordDialClickItemListener = oplusKeyguardPinBaseInputViewController$passwordDialClickItemListener$1;
    }

    public final boolean dispatchPasswordDialTouchEvent(MotionEvent motionEvent) {
        return ((OplusKeyguardPinBaseInputView) this.mView).dispatchPasswordDialTouchEvent(motionEvent);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public LockscreenCredential getEnteredCredential() {
        return LockscreenCredential.createNone();
    }

    public final View getKeyboardWidget() {
        return this.keyboardWidget;
    }

    public void onDeleteClick() {
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 67) {
            this.mKeyboardClickItemListener.onClickRight();
            return true;
        }
        if (i >= 7 && i <= 16) {
            this.mKeyboardClickItemListener.onClickNumber(i - 7);
            return true;
        }
        if (i < 144 || i > 153) {
            return this.mView.onKeyDown(i, keyEvent);
        }
        this.mKeyboardClickItemListener.onClickNumber(i - SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP);
        return true;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewAttached() {
        super.onViewAttached();
        OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView = (OplusKeyguardPinBaseInputView) this.mView;
        View viewFindViewById = oplusKeyguardPinBaseInputView != null ? oplusKeyguardPinBaseInputView.findViewById(oplusKeyguardPinBaseInputView.getKeyboardWidgetId()) : null;
        this.keyboardWidget = viewFindViewById;
        if (viewFindViewById != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            viewFindViewById.setOnTouchListener(anonymousClass1);
        }
        View view = this.keyboardWidget;
        if (view instanceof COUIPasswordDial) {
            ((COUIPasswordDial) view).setOnClickItemListener(this.passwordDialClickItemListener);
        } else if (view instanceof NumericKeyboardWidget) {
            ((NumericKeyboardWidget) view).setOnClickItemListener(this.mKeyboardClickItemListener);
        } else if (view instanceof SubNumericKeyboardWidget) {
            ((SubNumericKeyboardWidget) view).setOnClickItemListener(this.mKeyboardClickItemListener);
        }
        this.keyguardUpdateMonitor.registerCallback(this.superPowerSaveCallback);
        SuperPowerSaveRepositoryImpl.Companion.getClass();
        updatePasswordDialKeyRenderMode(SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel());
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewDetached() {
        this.keyguardUpdateMonitor.removeCallback(this.superPowerSaveCallback);
        super.onViewDetached();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public void resetState$1() {
        OplusKeyguardAbsKeyInputView oplusKeyguardAbsKeyInputView = (OplusKeyguardAbsKeyInputView) this.mView;
        OplusKeyguardAbsKeyInputView.Companion companion = OplusKeyguardAbsKeyInputView.Companion;
        oplusKeyguardAbsKeyInputView.setPasswordEntryEnabled(true, false);
    }

    public final void setKeyboardWidget(View view) {
        this.keyboardWidget = view;
    }

    public final void updatePasswordDialKeyRenderMode(boolean z) {
        View view = this.keyboardWidget;
        COUIPasswordDial cOUIPasswordDial = view instanceof COUIPasswordDial ? (COUIPasswordDial) view : null;
        if (cOUIPasswordDial == null) {
            return;
        }
        cOUIPasswordDial.setKeyRenderMode(z ? 1 : 0);
    }
}
