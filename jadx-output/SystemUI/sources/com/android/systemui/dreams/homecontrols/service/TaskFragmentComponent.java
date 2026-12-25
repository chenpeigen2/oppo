package com.android.systemui.dreams.homecontrols.service;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.window.TaskFragmentCreationParams;
import android.window.TaskFragmentInfo;
import android.window.TaskFragmentOperation;
import android.window.TaskFragmentOrganizer;
import android.window.TaskFragmentOrganizerToken;
import android.window.TaskFragmentTransaction;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.util.concurrency.DelayableExecutor;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TaskFragmentComponent {
    private final Activity activity;
    private final DelayableExecutor executor;
    private final Binder fragmentToken = new Binder();
    private final Function0 hide;
    private final Function1 onCreateCallback;
    private final Function1 onInfoChangedCallback;
    private final TaskFragmentOrganizer organizer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        TaskFragmentComponent create(Activity activity, Function1 function1, Function1 function12, Function0 function0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Organizer extends TaskFragmentOrganizer {
        private final WeakReference<TaskFragmentComponent> component;

        public Organizer(WeakReference<TaskFragmentComponent> weakReference, Executor executor) {
            super(executor);
            this.component = weakReference;
        }

        public final WeakReference<TaskFragmentComponent> getComponent() {
            return this.component;
        }

        public void onTransactionReady(TaskFragmentTransaction taskFragmentTransaction) {
            TaskFragmentComponent taskFragmentComponent = this.component.get();
            if (taskFragmentComponent != null) {
                TaskFragmentComponent.access$handleTransactionReady(taskFragmentComponent, taskFragmentTransaction);
            }
        }
    }

    public TaskFragmentComponent(Activity activity, Function1 function1, Function1 function12, Function0 function0, DelayableExecutor delayableExecutor) {
        this.activity = activity;
        this.onCreateCallback = function1;
        this.onInfoChangedCallback = function12;
        this.hide = function0;
        this.executor = delayableExecutor;
        Organizer organizer = new Organizer(new WeakReference(this), delayableExecutor);
        organizer.registerOrganizer(true);
        this.organizer = organizer;
    }

    public static final void access$handleTransactionReady(TaskFragmentComponent taskFragmentComponent, TaskFragmentTransaction taskFragmentTransaction) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        for (TaskFragmentTransaction.Change change : taskFragmentTransaction.getChanges()) {
            TaskFragmentInfo taskFragmentInfo = change.getTaskFragmentInfo();
            if (taskFragmentInfo != null && Intrinsics.areEqual(taskFragmentInfo.getFragmentToken(), taskFragmentComponent.fragmentToken)) {
                switch (change.getType()) {
                    case 1:
                        windowContainerTransaction.addTaskFragmentOperation(taskFragmentComponent.fragmentToken, new TaskFragmentOperation.Builder(1002).build());
                        taskFragmentComponent.onCreateCallback.invoke(taskFragmentInfo);
                        break;
                    case 2:
                        taskFragmentComponent.onInfoChangedCallback.invoke(taskFragmentInfo);
                        break;
                    case 3:
                        taskFragmentComponent.hide.invoke();
                        break;
                    case 4:
                    case 6:
                        break;
                    case 5:
                        taskFragmentComponent.hide.invoke();
                        break;
                    default:
                        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(change.getType(), "Unknown TaskFragmentEvent="));
                        return;
                }
            }
        }
        taskFragmentComponent.organizer.onTransactionHandled(taskFragmentTransaction.getTransactionToken(), windowContainerTransaction, 6, false);
    }

    public final void createTaskFragment() {
        TaskFragmentOrganizerToken organizerToken = this.organizer.getOrganizerToken();
        Binder binder = this.fragmentToken;
        IBinder activityToken = this.activity.getActivityToken();
        activityToken.getClass();
        this.organizer.applyTransaction(new WindowContainerTransaction().createTaskFragment(new TaskFragmentCreationParams.Builder(organizerToken, binder, activityToken).setInitialRelativeBounds(new Rect()).setWindowingMode(1).build()), 6, false);
    }

    public final void destroy() {
        this.organizer.unregisterOrganizer();
    }

    public final void startActivityInTaskFragment(Intent intent) {
        TaskFragmentOrganizer taskFragmentOrganizer = this.organizer;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Binder binder = this.fragmentToken;
        IBinder activityToken = this.activity.getActivityToken();
        activityToken.getClass();
        taskFragmentOrganizer.applyTransaction(windowContainerTransaction.startActivityInTaskFragment(binder, activityToken, intent, (Bundle) null), 1, false);
    }
}
