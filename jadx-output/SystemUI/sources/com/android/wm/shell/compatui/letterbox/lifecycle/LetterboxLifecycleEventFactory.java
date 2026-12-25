package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.window.TransitionInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface LetterboxLifecycleEventFactory {
    boolean canHandle(TransitionInfo.Change change);

    LetterboxLifecycleEvent createLifecycleEvent(TransitionInfo.Change change);
}
