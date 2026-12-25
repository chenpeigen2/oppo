package com.android.wm.shell.windowdecor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CaptionMenuLayout extends LinearLayout {
    private Function1 onInterceptHoverListener;

    public CaptionMenuLayout(Context context) {
        super(context);
    }

    public final Function1 getOnInterceptHoverListener() {
        return this.onInterceptHoverListener;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        Function1 function1 = this.onInterceptHoverListener;
        if (function1 != null) {
            function1.invoke(motionEvent);
        }
        return super.onInterceptHoverEvent(motionEvent);
    }

    public final void setOnInterceptHoverListener(Function1 function1) {
        this.onInterceptHoverListener = function1;
    }

    public CaptionMenuLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CaptionMenuLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
