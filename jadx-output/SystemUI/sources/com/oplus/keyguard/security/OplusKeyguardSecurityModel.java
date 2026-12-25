package com.oplus.keyguard.security;

import android.content.Context;
import android.util.Log;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.OplusKeyguardStudySpace;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.Util;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardSecurityModel {
    public static final OplusKeyguardSecurityModel INSTANCE = new OplusKeyguardSecurityModel();
    private static final String TAG = "OplusKeyguardSecurityModel";

    public final KeyguardSecurityModel.SecurityMode getDeviceSecurityMode(Context context, LockPatternUtils lockPatternUtils) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        int activePasswordQuality = lockPatternUtils.getActivePasswordQuality(currentUser);
        if (OplusKeyguardStudySpace.Companion.getInstance().isClickStudySpace) {
            boolean normalDebug = LogUtil.getNormalDebug();
            KeyguardSecurityModel.SecurityMode securityMode = KeyguardSecurityModel.SecurityMode.STUDY_SPACE;
            if (normalDebug && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardSecurityModel-->".concat("getSecurityMode security=" + securityMode));
            }
            return securityMode;
        }
        KeyguardSecurityModel.SecurityMode securityMode2 = KeyguardSecurityModel.SecurityMode.None;
        if (activePasswordQuality == 0) {
            return securityMode2;
        }
        if (activePasswordQuality == 65536) {
            return KeyguardSecurityModel.SecurityMode.Pattern;
        }
        if (activePasswordQuality != 131072 && activePasswordQuality != 196608) {
            return (activePasswordQuality == 262144 || activePasswordQuality == 327680 || activePasswordQuality == 393216 || activePasswordQuality == 524288) ? KeyguardSecurityModel.SecurityMode.Password : securityMode2;
        }
        context.getClass();
        int numericPwdLength = KeyguardPasswordUtils.getNumericPwdLength(context, currentUser);
        return numericPwdLength == 4 ? KeyguardSecurityModel.SecurityMode.PINFour : numericPwdLength == 6 ? KeyguardSecurityModel.SecurityMode.PINSix : KeyguardSecurityModel.SecurityMode.PIN;
    }

    public final KeyguardSecurityModel.SecurityMode getSecurityMode(Context context, LockPatternUtils lockPatternUtils) {
        KeyguardSecurityModel.SecurityMode securityModeInSimCard = getSecurityModeInSimCard(context);
        KeyguardSecurityModel.SecurityMode securityMode = KeyguardSecurityModel.SecurityMode.None;
        if (securityModeInSimCard == securityMode) {
            return LockDeadUtil.isUseKeyguardLockDeadView(context) ? KeyguardSecurityModel.SecurityMode.LOCK_DEAD : (!Util.isChildrenOrStudyCenterMode() || KeyguardUtils.Companion.isSystemFbeMode(context)) ? getDeviceSecurityMode(context, lockPatternUtils) : securityMode;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("getSecurityMode securityMode:", securityModeInSimCard.name(), "OplusKeyguardSecurityModel-->", "SystemUi--Keyguard");
        }
        return securityModeInSimCard;
    }

    public final KeyguardSecurityModel.SecurityMode getSecurityModeInSimCard(Context context) {
        SimStateHelper companion = SimStateHelper.Companion.getInstance(context);
        if (companion.getSecurityMode() == KeyguardSecurityModel.SecurityMode.Invalid) {
            KgdLogUtil.i(TAG, "getSecurityMode");
            companion.setSecurityMode();
        }
        return companion.getSecurityMode();
    }
}
