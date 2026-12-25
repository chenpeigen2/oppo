package com.android.systemui.log.echo;

import android.util.IndentingPrintWriter;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.echo.Outcome;
import com.android.systemui.statusbar.commandline.Flag;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import com.android.systemui.statusbar.commandline.SingleArgParamOptional;
import com.android.systemui.statusbar.commandline.Type;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.io.PrintWriter;
import java.util.Locale;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LogcatEchoTrackerCommand extends ParseableCommand {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(LogcatEchoTrackerCommand.class, "buffer", "getBuffer()Ljava/lang/String;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, LogcatEchoTrackerCommand.class, "tag", "getTag()Ljava/lang/String;", 0), new PropertyReference1Impl(LogcatEchoTrackerCommand.class, "clearAll", "getClearAll()Z", 0), new PropertyReference1Impl(LogcatEchoTrackerCommand.class, "list", "getList()Z", 0)};
    public static final Companion Companion = new Companion();
    public static final String ECHO_TRACKER_COMMAND_NAME = "echo";
    private final SingleArgParamOptional buffer$delegate;
    private final Flag clearAll$delegate;
    private final LogcatEchoTrackerDebug echoTracker;
    private final Flag list$delegate;
    private final SingleArgParamOptional tag$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LogcatEchoTrackerCommand(LogcatEchoTrackerDebug logcatEchoTrackerDebug) {
        super(ECHO_TRACKER_COMMAND_NAME, null);
        this.echoTracker = logcatEchoTrackerDebug;
        Type type = Type.INSTANCE;
        this.buffer$delegate = param("buffer", HangViewsConstants.JSON_ITEM_BLACK, "Modifies the echo level of a buffer. Use the form <name>:<level>, e.g. 'Foo:V'. Valid levels are V,D,I,W,E, and -. The - level clears any pre-existing override.", type.getString());
        this.tag$delegate = param("tag", HangViewsConstants.JSON_ITEM_TOTAL_AMOUNT, "Modifies the echo level of a tag. Use the form <name>:<level>, e.g. 'Foo:V'. Valid levels are V,D,I,W,E, and -. The - level clears any pre-existing override.", type.getString());
        this.clearAll$delegate = ParseableCommand.flag$default(this, "clear-all", "Removes all local echo level overrides", 2);
        this.list$delegate = ParseableCommand.flag$default(this, "list", "Lists all local echo level overrides", 2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static Outcome parseTagStructure(String str, EchoOverrideType echoOverrideType) {
        MatchResult matchResultMatchEntire = LogcatEchoTrackerCommandKt.OVERRIDE_PATTERN.matchEntire(str);
        if (matchResultMatchEntire == null) {
            return new Outcome.Failure("Cannot parse override format, must be `<name>:<level>`");
        }
        String str2 = matchResultMatchEntire.getGroupValues().get(1);
        String str3 = matchResultMatchEntire.getGroupValues().get(2);
        LogLevel logLevel = null;
        if (Intrinsics.areEqual(str3, "-")) {
            return new Outcome.Success(new ParsedOverride(echoOverrideType, str2, null));
        }
        String lowerCase = str3.toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case -1408208058:
                if (lowerCase.equals("assert")) {
                    logLevel = LogLevel.WTF;
                    break;
                }
                break;
            case 100:
                if (lowerCase.equals(HangViewsConstants.JSON_ITEM_INTERVAL)) {
                    logLevel = LogLevel.DEBUG;
                    break;
                }
                break;
            case 101:
                if (lowerCase.equals("e")) {
                    logLevel = LogLevel.ERROR;
                    break;
                }
                break;
            case 105:
                if (lowerCase.equals("i")) {
                    logLevel = LogLevel.INFO;
                    break;
                }
                break;
            case 118:
                if (lowerCase.equals("v")) {
                    logLevel = LogLevel.VERBOSE;
                    break;
                }
                break;
            case AFConstants.ACTION_DEVICE_ACCEPTED /* 119 */:
                if (lowerCase.equals(HangViewsConstants.JSON_ITEM_WHITE)) {
                    logLevel = LogLevel.WARNING;
                    break;
                }
                break;
            case 118057:
                if (lowerCase.equals("wtf")) {
                    logLevel = LogLevel.WTF;
                    break;
                }
                break;
            case 3237038:
                if (lowerCase.equals("info")) {
                    logLevel = LogLevel.INFO;
                    break;
                }
                break;
            case 3641990:
                if (lowerCase.equals("warn")) {
                    logLevel = LogLevel.WARNING;
                    break;
                }
                break;
            case 95458899:
                if (lowerCase.equals("debug")) {
                    logLevel = LogLevel.DEBUG;
                    break;
                }
                break;
            case 96784904:
                if (lowerCase.equals(LockScreenStatisticUtil.REPORT_ERROR)) {
                    logLevel = LogLevel.ERROR;
                    break;
                }
                break;
            case 351107458:
                if (lowerCase.equals("verbose")) {
                    logLevel = LogLevel.VERBOSE;
                    break;
                }
                break;
            case 1124446108:
                if (lowerCase.equals("warning")) {
                    logLevel = LogLevel.WARNING;
                    break;
                }
                break;
        }
        return logLevel == null ? new Outcome.Failure(Bundler$$ExternalSyntheticOutline0.m("Unrecognized level ", str3, ". Must be one of 'v,d,i,w,e,-'")) : new Outcome.Success(new ParsedOverride(echoOverrideType, str2, logLevel));
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public void execute(PrintWriter printWriter) {
        String buffer = getBuffer();
        String tag = getTag();
        if (buffer != null) {
            Outcome tagStructure = parseTagStructure(buffer, EchoOverrideType.BUFFER);
            if (tagStructure instanceof Outcome.Success) {
                ParsedOverride parsedOverride = (ParsedOverride) ((Outcome.Success) tagStructure).getValue();
                this.echoTracker.setEchoLevel(parsedOverride.getType(), parsedOverride.getName(), parsedOverride.getLevel());
                return;
            } else if (tagStructure instanceof Outcome.Failure) {
                printWriter.println(((Outcome.Failure) tagStructure).getMessage());
                return;
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
        }
        if (tag != null) {
            Outcome tagStructure2 = parseTagStructure(tag, EchoOverrideType.TAG);
            if (tagStructure2 instanceof Outcome.Success) {
                ParsedOverride parsedOverride2 = (ParsedOverride) ((Outcome.Success) tagStructure2).getValue();
                this.echoTracker.setEchoLevel(parsedOverride2.getType(), parsedOverride2.getName(), parsedOverride2.getLevel());
                return;
            } else if (tagStructure2 instanceof Outcome.Failure) {
                printWriter.println(((Outcome.Failure) tagStructure2).getMessage());
                return;
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
        }
        if (getClearAll()) {
            this.echoTracker.clearAllOverrides();
            return;
        }
        if (!getList()) {
            printWriter.println("You must specify one of --buffer, --tag, --list, or --clear-all");
            return;
        }
        for (LogcatEchoOverride logcatEchoOverride : this.echoTracker.listEchoOverrides()) {
            printWriter.print(StringsKt__StringsKt.padEnd(logcatEchoOverride.getType().toString(), 8, ' '));
            printWriter.print(StringsKt__StringsKt.padEnd(logcatEchoOverride.getLevel().toString(), 10, ' '));
            printWriter.print(logcatEchoOverride.getName());
            printWriter.println();
        }
    }

    public final String getBuffer() {
        return (String) this.buffer$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean getClearAll() {
        return this.clearAll$delegate.getValue((Object) this, $$delegatedProperties[2]).booleanValue();
    }

    public final boolean getList() {
        return this.list$delegate.getValue((Object) this, $$delegatedProperties[3]).booleanValue();
    }

    public final String getTag() {
        return (String) this.tag$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public void usage(IndentingPrintWriter indentingPrintWriter) {
        indentingPrintWriter.println("Usage:");
        indentingPrintWriter.println();
        indentingPrintWriter.println("echo -b MyBufferName:V    // Set echo level of a buffer to verbose");
        indentingPrintWriter.println("echo -t MyTagName:V       // Set echo level of a tag to verbose");
        indentingPrintWriter.println();
        indentingPrintWriter.println("echo -b MyBufferName:-    // Clear any echo overrides for a buffer");
        indentingPrintWriter.println("echo -t MyTagName:-       // Clear any echo overrides for a tag");
        indentingPrintWriter.println();
        indentingPrintWriter.println("echo --list               // List all current echo overrides");
        indentingPrintWriter.println("echo --clear-all          // Clear all echo overrides");
        indentingPrintWriter.println();
    }
}
