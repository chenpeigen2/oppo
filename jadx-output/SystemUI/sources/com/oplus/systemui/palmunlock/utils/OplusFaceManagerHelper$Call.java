package com.oplus.systemui.palmunlock.utils;

import android.hardware.face.FaceManager;
import android.hardware.face.OplusFaceManager;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusFaceManagerHelper$Call {
    private static final String CLASS_OPLUS_FACE = "com.oplus.wrapper.hardware.face.Face";
    public static final OplusFaceManagerHelper$Call INSTANCE = new OplusFaceManagerHelper$Call();
    private static final String METHOD_DISTINGUISH_FACES_AND_PALM = "distinguishFacesAndPalm";
    private static final String METHOD_GET_ENROLLED_PALMS_BY_USER = "getEnrolledPalmsUnify";

    public final boolean isOplusFaceEnrolled(FaceManager faceManager, int i) {
        List enrolledFaces = faceManager != null ? faceManager.getEnrolledFaces(i) : null;
        return (enrolledFaces == null || enrolledFaces.isEmpty()) ? false : true;
    }

    public final boolean isOplusPalmEnrolled(OplusFaceManager oplusFaceManager, int i) {
        if (((List) (oplusFaceManager != null ? ReflectionUtils.methodInvoke(oplusFaceManager, METHOD_GET_ENROLLED_PALMS_BY_USER, new Class[]{Integer.TYPE}, Integer.valueOf(i)) : null)) != null) {
            return !r4.isEmpty();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:4:0x000d, B:5:0x0019, B:13:0x0035, B:15:0x004b, B:17:0x0050, B:18:0x0054, B:8:0x0027), top: B:29:0x000d, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isPalmType(android.hardware.face.OplusFaceManager r8, android.hardware.face.Face r9) {
        /*
            r7 = this;
            kotlin.jvm.internal.Ref$IntRef r7 = new kotlin.jvm.internal.Ref$IntRef
            r7.<init>()
            r0 = -1
            r7.element = r0
            r1 = 0
            r2 = 0
            r3 = 1
            if (r9 == 0) goto L32
            java.lang.String r4 = "com.oplus.wrapper.hardware.face.Face"
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L30
            java.lang.Class<android.hardware.face.Face> r6 = android.hardware.face.Face.class
            r5[r2] = r6     // Catch: java.lang.Throwable -> L30
            java.lang.Object[] r9 = new java.lang.Object[]{r9}     // Catch: java.lang.Throwable -> L30
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L30
            java.lang.reflect.Constructor r4 = r4.getConstructor(r5)     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L30
            java.lang.Object r9 = r4.newInstance(r9)     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L30
            goto L33
        L26:
            r9 = move-exception
            java.lang.String r4 = "ReflectionUtils"
            java.lang.String r5 = "new instance com.oplus.wrapper.hardware.face.Face failed."
            android.util.Log.e(r4, r5, r9)     // Catch: java.lang.Throwable -> L30
            goto L32
        L30:
            r8 = move-exception
            goto L5d
        L32:
            r9 = r1
        L33:
            if (r9 == 0) goto L54
            java.lang.String r4 = "distinguishFacesAndPalm"
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L30
            java.lang.Class r6 = r9.getClass()     // Catch: java.lang.Throwable -> L30
            r5[r2] = r6     // Catch: java.lang.Throwable -> L30
            java.lang.Object[] r9 = new java.lang.Object[]{r9}     // Catch: java.lang.Throwable -> L30
            java.lang.Object r8 = com.oplusos.systemui.common.util.ReflectionUtils.methodInvoke(r8, r4, r5, r9)     // Catch: java.lang.Throwable -> L30
            boolean r9 = r8 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L30
            if (r9 == 0) goto L4e
            r1 = r8
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L30
        L4e:
            if (r1 == 0) goto L54
            int r0 = r1.intValue()     // Catch: java.lang.Throwable -> L30
        L54:
            r7.element = r0     // Catch: java.lang.Throwable -> L30
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L30
            java.lang.Object r8 = kotlin.Result.m10817constructorimpl(r8)     // Catch: java.lang.Throwable -> L30
            goto L65
        L5d:
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m10817constructorimpl(r8)
        L65:
            java.lang.Throwable r8 = kotlin.Result.m10818exceptionOrNullimpl(r8)
            if (r8 == 0) goto L85
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "onFailure ... isPalmType: "
            r7.<init>(r9)
            r7.append(r8)
            java.lang.String r8 = " "
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "OpFaceMgrHelper"
            com.oplusos.keyguard.utils.KgdLogUtil.e(r8, r7)
            return r2
        L85:
            int r7 = r7.element
            if (r7 != r3) goto L8a
            r2 = r3
        L8a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.palmunlock.utils.OplusFaceManagerHelper$Call.isPalmType(android.hardware.face.OplusFaceManager, android.hardware.face.Face):boolean");
    }
}
