package com.oplus.vfxsdk.common.parameter;

import android.animation.ObjectAnimator;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IParameter {
    IParameter animate(Object obj);

    Object copyValue();

    ObjectAnimator createAnimator(Object obj);

    ObjectAnimator getAnimator();

    Object getValue();

    IParameter reset();

    void setAnimEndListener(Function0 function0);

    void setAnimStartListener(Function0 function0);

    void setValue(Object obj);
}
