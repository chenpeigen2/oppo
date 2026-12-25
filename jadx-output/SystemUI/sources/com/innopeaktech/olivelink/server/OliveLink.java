package com.innopeaktech.olivelink.server;

import android.content.Context;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OliveLink {
    public static final Companion Companion = new Companion(null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Color extends Property {
        float a();

        float b();

        float g();

        float r();

        void set(float f, float f2, float f3, float f4);

        void set(android.graphics.Color color);

        android.graphics.Color toAndroidColor();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Condition extends Property {
        boolean get();

        void set(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CubicBezier extends Property {
        void set(float f, float f2, float f3, float f4);

        float x1();

        float x2();

        float y1();

        float y2();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FixedSizeVector<T extends Number> extends Property {
        T get(int i);

        void set(int i, T t);

        int size();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Property {
        String getName();

        void registerChangeListener(Object obj, ValueChangeListener valueChangeListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Scalar<T extends Number> extends Property {
        T get();

        void set(T t);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Selector<T extends Enum<T>> extends Property {
        T get();

        void set(T t);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ValueChangeListener {
        void onValueChanged(Object obj, Property property);
    }

    public static final Server createServer(String str, Context context, UUID uuid, String str2, String str3) {
        return Companion.createServer(str, context, uuid, str2, str3);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Server createServer$default(Companion companion, String str, Context context, UUID uuid, String str2, String str3, int i, Object obj) {
            if ((i & 16) != 0) {
                str3 = "";
            }
            return companion.createServer(str, context, uuid, str2, str3);
        }

        public final Server createServer(String str, Context context, UUID uuid, String str2) {
            return createServer$default(this, str, context, uuid, str2, null, 16, null);
        }

        private Companion() {
        }

        public final Server createServer(String str, Context context, UUID uuid, String str2, String str3) {
            return new OliveLinkServer(str, context, uuid, str2, str3);
        }
    }

    public static final Server createServer(String str, Context context, UUID uuid, String str2) {
        return Companion.createServer(str, context, uuid, str2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Server {
        Color createColor(String str, float f, float f2, float f3, float f4, String str2);

        Color createColor(String str, android.graphics.Color color, String str2);

        Color createColor(String str, String str2);

        Condition createCondition(String str, boolean z, String str2);

        CubicBezier createCubicBezier(String str, float f, float f2, float f3, float f4, String str2);

        <T extends Number> FixedSizeVector<T> createFixedSizeVector(String str, T[] tArr, T t, T t2, T t3, String str2);

        <T extends Number> FixedSizeVector<T> createFixedSizeVector(String str, T[] tArr, T t, T t2, String str2);

        <T extends Number> FixedSizeVector<T> createFixedSizeVector(String str, T[] tArr, String str2);

        <T extends Number> Scalar<T> createScalar(String str, T t, T t2, T t3, T t4, String str2);

        <T extends Number> Scalar<T> createScalar(String str, T t, T t2, T t3, String str2);

        <T extends Number> Scalar<T> createScalar(String str, T t, String str2);

        <T extends Enum<T>> Selector<T> createSelector(String str, T t, String str2);

        void discard();

        Server registerChangeListener(Object obj, ValueChangeListener valueChangeListener);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class DefaultImpls {
            public static /* synthetic */ Color createColor$default(Server server, String str, float f, float f2, float f3, float f4, String str2, int i, Object obj) {
                if (obj != null) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createColor");
                    return null;
                }
                if ((i & 32) != 0) {
                    str2 = "";
                }
                return server.createColor(str, f, f2, f3, f4, str2);
            }

            public static /* synthetic */ Condition createCondition$default(Server server, String str, boolean z, String str2, int i, Object obj) {
                if (obj != null) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createCondition");
                    return null;
                }
                if ((i & 4) != 0) {
                    str2 = "";
                }
                return server.createCondition(str, z, str2);
            }

            public static /* synthetic */ CubicBezier createCubicBezier$default(Server server, String str, float f, float f2, float f3, float f4, String str2, int i, Object obj) {
                if (obj != null) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createCubicBezier");
                    return null;
                }
                if ((i & 32) != 0) {
                    str2 = "";
                }
                return server.createCubicBezier(str, f, f2, f3, f4, str2);
            }

            public static /* synthetic */ FixedSizeVector createFixedSizeVector$default(Server server, String str, Number[] numberArr, Number number, Number number2, Number number3, String str2, int i, Object obj) {
                if (obj != null) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createFixedSizeVector");
                    return null;
                }
                if ((i & 32) != 0) {
                    str2 = "";
                }
                return server.createFixedSizeVector(str, numberArr, number, number2, number3, str2);
            }

            public static /* synthetic */ Scalar createScalar$default(Server server, String str, Number number, Number number2, Number number3, Number number4, String str2, int i, Object obj) {
                if (obj != null) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createScalar");
                    return null;
                }
                if ((i & 32) != 0) {
                    str2 = "";
                }
                return server.createScalar(str, number, number2, number3, number4, str2);
            }

            public static /* synthetic */ Selector createSelector$default(Server server, String str, Enum r2, String str2, int i, Object obj) {
                if (obj != null) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createSelector");
                    return null;
                }
                if ((i & 4) != 0) {
                    str2 = "";
                }
                return server.createSelector(str, r2, str2);
            }

            public static /* synthetic */ Color createColor$default(Server server, String str, String str2, int i, Object obj) {
                if (obj != null) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createColor");
                    return null;
                }
                if ((i & 2) != 0) {
                    str2 = "";
                }
                return server.createColor(str, str2);
            }

            public static /* synthetic */ FixedSizeVector createFixedSizeVector$default(Server server, String str, Number[] numberArr, Number number, Number number2, String str2, int i, Object obj) {
                if (obj != null) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createFixedSizeVector");
                    return null;
                }
                if ((i & 16) != 0) {
                    str2 = "";
                }
                return server.createFixedSizeVector(str, numberArr, number, number2, str2);
            }

            public static /* synthetic */ Scalar createScalar$default(Server server, String str, Number number, Number number2, Number number3, String str2, int i, Object obj) {
                if (obj != null) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createScalar");
                    return null;
                }
                if ((i & 16) != 0) {
                    str2 = "";
                }
                return server.createScalar(str, number, number2, number3, str2);
            }

            public static /* synthetic */ Color createColor$default(Server server, String str, android.graphics.Color color, String str2, int i, Object obj) {
                if (obj != null) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createColor");
                    return null;
                }
                if ((i & 4) != 0) {
                    str2 = "";
                }
                return server.createColor(str, color, str2);
            }

            public static /* synthetic */ FixedSizeVector createFixedSizeVector$default(Server server, String str, Number[] numberArr, String str2, int i, Object obj) {
                if (obj != null) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createFixedSizeVector");
                    return null;
                }
                if ((i & 4) != 0) {
                    str2 = "";
                }
                return server.createFixedSizeVector(str, numberArr, str2);
            }

            public static /* synthetic */ Scalar createScalar$default(Server server, String str, Number number, String str2, int i, Object obj) {
                if (obj != null) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createScalar");
                    return null;
                }
                if ((i & 4) != 0) {
                    str2 = "";
                }
                return server.createScalar(str, number, str2);
            }
        }
    }
}
