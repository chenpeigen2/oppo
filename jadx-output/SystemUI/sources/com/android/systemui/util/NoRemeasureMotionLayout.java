package com.android.systemui.util;

import android.content.Context;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.Choreographer;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.android.app.tracing.TraceUtilsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class NoRemeasureMotionLayout extends MotionLayout {
    private Long lastFrame;
    private Integer lastHeightSpec;
    private Integer lastWidthSpec;

    public NoRemeasureMotionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer num;
        Integer num2 = this.lastWidthSpec;
        if (num2 != null && num2.intValue() == i && (num = this.lastHeightSpec) != null && num.intValue() == i2) {
            Choreographer mainThreadInstance = Choreographer.getMainThreadInstance();
            if (Intrinsics.areEqual(mainThreadInstance != null ? Long.valueOf(mainThreadInstance.getFrameTime()) : null, this.lastFrame)) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
        }
        String str = Trace.isTagEnabled(4096L) ? "NoRemeasureMotionLayout - measure" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            super.onMeasure(i, i2);
            this.lastWidthSpec = Integer.valueOf(i);
            this.lastHeightSpec = Integer.valueOf(i2);
            Choreographer mainThreadInstance2 = Choreographer.getMainThreadInstance();
            this.lastFrame = mainThreadInstance2 != null ? Long.valueOf(mainThreadInstance2.getFrameTime()) : null;
            if (z) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public /* synthetic */ NoRemeasureMotionLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public NoRemeasureMotionLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
