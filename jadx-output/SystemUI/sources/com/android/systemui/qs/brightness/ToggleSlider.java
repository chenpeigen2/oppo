package com.android.systemui.qs.brightness;

import android.view.MotionEvent;
import com.android.settingslib.RestrictedLockUtils;
import com.coui.appcompat.seekbar.DeformedValueBean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ToggleSlider {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
    }

    int getMax();

    int getValue();

    boolean mirrorTouchEvent(MotionEvent motionEvent);

    default void setDeformedParams(DeformedValueBean deformedValueBean) {
    }

    default void setDeformedTranslation(float f, float f2) {
    }

    void setEnforcedAdmin(RestrictedLockUtils.EnforcedAdmin enforcedAdmin);

    void setMax(int i);

    void setMirrorControllerAndMirror(MirrorController mirrorController);

    void setOnChangedListener(Listener listener);

    void setValue(int i);

    default void setValue(int i, float f, int i2, long j) {
    }
}
