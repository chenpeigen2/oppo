package com.oplusos.systemui.common.olivelink;

import android.content.Context;
import android.graphics.Color;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.innopeaktech.olivelink.server_1_18.OliveLink;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OliveLinkConnector {
    public static final String SEP_QS_SERVER_NAME = "separate_qs";
    private static final String TAG = "OliveLinkConnector";
    public static final boolean isOliveAvailable;
    public static final OliveLinkConnector INSTANCE = new OliveLinkConnector();
    private static final Map<String, OliveLink.Server> serverMap = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.olivelink.OliveLinkConnector$color$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements AndroidColor {
        public /* synthetic */ Color $initialValue;

        @Override // com.oplusos.systemui.common.olivelink.AndroidColor
        public Color get() {
            return this.$initialValue;
        }

        @Override // com.oplusos.systemui.common.olivelink.AndroidColor
        public final void registerChangeListener(Object obj, Function0 function0) {
        }

        @Override // com.oplusos.systemui.common.olivelink.AndroidColor
        public void set(Color color) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.olivelink.OliveLinkConnector$condition$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C23291 implements Condition {
        public /* synthetic */ boolean $initialValue;
        public Function0 listener;
        public Boolean value;

        @Override // com.oplusos.systemui.common.olivelink.Condition
        public boolean get() {
            Boolean bool = this.value;
            return bool != null ? bool.booleanValue() : this.$initialValue;
        }

        @Override // com.oplusos.systemui.common.olivelink.Condition
        public final void registerChangeListener(Object obj, Function0 function0) {
            this.listener = function0;
        }

        @Override // com.oplusos.systemui.common.olivelink.Condition
        public void set(boolean z) {
            if (Intrinsics.areEqual(this.value, Boolean.valueOf(z))) {
                return;
            }
            this.value = Boolean.valueOf(z);
            Function0 function0 = this.listener;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeCubicBezier$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C23301 implements CubicBezier {
        public /* synthetic */ float $x1;
        public /* synthetic */ float $x2;
        public /* synthetic */ float $y1;
        public /* synthetic */ float $y2;

        @Override // com.oplusos.systemui.common.olivelink.CubicBezier
        public final float x1() {
            return this.$x1;
        }

        @Override // com.oplusos.systemui.common.olivelink.CubicBezier
        public final float x2() {
            return this.$x2;
        }

        @Override // com.oplusos.systemui.common.olivelink.CubicBezier
        public final float y1() {
            return this.$y1;
        }

        @Override // com.oplusos.systemui.common.olivelink.CubicBezier
        public final float y2() {
            return this.$y2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeScalar$1, reason: invalid class name and case insensitive filesystem */
    public final class C23311 implements Scalar {
        public /* synthetic */ Number $initialValue;
        public Function0 listener;
        public Number value;

        @Override // com.oplusos.systemui.common.olivelink.Scalar
        public Number get() {
            Number number = this.value;
            return number == null ? this.$initialValue : number;
        }

        @Override // com.oplusos.systemui.common.olivelink.Scalar
        public final void registerChangeListener(Object obj, Function0 function0) {
            this.listener = function0;
        }

        @Override // com.oplusos.systemui.common.olivelink.Scalar
        public void set(Number number) {
            if (Intrinsics.areEqual(number, this.value)) {
                return;
            }
            this.value = number;
            Function0 function0 = this.listener;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeSpring$1, reason: invalid class name and case insensitive filesystem */
    public final class C23321 implements Spring {
        public /* synthetic */ float $bounce;
        public /* synthetic */ float $dampingRatio;
        public /* synthetic */ float $response;
        public /* synthetic */ SpringType $springType;
        public /* synthetic */ float $stiffness;
        public /* synthetic */ float $velocity;

        @Override // com.oplusos.systemui.common.olivelink.Spring
        public final float bounce() {
            return this.$bounce;
        }

        @Override // com.oplusos.systemui.common.olivelink.Spring
        public final float dampingRatio() {
            return this.$dampingRatio;
        }

        @Override // com.oplusos.systemui.common.olivelink.Spring
        public final float response() {
            return this.$response;
        }

        @Override // com.oplusos.systemui.common.olivelink.Spring
        public final SpringType springType() {
            return this.$springType;
        }

        @Override // com.oplusos.systemui.common.olivelink.Spring
        public final float stiffness() {
            return this.$stiffness;
        }

        @Override // com.oplusos.systemui.common.olivelink.Spring
        public final float velocity() {
            return this.$velocity;
        }
    }

    static {
        boolean z;
        try {
            Class.forName("com.innopeaktech.olivelink.server_1_18.OliveLink");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        isOliveAvailable = z;
    }

    public static /* synthetic */ Scalar safeScalar$default(OliveLinkConnector oliveLinkConnector, String str, String str2, String str3, Number number, int i) {
        if ((i & 4) != 0) {
            str3 = "";
        }
        return oliveLinkConnector.safeScalar(str, str2, str3, number, (i & 16) == 0 ? "删除开关时延" : "");
    }

    public static /* synthetic */ Spring safeSpring$default(OliveLinkConnector oliveLinkConnector, String str, String str2, float f, float f2, float f3, float f4, float f5, SpringType springType, String str3, String str4, int i) {
        if ((i & 4) != 0) {
            f = 0.0f;
        }
        if ((i & 8) != 0) {
            f2 = 0.0f;
        }
        if ((i & 16) != 0) {
            f3 = 0.0f;
        }
        if ((i & 32) != 0) {
            f4 = 0.0f;
        }
        if ((i & 64) != 0) {
            f5 = 0.0f;
        }
        if ((i & 128) != 0) {
            springType = SpringType.SPRING_ANIMATION;
        }
        if ((i & 256) != 0) {
            str3 = "";
        }
        if ((i & 512) != 0) {
            str4 = "";
        }
        return oliveLinkConnector.safeSpring(str, str2, f, f2, f3, f4, f5, springType, str3, str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.innopeaktech.olivelink.server_1_18.OliveLink$Color] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends android.graphics.Color> com.oplusos.systemui.common.olivelink.AndroidColor color(java.lang.String r1, java.lang.String r2, java.lang.String r3, T r4, java.lang.String r5) {
        /*
            r0 = this;
            boolean r0 = com.oplusos.systemui.common.olivelink.OliveLinkConnector.isOliveAvailable
            if (r0 == 0) goto L26
            java.util.Map<java.lang.String, com.innopeaktech.olivelink.server_1_18.OliveLink$Server> r0 = com.oplusos.systemui.common.olivelink.OliveLinkConnector.serverMap
            java.lang.Object r0 = r0.get(r1)
            com.innopeaktech.olivelink.server_1_18.OliveLink$Server r0 = (com.innopeaktech.olivelink.server_1_18.OliveLink.Server) r0
            if (r0 == 0) goto L14
            com.innopeaktech.olivelink.server_1_18.OliveLink$Color r0 = r0.color(r2, r4, r5, r3)
            if (r0 != 0) goto L20
        L14:
            com.oplusos.systemui.common.olivelink.OliveLinkConnector$color$oliveColor$1 r0 = new com.oplusos.systemui.common.olivelink.OliveLinkConnector$color$oliveColor$1
            r0.<init>()
            r0.$initialValue = r4
            r0.$name = r2
            java.lang.invoke.VarHandle.storeStoreFence()
        L20:
            com.oplusos.systemui.common.olivelink.OliveLinkColorAdapter r1 = new com.oplusos.systemui.common.olivelink.OliveLinkColorAdapter
            r1.<init>(r0)
            return r1
        L26:
            com.oplusos.systemui.common.olivelink.OliveLinkConnector$color$1 r0 = new com.oplusos.systemui.common.olivelink.OliveLinkConnector$color$1
            r0.<init>()
            r0.$initialValue = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.olivelink.OliveLinkConnector.color(java.lang.String, java.lang.String, java.lang.String, android.graphics.Color, java.lang.String):com.oplusos.systemui.common.olivelink.AndroidColor");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.innopeaktech.olivelink.server_1_18.OliveLink$Condition] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplusos.systemui.common.olivelink.Condition condition(java.lang.String r1, java.lang.String r2, java.lang.String r3, boolean r4, java.lang.String r5) {
        /*
            r0 = this;
            boolean r0 = com.oplusos.systemui.common.olivelink.OliveLinkConnector.isOliveAvailable
            if (r0 == 0) goto L26
            java.util.Map<java.lang.String, com.innopeaktech.olivelink.server_1_18.OliveLink$Server> r0 = com.oplusos.systemui.common.olivelink.OliveLinkConnector.serverMap
            java.lang.Object r0 = r0.get(r1)
            com.innopeaktech.olivelink.server_1_18.OliveLink$Server r0 = (com.innopeaktech.olivelink.server_1_18.OliveLink.Server) r0
            if (r0 == 0) goto L14
            com.innopeaktech.olivelink.server_1_18.OliveLink$Condition r0 = r0.condition(r2, r4, r5, r3)
            if (r0 != 0) goto L20
        L14:
            com.oplusos.systemui.common.olivelink.OliveLinkConnector$condition$oliveCondition$1 r0 = new com.oplusos.systemui.common.olivelink.OliveLinkConnector$condition$oliveCondition$1
            r0.<init>()
            r0.$initialValue = r4
            r0.name = r2
            java.lang.invoke.VarHandle.storeStoreFence()
        L20:
            com.oplusos.systemui.common.olivelink.OliveLinkConditionAdapter r1 = new com.oplusos.systemui.common.olivelink.OliveLinkConditionAdapter
            r1.<init>(r0)
            return r1
        L26:
            com.oplusos.systemui.common.olivelink.OliveLinkConnector$condition$1 r0 = new com.oplusos.systemui.common.olivelink.OliveLinkConnector$condition$1
            r0.<init>()
            r0.$initialValue = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.olivelink.OliveLinkConnector.condition(java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String):com.oplusos.systemui.common.olivelink.Condition");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.innopeaktech.olivelink.server_1_18.OliveLink$CubicBezier] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplusos.systemui.common.olivelink.CubicBezier safeCubicBezier(java.lang.String r2, java.lang.String r3, float r4, float r5, float r6, float r7, java.lang.String r8, java.lang.String r9) {
        /*
            r1 = this;
            boolean r1 = com.oplusos.systemui.common.olivelink.OliveLinkConnector.isOliveAvailable
            if (r1 == 0) goto L30
            java.util.Map<java.lang.String, com.innopeaktech.olivelink.server_1_18.OliveLink$Server> r1 = com.oplusos.systemui.common.olivelink.OliveLinkConnector.serverMap
            java.lang.Object r1 = r1.get(r2)
            r2 = r1
            com.innopeaktech.olivelink.server_1_18.OliveLink$Server r2 = (com.innopeaktech.olivelink.server_1_18.OliveLink.Server) r2
            if (r2 == 0) goto L18
            r0 = r9
            r9 = r8
            r8 = r0
            com.innopeaktech.olivelink.server_1_18.OliveLink$CubicBezier r1 = r2.bezier(r3, r4, r5, r6, r7, r8, r9)
            if (r1 != 0) goto L2a
        L18:
            com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeCubicBezier$oliveCubicBezier$1 r1 = new com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeCubicBezier$oliveCubicBezier$1
            r1.<init>()
            r1.$x1 = r4
            r1.$y1 = r5
            r1.$x2 = r6
            r1.$y2 = r7
            r1.name = r3
            java.lang.invoke.VarHandle.storeStoreFence()
        L2a:
            com.oplusos.systemui.common.olivelink.OliveLinkBezierAdapter r2 = new com.oplusos.systemui.common.olivelink.OliveLinkBezierAdapter
            r2.<init>(r1)
            return r2
        L30:
            com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeCubicBezier$1 r1 = new com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeCubicBezier$1
            r1.<init>()
            r1.$x1 = r4
            r1.$x2 = r6
            r1.$y1 = r5
            r1.$y2 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.olivelink.OliveLinkConnector.safeCubicBezier(java.lang.String, java.lang.String, float, float, float, float, java.lang.String, java.lang.String):com.oplusos.systemui.common.olivelink.CubicBezier");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.innopeaktech.olivelink.server_1_18.OliveLink$Scalar] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends java.lang.Number> com.oplusos.systemui.common.olivelink.Scalar safeScalar(java.lang.String r1, java.lang.String r2, java.lang.String r3, T r4, java.lang.String r5) {
        /*
            r0 = this;
            boolean r0 = com.oplusos.systemui.common.olivelink.OliveLinkConnector.isOliveAvailable
            if (r0 == 0) goto L26
            java.util.Map<java.lang.String, com.innopeaktech.olivelink.server_1_18.OliveLink$Server> r0 = com.oplusos.systemui.common.olivelink.OliveLinkConnector.serverMap
            java.lang.Object r0 = r0.get(r1)
            com.innopeaktech.olivelink.server_1_18.OliveLink$Server r0 = (com.innopeaktech.olivelink.server_1_18.OliveLink.Server) r0
            if (r0 == 0) goto L14
            com.innopeaktech.olivelink.server_1_18.OliveLink$Scalar r0 = r0.scalar(r2, r4, r5, r3)
            if (r0 != 0) goto L20
        L14:
            com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeScalar$oliveScalar$1 r0 = new com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeScalar$oliveScalar$1
            r0.<init>()
            r0.$initialValue = r4
            r0.name = r2
            java.lang.invoke.VarHandle.storeStoreFence()
        L20:
            com.oplusos.systemui.common.olivelink.OliveLinkScalarAdapter r1 = new com.oplusos.systemui.common.olivelink.OliveLinkScalarAdapter
            r1.<init>(r0)
            return r1
        L26:
            com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeScalar$1 r0 = new com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeScalar$1
            r0.<init>()
            r0.$initialValue = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.olivelink.OliveLinkConnector.safeScalar(java.lang.String, java.lang.String, java.lang.String, java.lang.Number, java.lang.String):com.oplusos.systemui.common.olivelink.Scalar");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplusos.systemui.common.olivelink.Spring safeSpring(java.lang.String r12, java.lang.String r13, float r14, float r15, float r16, float r17, float r18, com.oplusos.systemui.common.olivelink.SpringType r19, java.lang.String r20, java.lang.String r21) {
        /*
            r11 = this;
            r11 = r19
            boolean r0 = com.oplusos.systemui.common.olivelink.OliveLinkConnector.isOliveAvailable
            if (r0 == 0) goto L7d
            int r0 = r11.ordinal()
            r8 = 0
            if (r0 == 0) goto L18
            r1 = 1
            if (r0 != r1) goto L14
            com.innopeaktech.olivelink.server_1_18.OliveLink$SpringType r0 = com.innopeaktech.olivelink.server_1_18.OliveLink.SpringType.SPRING_INTERPOLATOR
        L12:
            r5 = r0
            goto L1b
        L14:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r8
        L18:
            com.innopeaktech.olivelink.server_1_18.OliveLink$SpringType r0 = com.innopeaktech.olivelink.server_1_18.OliveLink.SpringType.SPRING_ANIMATION
            goto L12
        L1b:
            com.oplusos.systemui.common.olivelink.SpringType r0 = com.oplusos.systemui.common.olivelink.SpringType.SPRING_INTERPOLATOR
            if (r11 != r0) goto L43
            java.util.Map<java.lang.String, com.innopeaktech.olivelink.server_1_18.OliveLink$Server> r11 = com.oplusos.systemui.common.olivelink.OliveLinkConnector.serverMap
            java.lang.Object r11 = r11.get(r12)
            r0 = r11
            com.innopeaktech.olivelink.server_1_18.OliveLink$Server r0 = (com.innopeaktech.olivelink.server_1_18.OliveLink.Server) r0
            if (r0 == 0) goto L3e
            r1 = r13
            r3 = r17
            r2 = r18
            r6 = r21
            r4 = r5
            r5 = r20
            com.innopeaktech.olivelink.server_1_18.OliveLink$Spring r8 = r0.spring(r1, r2, r3, r4, r5, r6)
            r10 = r2
            r9 = r3
            r5 = r4
        L3b:
            r4 = r16
            goto L5f
        L3e:
            r9 = r17
            r10 = r18
            goto L3b
        L43:
            r9 = r17
            r10 = r18
            java.util.Map<java.lang.String, com.innopeaktech.olivelink.server_1_18.OliveLink$Server> r11 = com.oplusos.systemui.common.olivelink.OliveLinkConnector.serverMap
            java.lang.Object r11 = r11.get(r12)
            r0 = r11
            com.innopeaktech.olivelink.server_1_18.OliveLink$Server r0 = (com.innopeaktech.olivelink.server_1_18.OliveLink.Server) r0
            if (r0 == 0) goto L3b
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r6 = r20
            r7 = r21
            com.innopeaktech.olivelink.server_1_18.OliveLink$Spring r8 = r0.spring(r1, r2, r3, r4, r5, r6, r7)
        L5f:
            if (r8 != 0) goto L77
            com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeSpring$oliveSpring$1 r8 = new com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeSpring$oliveSpring$1
            r8.<init>()
            r8.$bounce = r14
            r8.$response = r15
            r8.$dampingRatio = r10
            r8.$stiffness = r9
            r8.$velocity = r4
            r8.$oliveSpringType = r5
            r8.name = r13
            java.lang.invoke.VarHandle.storeStoreFence()
        L77:
            com.oplusos.systemui.common.olivelink.OliveLinkSpringAdapter r11 = new com.oplusos.systemui.common.olivelink.OliveLinkSpringAdapter
            r11.<init>(r8)
            return r11
        L7d:
            r4 = r16
            r9 = r17
            r10 = r18
            com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeSpring$1 r12 = new com.oplusos.systemui.common.olivelink.OliveLinkConnector$safeSpring$1
            r12.<init>()
            r12.$bounce = r14
            r12.$response = r15
            r12.$dampingRatio = r10
            r12.$stiffness = r9
            r12.$velocity = r4
            r12.$springType = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.olivelink.OliveLinkConnector.safeSpring(java.lang.String, java.lang.String, float, float, float, float, float, com.oplusos.systemui.common.olivelink.SpringType, java.lang.String, java.lang.String):com.oplusos.systemui.common.olivelink.Spring");
    }

    public final void start(Context context, String str) {
        if (isOliveAvailable) {
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("[start] for ", str, ", serverMap=");
            Map<String, OliveLink.Server> map = serverMap;
            sbM.append(map);
            LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
            if (map.get(str) == null) {
                OliveLink.Server serverCreateServer$default = OliveLink.Companion.createServer$default(OliveLink.Companion, "1.18.1", context, str, (String) null, 8, (Object) null);
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "[start] for " + str + ", result=" + serverCreateServer$default, null, 8);
                map.put(str, serverCreateServer$default);
            }
        }
    }

    public final void stop(String str) {
        if (isOliveAvailable) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, FileProvider$$ExternalSyntheticOutline0.m("[stop] for ", str), null, 8);
            OliveLink.Server serverRemove = serverMap.remove(str);
            if (serverRemove != null) {
                serverRemove.discard();
            }
        }
    }
}
