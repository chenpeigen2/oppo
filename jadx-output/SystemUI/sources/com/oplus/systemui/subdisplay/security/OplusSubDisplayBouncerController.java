package com.oplus.systemui.subdisplay.security;

import android.content.Context;
import android.view.View;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardInputViewController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import dagger.Lazy;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayBouncerController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusSubDisplayBouncerController";
    private final BouncerHapticPlayer bouncerHapticPlayer;
    private Map<View, KeyguardInputViewController> children;
    private KeyguardSecurityCallback currentSecurityCallback;
    private KeyguardSecurityModel.SecurityMode currentSecurityMode;
    private final EmergencyButtonController.Factory emergencyButtonControllerFactory;
    private final FalsingCollector falsingCollector;
    private final FeatureFlags featureFlags;
    private final Lazy keyguardSecurityModelLazy;
    private final Lazy keyguardStateControllerLazy;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy keyguardVerifyManagerLazy;
    private final LockPatternUtils lockPatternUtils;
    private final KeyguardMessageAreaController.Factory messageAreaControllerFactory;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final Lazy oplusKeyguardVibratorHelperLazy;
    private final SelectedUserInteractor selectedUserInteractor;
    private final Lazy statusBarKeyguardViewManagerLazy;
    private final Lazy switchUserUtilLazy;
    private final Context windowContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusSubDisplayBouncerController(Context context, LockPatternUtils lockPatternUtils, Lazy lazy, Lazy lazy2, Lazy lazy3, EmergencyButtonController.Factory factory, KeyguardMessageAreaController.Factory factory2, FalsingCollector falsingCollector, KeyguardUpdateMonitor keyguardUpdateMonitor, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardVerifyManagerLazy = lazy;
        this.oplusBiometricAuthControllerLazy = lazy2;
        this.switchUserUtilLazy = lazy3;
        this.emergencyButtonControllerFactory = factory;
        this.messageAreaControllerFactory = factory2;
        this.falsingCollector = falsingCollector;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardStateControllerLazy = lazy4;
        this.keyguardSecurityModelLazy = lazy5;
        this.oplusKeyguardVibratorHelperLazy = lazy6;
        this.statusBarKeyguardViewManagerLazy = lazy7;
        this.featureFlags = featureFlags;
        this.selectedUserInteractor = selectedUserInteractor;
        this.bouncerHapticPlayer = bouncerHapticPlayer;
        Context subDisplayContext = OplusSubDisplayUtils.Companion.getInstance(context).getSubDisplayContext();
        this.windowContext = subDisplayContext != null ? subDisplayContext.createWindowContext(2009, null) : null;
        this.currentSecurityMode = KeyguardSecurityModel.SecurityMode.Invalid;
        this.children = new LinkedHashMap();
    }

    public final void clearView() {
        Iterator<Map.Entry<View, KeyguardInputViewController>> it = this.children.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onPause();
        }
        this.children.clear();
    }

    public final KeyguardSecurityCallback getCurrentSecurityCallback() {
        return this.currentSecurityCallback;
    }

    public final KeyguardSecurityModel.SecurityMode getCurrentSecurityMode() {
        return this.currentSecurityMode;
    }

    public final void setCurrentSecurityCallback(KeyguardSecurityCallback keyguardSecurityCallback) {
        this.currentSecurityCallback = keyguardSecurityCallback;
    }

    public final void setCurrentSecurityMode(KeyguardSecurityModel.SecurityMode securityMode) {
        this.currentSecurityMode = securityMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01bf A[RETURN] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.android.systemui.util.ViewController, com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputViewController, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View setPasswordDiskActive(com.oplus.systemui.subdisplay.SubDisplayUiController r26) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.subdisplay.security.OplusSubDisplayBouncerController.setPasswordDiskActive(com.oplus.systemui.subdisplay.SubDisplayUiController):android.view.View");
    }

    public final void updateSecurityMode(KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback) {
        if (securityMode != this.currentSecurityMode) {
            clearView();
            this.currentSecurityMode = securityMode;
        }
        this.currentSecurityCallback = keyguardSecurityCallback;
    }
}
