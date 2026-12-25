package com.oplus.systemui.notification.lockscreen.config;

import android.os.SystemProperties;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CapsuleDebug {
    private static final String DEBUG_LOG_SWITCH_ITEM_VIEW_UPDATER = "debug.capsule.log.switch.itemViewUpdater";
    private static final String DEBUG_PROP_CAPSULE_PIN_DURATION = "debug.capsule.pin.duration";
    private static final String DEBUG_PROP_CAPSULE_PIN_EXTENSION_DURATION = "debug.capsule.pin.extension.duration";
    private static final String DEBUG_PROP_REMIND_BY_ORDER = "debug.capsule.pin.remindByOrder";
    public static final CapsuleDebug INSTANCE = new CapsuleDebug();
    private static final Lazy logSwitchItemViewUpdate$delegate = LazyKt__LazyJVMKt.lazy(new CapsuleDebug$$ExternalSyntheticLambda0());

    public final Long getCapsulePinDuration(long j) {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Long.valueOf(Math.min(SystemProperties.getLong(DEBUG_PROP_CAPSULE_PIN_DURATION, j), j)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        return (Long) objM10817constructorimpl;
    }

    public final Long getCapsulePinExtensionDuration(long j) {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Long.valueOf(Math.min(SystemProperties.getLong(DEBUG_PROP_CAPSULE_PIN_EXTENSION_DURATION, j), j)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        return (Long) objM10817constructorimpl;
    }

    public final boolean getLogSwitchItemViewUpdate() {
        return ((Boolean) logSwitchItemViewUpdate$delegate.getValue()).booleanValue();
    }

    public final boolean getRemindCardByOrder() {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(SystemProperties.getBoolean(DEBUG_PROP_REMIND_BY_ORDER, false)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }
}
