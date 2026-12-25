package com.android.systemui.customization.clocks;

import android.annotation.SuppressLint;
import android.icu.util.TimeZone;
import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogcatOnlyMessageBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.keyguard.ui.clocks.TimeFormatKind;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.Locale;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ClockLogger extends Logger {
    public float loggedAlpha;
    private final View view;
    public static final Companion Companion = new Companion();
    private static final LogcatOnlyMessageBuffer DEFAULT_MESSAGE_BUFFER = new LogcatOnlyMessageBuffer(LogLevel.INFO);
    private static final LogcatOnlyMessageBuffer DEBUG_MESSAGE_BUFFER = new LogcatOnlyMessageBuffer(LogLevel.DEBUG);

    @SuppressLint({"StaticFieldLeak"})
    private static final ClockLogger INIT_LOGGER = new ClockLogger(null, new LogcatOnlyMessageBuffer(LogLevel.ERROR), "CLOCK_INIT");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String escapeTime(String str) {
            if (str != null) {
                return StringsKt__StringsJVMKt.replace(str, OplusKeyguardSimInputViewController.LINE_BREAKS, "\\n", false);
            }
            return null;
        }

        public final LogcatOnlyMessageBuffer getDEBUG_MESSAGE_BUFFER() {
            return ClockLogger.DEBUG_MESSAGE_BUFFER;
        }

        public final LogcatOnlyMessageBuffer getDEFAULT_MESSAGE_BUFFER() {
            return ClockLogger.DEFAULT_MESSAGE_BUFFER;
        }

        public final ClockLogger getINIT_LOGGER() {
            return ClockLogger.INIT_LOGGER;
        }

        public final String getVisText(int i) {
            return i != 0 ? i != 4 ? i != 8 ? String.valueOf(i) : "GONE" : "INVISIBLE" : "VISIBLE";
        }
    }

    public ClockLogger(View view, MessageBuffer messageBuffer, String str) {
        super(messageBuffer, str);
        this.view = view;
        this.loggedAlpha = 1000.0f;
    }

    public static final String escapeTime(String str) {
        return Companion.escapeTime(str);
    }

    public static final String getVisText(int i) {
        return Companion.getVisText(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setAlpha$lambda$16(LogMessage logMessage) {
        return "setAlpha(" + logMessage.getDouble1() + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setVisibility$lambda$14(LogMessage logMessage) {
        return Bundler$$ExternalSyntheticOutline0.m("setVisibility(", Companion.getVisText(logMessage.getInt1()), ")");
    }

    public final void onDraw(String str) {
        ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(0);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
        if (str == null) {
            str = "";
        }
        logMessageObtain.setStr1(str);
        getBuffer().commit(logMessageObtain);
    }

    public final void onLocaleChanged(Locale locale) {
        ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(5);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(String.valueOf(locale));
        getBuffer().commit(logMessageObtain);
    }

    public final void onTimeFormatChanged(TimeFormatKind timeFormatKind) {
        ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(3);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(String.valueOf(timeFormatKind));
        getBuffer().commit(logMessageObtain);
    }

    public final void onTimeZoneChanged(TimeZone timeZone) {
        ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(6);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(String.valueOf(timeZone));
        getBuffer().commit(logMessageObtain);
    }

    public final void onViewAdded(View view) {
        ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(1);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
        String simpleName = Reflection.getOrCreateKotlinClass(view.getClass()).getSimpleName();
        simpleName.getClass();
        logMessageObtain.setStr1(simpleName);
        logMessageObtain.setInt1(view.getId());
        getBuffer().commit(logMessageObtain);
    }

    public final void setAlpha(float f) {
        if (Math.abs(this.loggedAlpha - f) >= ((f <= 0.0f || f >= 1.0f) ? 0.001f : 0.5f)) {
            this.loggedAlpha = f;
            LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, new ClockLogger$$ExternalSyntheticLambda0(8), null);
            logMessageObtain.setDouble1(f);
            getBuffer().commit(logMessageObtain);
        }
    }

    public final void setVisibility(int i) {
        View view = this.view;
        if (view == null || i != view.getVisibility()) {
            ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(7);
            LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
            logMessageObtain.setInt1(i);
            getBuffer().commit(logMessageObtain);
        }
    }

    public final void updateAxes(String str, String str2, boolean z) {
        ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(4);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.INFO, clockLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setBool1(z);
        getBuffer().commit(logMessageObtain);
    }

    public final void onDraw(String str, String str2) {
        ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(2);
        LogMessage logMessageObtain = getBuffer().obtain(getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        getBuffer().commit(logMessageObtain);
    }
}
