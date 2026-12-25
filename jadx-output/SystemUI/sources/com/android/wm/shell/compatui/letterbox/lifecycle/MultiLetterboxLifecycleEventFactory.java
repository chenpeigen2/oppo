package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.window.TransitionInfo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MultiLetterboxLifecycleEventFactory implements LetterboxLifecycleEventFactory {
    private final List<LetterboxLifecycleEventFactory> candidates;

    /* JADX WARN: Multi-variable type inference failed */
    public MultiLetterboxLifecycleEventFactory(List<? extends LetterboxLifecycleEventFactory> list) {
        this.candidates = list;
    }

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public boolean canHandle(TransitionInfo.Change change) {
        List<LetterboxLifecycleEventFactory> list = this.candidates;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((LetterboxLifecycleEventFactory) it.next()).canHandle(change)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory
    public LetterboxLifecycleEvent createLifecycleEvent(TransitionInfo.Change change) {
        Object next;
        Iterator<T> it = this.candidates.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((LetterboxLifecycleEventFactory) next).canHandle(change)) {
                break;
            }
        }
        LetterboxLifecycleEventFactory letterboxLifecycleEventFactory = (LetterboxLifecycleEventFactory) next;
        if (letterboxLifecycleEventFactory != null) {
            return letterboxLifecycleEventFactory.createLifecycleEvent(change);
        }
        return null;
    }
}
