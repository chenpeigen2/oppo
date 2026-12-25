package com.android.systemui.classifier;

import android.view.MotionEvent;
import com.android.systemui.classifier.BrightLineFalsingManager;
import java.lang.invoke.VarHandle;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightLineFalsingManager$3$$ExternalSyntheticLambda2 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int eventTime = (int) (motionEvent.getEventTime() - motionEvent.getDownTime());
        BrightLineFalsingManager.XYDt xYDt = new BrightLineFalsingManager.XYDt();
        xYDt.mX = x;
        xYDt.mY = y;
        xYDt.mDT = eventTime;
        VarHandle.storeStoreFence();
        return xYDt;
    }
}
