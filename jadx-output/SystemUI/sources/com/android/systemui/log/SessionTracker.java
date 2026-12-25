package com.android.systemui.log;

import android.app.StatusBarManager;
import android.hardware.biometrics.PromptInfo;
import android.os.Process;
import android.os.RemoteException;
import android.os.UserManager;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IStatusBarService;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.BiometricPromptLogger;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.transition.ShellContinuousTransitionController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SessionTracker implements CoreStartable {
    public static final boolean DEBUG = Log.isLoggable("SessionTracker", 3);
    public final AuthController mAuthController;
    public final AnonymousClass3 mAuthControllerCallback;
    public final BiometricPromptLogger mBiometricPromptLogger;
    public boolean mKeyguardSessionStarted;
    public final AnonymousClass2 mKeyguardStateCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public final ProcessWrapper mProcessWrapper;
    public boolean mSessionTrackerStarted;
    public final IStatusBarService mStatusBarManagerService;
    public final UiEventLogger mUiEventLogger;
    public final InstanceIdSequence mInstanceIdGenerator = new InstanceIdSequence(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE);
    public final Map mSessionToInstanceId = new HashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.SessionTracker$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ SessionTracker this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStartedGoingToSleep(int i) {
            SessionTracker sessionTracker = this.this$0;
            if (sessionTracker.mKeyguardSessionStarted) {
                sessionTracker.endSession(1, SessionUiEvent.KEYGUARD_SESSION_END_GOING_TO_SLEEP);
            }
            sessionTracker.mKeyguardSessionStarted = true;
            sessionTracker.startSession(1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.SessionTracker$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements KeyguardStateController.Callback {
        public /* synthetic */ SessionTracker this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            SessionTracker sessionTracker = this.this$0;
            boolean z = sessionTracker.mKeyguardSessionStarted;
            boolean z2 = ((KeyguardStateControllerImpl) sessionTracker.mKeyguardStateController).mShowing || !sessionTracker.mKeyguardUpdateMonitor.getStrongAuthTracker().hasUserAuthenticatedSinceBoot();
            if (z2 && !z) {
                sessionTracker.mKeyguardSessionStarted = true;
                sessionTracker.startSession(1);
            } else {
                if (z2 || !z) {
                    return;
                }
                sessionTracker.mKeyguardSessionStarted = false;
                sessionTracker.endSession(1, SessionUiEvent.KEYGUARD_SESSION_END_KEYGUARD_GOING_AWAY);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.SessionTracker$3, reason: invalid class name */
    public final class AnonymousClass3 implements AuthController.Callback {
        public /* synthetic */ SessionTracker this$0;

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onBiometricPromptDismissed(int i, int i2) {
            SessionTracker sessionTracker = this.this$0;
            sessionTracker.mBiometricPromptLogger.logPromptEnd(sessionTracker.getSessionId(2), i, i2);
            sessionTracker.endSession(2, null);
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onBiometricPromptShown(PromptInfo promptInfo) {
            SessionTracker sessionTracker = this.this$0;
            boolean z = SessionTracker.DEBUG;
            sessionTracker.startSession(2);
            sessionTracker.mBiometricPromptLogger.logPromptStart(sessionTracker.getSessionId(2), promptInfo);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    enum SessionUiEvent implements UiEventLogger.UiEventEnum {
        KEYGUARD_SESSION_END_KEYGUARD_GOING_AWAY(1354),
        KEYGUARD_SESSION_END_GOING_TO_SLEEP(1355);

        private final int mId;

        SessionUiEvent(int i) {
            this.mId = i;
        }

        public int getId() {
            return this.mId;
        }
    }

    public SessionTracker(IStatusBarService iStatusBarService, AuthController authController, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, UiEventLogger uiEventLogger, ProcessWrapper processWrapper, BiometricPromptLogger biometricPromptLogger) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateCallback = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAuthControllerCallback = anonymousClass3;
        this.mStatusBarManagerService = iStatusBarService;
        this.mAuthController = authController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mKeyguardStateController = keyguardStateController;
        this.mUiEventLogger = uiEventLogger;
        this.mProcessWrapper = processWrapper;
        this.mBiometricPromptLogger = biometricPromptLogger;
    }

    public static String getString(int i) {
        return i == 1 ? "KEYGUARD" : i == 2 ? "BIOMETRIC_PROMPT" : ListPopupWindow$$ExternalSyntheticOutline0.m(i, "unknownType=");
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        for (Integer num : StatusBarManager.ALL_SESSIONS) {
            printWriter.println("  " + getString(num.intValue()) + " instanceId=" + this.mSessionToInstanceId.get(num));
        }
    }

    public final void endSession(int i, SessionUiEvent sessionUiEvent) {
        ProcessWrapper processWrapper = this.mProcessWrapper;
        if (((HashMap) this.mSessionToInstanceId).getOrDefault(Integer.valueOf(i), null) == null) {
            Log.e("SessionTracker", "session [" + getString(i) + "] was not started");
            return;
        }
        InstanceId instanceId = (InstanceId) this.mSessionToInstanceId.get(Integer.valueOf(i));
        this.mSessionToInstanceId.put(Integer.valueOf(i), null);
        try {
            boolean z = DEBUG;
            if (z) {
                Log.d("SessionTracker", "Session end for [" + getString(i) + "] id=" + instanceId);
            }
            if (sessionUiEvent != null) {
                this.mUiEventLogger.log(sessionUiEvent, instanceId);
            }
            if (UserManager.isVisibleBackgroundUsersEnabled()) {
                processWrapper.getClass();
                if (!ProcessWrapper.isSystemUser() && !processWrapper.mActivityManager.isProfileForeground(Process.myUserHandle())) {
                    if (z) {
                        Log.d("SessionTracker", "Status bar manager is disabled for visible background users");
                        return;
                    }
                    return;
                }
            }
            this.mStatusBarManagerService.onSessionEnded(i, instanceId);
        } catch (RemoteException e) {
            Log.e("SessionTracker", "Unable to send onSessionEnded for session=[" + getString(i) + "]", e);
        }
    }

    public final InstanceId getSessionId(int i) {
        if (!this.mSessionTrackerStarted) {
            start();
        }
        return (InstanceId) ((HashMap) this.mSessionToInstanceId).getOrDefault(Integer.valueOf(i), null);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.mSessionTrackerStarted) {
            return;
        }
        this.mSessionTrackerStarted = true;
        this.mAuthController.addCallback(this.mAuthControllerCallback);
        KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = this.mKeyguardUpdateMonitorCallback;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        keyguardUpdateMonitor.registerCallback(keyguardUpdateMonitorCallback);
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) this.mKeyguardStateCallback);
        if (((KeyguardStateControllerImpl) keyguardStateController).mShowing || !keyguardUpdateMonitor.getStrongAuthTracker().hasUserAuthenticatedSinceBoot()) {
            this.mKeyguardSessionStarted = true;
            startSession(1);
        }
    }

    public final void startSession(int i) {
        if (((HashMap) this.mSessionToInstanceId).getOrDefault(Integer.valueOf(i), null) != null) {
            Log.e("SessionTracker", "session [" + getString(i) + "] was already started");
            return;
        }
        InstanceId instanceIdNewInstanceId = this.mInstanceIdGenerator.newInstanceId();
        this.mSessionToInstanceId.put(Integer.valueOf(i), instanceIdNewInstanceId);
        boolean zIsVisibleBackgroundUsersEnabled = UserManager.isVisibleBackgroundUsersEnabled();
        boolean z = DEBUG;
        if (zIsVisibleBackgroundUsersEnabled) {
            ProcessWrapper processWrapper = this.mProcessWrapper;
            processWrapper.getClass();
            if (!ProcessWrapper.isSystemUser() && !processWrapper.mActivityManager.isProfileForeground(Process.myUserHandle())) {
                if (z) {
                    Log.d("SessionTracker", "Status bar manager is disabled for visible background users");
                    return;
                }
                return;
            }
        }
        if (z) {
            try {
                Log.d("SessionTracker", "Session start for [" + getString(i) + "] id=" + instanceIdNewInstanceId);
            } catch (RemoteException e) {
                Log.e("SessionTracker", "Unable to send onSessionStarted for session=[" + getString(i) + "]", e);
                return;
            }
        }
        this.mStatusBarManagerService.onSessionStarted(i, instanceIdNewInstanceId);
    }
}
