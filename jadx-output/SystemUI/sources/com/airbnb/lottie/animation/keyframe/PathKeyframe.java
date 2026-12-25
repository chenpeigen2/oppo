package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import com.airbnb.lottie.value.Keyframe;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PathKeyframe extends Keyframe {
    public Path path;
    public Keyframe pointKeyFrame;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void createPath() {
        /*
            r12 = this;
            java.lang.Object r0 = r12.startValue
            java.lang.Object r1 = r12.endValue
            if (r1 == 0) goto L19
            if (r0 == 0) goto L19
            r2 = r0
            android.graphics.PointF r2 = (android.graphics.PointF) r2
            android.graphics.PointF r1 = (android.graphics.PointF) r1
            float r3 = r1.x
            float r1 = r1.y
            boolean r1 = r2.equals(r3, r1)
            if (r1 == 0) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            if (r0 == 0) goto L73
            java.lang.Object r2 = r12.endValue
            if (r2 == 0) goto L73
            if (r1 != 0) goto L73
            android.graphics.PointF r0 = (android.graphics.PointF) r0
            android.graphics.PointF r2 = (android.graphics.PointF) r2
            com.airbnb.lottie.value.Keyframe r1 = r12.pointKeyFrame
            android.graphics.PointF r3 = r1.pathCp1
            android.graphics.PointF r1 = r1.pathCp2
            com.airbnb.lottie.utils.Utils$1 r4 = com.airbnb.lottie.utils.Utils.threadLocalPathMeasure
            android.graphics.Path r5 = new android.graphics.Path
            r5.<init>()
            float r4 = r0.x
            float r6 = r0.y
            r5.moveTo(r4, r6)
            if (r3 == 0) goto L6a
            if (r1 == 0) goto L6a
            float r4 = r3.length()
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L4f
            float r4 = r1.length()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L6a
        L4f:
            float r4 = r0.x
            float r6 = r3.x
            float r6 = r6 + r4
            float r0 = r0.y
            float r3 = r3.y
            float r7 = r0 + r3
            float r10 = r2.x
            float r0 = r1.x
            float r8 = r10 + r0
            float r11 = r2.y
            float r0 = r1.y
            float r9 = r11 + r0
            r5.cubicTo(r6, r7, r8, r9, r10, r11)
            goto L71
        L6a:
            float r0 = r2.x
            float r1 = r2.y
            r5.lineTo(r0, r1)
        L71:
            r12.path = r5
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.keyframe.PathKeyframe.createPath():void");
    }

    public Path getPath() {
        return this.path;
    }
}
