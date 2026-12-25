package com.oplus.systemui.qs.base.spotlight;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.android.systemui.plugins.qs.IQSSpotLightConfig;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.posteffect.util.OplusPathAdapterCompatUtils;
import com.oplusos.systemui.common.util.OplusRoundParams;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SpotLightLinearLayout extends LinearLayout implements IQSSpotLightConfig {
    public static final Companion Companion = new Companion();
    private static final String KEY_TOUCH_ACTION = "motion_action";
    private static final String KEY_TOUCH_X = "motion_x";
    private static final String KEY_TOUCH_Y = "motion_y";
    public long bundleTouchDownTime;
    private Path lastPath;
    private Object oplusPathAdapter;
    private final RectF tmpRoundRectF;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public /* synthetic */ SpotLightLinearLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        SharedSpotLightEffect.draw(this, canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispatchSpotLightBundle(android.os.Bundle r13) {
        /*
            r12 = this;
            if (r13 != 0) goto L3
            goto L5b
        L3:
            java.lang.String r0 = "motion_action"
            boolean r1 = r13.containsKey(r0)
            if (r1 == 0) goto L58
            java.lang.String r1 = "motion_x"
            boolean r2 = r13.containsKey(r1)
            if (r2 == 0) goto L58
            java.lang.String r2 = "motion_y"
            boolean r3 = r13.containsKey(r2)
            if (r3 != 0) goto L1f
            goto L58
        L1f:
            r3 = 3
            int r8 = r13.getInt(r0, r3)
            float r9 = r13.getFloat(r1)
            float r10 = r13.getFloat(r2)
            long r6 = android.os.SystemClock.uptimeMillis()
            r0 = 0
            r13 = 1
            if (r8 == 0) goto L48
            if (r8 == r13) goto L3d
            r2 = 2
            if (r8 == r2) goto L3d
            if (r8 == r3) goto L3d
            goto L4a
        L3d:
            long r4 = r12.bundleTouchDownTime
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 != 0) goto L45
            r12.bundleTouchDownTime = r6
        L45:
            long r4 = r12.bundleTouchDownTime
            goto L4b
        L48:
            r12.bundleTouchDownTime = r6
        L4a:
            r4 = r6
        L4b:
            if (r8 == r13) goto L50
            if (r8 == r3) goto L50
            goto L52
        L50:
            r12.bundleTouchDownTime = r0
        L52:
            r11 = 0
            android.view.MotionEvent r13 = android.view.MotionEvent.obtain(r4, r6, r8, r9, r10, r11)
            goto L59
        L58:
            r13 = 0
        L59:
            if (r13 != 0) goto L5c
        L5b:
            return
        L5c:
            com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect.onTouchEvent(r12, r13)     // Catch: java.lang.Throwable -> L63
            r13.recycle()
            return
        L63:
            r0 = move-exception
            r12 = r0
            r13.recycle()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.base.spotlight.SpotLightLinearLayout.dispatchSpotLightBundle(android.os.Bundle):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SharedSpotLightEffect.onTouchEvent(this, motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public OplusRoundParams getSpotLightRoundParams() {
        return null;
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public int getSpotLightType() {
        return 3;
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public boolean isViewSupportSpotLight() {
        return false;
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public void updateSpotLightPath(Path path, Object obj) {
        OplusRoundParams spotLightRoundParams = getSpotLightRoundParams();
        if (spotLightRoundParams != null) {
            if (obj != null) {
                this.oplusPathAdapter = obj;
            } else if (this.oplusPathAdapter == null || !Intrinsics.areEqual(this.lastPath, path)) {
                this.lastPath = path;
                this.oplusPathAdapter = new OplusPathAdapter(path, 1);
            }
            float[] fArr = new float[8];
            ArraysKt___ArraysJvmKt.fill(fArr, spotLightRoundParams.getRadius(), 0, 8);
            this.tmpRoundRectF.set(0.0f, 0.0f, getWidth(), getHeight());
            OplusPathAdapterCompatUtils.INSTANCE.addSmoothRoundRect(this.oplusPathAdapter, this.tmpRoundRectF, fArr, Path.Direction.CW, spotLightRoundParams.getWeight());
        }
    }

    public SpotLightLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public SpotLightLinearLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public SpotLightLinearLayout(Context context) {
        this(context, null, 0, 14, 0);
    }

    public SpotLightLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.tmpRoundRectF = new RectF();
    }
}
