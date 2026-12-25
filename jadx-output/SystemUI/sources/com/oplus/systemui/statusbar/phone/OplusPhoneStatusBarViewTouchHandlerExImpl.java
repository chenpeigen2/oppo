package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.OplusPhoneStatusBarViewTouchHandlerEx;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPhoneStatusBarViewTouchHandlerExImpl extends OplusPhoneStatusBarViewTouchHandlerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusPhoneStatusBarViewTouchHandlerExImpl";
    private final OplusStylusSwipeEnableObserverStarter stylusSwipeObserverStarter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OplusPhoneStatusBarViewTouchHandlerExImpl(OplusStylusSwipeEnableObserverStarter oplusStylusSwipeEnableObserverStarter) {
        this.stylusSwipeObserverStarter = oplusStylusSwipeEnableObserverStarter;
    }

    @Override // com.android.systemui.statusbar.phone.OplusPhoneStatusBarViewTouchHandlerEx
    public boolean isValidEvent(Context context, int i, MotionEvent motionEvent) throws Resources.NotFoundException {
        if (motionEvent.getAction() != 0) {
            return super.isValidEvent(context, i, motionEvent);
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.status_bar_ipe_pencil_swipe_region);
        boolean zIsStylusPointer = motionEvent.isStylusPointer();
        boolean state = this.stylusSwipeObserverStarter.getState();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("sbWidth: ", i, dimensionPixelSize, ", regionWidth: ", ", x: ");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, x, ", y: ", y, "， ");
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m(sbM, zIsStylusPointer, ", enable: ", state), null, 8);
        return !state || !zIsStylusPointer || motionEvent.getY() > ((float) dimensionPixelSize) || motionEvent.getX() < ((float) (i - dimensionPixelSize));
    }
}
