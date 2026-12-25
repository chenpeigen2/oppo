package com.oplus.deviceplugin.sdk.ui.panel;

import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class c extends Lambda implements Function1 {
    public final /* synthetic */ h a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar) {
        super(1);
        this.a = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        h hVar = this.a;
        View view = hVar.i;
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = hVar.c.g;
        if (cOUISpotLightEffectDrawable != null) {
            ConstraintLayout constraintLayout = hVar.g;
            float left = 0.0f;
            float top = 0.0f;
            while (view != null && !view.equals(constraintLayout)) {
                left += view.getLeft() - view.getScrollX();
                top += view.getTop() - view.getScrollY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            Pair pair = TuplesKt.to(Float.valueOf(left), Float.valueOf(top));
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.offsetLocation(fFloatValue, fFloatValue2);
            cOUISpotLightEffectDrawable.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        return Unit.INSTANCE;
    }
}
