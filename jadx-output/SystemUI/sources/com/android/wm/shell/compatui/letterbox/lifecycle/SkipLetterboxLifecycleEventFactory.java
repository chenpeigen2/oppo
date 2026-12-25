package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.window.TransitionInfo;
import com.android.wm.shell.dagger.WMSingleton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public final class SkipLetterboxLifecycleEventFactory implements LetterboxLifecycleEventFactory {
    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public boolean canHandle(TransitionInfo.Change change) {
        return LetterboxLifecycleEventKt.shouldSkipForLetterbox(change);
    }

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public LetterboxLifecycleEvent createLifecycleEvent(TransitionInfo.Change change) {
        return null;
    }
}
