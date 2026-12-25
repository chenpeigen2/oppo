package com.android.systemui.statusbar.notification.stack;

import androidx.dynamicanimation.animation.SpringForce;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MagneticRowListener {
    String getRowLoggingKey();

    void setMagneticTranslation(float f);

    void triggerMagneticForce(float f, SpringForce springForce, float f2);
}
