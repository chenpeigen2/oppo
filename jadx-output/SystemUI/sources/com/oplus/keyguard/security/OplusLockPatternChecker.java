package com.oplus.keyguard.security;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.Trace;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.internal.widget.ICheckCredentialProgressCallback;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.internal.widget.VerifyCredentialResponse;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.android.systemui.util.JankUtils;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.keyguard.security.verify.RpmbCheckTask;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.keyguard.utils.OplusSwitchUserUtil;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplus.systemui.keyguard.underagemode.UnderageModeHelper;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.scene.OplusSceneModeObserver;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusLockPatternChecker {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusLockPatternChecker";
    public boolean cannotCancel;
    private String entry = "";
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy keyguardVerifyManagerLazy;
    private AsyncTask<?, ?, ?> mCheckCredentialTask;
    private RpmbCheckTask mRpmbCheckTask;
    public volatile int normalRebootPassRetryTimes;
    private final Handler retryHandler;
    private OplusLockPatternChecker$rpmbCallback$1 rpmbCallback;
    private final KeyguardSecurityModel.SecurityMode securityMode;
    private final Lazy switchUserUtilLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnCheckCallback {
        void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface OplusOnCheckCallback {
        void onCancelled();

        void onChecked(VerifyCredentialResponse verifyCredentialResponse, int i, boolean z);

        void onEarlyMatched();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.OplusLockPatternChecker$checkCredential$1, reason: invalid class name */
    public final class AnonymousClass1 implements OplusOnCheckCallback {
        public /* synthetic */ OnCheckCallback $callback;
        public /* synthetic */ Context $context;
        public /* synthetic */ LockscreenCredential $credential;
        public /* synthetic */ int $userId;
        public /* synthetic */ LockPatternUtils $utils;
        public boolean canceled;
        public /* synthetic */ OplusLockPatternChecker this$0;

        public final boolean getCanceled() {
            return this.canceled;
        }

        public final int getSeq() {
            return 0;
        }

        @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OplusOnCheckCallback
        public final void onCancelled() {
            OplusLockIconView$$ExternalSyntheticOutline0.m(this.$userId, "checkCredential--onCancelled(), checkUd=", OplusLockPatternChecker.TAG);
            this.canceled = true;
            this.$credential.zeroize();
        }

        @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OplusOnCheckCallback
        public final void onChecked(VerifyCredentialResponse verifyCredentialResponse, int i, boolean z) {
            int i2 = this.$userId;
            OplusLockPatternChecker oplusLockPatternChecker = this.this$0;
            boolean z2 = verifyCredentialResponse != null && verifyCredentialResponse.isMatched();
            StringBuilder sb = new StringBuilder("onChecked(), matched=");
            sb.append(z2);
            sb.append(", response=");
            sb.append(verifyCredentialResponse);
            sb.append("  isDuplicate:");
            OplusChargeAnimController$$ExternalSyntheticOutline0.m(OplusLockPatternChecker.TAG, sb, z);
            if (z2) {
                if (this.canceled) {
                    oplusLockPatternChecker.mRpmbCheckTask = null;
                } else {
                    oplusLockPatternChecker.mRpmbCheckTask = new RpmbCheckTask(oplusLockPatternChecker.getEntry(), KeyguardPasswordUtils.getPasswordTypeQuality(oplusLockPatternChecker.securityMode), this.$credential.duplicate(), this.$userId, verifyCredentialResponse, ((OplusKeyguardVerifyManagerExImpl) oplusLockPatternChecker.keyguardVerifyManagerLazy.get()).getNeedRetryRpmbCheckWhenUnlock() ? oplusLockPatternChecker.rpmbCallback : null);
                }
                oplusLockPatternChecker.postRpmbCheckTask();
                this.$credential.zeroize();
            }
            oplusLockPatternChecker.cannotCancel = true;
            oplusLockPatternChecker.mCheckCredentialTask = null;
            KgdLogUtil.i(OplusLockPatternChecker.TAG, "checkCredential--onChecked(), uId=" + i2 + "  timeout=" + i);
            int multiSystemUserId = OplusMultiUserManager.getInstance().getMultiSystemUserId();
            if (oplusLockPatternChecker.getMCheckMultiUserEnabled()) {
                boolean z3 = (oplusLockPatternChecker.keyguardUpdateMonitor.getStrongAuthTracker().getStrongAuthForUser(KeyguardUpdateMonitor.getCurrentUser()) & 8) != 0;
                boolean zIsFingerprintLockedOut = oplusLockPatternChecker.keyguardUpdateMonitor.isFingerprintLockedOut();
                z = z3 || zIsFingerprintLockedOut;
                if (z) {
                    OlockStateUtil$$ExternalSyntheticOutline0.m("CheckMultiUser strongAuthRequired:", ",fpDeadline:", OplusLockPatternChecker.TAG, z3, zIsFingerprintLockedOut);
                }
            }
            if (!z2 && oplusLockPatternChecker.getMCheckMultiUserEnabled() && !z && !((OplusKeyguardVerifyManagerExImpl) oplusLockPatternChecker.keyguardVerifyManagerLazy.get()).needVerify() && i <= 0) {
                SuperPowerSaveRepositoryImpl.Companion.getClass();
                if (!SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel() && !OplusSceneModeObserver.Companion.getInstance(this.$context).isInBrickMode && !OlockStateUtil.INSTANCE.getSafeModeEnable() && !oplusLockPatternChecker.keyguardUpdateMonitor.getIsSecureLockDeviceEnabled()) {
                    if (i2 == 0) {
                        OplusLockPatternChecker.access$checkMultiUserCredential(oplusLockPatternChecker, this.$utils, this.$credential, multiSystemUserId, this.$callback, i, this.$userId, this.$context, z);
                        return;
                    } else if (i2 == multiSystemUserId) {
                        OplusLockPatternChecker.access$checkMultiUserCredential(oplusLockPatternChecker, this.$utils, this.$credential, 0, this.$callback, i, this.$userId, this.$context, z);
                        return;
                    }
                }
            }
            if (z2) {
                return;
            }
            this.$callback.onPasswordChecked(false, true, z, this.$userId, i);
            this.$credential.zeroize();
        }

        @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OplusOnCheckCallback
        public final void onEarlyMatched() {
            Trace.asyncTraceBegin(8L, "KeyguardUpdateMonitor#LockPatternChecker", System.identityHashCode(this));
            JankUtils.latencySceneBegin(this.$context, 12, JankUtils.LOCKPATTERN_UNLOCK_DESC, 1000L);
            KgdLogUtil.i(OplusLockPatternChecker.TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("onEarlyMatched(), checkUd=", this.$userId, this.this$0.keyguardUpdateMonitor.getUserId(), ", currentUd=", " seq=0"));
            this.this$0.cannotCancel = true;
            KeyguardViewMediator.mPasswordVerifiedMatched = true;
            KeyguardUtils.Companion.getKeyguardUtils(this.$context).setStartTime(KeyguardUtils.UNLOCK_BY_PW);
            ((OplusSwitchUserUtil) this.this$0.switchUserUtilLazy.get()).setTargetUerIdByPw(this.$userId);
            this.$callback.onPasswordChecked(true, true, false, this.$userId, 0);
            KeyguardPasswordUtils.setPasswordVerifying(false);
            KeyguardViewMediator.mPasswordVerifiedMatched = false;
            LockDeadUtil.sendUnlockBroadcast(this.$context);
            JankUtils.latencySceneEnd(this.$context, 12);
            Trace.asyncTraceEnd(8L, "KeyguardUpdateMonitor#LockPatternChecker", System.identityHashCode(this));
        }

        public final void setCanceled(boolean z) {
            this.canceled = z;
        }
    }

    public OplusLockPatternChecker(KeyguardSecurityModel.SecurityMode securityMode, Lazy lazy, Lazy lazy2, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.securityMode = securityMode;
        this.keyguardVerifyManagerLazy = lazy;
        this.switchUserUtilLazy = lazy2;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        final Looper mainLooper = SystemUIThreadUtil.getMainLooper();
        this.retryHandler = new Handler(mainLooper) { // from class: com.oplus.keyguard.security.OplusLockPatternChecker$retryHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                RpmbCheckTask rpmbCheckTask;
                if (message.what == 1001) {
                    int i = this.this$0.normalRebootPassRetryTimes;
                    OplusLockPatternChecker oplusLockPatternChecker = this.this$0;
                    if (i <= 3) {
                        OplusLockIconView$$ExternalSyntheticOutline0.m(oplusLockPatternChecker.normalRebootPassRetryTimes, "checkRpmbWhenNormalReboot, retryTimes=", "OplusLockPatternChecker");
                        this.this$0.postRpmbCheckTask();
                        return;
                    }
                    if (oplusLockPatternChecker.mRpmbCheckTask != null && (rpmbCheckTask = this.this$0.mRpmbCheckTask) != null) {
                        KgdLogUtil.i("RpmbCheckTask", "releaseResponse");
                        rpmbCheckTask.mResponse = null;
                    }
                    ((OplusKeyguardVerifyManagerExImpl) this.this$0.keyguardVerifyManagerLazy.get()).setNeedRetryRpmbCheckWhenUnlock(false);
                    KgdLogUtil.w("OplusLockPatternChecker", "checkRpmbWhenNormalReboot already retry 3 times, reset needRetryRpmbCheckWhenUnlock.");
                }
            }
        };
        OplusLockPatternChecker$rpmbCallback$1 oplusLockPatternChecker$rpmbCallback$1 = new OplusLockPatternChecker$rpmbCallback$1();
        oplusLockPatternChecker$rpmbCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.rpmbCallback = oplusLockPatternChecker$rpmbCallback$1;
    }

    public static final void access$checkMultiUserCredential(OplusLockPatternChecker oplusLockPatternChecker, LockPatternUtils lockPatternUtils, LockscreenCredential lockscreenCredential, int i, OnCheckCallback onCheckCallback, int i2, int i3, Context context, boolean z) {
        KgdLogUtil.i(TAG, "checkMultiUserCredential(), try check another uId=" + i);
        OplusLockPatternChecker$checkMultiUserCredential$1 oplusLockPatternChecker$checkMultiUserCredential$1 = new OplusLockPatternChecker$checkMultiUserCredential$1();
        oplusLockPatternChecker$checkMultiUserCredential$1.$userId = i;
        oplusLockPatternChecker$checkMultiUserCredential$1.this$0 = oplusLockPatternChecker;
        oplusLockPatternChecker$checkMultiUserCredential$1.$context = context;
        oplusLockPatternChecker$checkMultiUserCredential$1.$callback = onCheckCallback;
        oplusLockPatternChecker$checkMultiUserCredential$1.$credential = lockscreenCredential;
        oplusLockPatternChecker$checkMultiUserCredential$1.$utils = lockPatternUtils;
        oplusLockPatternChecker$checkMultiUserCredential$1.$currentTimeoutMs = i2;
        oplusLockPatternChecker$checkMultiUserCredential$1.$isAnotherUserDuplicate = z;
        oplusLockPatternChecker$checkMultiUserCredential$1.$currentId = i3;
        ((OplusFamilyModeHelper) DependencyEx.sDependency.getDependency(OplusFamilyModeHelper.class)).getClass();
        oplusLockPatternChecker$checkMultiUserCredential$1.familyOpen = OplusFamilyModeHelper.isKeyguardFamilyOpen(i);
        ((UnderageModeHelper) DependencyEx.sDependency.getDependency(UnderageModeHelper.class)).getClass();
        oplusLockPatternChecker$checkMultiUserCredential$1.minorsModeEnabled = UnderageModeHelper.isKeyguardUnderageOpen();
        VarHandle.storeStoreFence();
        oplusLockPatternChecker.mCheckCredentialTask = oplusLockPatternChecker.oplusCheckCredential(lockPatternUtils, lockscreenCredential, i, context, oplusLockPatternChecker$checkMultiUserCredential$1);
    }

    public static final ICheckCredentialProgressCallback access$wrapCallback(OplusLockPatternChecker oplusLockPatternChecker, OplusLockPatternChecker$oplusCheckCredential$task$1$doInBackground$callback$1 oplusLockPatternChecker$oplusCheckCredential$task$1$doInBackground$callback$1) {
        return new WrappedCallback(oplusLockPatternChecker.handler, oplusLockPatternChecker$oplusCheckCredential$task$1$doInBackground$callback$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getMCheckMultiUserEnabled() {
        return (this.securityMode == KeyguardSecurityModel.SecurityMode.LOCK_DEAD || !((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).hasMultiSystemUser() || this.securityMode == KeyguardSecurityModel.SecurityMode.STUDY_SPACE) ? false : true;
    }

    public final void checkCredential(LockPatternUtils lockPatternUtils, LockscreenCredential lockscreenCredential, int i, Context context, OnCheckCallback onCheckCallback) {
        ((OsenseHelperImpl) ((OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class))).requestUnlockBoost();
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("checkPassword(), checkUd=", i, this.keyguardUpdateMonitor.getUserId(), ", currentUd=", TAG);
        KeyguardPasswordUtils.setPasswordVerifying(true);
        KeyguardPasswordUtils.setPasswordVerifyingStartTime(System.currentTimeMillis());
        KeyguardViewMediator.mPasswordVerifiedMatched = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$context = context;
        anonymousClass1.$userId = i;
        anonymousClass1.$callback = onCheckCallback;
        anonymousClass1.$credential = lockscreenCredential;
        anonymousClass1.$utils = lockPatternUtils;
        VarHandle.storeStoreFence();
        this.mCheckCredentialTask = oplusCheckCredential(lockPatternUtils, lockscreenCredential, i, context, anonymousClass1);
    }

    public final void checkPassword(LockPatternUtils lockPatternUtils, LockscreenCredential lockscreenCredential, Context context, OnCheckCallback onCheckCallback) {
        clearCheckCredentialTask();
        int userId = this.keyguardUpdateMonitor.getUserId();
        if (lockscreenCredential.size() < 4) {
            onCheckCallback.onPasswordChecked(false, false, false, userId, 0);
            lockscreenCredential.zeroize();
        } else {
            if (this.securityMode == KeyguardSecurityModel.SecurityMode.STUDY_SPACE) {
                userId = OsBinderCacheUtils.getStudySpaceUserId();
            }
            checkCredential(lockPatternUtils, lockscreenCredential, userId, context, onCheckCallback);
        }
    }

    public final void checkPattern(LockPatternUtils lockPatternUtils, String str, Context context, OnCheckCallback onCheckCallback) {
        clearCheckCredentialTask();
        int userId = this.keyguardUpdateMonitor.getUserId();
        if (str.length() < 4) {
            onCheckCallback.onPasswordChecked(false, false, false, userId, 0);
        } else {
            checkCredential(lockPatternUtils, KeyguardPasswordUtils.getCredential(KeyguardSecurityModel.SecurityMode.Pattern, str), userId, context, onCheckCallback);
        }
    }

    public final void clearCheckCredentialTask() {
        KeyguardPasswordUtils.setPasswordVerifying(false);
        AsyncTask<?, ?, ?> asyncTask = this.mCheckCredentialTask;
        if (asyncTask == null || this.cannotCancel) {
            return;
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("clearCheckCredentialTask(), couldCancelled=", TAG, asyncTask.cancel(false));
        this.mCheckCredentialTask = null;
    }

    public final String getEntry() {
        return this.entry;
    }

    public final AsyncTask<?, ?, ?> oplusCheckCredential(final LockPatternUtils lockPatternUtils, final LockscreenCredential lockscreenCredential, final int i, final Context context, final OplusOnCheckCallback oplusOnCheckCallback) {
        final LockscreenCredential lockscreenCredentialDuplicate = lockscreenCredential.duplicate();
        AsyncTask<?, ?, ?> asyncTask = new AsyncTask() { // from class: com.oplus.keyguard.security.OplusLockPatternChecker$oplusCheckCredential$task$1
            public int mThrottleTimeout;

            @Override // android.os.AsyncTask
            public final Object doInBackground(Object[] objArr) {
                KgdLogUtil.i("OplusLockPatternChecker", "oplusCheckCredential, doInBackground");
                Context context2 = context;
                OplusLockPatternChecker.OplusOnCheckCallback oplusOnCheckCallback2 = oplusOnCheckCallback;
                OplusLockPatternChecker$oplusCheckCredential$task$1$doInBackground$callback$1 oplusLockPatternChecker$oplusCheckCredential$task$1$doInBackground$callback$1 = new OplusLockPatternChecker$oplusCheckCredential$task$1$doInBackground$callback$1();
                oplusLockPatternChecker$oplusCheckCredential$task$1$doInBackground$callback$1.$context = context2;
                oplusLockPatternChecker$oplusCheckCredential$task$1$doInBackground$callback$1.$checkCallback = oplusOnCheckCallback2;
                VarHandle.storeStoreFence();
                VerifyCredentialResponse verifyCredentialResponseCheckCredential = null;
                try {
                    verifyCredentialResponseCheckCredential = lockPatternUtils.getLockSettings().checkCredential(lockscreenCredential, i, OplusLockPatternChecker.access$wrapCallback(this, oplusLockPatternChecker$oplusCheckCredential$task$1$doInBackground$callback$1));
                    if (verifyCredentialResponseCheckCredential == null || !verifyCredentialResponseCheckCredential.hasTimeout()) {
                        return verifyCredentialResponseCheckCredential;
                    }
                    this.mThrottleTimeout = (int) verifyCredentialResponseCheckCredential.getTimeout().toMillis();
                    return verifyCredentialResponseCheckCredential;
                } catch (RemoteException e) {
                    KgdLogUtil.e("OplusLockPatternChecker", "failed to check credential", e);
                    return verifyCredentialResponseCheckCredential;
                }
            }

            @Override // android.os.AsyncTask
            public final void onCancelled() {
                KgdLogUtil.i("OplusLockPatternChecker", "oplusCheckCredential, onCancelled");
                oplusOnCheckCallback.onCancelled();
                lockscreenCredentialDuplicate.zeroize();
                KeyguardPasswordUtils.setPasswordVerifying(false);
            }

            @Override // android.os.AsyncTask
            public final void onPostExecute(Object obj) {
                VerifyCredentialResponse verifyCredentialResponse = (VerifyCredentialResponse) obj;
                KgdLogUtil.i("OplusLockPatternChecker", "oplusCheckCredential, onPostExecute");
                boolean zIsCredAlreadyTried = verifyCredentialResponse != null ? verifyCredentialResponse.isCredAlreadyTried() : false;
                KgdLogUtil.i("OplusLockPatternChecker", "oplusCheckCredential, onPostExecute isDuplicate=" + zIsCredAlreadyTried + " lockscreenIndicateDuplicateGuesses()=true isCredAlreadyTried=" + (verifyCredentialResponse != null ? Boolean.valueOf(verifyCredentialResponse.isCredAlreadyTried()) : null));
                oplusOnCheckCallback.onChecked(verifyCredentialResponse, this.mThrottleTimeout, zIsCredAlreadyTried);
                lockscreenCredentialDuplicate.zeroize();
                KeyguardPasswordUtils.setPasswordVerifying(false);
            }

            @Override // android.os.AsyncTask
            public final void onPreExecute() {
                super.onPreExecute();
                KgdLogUtil.i("OplusLockPatternChecker", "oplusCheckCredential, onPreExecute");
            }
        };
        asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return asyncTask;
    }

    public final void postRpmbCheckTask() {
        boolean z;
        OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl = (OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get();
        RpmbCheckTask rpmbCheckTask = this.mRpmbCheckTask;
        if (rpmbCheckTask != null && rpmbCheckTask.mUserId == 0 && oplusKeyguardVerifyManagerExImpl.getNeedRetryRpmbCheckWhenUnlock()) {
            z = true;
            this.normalRebootPassRetryTimes++;
        } else {
            z = false;
        }
        oplusKeyguardVerifyManagerExImpl.postRpmbCheckTask(this.mRpmbCheckTask, z);
    }

    public final void setEntry(String str) {
        this.entry = str;
    }

    public final void checkPattern(LockPatternUtils lockPatternUtils, LockscreenCredential lockscreenCredential, Context context, OnCheckCallback onCheckCallback) {
        clearCheckCredentialTask();
        int userId = this.keyguardUpdateMonitor.getUserId();
        if (lockscreenCredential.size() < 4) {
            onCheckCallback.onPasswordChecked(false, false, false, userId, 0);
        } else {
            checkCredential(lockPatternUtils, lockscreenCredential, userId, context, onCheckCallback);
        }
    }
}
