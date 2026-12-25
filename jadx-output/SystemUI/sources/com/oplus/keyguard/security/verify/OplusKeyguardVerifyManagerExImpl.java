package com.oplus.keyguard.security.verify;

import android.app.trust.TrustManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.fingerprint.OplusMultiUserFingerprintManager;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.storage.StorageManager;
import android.provider.Settings;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx;
import com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import com.oplus.keyguard.security.OplusKeyguardSecurityModel;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.os.OplusSyntheticPasswordManager;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardVerifyManagerExImpl extends OplusKeyguardVerifyManagerEx {
    public static final Companion Companion = new Companion();
    private static final String IS_SILIENT_REBOOT = "is_silent_reboot";
    private static final String KEYGUARD_RESTART_MODE = "oplus.keyguard.restart.mode";
    private static final String RO_BOOT_MODE = "ro.boot.mode";
    private static final String SHARED_PREFERENCES_NAME = "sp_keyguard_update_monitor";
    private static final String SILENT_REBOOT_TIME = "silent_reboot";
    private static final String SP_KEY_IS_DISABLE_FBE_MODE = "sp_key_is_disable_fbe_mode";
    private static final String SP_KEY_IS_STRONG_AUTH_TIMEOUT = "sp_key_is_strong_auth_timeout_user_";
    private static final String SP_KEY_IS_SYSTEM_REBOOTED = "sp_key_is_system_rebooted";
    private static final String SP_KEY_NEED_VERIFY_ON_SYS_REBOOT = "sp_key_need_verify_on_sys_reboot";
    private static final String SYS_OPLUS_REBOOT = "sys.oplus.reboot";
    private static final String TAG = "KeyguardVerifyManager";
    public static String sRpmbCheckFailedReason;
    private final Context context;
    private final RebootSilentKeyStoreManager keyStoreManager;
    private final Lazy keyguardViewMediator;
    private final LockPatternUtils lockPatternUtils;
    private List<WeakReference<OplusKeyguardVerifyManagerEx.VerifyResultCallback>> mCallbacks;
    private String mInputKey;
    public int mKeyguardDoneType;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    private AsyncTask<?, ?, ?> mPendingLockCheck;
    public int mRebootGetPassRetryTimes;
    public int mRebootMode;
    public int mRebootPattenCheckRetryTimes;
    private final Handler mRetryHandler;
    private RpmbCheckTask mRpmbCheckTaskCache;
    public long mSilentRebootTime;
    private SharedPreferences mSp;
    public int mSysRebootIntProp;
    private final KeyguardUpdateMonitorCallback mUpdateMonitorCallback;
    public final int maxRetryTimes;
    private final OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl;
    private final OplusPasswordChangedCallbackImpl passwordChangedCallback;
    private final OplusSyntheticPasswordManager syntheticPasswordManager;
    private final List<OplusKeyguardVerifyManagerEx.SystemRebootedStateChangedCallback> systemRebootChangeCallbacks;
    private final TrustManager trustManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KeyguardSecurityModel.SecurityMode.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[4] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[8] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[7] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[5] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[6] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[10] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl$init$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x00ab  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00ab -> B:38:0x00b3). Please report as a decompilation issue!!! */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r7 = this;
                int r0 = r7.$r8$classId
                r1 = 1
                java.lang.String r2 = ""
                java.lang.String r3 = "KeyguardVerifyManager"
                r4 = 0
                switch(r0) {
                    case 0: goto Ldc;
                    case 1: goto Lcd;
                    case 2: goto Lb4;
                    case 3: goto L15;
                    default: goto Lb;
                }
            Lb:
                java.lang.Object r7 = r7.this$0
                com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx$SystemRebootedStateChangedCallback r7 = (com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx.SystemRebootedStateChangedCallback) r7
                com.oplus.systemui.statusbar.phone.ScrimBlurStateUtilsExImpl$1 r7 = (com.oplus.systemui.statusbar.phone.ScrimBlurStateUtilsExImpl.AnonymousClass1) r7
                r7.onSystemRebootedStateChanged()
                return
            L15:
                java.lang.String r0 = "checkRpmbWhenRebootWithSP(), start get encrypted SP."
                com.oplusos.keyguard.utils.KgdLogUtil.i(r3, r0)
                com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl.sRpmbCheckFailedReason = r2
                com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl$checkRpmbWhenReboot$1$1 r0 = new com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl$checkRpmbWhenReboot$1$1
                java.lang.Object r7 = r7.this$0
                com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl r7 = (com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl) r7
                r0.<init>()
                r0.this$0 = r7
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.String r7 = "RpmbChecker"
                com.oplus.keyguard.security.verify.MethodType r2 = com.oplus.keyguard.security.verify.MethodType.CE_CMD_PMS_GET_SP
                int r3 = r2.getCode()
                byte[] r3 = com.oplus.keyguard.utils.KeyguardUtils.intToByteArray(r3)
                r5 = 10000(0x2710, float:1.4013E-41)
                byte[] r5 = com.oplus.keyguard.utils.KeyguardUtils.intToByteArray(r5)
                byte[] r3 = com.oplus.keyguard.security.verify.MethodBuffer.concat(r3, r5)
                r5 = 0
                byte[] r6 = com.oplus.keyguard.utils.KeyguardUtils.intToByteArray(r5)
                byte[] r3 = com.oplus.keyguard.security.verify.MethodBuffer.concat(r3, r6)
                byte[] r3 = com.oplus.keyguard.security.verify.MethodBuffer.concat(r3, r4)
                com.oplus.keyguard.security.verify.RpmbChannel r6 = com.oplus.keyguard.security.verify.RpmbChannel.getInstance()     // Catch: java.lang.Exception -> L67
                r6.getClass()     // Catch: java.lang.Exception -> L67
                byte[] r3 = com.oplus.keyguard.security.verify.RpmbChannel.processCmdV2(r3)     // Catch: java.lang.Exception -> L67
                com.oplus.keyguard.security.verify.RpmbResultParser$ResultSummary r3 = com.oplus.keyguard.security.verify.RpmbResultParser.parse(r3)     // Catch: java.lang.Exception -> L67
                if (r3 != 0) goto L69
                java.lang.String r1 = "getEncryptedSP failed, resultSummary null."
                com.oplusos.keyguard.utils.KgdLogUtil.e(r7, r1)     // Catch: java.lang.Exception -> L67
                r0.onChecked(r5, r4)     // Catch: java.lang.Exception -> L67
                goto Lb3
            L67:
                r1 = move-exception
                goto L93
            L69:
                boolean r2 = com.oplus.keyguard.security.verify.RpmbChecker.isMethodExecuteSuccess(r3, r2)     // Catch: java.lang.Exception -> L67
                if (r2 == 0) goto Lab
                com.oplus.keyguard.security.verify.MethodParamType r2 = com.oplus.keyguard.security.verify.MethodParamType.PMS_SP_CIPHER_DATA_RSP_T     // Catch: java.lang.Exception -> L67
                com.oplus.keyguard.security.verify.RpmbResultParser$ResultParam r2 = r3.getResultParam(r2)     // Catch: java.lang.Exception -> L67
                if (r2 != 0) goto L80
                java.lang.String r1 = "getEncryptedSP failed, getResultParam null."
                com.oplusos.keyguard.utils.KgdLogUtil.e(r7, r1)     // Catch: java.lang.Exception -> L67
                r0.onChecked(r5, r4)     // Catch: java.lang.Exception -> L67
                goto Lb3
            L80:
                byte[] r2 = r2.getBuffer()     // Catch: java.lang.Exception -> L67
                boolean r3 = com.oplus.keyguard.utils.KeyguardUtils.isArrayEmpty(r2)     // Catch: java.lang.Exception -> L67
                if (r3 != 0) goto Lab
                java.lang.String r3 = "getEncryptedSP succeed"
                com.oplusos.keyguard.utils.KgdLogUtil.i(r7, r3)     // Catch: java.lang.Exception -> L67
                r0.onChecked(r1, r2)     // Catch: java.lang.Exception -> L67
                goto Lb3
            L93:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "getEncryptedSP exception "
                r2.<init>(r3)
                java.lang.String r1 = r1.getMessage()
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                com.oplusos.keyguard.utils.KgdLogUtil.e(r7, r1)
                r0.onChecked(r5, r4)
            Lab:
                java.lang.String r1 = "getEncryptedSP fail"
                com.oplusos.keyguard.utils.KgdLogUtil.e(r7, r1)
                r0.onChecked(r5, r4)
            Lb3:
                return
            Lb4:
                java.lang.String r0 = "checkRpmbWhenReboot(), start check."
                com.oplusos.keyguard.utils.KgdLogUtil.i(r3, r0)
                com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl.sRpmbCheckFailedReason = r2
                com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl$checkRpmbWhenReboot$1$1 r0 = new com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl$checkRpmbWhenReboot$1$1
                java.lang.Object r7 = r7.this$0
                com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl r7 = (com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl) r7
                r0.<init>()
                r0.this$0 = r7
                java.lang.invoke.VarHandle.storeStoreFence()
                com.oplus.keyguard.security.verify.RpmbChecker.checkPassword(r4, r1, r0)
                return
            Lcd:
                java.lang.Object r7 = r7.this$0
                com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl r7 = (com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl) r7
                com.android.keyguard.KeyguardUpdateMonitor r7 = r7.mKeyguardUpdateMonitor
                if (r7 != 0) goto Ld6
                goto Ld7
            Ld6:
                r4 = r7
            Ld7:
                r7 = 2
                r4.updateFingerprintListeningState(r7)
                return
            Ldc:
                java.lang.Object r7 = r7.this$0
                com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl r7 = (com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl) r7
                com.android.keyguard.KeyguardUpdateMonitor r0 = r7.mKeyguardUpdateMonitor
                if (r0 != 0) goto Le5
                goto Le6
            Le5:
                r4 = r0
            Le6:
                com.android.keyguard.KeyguardUpdateMonitorCallback r7 = com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl.access$getMUpdateMonitorCallback$p(r7)
                r4.registerCallback(r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl.AnonymousClass1.run():void");
        }
    }

    public OplusKeyguardVerifyManagerExImpl(Context context, LockPatternUtils lockPatternUtils, TrustManager trustManager, OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl, Lazy lazy) {
        this.context = context;
        this.lockPatternUtils = lockPatternUtils;
        this.trustManager = trustManager;
        this.oplusKeyguardViewMediatorExImpl = oplusKeyguardViewMediatorExImpl;
        this.keyguardViewMediator = lazy;
        final Looper mainLooper = SystemUIThreadUtil.getMainLooper();
        this.mRetryHandler = new Handler(mainLooper) { // from class: com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl$mRetryHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
                Object objM10817constructorimpl;
                OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl = this.this$0;
                int i = oplusKeyguardVerifyManagerExImpl.maxRetryTimes;
                switch (message.what) {
                    case 100:
                        if (oplusKeyguardVerifyManagerExImpl.mRebootGetPassRetryTimes > i) {
                            KgdLogUtil.w("KeyguardVerifyManager", "checkRpmbWhenReboot already retry " + i + " times, need verify.");
                            oplusKeyguardVerifyManagerExImpl.setNeedVerifyPwdWhenSysRebooted(true);
                            break;
                        } else {
                            KeyguardFeatureOption.INSTANCE.getClass();
                            boolean zIsOplusRoR = KeyguardFeatureOption.isOplusRoR();
                            int i2 = oplusKeyguardVerifyManagerExImpl.mRebootGetPassRetryTimes;
                            if (!zIsOplusRoR) {
                                KgdLogUtil.i("KeyguardVerifyManager", "retry to checkRpmbWhenReboot, retryTimes=" + i2);
                                oplusKeyguardVerifyManagerExImpl.checkRpmbWhenReboot();
                                break;
                            } else {
                                KgdLogUtil.i("KeyguardVerifyManager", "retry to checkRpmbWhenRebootWithSP, retryTimes=" + i2);
                                oplusKeyguardVerifyManagerExImpl.checkRpmbWhenRebootWithSP();
                                break;
                            }
                        }
                    case 101:
                        ((Boolean) message.obj).getClass();
                        OplusKeyguardVerifyManagerExImpl.access$handleOnVerifyStateChanged(oplusKeyguardVerifyManagerExImpl);
                        break;
                    case 102:
                        if (oplusKeyguardVerifyManagerExImpl.mRebootPattenCheckRetryTimes > i) {
                            KgdLogUtil.w("KeyguardVerifyManager", "checkPatten already retry " + i + " times, need verify.");
                            KeyguardFeatureOption.INSTANCE.getClass();
                            if (KeyguardFeatureOption.isOplusRoR()) {
                                try {
                                    SystemProperties.set("persist.sys.oplus.save_sp", "0");
                                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                                }
                                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                                if (thM10818exceptionOrNullimpl != null) {
                                    OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("set save_sp as 0 error: ", thM10818exceptionOrNullimpl.getMessage(), "KeyguardVerifyManager");
                                }
                            }
                            oplusKeyguardVerifyManagerExImpl.setNeedVerifyPwdWhenSysRebooted(true);
                            break;
                        } else {
                            KeyguardFeatureOption.INSTANCE.getClass();
                            boolean zIsOplusRoR2 = KeyguardFeatureOption.isOplusRoR();
                            int i3 = oplusKeyguardVerifyManagerExImpl.mRebootPattenCheckRetryTimes;
                            if (!zIsOplusRoR2) {
                                OplusLockIconView$$ExternalSyntheticOutline0.m(i3, "retry to checkPatten, retryTimes=", "KeyguardVerifyManager");
                                OplusKeyguardVerifyManagerExImpl.access$checkFromLockPatternChecker(oplusKeyguardVerifyManagerExImpl, (String) message.obj);
                                break;
                            } else {
                                OplusLockIconView$$ExternalSyntheticOutline0.m(i3, "retry to check SyntheticPassword, retryTimes=", "KeyguardVerifyManager");
                                OplusKeyguardVerifyManagerExImpl.access$checkFormSyntheticPasswordManager(oplusKeyguardVerifyManagerExImpl, (byte[]) message.obj);
                                break;
                            }
                        }
                    default:
                        super.handleMessage(message);
                        break;
                }
            }
        };
        OplusKeyguardVerifyManagerExImpl$mUpdateMonitorCallback$1 oplusKeyguardVerifyManagerExImpl$mUpdateMonitorCallback$1 = new OplusKeyguardVerifyManagerExImpl$mUpdateMonitorCallback$1();
        oplusKeyguardVerifyManagerExImpl$mUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateMonitorCallback = oplusKeyguardVerifyManagerExImpl$mUpdateMonitorCallback$1;
        this.mSysRebootIntProp = -1;
        this.mSilentRebootTime = -1L;
        this.mInputKey = "";
        this.mCallbacks = new ArrayList();
        this.systemRebootChangeCallbacks = new ArrayList();
        FeatureOption.INSTANCE.getClass();
        this.maxRetryTimes = (FeatureOption.isWeaverLockSettings() && FeatureOption.isLightOs()) ? 5 : 3;
        RebootSilentKeyStoreManager rebootSilentKeyStoreManager = new RebootSilentKeyStoreManager();
        rebootSilentKeyStoreManager.mKeyStoreLock = new Object();
        VarHandle.storeStoreFence();
        this.keyStoreManager = rebootSilentKeyStoreManager;
        this.passwordChangedCallback = new OplusPasswordChangedCallbackImpl(rebootSilentKeyStoreManager);
        this.syntheticPasswordManager = new OplusSyntheticPasswordManager();
    }

    public static final void access$checkFormSyntheticPasswordManager(OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        KeyguardSecurityModel.SecurityMode securityMode = OplusKeyguardSecurityModel.INSTANCE.getSecurityMode(oplusKeyguardVerifyManagerExImpl.context, oplusKeyguardVerifyManagerExImpl.lockPatternUtils);
        KgdLogUtil.i(TAG, "checkFormSyntheticPasswordManager(), securityMode=" + securityMode + ", entry=" + bArr.hashCode());
        if (!oplusKeyguardVerifyManagerExImpl.checkSecurityMode(securityMode)) {
            KgdLogUtil.i(TAG, "checkFormSyntheticPasswordManager() false, because securityMode");
            return;
        }
        byte bLast = ArraysKt___ArraysKt.last(bArr);
        byte[] bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(bArr, 0, bArr.length - 1);
        oplusKeyguardVerifyManagerExImpl.mRebootPattenCheckRetryTimes++;
        SecretKey secretKey = oplusKeyguardVerifyManagerExImpl.keyStoreManager.getSecretKey();
        if (secretKey == null) {
            KgdLogUtil.e(TAG, "checkFormSyntheticPasswordManager() Failed to get encryption key from keystore.");
            Message messageObtainMessage = oplusKeyguardVerifyManagerExImpl.mRetryHandler.obtainMessage(102);
            messageObtainMessage.obj = bArr;
            oplusKeyguardVerifyManagerExImpl.mRetryHandler.sendMessageDelayed(messageObtainMessage, oplusKeyguardVerifyManagerExImpl.mRebootPattenCheckRetryTimes * 500);
            return;
        }
        Objects.requireNonNull(bArrCopyOfRange);
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArrCopyOfRange));
        int i = dataInputStream.readInt();
        if (i < 0 || i > 32) {
            Path$$ExternalSyntheticBUOutline0.m$2(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "IV out of range: "));
            return;
        }
        byte[] bArr2 = new byte[i];
        dataInputStream.readFully(bArr2);
        int i2 = dataInputStream.readInt();
        if (i2 < 0) {
            Path$$ExternalSyntheticBUOutline0.m$2(ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "Invalid cipher text size: "));
            return;
        }
        byte[] bArr3 = new byte[i2];
        dataInputStream.readFully(bArr3);
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKey, new GCMParameterSpec(128, bArr2));
            byte[] bArrDoFinal = cipher.doFinal(bArr3);
            if (bArrDoFinal == null) {
                KgdLogUtil.e(TAG, "checkFormSyntheticPasswordManager() Decrypted SP should not be null");
                Message messageObtainMessage2 = oplusKeyguardVerifyManagerExImpl.mRetryHandler.obtainMessage(102);
                messageObtainMessage2.obj = bArr;
                oplusKeyguardVerifyManagerExImpl.mRetryHandler.sendMessageDelayed(messageObtainMessage2, oplusKeyguardVerifyManagerExImpl.mRebootPattenCheckRetryTimes * 500);
                return;
            }
            OplusUiOffloadThread companion = OplusUiOffloadThread.Companion.getInstance();
            OplusKeyguardVerifyManagerExImpl$checkFormSyntheticPasswordManager$3 oplusKeyguardVerifyManagerExImpl$checkFormSyntheticPasswordManager$3 = new OplusKeyguardVerifyManagerExImpl$checkFormSyntheticPasswordManager$3();
            oplusKeyguardVerifyManagerExImpl$checkFormSyntheticPasswordManager$3.this$0 = oplusKeyguardVerifyManagerExImpl;
            oplusKeyguardVerifyManagerExImpl$checkFormSyntheticPasswordManager$3.$version = bLast;
            oplusKeyguardVerifyManagerExImpl$checkFormSyntheticPasswordManager$3.$decryptedSP = bArrDoFinal;
            oplusKeyguardVerifyManagerExImpl$checkFormSyntheticPasswordManager$3.$encryptedBlob = bArr;
            VarHandle.storeStoreFence();
            companion.submitOnThreadExecutor(oplusKeyguardVerifyManagerExImpl$checkFormSyntheticPasswordManager$3);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            throw new IOException("Could not decrypt cipher text", e);
        }
    }

    public static final void access$checkFromLockPatternChecker(OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl, String str) {
        KeyguardSecurityModel.SecurityMode securityMode = OplusKeyguardSecurityModel.INSTANCE.getSecurityMode(oplusKeyguardVerifyManagerExImpl.context, oplusKeyguardVerifyManagerExImpl.lockPatternUtils);
        KgdLogUtil.i(TAG, "checkFromLockPatternChecker(), securityMode=" + securityMode + ", entry=" + str.hashCode());
        if (!oplusKeyguardVerifyManagerExImpl.checkSecurityMode(securityMode)) {
            KgdLogUtil.i(TAG, "checkFromLockPatternChecker() false, because securityMode");
            return;
        }
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        OplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$onCheckCallback$1 oplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$onCheckCallback$1 = new OplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$onCheckCallback$1();
        oplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$onCheckCallback$1.this$0 = oplusKeyguardVerifyManagerExImpl;
        oplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$onCheckCallback$1.$password = str;
        VarHandle.storeStoreFence();
        oplusKeyguardVerifyManagerExImpl.mRebootPattenCheckRetryTimes++;
        OplusUiOffloadThread companion = OplusUiOffloadThread.Companion.getInstance();
        OplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$1 oplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$1 = new OplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$1();
        oplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$1.this$0 = oplusKeyguardVerifyManagerExImpl;
        oplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$1.$securityMode = securityMode;
        oplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$1.$password = str;
        oplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$1.$userId = currentUser;
        oplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$1.$onCheckCallback = oplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$onCheckCallback$1;
        VarHandle.storeStoreFence();
        companion.submitOnThreadExecutor(oplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$1);
    }

    public static final void access$clearPendingLockCheck(OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl) {
        AsyncTask<?, ?, ?> asyncTask = oplusKeyguardVerifyManagerExImpl.mPendingLockCheck;
        if (asyncTask != null) {
            asyncTask.cancel(false);
        }
        oplusKeyguardVerifyManagerExImpl.mPendingLockCheck = null;
    }

    public static final void access$handleOnVerifyStateChanged(OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl) {
        if (oplusKeyguardVerifyManagerExImpl.mCallbacks.isEmpty()) {
            return;
        }
        for (WeakReference<OplusKeyguardVerifyManagerEx.VerifyResultCallback> weakReference : oplusKeyguardVerifyManagerExImpl.mCallbacks) {
            if (weakReference != null && weakReference.get() != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return;
            }
        }
    }

    public static final void access$onStrongAuthStateChanged(OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl, int i) {
        boolean z;
        KeyguardUpdateMonitor keyguardUpdateMonitor = oplusKeyguardVerifyManagerExImpl.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor == null) {
            keyguardUpdateMonitor = null;
        }
        int strongAuthForUser = keyguardUpdateMonitor.getStrongAuthTracker().getStrongAuthForUser(i);
        boolean zIsTrustUsuallyManaged = oplusKeyguardVerifyManagerExImpl.trustManager.isTrustUsuallyManaged(i);
        if (OplusMultiUserManager.getInstance().hasMultiSystemUser() && (KeyguardUpdateMonitor.getCurrentUser() == 0 || KeyguardUpdateMonitor.getCurrentUser() == OplusMultiUserManager.getInstance().getMultiSystemUserId())) {
            KeyguardUpdateMonitor keyguardUpdateMonitor2 = oplusKeyguardVerifyManagerExImpl.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor2 == null) {
                keyguardUpdateMonitor2 = null;
            }
            if (!keyguardUpdateMonitor2.isUnlockWithFacePossible()) {
                try {
                    int mainOrSubUserFingerprints = keyguardUpdateMonitor2.mOplusKeyguardUpdateMonitor.getMainOrSubUserFingerprints(i, OplusMultiUserFingerprintManager.getInstance().getEnrolledFingerprints(i, -1));
                    if (keyguardUpdateMonitor2.mFpm != null && !keyguardUpdateMonitor2.mFingerprintSensorProperties.isEmpty() && !keyguardUpdateMonitor2.isFingerprintDisabled(i) && keyguardUpdateMonitor2.mFpm.getEnrolledFingerprints(i) != null) {
                        if (keyguardUpdateMonitor2.mFpm.getEnrolledFingerprints(i).size() <= 0 || mainOrSubUserFingerprints <= 0) {
                        }
                    }
                } catch (RemoteException unused) {
                    Log.w("KeyguardUpdateMonitor", "isMultiUnlockWithFingerprintPossible exception");
                }
            }
        } else {
            KeyguardUpdateMonitor keyguardUpdateMonitor3 = oplusKeyguardVerifyManagerExImpl.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor3 == null) {
                keyguardUpdateMonitor3 = null;
            }
            z = keyguardUpdateMonitor3.isUnlockWithFacePossible() || keyguardUpdateMonitor3.isUnlockWithFingerprintPossible(i);
        }
        UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(", biometricEnable=", TAG, FloatList$$ExternalSyntheticOutline0.m("onStrongAuthStateChanged(), uIndex=", i, strongAuthForUser, ", strongAuth=", ", isTrust="), zIsTrustUsuallyManaged, z);
        if (strongAuthForUser == 0) {
            KeyguardUpdateMonitor keyguardUpdateMonitor4 = oplusKeyguardVerifyManagerExImpl.mKeyguardUpdateMonitor;
            (keyguardUpdateMonitor4 != null ? keyguardUpdateMonitor4 : null).updateFingerprintListeningState(2);
        }
        if (zIsTrustUsuallyManaged || z) {
            if ((strongAuthForUser & 16) != 0) {
                oplusKeyguardVerifyManagerExImpl.setIsStrongAuthTimeOut(i, true, false);
            } else if (strongAuthForUser == 0) {
                oplusKeyguardVerifyManagerExImpl.setIsStrongAuthTimeOut(i, false, false);
            }
        }
    }

    public static final void access$setSystemRebootWhenSetupWizardFinish(OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl) {
        KgdLogUtil.i(TAG, "Set isSystemRboot value true when SetupWizard finish");
        oplusKeyguardVerifyManagerExImpl.setIsSystemRebooted(false);
    }

    private final void setIsSystemRebooted(boolean z) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.mSp;
        SharedPreferences.Editor editorPutBoolean = (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) ? null : editorEdit.putBoolean(SP_KEY_IS_SYSTEM_REBOOTED, z);
        if (z) {
            if (editorPutBoolean != null) {
                editorPutBoolean.putBoolean(SP_KEY_IS_DISABLE_FBE_MODE, false);
            }
        } else if (editorPutBoolean != null) {
            editorPutBoolean.putBoolean(SP_KEY_NEED_VERIFY_ON_SYS_REBOOT, false);
        }
        if (editorPutBoolean != null) {
            editorPutBoolean.apply();
        }
    }

    public final void checkLockPatternSuccess() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences sharedPreferences = this.mSp;
        int i = 1;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutBoolean = editorEdit.putBoolean(SP_KEY_IS_DISABLE_FBE_MODE, true)) != null) {
            editorPutBoolean.apply();
        }
        this.lockPatternUtils.userPresent(KeyguardUpdateMonitor.getCurrentUser());
        setNeedVerifyPwdWhenSysRebooted(false);
        this.oplusKeyguardViewMediatorExImpl.resetStateLocked();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
        KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) this.keyguardViewMediator.get();
        keyguardViewMediator.mGoingAwayRequestedForUserId = keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId();
    }

    public final void checkRpmbWhenReboot() {
        if (!checkSecurityMode(null)) {
            KgdLogUtil.i(TAG, "checkRpmbWhenReboot() false, because securityMode");
            return;
        }
        this.mRebootGetPassRetryTimes++;
        OplusUiOffloadThread companion = OplusUiOffloadThread.Companion.getInstance();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.submitOnThreadExecutor(anonymousClass1);
    }

    public final void checkRpmbWhenRebootWithSP() {
        if (!checkSecurityMode(null)) {
            KgdLogUtil.i(TAG, "checkRpmbWhenRebootWithSP() false, because securityMode");
            return;
        }
        if (StorageManager.isCeStorageUnlocked(KeyguardUpdateMonitor.getCurrentUser())) {
            KgdLogUtil.i(TAG, "checkRpmbWhenRebootWithSP() return, because current user is already unlock");
            checkLockPatternSuccess();
            return;
        }
        this.mRebootGetPassRetryTimes++;
        OplusUiOffloadThread companion = OplusUiOffloadThread.Companion.getInstance();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(3);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.submitOnThreadExecutor(anonymousClass1);
    }

    public final boolean checkSecurityMode(KeyguardSecurityModel.SecurityMode securityMode) {
        if (securityMode == null) {
            securityMode = OplusKeyguardSecurityModel.INSTANCE.getSecurityMode(this.context, this.lockPatternUtils);
        }
        KgdLogUtil.i(TAG, "checkSecurityMode(), securityMode=" + securityMode);
        if (securityMode == KeyguardSecurityModel.SecurityMode.None) {
            return false;
        }
        switch (securityMode.ordinal()) {
        }
        return false;
    }

    public final void getCallbackIndex() {
        if (this.mCallbacks.isEmpty()) {
            return;
        }
        int size = this.mCallbacks.size();
        for (int i = 0; i < size; i++) {
            if (this.mCallbacks.get(i).get() != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return;
            }
        }
    }

    @Override // com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx
    public LockscreenCredential getCredential(KeyguardSecurityModel.SecurityMode securityMode, String str) {
        int i = securityMode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[securityMode.ordinal()];
        if (i != 1) {
            return i != 2 ? (i == 3 || i == 4 || i == 5 || i == 8) ? LockscreenCredential.createPinOrNone(str) : LockscreenCredential.createNone() : LockscreenCredential.createPasswordOrNone(str);
        }
        LockscreenCredential lockscreenCredentialCreatePattern = LockscreenCredential.createPattern(LockPatternUtils.byteArrayToPattern(str.getBytes(StandardCharsets.UTF_8)));
        lockscreenCredentialCreatePattern.getClass();
        return lockscreenCredentialCreatePattern;
    }

    public final void handleKeyguardDone() {
        KgdLogUtil.i(TAG, "handleKeyguardDone()");
        setIsSystemRebooted(false);
        KeyguardSecurityStatistic.INSTANCE.sendOnKeyguardUnlock(this.context);
        boolean zHasMessages = this.mRetryHandler.hasMessages(100);
        Handler handler = this.mRetryHandler;
        if (zHasMessages) {
            handler.removeMessages(100);
        } else if (handler.hasMessages(102)) {
            this.mRetryHandler.removeMessages(102);
        }
    }

    public final void handleSystemRebooted() {
        setIsSystemRebooted(true);
        ContentResolver contentResolver = this.context.getContentResolver();
        contentResolver.getClass();
        try {
            this.mSilentRebootTime = Settings.Global.getLong(contentResolver, SILENT_REBOOT_TIME);
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.e(TAG, "readRebootSysProperties, settings:silent_reboot not found!");
        }
        this.mSysRebootIntProp = SystemProperties.getInt(SYS_OPLUS_REBOOT, -1);
        this.mRebootMode = SystemProperties.getInt(KEYGUARD_RESTART_MODE, 0);
        String str = SystemProperties.get(RO_BOOT_MODE);
        Log.i(TAG, "readRebootSysProperties, mSysRebootIntPropertie=" + this.mSysRebootIntProp + ", mSilentRebootTime=" + this.mSilentRebootTime + ", mRebootMode=" + this.mRebootMode + ", bootMode=" + str);
        if (this.mSilentRebootTime > 0) {
            Settings.Global.putLong(contentResolver, SILENT_REBOOT_TIME, -1L);
            Settings.Secure.putInt(contentResolver, IS_SILIENT_REBOOT, 1);
        } else {
            Settings.Secure.putInt(contentResolver, IS_SILIENT_REBOOT, 0);
        }
        boolean z = this.mSysRebootIntProp > 0 && this.mSilentRebootTime <= 0 && this.mRebootMode != 1;
        if (z) {
            try {
                SystemProperties.set(KEYGUARD_RESTART_MODE, "1");
            } catch (Exception e) {
                KgdLogUtil.e(TAG, "handleSystemRebooted(), set rebootMode to SystemProperties as 1 error: " + e.getMessage(), e);
            }
        }
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor == null) {
            keyguardUpdateMonitor = null;
        }
        boolean z2 = keyguardUpdateMonitor.isUnlockWithFacePossible() || keyguardUpdateMonitor.isUnlockWithFingerprintPossible(currentUser);
        boolean zIsSecure = this.lockPatternUtils.isSecure(currentUser);
        KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.mKeyguardUpdateMonitor;
        boolean z3 = (keyguardUpdateMonitor2 != null ? keyguardUpdateMonitor2 : null).mDeviceProvisioned;
        if (needVerifyPwdWhenSysRebooted()) {
            KgdLogUtil.w(TAG, "handleSystemRebooted(), last reboot needVerify true, keep it.isNormalReboot:" + z);
            z = true;
        } else if (!z) {
            setNeedVerifyPwdWhenSysRebooted(true);
        } else if (this.lockPatternUtils.isLockScreenDisabled(KeyguardUpdateMonitor.getCurrentUser())) {
            setNeedVerifyPwdWhenSysRebooted(false);
        } else {
            setNeedVerifyPwdWhenSysRebooted(z3 || zIsSecure);
        }
        UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(", isSecure=", TAG, TextFieldImplKt$$ExternalSyntheticOutline0.m("handleSystemRebooted(), isBiometricUnlockEnable=", ", isNormalReboot=", ", isDeviceProvisioned=", z2, z), z3, zIsSecure);
        if ((!z || !needVerifyPwdWhenSysRebooted()) && zIsSecure && (z2 || !z)) {
            boolean zIsZero = this.lockPatternUtils.getLockoutEndTime(currentUser).isZero();
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("handleSystemRebooted(), shouldLockout=", TAG, !zIsZero);
            if (!zIsZero) {
                return;
            }
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isOplusRoR()) {
                checkRpmbWhenRebootWithSP();
            } else {
                checkRpmbWhenReboot();
            }
        }
        for (OplusKeyguardVerifyManagerEx.SystemRebootedStateChangedCallback systemRebootedStateChangedCallback : this.systemRebootChangeCallbacks) {
            Handler handler = this.mRetryHandler;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4);
            anonymousClass1.this$0 = systemRebootedStateChangedCallback;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
        }
        setNeedRetryRpmbCheckWhenUnlock(z && zIsSecure && needVerifyPwdWhenSysRebooted());
    }

    @Override // com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx
    public final boolean hasDisableFbeMode() {
        SharedPreferences sharedPreferences = this.mSp;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(SP_KEY_IS_DISABLE_FBE_MODE, false);
        }
        return false;
    }

    public void init(KeyguardUpdateMonitor keyguardUpdateMonitor) {
        int i = 0;
        this.mSp = this.context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0);
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor2 == null) {
                keyguardUpdateMonitor2 = null;
            }
            keyguardUpdateMonitor2.registerCallback(this.mUpdateMonitorCallback);
        } else {
            Handler mainHandler = SystemUIThreadUtil.getMainHandler();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            mainHandler.post(anonymousClass1);
        }
        this.syntheticPasswordManager.registerPasswordChangedCallback(this.passwordChangedCallback);
    }

    @Override // com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx
    public final boolean isStrongAuthTimeOut(int i) {
        SharedPreferences sharedPreferences = this.mSp;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.getBoolean(SP_KEY_IS_STRONG_AUTH_TIMEOUT + i, false);
    }

    @Override // com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx
    public final boolean isSystemReboot() {
        SharedPreferences sharedPreferences = this.mSp;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(SP_KEY_IS_SYSTEM_REBOOTED, false);
        }
        return false;
    }

    @Override // com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx
    public final boolean needVerify() {
        return needVerifyPwdWhenSysRebooted() || isStrongAuthTimeOut(KeyguardUpdateMonitor.getCurrentUser());
    }

    @Override // com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx
    public final boolean needVerifyPwdWhenSysRebooted() {
        SharedPreferences sharedPreferences = this.mSp;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(SP_KEY_NEED_VERIFY_ON_SYS_REBOOT, false);
        }
        return false;
    }

    public final void postRpmbCheckTask(RpmbCheckTask rpmbCheckTask, boolean z) {
        if (rpmbCheckTask == null || rpmbCheckTask.mUserId != 0) {
            return;
        }
        RpmbCheckTask rpmbCheckTask2 = this.mRpmbCheckTaskCache;
        if (rpmbCheckTask2 == null || !rpmbCheckTask.mLockscreenCredential.equals(rpmbCheckTask2.mLockscreenCredential) || rpmbCheckTask.mUserId != rpmbCheckTask2.mUserId || z) {
            this.mRpmbCheckTaskCache = rpmbCheckTask;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardVerifyManager-->".concat("postRpmbCheckTask(), " + rpmbCheckTask));
            }
            OplusUiOffloadThread.Companion.getInstance().submitOnThreadExecutor(rpmbCheckTask);
        }
    }

    @Override // com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx
    public void registerCallback(OplusKeyguardVerifyManagerEx.VerifyResultCallback verifyResultCallback) {
        getCallbackIndex();
        KgdLogUtil.i(TAG, "registerCallback(), " + verifyResultCallback);
        this.mCallbacks.add(new WeakReference<>(verifyResultCallback));
    }

    @Override // com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx
    public void registerSystemRebootedStateChangedCallback(OplusKeyguardVerifyManagerEx.SystemRebootedStateChangedCallback systemRebootedStateChangedCallback) {
        this.systemRebootChangeCallbacks.add(systemRebootedStateChangedCallback);
    }

    public final void setIsStrongAuthTimeOut(int i, boolean z, boolean z2) {
        SharedPreferences.Editor editorEdit;
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        if (!z2 && this.mKeyguardDoneType == 1 && i == currentUser && isStrongAuthTimeOut(KeyguardUpdateMonitor.getCurrentUser()) && !z) {
            KgdLogUtil.w(TAG, "setIsStrongAuthTimeOut(), biometric unlock, already timeout, return, uIndex=" + i);
            return;
        }
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(currentUser, TAG, OplusLockIconView$$ExternalSyntheticOutline0.m("setIsStrongAuthTimeOut(), isTimeout=", i, ", userId=", ", currentUserId=", z));
        SharedPreferences sharedPreferences = this.mSp;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        SharedPreferences.Editor editorPutBoolean = editorEdit.putBoolean(SP_KEY_IS_STRONG_AUTH_TIMEOUT + i, z);
        if (editorPutBoolean != null) {
            editorPutBoolean.apply();
        }
    }

    public final void setKeyguardDoneType(int i, int i2) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "setKeyguardDoneType(), type=", TAG);
        this.mKeyguardDoneType = i;
        if (i == 2) {
            setIsStrongAuthTimeOut(i2, false, true);
        }
    }

    @Override // com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx
    public void setNeedVerifyPwdWhenSysRebooted(boolean z) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences sharedPreferences = this.mSp;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutBoolean = editorEdit.putBoolean(SP_KEY_NEED_VERIFY_ON_SYS_REBOOT, z)) != null) {
            editorPutBoolean.apply();
        }
        this.mRetryHandler.removeMessages(101);
        this.mRetryHandler.sendMessage(this.mRetryHandler.obtainMessage(101, Boolean.valueOf(z)));
    }

    @Override // com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx
    public void unregisterCallback(OplusKeyguardVerifyManagerEx.VerifyResultCallback verifyResultCallback) {
        getCallbackIndex();
        KgdLogUtil.i(TAG, "unregisterCallback(), remove, index=-1, " + verifyResultCallback);
    }
}
