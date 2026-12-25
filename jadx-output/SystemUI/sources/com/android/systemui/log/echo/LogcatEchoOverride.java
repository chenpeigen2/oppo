package com.android.systemui.log.echo;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LogcatEchoOverride {
    private final LogLevel level;
    private final String name;
    private final EchoOverrideType type;

    public LogcatEchoOverride(EchoOverrideType echoOverrideType, String str, LogLevel logLevel) {
        this.type = echoOverrideType;
        this.name = str;
        this.level = logLevel;
    }

    public final EchoOverrideType component1() {
        return this.type;
    }

    public final String component2() {
        return this.name;
    }

    public final LogLevel component3() {
        return this.level;
    }

    public final LogcatEchoOverride copy(EchoOverrideType echoOverrideType, String str, LogLevel logLevel) {
        return new LogcatEchoOverride(echoOverrideType, str, logLevel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogcatEchoOverride)) {
            return false;
        }
        LogcatEchoOverride logcatEchoOverride = (LogcatEchoOverride) obj;
        return this.type == logcatEchoOverride.type && Intrinsics.areEqual(this.name, logcatEchoOverride.name) && this.level == logcatEchoOverride.level;
    }

    public final LogLevel getLevel() {
        return this.level;
    }

    public final String getName() {
        return this.name;
    }

    public final EchoOverrideType getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.level.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.name);
    }

    public String toString() {
        return "LogcatEchoOverride(type=" + this.type + ", name=" + this.name + ", level=" + this.level + ")";
    }
}
