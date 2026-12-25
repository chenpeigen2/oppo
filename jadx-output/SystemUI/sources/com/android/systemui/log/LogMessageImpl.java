package com.android.systemui.log;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LogMessageImpl implements LogMessage {
    public static final Factory Factory = new Factory();
    public boolean bool1;
    public boolean bool2;
    public boolean bool3;
    public boolean bool4;
    public boolean bool5;
    public double double1;
    private Throwable exception;
    public int int1;
    public int int2;
    public int int3;
    private LogLevel level;
    public long long1;
    public long long2;
    private Function1 messagePrinter;
    private String str1;
    private String str2;
    private String str3;
    private String tag;
    public long timestamp;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Factory {
        public final LogMessageImpl create() {
            return new LogMessageImpl(LogLevel.DEBUG, "UnknownTag", 0L, LogMessageImplKt.DEFAULT_PRINTER, null, null, null, null, 0, 0, 0, 0L, 0L, 0.0d, false, false, false, false, false);
        }
    }

    public LogMessageImpl(LogLevel logLevel, String str, long j, Function1 function1, Throwable th, String str2, String str3, String str4, int i, int i2, int i3, long j2, long j3, double d, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.level = logLevel;
        this.tag = str;
        this.timestamp = j;
        this.messagePrinter = function1;
        this.exception = th;
        this.str1 = str2;
        this.str2 = str3;
        this.str3 = str4;
        this.int1 = i;
        this.int2 = i2;
        this.int3 = i3;
        this.long1 = j2;
        this.long2 = j3;
        this.double1 = d;
        this.bool1 = z;
        this.bool2 = z2;
        this.bool3 = z3;
        this.bool4 = z4;
        this.bool5 = z5;
    }

    public final LogLevel component1() {
        return this.level;
    }

    public final String component2() {
        return this.tag;
    }

    public final Function1 component4() {
        return this.messagePrinter;
    }

    public final Throwable component5() {
        return this.exception;
    }

    public final String component6() {
        return this.str1;
    }

    public final String component7() {
        return this.str2;
    }

    public final String component8() {
        return this.str3;
    }

    public final LogMessageImpl copy(LogLevel logLevel, String str, long j, Function1 function1, Throwable th, String str2, String str3, String str4, int i, int i2, int i3, long j2, long j3, double d, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new LogMessageImpl(logLevel, str, j, function1, th, str2, str3, str4, i, i2, i3, j2, j3, d, z, z2, z3, z4, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogMessageImpl)) {
            return false;
        }
        LogMessageImpl logMessageImpl = (LogMessageImpl) obj;
        return this.level == logMessageImpl.level && Intrinsics.areEqual(this.tag, logMessageImpl.tag) && this.timestamp == logMessageImpl.timestamp && Intrinsics.areEqual(this.messagePrinter, logMessageImpl.messagePrinter) && Intrinsics.areEqual(this.exception, logMessageImpl.exception) && Intrinsics.areEqual(this.str1, logMessageImpl.str1) && Intrinsics.areEqual(this.str2, logMessageImpl.str2) && Intrinsics.areEqual(this.str3, logMessageImpl.str3) && this.int1 == logMessageImpl.int1 && this.int2 == logMessageImpl.int2 && this.int3 == logMessageImpl.int3 && this.long1 == logMessageImpl.long1 && this.long2 == logMessageImpl.long2 && Double.compare(this.double1, logMessageImpl.double1) == 0 && this.bool1 == logMessageImpl.bool1 && this.bool2 == logMessageImpl.bool2 && this.bool3 == logMessageImpl.bool3 && this.bool4 == logMessageImpl.bool4 && this.bool5 == logMessageImpl.bool5;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public boolean getBool1() {
        return this.bool1;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public boolean getBool2() {
        return this.bool2;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public boolean getBool3() {
        return this.bool3;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public boolean getBool4() {
        return this.bool4;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public boolean getBool5() {
        return this.bool5;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public double getDouble1() {
        return this.double1;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public Throwable getException() {
        return this.exception;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public int getInt1() {
        return this.int1;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public int getInt2() {
        return this.int2;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public int getInt3() {
        return this.int3;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public LogLevel getLevel() {
        return this.level;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public long getLong1() {
        return this.long1;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public long getLong2() {
        return this.long2;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public Function1 getMessagePrinter() {
        return this.messagePrinter;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public String getStr1() {
        return this.str1;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public String getStr2() {
        return this.str2;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public String getStr3() {
        return this.str3;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public String getTag() {
        return this.tag;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public long getTimestamp() {
        return this.timestamp;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.level.hashCode() * 31, 31, this.tag), 31, this.timestamp), 31, this.messagePrinter);
        Throwable th = this.exception;
        int iHashCode = (iM + (th == null ? 0 : th.hashCode())) * 31;
        String str = this.str1;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.str2;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.str3;
        return Boolean.hashCode(this.bool5) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((Double.hashCode(this.double1) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.int3, MonoSpline$$ExternalSyntheticOutline0.m(this.int2, MonoSpline$$ExternalSyntheticOutline0.m(this.int1, (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31), 31), 31), 31, this.long1), 31, this.long2)) * 31, 31, this.bool1), 31, this.bool2), 31, this.bool3), 31, this.bool4);
    }

    public final void reset(String str, LogLevel logLevel, long j, Function1 function1, Throwable th) {
        setLevel(logLevel);
        setTag(str);
        setTimestamp(j);
        setMessagePrinter(function1);
        setException(th);
        setStr1(null);
        setStr2(null);
        setStr3(null);
        setInt1(0);
        setInt2(0);
        setInt3(0);
        setLong1(0L);
        setLong2(0L);
        setDouble1(0.0d);
        setBool1(false);
        setBool2(false);
        setBool3(false);
        setBool4(false);
        setBool5(false);
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setBool1(boolean z) {
        this.bool1 = z;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setBool2(boolean z) {
        this.bool2 = z;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setBool3(boolean z) {
        this.bool3 = z;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setBool4(boolean z) {
        this.bool4 = z;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setBool5(boolean z) {
        this.bool5 = z;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setDouble1(double d) {
        this.double1 = d;
    }

    public void setException(Throwable th) {
        this.exception = th;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setInt1(int i) {
        this.int1 = i;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setInt2(int i) {
        this.int2 = i;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setInt3(int i) {
        this.int3 = i;
    }

    public void setLevel(LogLevel logLevel) {
        this.level = logLevel;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setLong1(long j) {
        this.long1 = j;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setLong2(long j) {
        this.long2 = j;
    }

    public void setMessagePrinter(Function1 function1) {
        this.messagePrinter = function1;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setStr1(String str) {
        this.str1 = str;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setStr2(String str) {
        this.str2 = str;
    }

    @Override // com.android.systemui.log.core.LogMessage
    public void setStr3(String str) {
        this.str3 = str;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String toString() {
        LogLevel logLevel = this.level;
        String str = this.tag;
        long j = this.timestamp;
        Function1 function1 = this.messagePrinter;
        Throwable th = this.exception;
        String str2 = this.str1;
        String str3 = this.str2;
        String str4 = this.str3;
        int i = this.int1;
        int i2 = this.int2;
        int i3 = this.int3;
        long j2 = this.long1;
        long j3 = this.long2;
        double d = this.double1;
        boolean z = this.bool1;
        boolean z2 = this.bool2;
        boolean z3 = this.bool3;
        boolean z4 = this.bool4;
        boolean z5 = this.bool5;
        StringBuilder sb = new StringBuilder("LogMessageImpl(level=");
        sb.append(logLevel);
        sb.append(", tag=");
        sb.append(str);
        sb.append(", timestamp=");
        sb.append(j);
        sb.append(", messagePrinter=");
        sb.append(function1);
        sb.append(", exception=");
        sb.append(th);
        sb.append(", str1=");
        sb.append(str2);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, ", str2=", str3, ", str3=", str4);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(i, i2, ", int1=", ", int2=", sb);
        sb.append(", int3=");
        sb.append(i3);
        sb.append(", long1=");
        sb.append(j2);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", long2=", j3, ", double1=");
        sb.append(d);
        sb.append(", bool1=");
        sb.append(z);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", bool2=", ", bool3=", sb, z2, z3);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", bool4=", ", bool5=", sb, z4, z5);
        sb.append(")");
        return sb.toString();
    }
}
