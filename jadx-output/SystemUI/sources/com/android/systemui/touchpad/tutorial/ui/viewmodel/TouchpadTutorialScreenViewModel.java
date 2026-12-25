package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import android.view.MotionEvent;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface TouchpadTutorialScreenViewModel {
    Flow getTutorialState();

    boolean handleEvent(MotionEvent motionEvent);
}
