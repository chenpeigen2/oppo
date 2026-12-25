package com.android.systemui.sensorprivacy;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.StatusBarManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.SensorPrivacyManager;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.internal.util.FrameworkStatsLog;
import com.android.settingslib.oplus.IntentUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.sensorprivacy.SensorUseDialogDelegate;
import com.android.systemui.statusbar.OplusStatusBarDependencyEx;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SensorUseStartedActivity extends Activity implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {
    public static final Companion Companion = new Companion();
    private final Handler bgHandler;
    private final KeyguardDismissUtil keyguardDismissUtil;
    private final KeyguardStateController keyguardStateController;
    private AlertDialog mDialog;
    private final IndividualSensorPrivacyController sensorPrivacyController;
    private IndividualSensorPrivacyController.Callback sensorPrivacyListener;
    private final SensorUseDialogDelegate.Factory sensorUseDialogDelegateFactory;
    public String sensorUsePackageName;
    public boolean unsuppressImmediately;
    public int sensor = -1;
    private final KFunction mBackCallback = new SensorUseStartedActivity$mBackCallback$1(0, this, SensorUseStartedActivity.class, "onBackInvoked", "onBackInvoked()V", 0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.sensorprivacy.SensorUseStartedActivity$onClick$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ SensorUseStartedActivity this$0;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            SensorUseStartedActivity sensorUseStartedActivity = this.this$0;
            Handler handler = sensorUseStartedActivity.bgHandler;
            RunnableC15841 runnableC15841 = new RunnableC15841(1);
            runnableC15841.this$0 = sensorUseStartedActivity;
            VarHandle.storeStoreFence();
            handler.postDelayed(runnableC15841, 200L);
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.sensorprivacy.SensorUseStartedActivity$onStop$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class RunnableC15841 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SensorUseStartedActivity this$0;

        public /* synthetic */ RunnableC15841(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.setSuppressed(false);
                    break;
                default:
                    SensorUseStartedActivity sensorUseStartedActivity = this.this$0;
                    Companion companion = SensorUseStartedActivity.Companion;
                    sensorUseStartedActivity.disableSensorPrivacy();
                    String str = this.this$0.sensorUsePackageName;
                    if (str == null) {
                        str = null;
                    }
                    FrameworkStatsLog.write(382, 1, str);
                    break;
            }
        }
    }

    public SensorUseStartedActivity(IndividualSensorPrivacyController individualSensorPrivacyController, KeyguardStateController keyguardStateController, KeyguardDismissUtil keyguardDismissUtil, Handler handler, SensorUseDialogDelegate.Factory factory) {
        this.sensorPrivacyController = individualSensorPrivacyController;
        this.keyguardStateController = keyguardStateController;
        this.keyguardDismissUtil = keyguardDismissUtil;
        this.bgHandler = handler;
        this.sensorUseDialogDelegateFactory = factory;
    }

    @SuppressLint({"WrongConstant"})
    private final void setExpandEnabled(boolean z) {
        Object systemService = getSystemService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR);
        StatusBarManager statusBarManager = systemService instanceof StatusBarManager ? (StatusBarManager) systemService : null;
        if (z) {
            if (statusBarManager != null) {
                statusBarManager.disable(0);
            }
        } else if (statusBarManager != null) {
            statusBarManager.disable(OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSuppressed(boolean z) {
        int i = this.sensor;
        IndividualSensorPrivacyController individualSensorPrivacyController = this.sensorPrivacyController;
        if (i != Integer.MAX_VALUE) {
            IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = (IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController;
            individualSensorPrivacyControllerImpl.mSensorPrivacyManager.suppressSensorPrivacyReminders(i, z, individualSensorPrivacyControllerImpl.mUserTracker.getUserId());
        } else {
            IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl2 = (IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController;
            individualSensorPrivacyControllerImpl2.mSensorPrivacyManager.suppressSensorPrivacyReminders(1, z, individualSensorPrivacyControllerImpl2.mUserTracker.getUserId());
            IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl3 = (IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController;
            individualSensorPrivacyControllerImpl3.mSensorPrivacyManager.suppressSensorPrivacyReminders(2, z, individualSensorPrivacyControllerImpl3.mUserTracker.getUserId());
        }
    }

    public final void disableSensorPrivacy() {
        int i = this.sensor;
        IndividualSensorPrivacyController individualSensorPrivacyController = this.sensorPrivacyController;
        if (i == Integer.MAX_VALUE) {
            ((IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController).setSensorBlocked(3, 1, false);
            ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).setSensorBlocked(3, 2, false);
        } else {
            ((IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController).setSensorBlocked(3, i, false);
        }
        this.unsuppressImmediately = true;
        setResult(-1);
    }

    public final boolean isCameraBlocked(String str) {
        boolean zHasSystemFeature = getPackageManager().hasSystemFeature("android.hardware.type.automotive");
        IndividualSensorPrivacyController individualSensorPrivacyController = this.sensorPrivacyController;
        return zHasSystemFeature ? ((IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController).mSensorPrivacyManager.isCameraPrivacyEnabled(str) : ((IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController).isSensorBlocked(2);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onClick(android.content.DialogInterface r5, int r6) {
        /*
            r4 = this;
            r5 = -2
            r0 = 0
            r1 = 382(0x17e, float:5.35E-43)
            r2 = 0
            if (r6 == r5) goto L41
            r5 = -1
            if (r6 == r5) goto Lb
            goto L4d
        Lb:
            com.android.systemui.statusbar.policy.IndividualSensorPrivacyController r5 = r4.sensorPrivacyController
            com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl r5 = (com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl) r5
            android.hardware.SensorPrivacyManager r5 = r5.mSensorPrivacyManager
            boolean r5 = r5.requiresAuthentication()
            r6 = 1
            if (r5 == 0) goto L34
            com.android.systemui.statusbar.policy.KeyguardStateController r5 = r4.keyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r5 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r5
            boolean r3 = r5.mSecure
            if (r3 == 0) goto L34
            boolean r5 = r5.mShowing
            if (r5 == 0) goto L34
            com.android.systemui.statusbar.phone.KeyguardDismissUtil r5 = r4.keyguardDismissUtil
            com.android.systemui.sensorprivacy.SensorUseStartedActivity$onClick$1 r0 = new com.android.systemui.sensorprivacy.SensorUseStartedActivity$onClick$1
            r0.<init>()
            r0.this$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.executeWhenUnlocked(r0, r2, r6)
            goto L4d
        L34:
            r4.disableSensorPrivacy()
            java.lang.String r5 = r4.sensorUsePackageName
            if (r5 != 0) goto L3c
            goto L3d
        L3c:
            r0 = r5
        L3d:
            com.android.internal.util.FrameworkStatsLog.write(r1, r6, r0)
            goto L4d
        L41:
            r4.unsuppressImmediately = r2
            java.lang.String r5 = r4.sensorUsePackageName
            if (r5 != 0) goto L48
            goto L49
        L48:
            r0 = r5
        L49:
            r5 = 2
            com.android.internal.util.FrameworkStatsLog.write(r1, r5, r0)
        L4d:
            r4.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.sensorprivacy.SensorUseStartedActivity.onClick(android.content.DialogInterface, int):void");
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = 1;
        setShowWhenLocked(true);
        int i2 = 0;
        setFinishOnTouchOutside(false);
        setResult(0);
        String stringExtra = IntentUtils.getStringExtra(getIntent(), "android.intent.extra.PACKAGE_NAME");
        if (stringExtra == null) {
            return;
        }
        this.sensorUsePackageName = stringExtra;
        if (IntentUtils.getBooleanExtra(SensorPrivacyManager.EXTRA_ALL_SENSORS, getIntent(), false)) {
            this.sensor = Integer.MAX_VALUE;
            SensorUseStartedActivity$onCreate$callback$1 sensorUseStartedActivity$onCreate$callback$1 = new SensorUseStartedActivity$onCreate$callback$1(i2);
            sensorUseStartedActivity$onCreate$callback$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.sensorPrivacyListener = sensorUseStartedActivity$onCreate$callback$1;
            ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).addCallback(sensorUseStartedActivity$onCreate$callback$1);
            if (!((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).isSensorBlocked(1)) {
                String str = this.sensorUsePackageName;
                if (!isCameraBlocked(str != null ? str : null)) {
                    finish();
                    return;
                }
            }
        } else {
            int intExtra = IntentUtils.getIntExtra(-1, SensorPrivacyManager.EXTRA_SENSOR, getIntent());
            if (intExtra == -1) {
                finish();
                return;
            }
            this.sensor = intExtra;
            SensorUseStartedActivity$onCreate$callback$1 sensorUseStartedActivity$onCreate$callback$12 = new SensorUseStartedActivity$onCreate$callback$1(i);
            sensorUseStartedActivity$onCreate$callback$12.this$0 = this;
            VarHandle.storeStoreFence();
            this.sensorPrivacyListener = sensorUseStartedActivity$onCreate$callback$12;
            ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).addCallback(sensorUseStartedActivity$onCreate$callback$12);
            if (this.sensor == 2) {
                String str2 = this.sensorUsePackageName;
                if (!isCameraBlocked(str2 != null ? str2 : null)) {
                    finish();
                    return;
                }
            }
            if (this.sensor == 1 && !((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).isSensorBlocked(1)) {
                finish();
                return;
            }
        }
        AlertDialog alertDialogCreateOplusSensorUseDialog = ((OplusStatusBarDependencyEx) DependencyEx.sDependency.getDependency(OplusStatusBarDependencyEx.class)).getOplusSensorUseStartedActivityEx().createOplusSensorUseDialog(this, this.sensor, this, this);
        this.mDialog = alertDialogCreateOplusSensorUseDialog;
        alertDialogCreateOplusSensorUseDialog.getClass();
        alertDialogCreateOplusSensorUseDialog.show();
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new SensorUseStartedActivity$sam$android_window_OnBackInvokedCallback$0((Function0) this.mBackCallback));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        IndividualSensorPrivacyController.Callback callback = this.sensorPrivacyListener;
        if (callback != null) {
            ((IndividualSensorPrivacyControllerImpl) this.sensorPrivacyController).removeCallback(callback);
        }
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(new SensorUseStartedActivity$sam$android_window_OnBackInvokedCallback$0((Function0) this.mBackCallback));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        boolean zIsChangingConfigurations = isChangingConfigurations();
        boolean zIsFinishing = isFinishing();
        boolean zIsDestroyed = isDestroyed();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onDismiss isChangingConfigurations:", " isFinishing:", " isDestroyed:", zIsChangingConfigurations, zIsFinishing);
        sbM.append(zIsDestroyed);
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "SensorUseStartedActivity", sbM.toString(), null, 8);
        if (isFinishing() || isDestroyed()) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        setIntent(intent);
        recreate();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        setExpandEnabled(true);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        setExpandEnabled(false);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        setSuppressed(true);
        this.unsuppressImmediately = false;
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        int i = 0;
        if (this.unsuppressImmediately) {
            setSuppressed(false);
            return;
        }
        Handler handler = this.bgHandler;
        RunnableC15841 runnableC15841 = new RunnableC15841(i);
        runnableC15841.this$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(runnableC15841, 2000L);
    }
}
