package com.android.systemui.statusbar;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.IndentingPrintWriter;
import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.util.DumpUtilsKt;
import com.google.android.collect.Lists;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OlockStateUtil implements Dumpable {
    public static final String FINGERPRINT_UNLOCK_SWITCH = "oplus_customize_fingerprint_unlock_switch";
    public static final String OLOCK_BROADST_TEST = "com.olock.ACTION_SAFE_MODE_BROADCAST";
    public static final String OLOCK_METHOD_GET_SECURITY_LOCK_MODE = "get_security_lock_mode";
    public static final String OLOCK_SAFECENTER_AUTHORITY = "com.oplus.safecenter.provider.security_lock";
    public static final String OLOCK_SAFECENTER_AUTHORITY_CONTENT = "content://com.oplus.safecenter.provider.security_lock";
    public static final String OLOCK_SAFECENTER_XML_PATH_CALL = "safecenter/call_olock_status_settings.xml";
    public static final String OLOCK_SAFECENTER_XML_PATH_SIM = "safecenter/sim_olock_status_settings.xml";
    public static final String OPLUS_INTENT_ACTION_OLOCK_REQUEST_TO_UNLOCK = "oplus.intent.action.olock.REQUEST_TO_UNLOCK";
    public static final String OPLUS_INTENT_ACTION_OLOCK_VERIFY_INFO_TO_UNLOCK = "oplus.intent.action.olock.VERIFY_INFO_TO_UNLOCK";
    public static final String PACKAGE_OPLUS_SAFECENTER = "com.oplus.safecenter";
    private static final String TAG = "OlockStateUtil";
    public static final String TURN_OFF_SECURITY_LOCK_MODE = "turn_off_security_lock_mode";
    public static volatile boolean isCallLockSwitchOpen = false;
    public static volatile boolean isInOlockHomePage = false;
    public static volatile boolean isNeedResetLockOut = true;
    public static volatile boolean isNeedShowFingerprint;
    public static volatile boolean isSafeSupportPersonVerifyIntent;
    public static volatile boolean isSimLockSwitchOpen;
    public static volatile int lockoutMode;
    public static volatile int olockTriggerMode;
    public static volatile boolean safeModeEnable;
    public static final OlockStateUtil INSTANCE = new OlockStateUtil();
    private static final ArrayList<IOlockStateChangedCallback> callbacks = Lists.newArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface IOlockStateChangedCallback {
        void onOlockStateChanged(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.OlockStateUtil$callSafeCenterExitSafeMode$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;

        @Override // java.lang.Runnable
        public final void run() {
            Object objM10817constructorimpl;
            OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(this.$context.getContentResolver().call(Uri.parse(OlockStateUtil.OLOCK_SAFECENTER_AUTHORITY_CONTENT), OlockStateUtil.TURN_OFF_SECURITY_LOCK_MODE, (String) null, (Bundle) null));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("olock_systemui Fail to callSafeCenterExitSafeMode e:", thM10818exceptionOrNullimpl.getMessage(), OlockStateUtil.TAG);
            }
        }
    }

    public static final void callSafeCenterExitSafeMode(Context context) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a A[Catch: all -> 0x0087, TryCatch #2 {all -> 0x0087, blocks: (B:30:0x0073, B:32:0x007a, B:37:0x008c, B:38:0x0097), top: B:49:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c A[Catch: all -> 0x0087, TryCatch #2 {all -> 0x0087, blocks: (B:30:0x0073, B:32:0x007a, B:37:0x008c, B:38:0x0097), top: B:49:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int callSafeCenterGetSafeMode(android.content.Context r6) {
        /*
            java.lang.String r0 = "1"
            r1 = 0
            java.lang.String r2 = "safecenter/call_olock_status_settings.xml"
            java.lang.String r2 = com.oplus.settings.OplusSettings.readConfigString(r6, r2, r1)     // Catch: java.lang.Throwable -> L17
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)     // Catch: java.lang.Throwable -> L17
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L15
            java.lang.Object r3 = kotlin.Result.m10817constructorimpl(r3)     // Catch: java.lang.Throwable -> L15
            goto L21
        L15:
            r3 = move-exception
            goto L19
        L17:
            r3 = move-exception
            r2 = r1
        L19:
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m10817constructorimpl(r3)
        L21:
            java.lang.Throwable r3 = kotlin.Result.m10818exceptionOrNullimpl(r3)
            java.lang.String r4 = "OlockStateUtil"
            if (r3 == 0) goto L33
            java.lang.String r3 = r3.getMessage()
            java.lang.String r5 = "olock_systemui Fail to readConfigString call e:"
            com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m(r5, r3, r4)
        L33:
            java.lang.String r3 = "safecenter/sim_olock_status_settings.xml"
            java.lang.String r3 = com.oplus.settings.OplusSettings.readConfigString(r6, r3, r1)     // Catch: java.lang.Throwable -> L47
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)     // Catch: java.lang.Throwable -> L47
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L45
            java.lang.Object r3 = kotlin.Result.m10817constructorimpl(r3)     // Catch: java.lang.Throwable -> L45
            goto L51
        L45:
            r3 = move-exception
            goto L49
        L47:
            r3 = move-exception
            r0 = r1
        L49:
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m10817constructorimpl(r3)
        L51:
            java.lang.Throwable r3 = kotlin.Result.m10818exceptionOrNullimpl(r3)
            if (r3 == 0) goto L61
            java.lang.String r3 = r3.getMessage()
            java.lang.String r5 = "olock_systemui Fail to readConfigString sim e:"
            com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m(r5, r3, r4)
        L61:
            com.android.systemui.statusbar.OlockStateUtil.isSimLockSwitchOpen = r0
            com.android.systemui.statusbar.OlockStateUtil.isCallLockSwitchOpen = r2
            java.lang.String r3 = "olock_systemui isSafeCenterSupportOlock Call:"
            java.lang.String r5 = " SIM:"
            com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0.m(r3, r5, r4, r2, r0)
            if (r2 != 0) goto L73
            if (r0 == 0) goto L72
            goto L73
        L72:
            return r1
        L73:
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch: java.lang.Throwable -> L87
            r0 = 0
            if (r6 == 0) goto L89
            java.lang.String r2 = "content://com.oplus.safecenter.provider.security_lock"
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.Throwable -> L87
            java.lang.String r3 = "get_security_lock_mode"
            android.os.Bundle r6 = r6.call(r2, r3, r0, r0)     // Catch: java.lang.Throwable -> L87
            goto L8a
        L87:
            r6 = move-exception
            goto La5
        L89:
            r6 = r0
        L8a:
            if (r6 == 0) goto L97
            java.lang.String r0 = "status"
            int r6 = r6.getInt(r0)     // Catch: java.lang.Throwable -> L87
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L87
        L97:
            r0.getClass()     // Catch: java.lang.Throwable -> L87
            int r1 = r0.intValue()     // Catch: java.lang.Throwable -> L87
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L87
            java.lang.Object r6 = kotlin.Result.m10817constructorimpl(r6)     // Catch: java.lang.Throwable -> L87
            goto Lad
        La5:
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m10817constructorimpl(r6)
        Lad:
            java.lang.Throwable r6 = kotlin.Result.m10818exceptionOrNullimpl(r6)
            if (r6 == 0) goto Lbd
            java.lang.String r6 = r6.getMessage()
            java.lang.String r0 = "olock_systemui Fail to callSafeCenterGetSafeMode e:"
            com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m(r0, r6, r4)
        Lbd:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.OlockStateUtil.callSafeCenterGetSafeMode(android.content.Context):int");
    }

    public static final boolean firstGetIsSafeSupportPersonVerifyIntent(Context context) {
        return context.getPackageManager().resolveActivity(new Intent(OPLUS_INTENT_ACTION_OLOCK_VERIFY_INFO_TO_UNLOCK), OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != null;
    }

    public static final Intent getSafeVerifyIntent(Context context) {
        Intent intent = new Intent(OPLUS_INTENT_ACTION_OLOCK_REQUEST_TO_UNLOCK);
        if (isSafeSupportPersonVerifyIntent) {
            KgdLogUtil.i(TAG, "olock_systemui isSafeSupportPersonVerifyIntent");
            intent.setAction(OPLUS_INTENT_ACTION_OLOCK_VERIFY_INFO_TO_UNLOCK);
        }
        intent.setPackage("com.oplus.safecenter");
        intent.addFlags(268435456);
        return intent;
    }

    public static final boolean isFingerprintSwitchOn(Context context) {
        if (context == null) {
            KgdLogUtil.w(TAG, "olock_systemui isFingerprintSwitchOn context is null");
            return false;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportFpUnlock()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OlockStateUtil-->olock_systemui isFingerprintSwitchOn fp unlock is not support");
            }
            return false;
        }
        int secureIntValue = MultiUserContentHelper.Companion.getSecureIntValue(context, "oplus_customize_fingerprint_unlock_switch", -1);
        boolean z = secureIntValue == 1;
        KgdLogUtil.i(TAG, "olock_systemui isFingerprintSwitchOn = " + z + " , state = " + secureIntValue);
        return z;
    }

    public static final boolean isSafeCenterProviderExist(Context context) {
        return context.getPackageManager().resolveContentProvider(OLOCK_SAFECENTER_AUTHORITY, 0) != null;
    }

    public static final void notifyOlockStateChanged() {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("olock_systemui notifyOlockStateChanged: safeModeEnable=", TAG, safeModeEnable);
        ArrayList<IOlockStateChangedCallback> arrayList = callbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            IOlockStateChangedCallback iOlockStateChangedCallback = arrayList.get(i);
            i++;
            iOlockStateChangedCallback.onOlockStateChanged(safeModeEnable);
        }
    }

    public static final void olockStateToStart(Integer num) {
        KgdLogUtil.i(TAG, "olock_systemui get safemode success: " + num);
        safeModeEnable = true;
        isInOlockHomePage = true;
        olockTriggerMode = num != null ? num.intValue() : 1;
        isNeedShowFingerprint = false;
        lockoutMode = 0;
        notifyOlockStateChanged();
    }

    public static final void registerCallback(IOlockStateChangedCallback iOlockStateChangedCallback) {
        callbacks.add(iOlockStateChangedCallback);
    }

    public static final void startOlockAppealActivity(Context context) {
        Object objM10817constructorimpl;
        try {
            context.startActivity(getSafeVerifyIntent(context));
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("olock_systemui Fail to startOlockAppealActivity e:", thM10818exceptionOrNullimpl.getMessage(), TAG);
        }
    }

    public static final void unRegisterCallback(IOlockStateChangedCallback iOlockStateChangedCallback) {
        ArrayList<IOlockStateChangedCallback> arrayList = callbacks;
        if (arrayList.contains(iOlockStateChangedCallback)) {
            arrayList.remove(iOlockStateChangedCallback);
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("OlockStateUtil:");
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.increaseIndent();
        ExpandHelper$$ExternalSyntheticOutline0.m("safeModeEnable=", safeModeEnable, indentingPrintWriterAsIndenting);
        ExpandHelper$$ExternalSyntheticOutline0.m("isSafeSupportPersonVerifyIntent=", isSafeSupportPersonVerifyIntent, indentingPrintWriterAsIndenting);
        ExpandHelper$$ExternalSyntheticOutline0.m("isSimLockSwitchOpen=", isSimLockSwitchOpen, indentingPrintWriterAsIndenting);
        ExpandHelper$$ExternalSyntheticOutline0.m("isCallLockSwitchOpen=", isCallLockSwitchOpen, indentingPrintWriterAsIndenting);
    }

    public final int getLockoutMode() {
        return lockoutMode;
    }

    public final int getOlockTriggerMode() {
        return olockTriggerMode;
    }

    public final boolean getSafeModeEnable() {
        return safeModeEnable;
    }

    public final void setCallLockSwitchOpen(boolean z) {
        isCallLockSwitchOpen = z;
    }

    public final void setFirstInOlcok(boolean z) {
    }

    public final void setInOlockHomePage(boolean z) {
        isInOlockHomePage = z;
    }

    public final void setLockoutMode(int i) {
        lockoutMode = i;
    }

    public final void setNeedResetLockOut(boolean z) {
        isNeedResetLockOut = z;
    }

    public final void setNeedShowFingerprint(boolean z) {
        isNeedShowFingerprint = z;
    }

    public final void setOlockTriggerMode(int i) {
        olockTriggerMode = i;
    }

    public final void setSafeModeEnable(boolean z) {
        safeModeEnable = z;
    }

    public final void setSafeSupportPersonVerifyIntent(boolean z) {
        isSafeSupportPersonVerifyIntent = z;
    }

    public final void setSimLockSwitchOpen(boolean z) {
        isSimLockSwitchOpen = z;
    }
}
