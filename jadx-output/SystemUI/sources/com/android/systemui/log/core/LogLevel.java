package com.android.systemui.log.core;

import android.util.Log;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LogLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LogLevel[] $VALUES;
    private final Function3 logcatFunc;
    private final int nativeLevel;
    private final String shortString;
    public static final LogLevel VERBOSE = new LogLevel("VERBOSE", 0, 2, "V", AnonymousClass1.INSTANCE);
    public static final LogLevel DEBUG = new LogLevel("DEBUG", 1, 3, "D", AnonymousClass2.INSTANCE);
    public static final LogLevel INFO = new LogLevel("INFO", 2, 4, "I", AnonymousClass3.INSTANCE);
    public static final LogLevel WARNING = new LogLevel("WARNING", 3, 5, "W", AnonymousClass4.INSTANCE);
    public static final LogLevel ERROR = new LogLevel("ERROR", 4, 6, "E", AnonymousClass5.INSTANCE);
    public static final LogLevel WTF = new LogLevel("WTF", 5, 7, "WTF", AnonymousClass6.INSTANCE);

    private static final /* synthetic */ LogLevel[] $values() {
        return new LogLevel[]{VERBOSE, DEBUG, INFO, WARNING, ERROR, WTF};
    }

    static {
        LogLevel[] logLevelArr$values = $values();
        $VALUES = logLevelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(logLevelArr$values);
    }

    private LogLevel(String str, int i, int i2, String str2, Function3 function3) {
        this.nativeLevel = i2;
        this.shortString = str2;
        this.logcatFunc = function3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LogLevel valueOf(String str) {
        return (LogLevel) Enum.valueOf(LogLevel.class, str);
    }

    public static LogLevel[] values() {
        return (LogLevel[]) $VALUES.clone();
    }

    public final Function3 getLogcatFunc() {
        return this.logcatFunc;
    }

    public final int getNativeLevel() {
        return this.nativeLevel;
    }

    public final String getShortString() {
        return this.shortString;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.core.LogLevel$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(3, Log.class, "v", "v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I", 8);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((String) obj, (String) obj2, (Throwable) obj3);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2, Throwable th) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.core.LogLevel$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(3, Log.class, HangViewsConstants.JSON_ITEM_INTERVAL, "d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I", 8);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((String) obj, (String) obj2, (Throwable) obj3);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2, Throwable th) {
            Log.d(str, str2, th);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.core.LogLevel$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(3, Log.class, "i", "i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I", 8);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((String) obj, (String) obj2, (Throwable) obj3);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2, Throwable th) {
            Log.i(str, str2, th);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.core.LogLevel$4, reason: invalid class name */
    final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        public AnonymousClass4() {
            super(3, Log.class, HangViewsConstants.JSON_ITEM_WHITE, "w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I", 8);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((String) obj, (String) obj2, (Throwable) obj3);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2, Throwable th) {
            Log.w(str, str2, th);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.core.LogLevel$5, reason: invalid class name */
    /* loaded from: classes2.dex */
    final /* synthetic */ class AnonymousClass5 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        public AnonymousClass5() {
            super(3, Log.class, "e", "e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I", 8);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((String) obj, (String) obj2, (Throwable) obj3);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2, Throwable th) {
            Log.e(str, str2, th);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.log.core.LogLevel$6, reason: invalid class name */
    final /* synthetic */ class AnonymousClass6 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        public AnonymousClass6() {
            super(3, Log.class, "wtf", "wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I", 8);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((String) obj, (String) obj2, (Throwable) obj3);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2, Throwable th) {
            Log.wtf(str, str2, th);
        }
    }
}
