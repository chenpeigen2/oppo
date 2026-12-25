package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.DragEvent;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModeDragAndDropTransitionHandler implements Transitions.TransitionHandler {
    private final DesktopModeDragAndDropAnimatorHelper animatorHelper;
    private final List<Pair<IBinder, DragEvent>> pendingTransitionTokens = new ArrayList();
    private final Transitions transitions;

    public DesktopModeDragAndDropTransitionHandler(Transitions transitions, DesktopModeDragAndDropAnimatorHelper desktopModeDragAndDropAnimatorHelper) {
        this.transitions = transitions;
        this.animatorHelper = desktopModeDragAndDropAnimatorHelper;
    }

    private final Rect extractBounds(DragEvent dragEvent) {
        return new Rect((int) dragEvent.getX(), (int) dragEvent.getY(), dragEvent.getDragSurface().getWidth() + ((int) dragEvent.getX()), dragEvent.getDragSurface().getHeight() + ((int) dragEvent.getY()));
    }

    private final TransitionInfo.Change findRelevantChange(TransitionInfo transitionInfo) {
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            change.getClass();
            if (isValidTaskChange(change) && change.getMode() == 1) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == 1) {
            return (TransitionInfo.Change) CollectionsKt___CollectionsKt.first((List) arrayList);
        }
        Path$$ExternalSyntheticBUOutline0.m$1(ListPopupWindow$$ExternalSyntheticOutline0.m(arrayList.size(), "Expected 1 relevant change but found: "));
        return null;
    }

    private final boolean isValidTaskChange(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo;
        if (change.getTaskInfo() == null) {
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
        return (taskInfo2 == null || taskInfo2.taskId != -1) && (taskInfo = change.getTaskInfo()) != null && taskInfo.getWindowingMode() == 5;
    }

    public final IBinder handleDropEvent(WindowContainerTransaction windowContainerTransaction, DragEvent dragEvent) {
        IBinder iBinderStartTransition = this.transitions.startTransition(1, windowContainerTransaction, this);
        this.pendingTransitionTokens.add(new Pair<>(iBinderStartTransition, dragEvent));
        iBinderStartTransition.getClass();
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(final IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Object next;
        DragEvent dragEvent;
        Iterator<T> it = this.pendingTransitionTokens.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Pair) next).getFirst(), iBinder)) {
                break;
            }
        }
        Pair pair = (Pair) next;
        if (pair == null || (dragEvent = (DragEvent) pair.getSecond()) == null) {
            return false;
        }
        boolean zStartAnimation = startAnimation(transitionInfo, dragEvent, transaction, transitionFinishCallback);
        this.pendingTransitionTokens.removeIf(new Predicate() { // from class: com.android.wm.shell.desktopmode.DesktopModeDragAndDropTransitionHandler.startAnimation.1
            @Override // java.util.function.Predicate
            public final boolean test(Pair<? extends IBinder, ? extends DragEvent> pair2) {
                return Intrinsics.areEqual(pair2.getFirst(), iBinder);
            }
        });
        return zStartAnimation;
    }

    public final boolean startAnimation(TransitionInfo transitionInfo, DragEvent dragEvent, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Rect rectExtractBounds = extractBounds(dragEvent);
        TransitionInfo.Change changeFindRelevantChange = findRelevantChange(transitionInfo);
        SurfaceControl leash = changeFindRelevantChange.getLeash();
        Rect endAbsBounds = changeFindRelevantChange.getEndAbsBounds();
        transaction.hide(leash).setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).apply();
        this.animatorHelper.createAnimator(changeFindRelevantChange, rectExtractBounds, transitionFinishCallback).start();
        return true;
    }
}
