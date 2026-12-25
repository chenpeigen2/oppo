package com.android.wm.shell.bubbles;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.window.WindowContainerToken;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.taskview.TaskView;
import com.android.wm.shell.taskview.TaskViewTaskController;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleTaskViewListener implements TaskView.Listener {
    private static final String TAG = "BubbleTaskViewListener";
    private Bubble mBubble;
    private final Callback mCallback;
    private final Context mContext;
    private final BubbleExpandedViewManager mExpandedViewManager;
    private final View mParentView;
    private PendingIntent mPendingIntent;
    private int mTaskId;
    private TaskView mTaskView;
    private boolean mInitialized = false;
    private boolean mDestroyed = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void onBackPressed();

        void onContentVisibilityChanged(boolean z);

        void onTaskCreated();

        void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo);
    }

    public BubbleTaskViewListener(Context context, BubbleTaskView bubbleTaskView, View view, BubbleExpandedViewManager bubbleExpandedViewManager, Callback callback) {
        this.mTaskId = -1;
        this.mContext = context;
        this.mTaskView = bubbleTaskView.getTaskView();
        this.mParentView = view;
        this.mExpandedViewManager = bubbleExpandedViewManager;
        this.mCallback = callback;
        bubbleTaskView.setDelegateListener(this);
        if (bubbleTaskView.isCreated()) {
            this.mTaskId = bubbleTaskView.getTaskId();
            callback.onTaskCreated();
        }
    }

    private boolean didBackingContentChange(Bubble bubble) {
        return (this.mBubble != null && this.mPendingIntent != null) != (bubble.getPendingIntent() != null);
    }

    private String getBubbleKey() {
        Bubble bubble = this.mBubble;
        return bubble != null ? bubble.getKey() : "";
    }

    private boolean isPendingIntentValid(PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            return false;
        }
        try {
            if (pendingIntent.getIntentSender() == null) {
                Log.w(TAG, "PendingIntent has null IntentSender");
                return false;
            }
            String creatorPackage = pendingIntent.getCreatorPackage();
            if (creatorPackage != null && !creatorPackage.isEmpty()) {
                return true;
            }
            Log.w(TAG, "PendingIntent has null or empty creator package");
            return false;
        } catch (Exception e) {
            Log.w(TAG, "Error checking PendingIntent validity: " + e.getMessage());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInitialized$0(ActivityOptions activityOptions, Rect rect) {
        BubbleLog.d("BubbleTaskViewListener.onInitialized() calling startActivity, bubble=%s hasCurrentTransition=%b", getBubbleKey(), Boolean.valueOf(this.mBubble.getCurrentTransition() != null));
        try {
            WindowContainerToken appBubbleRootTaskToken = this.mExpandedViewManager.getBubbleHelper().getAppBubbleRootTaskToken();
            if (appBubbleRootTaskToken == null || this.mBubble.isChat()) {
                activityOptions.setTaskAlwaysOnTop(true);
            }
            activityOptions.setPendingIntentBackgroundActivityStartMode(3);
            boolean z = this.mBubble.hasMetadataShortcutId() || (this.mBubble.isShortcut() && BubbleFlagHelper.enableCreateAnyBubble());
            BubbleTransitions.BubbleTransition currentTransition = this.mBubble.getCurrentTransition();
            Bubble bubble = this.mBubble;
            if (currentTransition != null) {
                bubble.getCurrentTransition().surfaceCreated();
            } else if (bubble.isApp() || this.mBubble.isNote()) {
                Context contextCreateContextAsUser = this.mContext.createContextAsUser(this.mBubble.getUser(), 4);
                Intent intent = new Intent();
                PendingIntent pendingIntent = this.mBubble.getPendingIntent();
                if (pendingIntent == null) {
                    pendingIntent = PendingIntent.getActivity(contextCreateContextAsUser, 0, this.mBubble.getIntent(), 167772160, null);
                }
                if (appBubbleRootTaskToken != null) {
                    activityOptions.setLaunchRootTask(appBubbleRootTaskToken);
                } else {
                    activityOptions.setLaunchNextToBubble(true);
                }
                this.mTaskView.startActivity(pendingIntent, intent, activityOptions, rect);
            } else if (z) {
                if (this.mBubble.isChat()) {
                    activityOptions.setLaunchedFromBubble(true);
                    activityOptions.setApplyActivityFlagsForBubbles(true);
                } else {
                    if (appBubbleRootTaskToken != null) {
                        activityOptions.setLaunchRootTask(appBubbleRootTaskToken);
                    } else {
                        activityOptions.setLaunchNextToBubble(true);
                    }
                    activityOptions.setApplyMultipleTaskFlagForShortcut(true);
                }
                this.mTaskView.startShortcutActivity(this.mBubble.getShortcutInfo(), activityOptions, rect);
            } else {
                if (!isPendingIntentValid(this.mPendingIntent)) {
                    Log.w(TAG, "mPendingIntent is invalid, removing bubble");
                    this.mExpandedViewManager.removeBubble(getBubbleKey(), 10);
                    return;
                }
                activityOptions.setLaunchedFromBubble(true);
                Bubble bubble2 = this.mBubble;
                if (bubble2 != null) {
                    bubble2.setPendingIntentActive();
                }
                Intent intent2 = new Intent();
                intent2.addFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
                intent2.addFlags(134217728);
                this.mTaskView.startActivity(this.mPendingIntent, intent2, activityOptions, rect);
            }
        } catch (RuntimeException e) {
            Log.e(TAG, "Exception while displaying bubble: " + getBubbleKey() + "; removing bubble", e);
            this.mExpandedViewManager.removeBubble(getBubbleKey(), 10);
        }
        this.mInitialized = true;
    }

    public int getTaskId() {
        return this.mTaskId;
    }

    public TaskView getTaskView() {
        return this.mTaskView;
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onBackPressedOnTaskRoot(int i) {
        if (this.mTaskId == i && this.mExpandedViewManager.isStackExpanded()) {
            this.mCallback.onBackPressed();
        }
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onInitialized() {
        BubbleLog.d("BubbleTaskViewListener.onInitialized() destroyed=%b initialized=%b bubble=%s", Boolean.valueOf(this.mDestroyed), Boolean.valueOf(this.mInitialized), getBubbleKey());
        if (this.mDestroyed || this.mInitialized) {
            return;
        }
        ActivityOptions activityOptionsMakeCustomAnimation = ActivityOptions.makeCustomAnimation(this.mContext, 0, 0);
        Rect rect = new Rect();
        this.mTaskView.getBoundsOnScreen(rect);
        View view = this.mParentView;
        BubbleTaskViewListener$$ExternalSyntheticLambda0 bubbleTaskViewListener$$ExternalSyntheticLambda0 = new BubbleTaskViewListener$$ExternalSyntheticLambda0();
        bubbleTaskViewListener$$ExternalSyntheticLambda0.f$0 = this;
        bubbleTaskViewListener$$ExternalSyntheticLambda0.f$1 = activityOptionsMakeCustomAnimation;
        bubbleTaskViewListener$$ExternalSyntheticLambda0.f$2 = rect;
        VarHandle.storeStoreFence();
        view.post(bubbleTaskViewListener$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onReleased() {
        this.mDestroyed = true;
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onSurfaceAlreadyCreated() {
        BubbleLog.d("BubbleTaskViewListener.onSurfaceAlreadyCreated() bubble=%s", getBubbleKey());
        if (this.mBubble.getCurrentTransition() != null) {
            this.mBubble.getCurrentTransition().surfaceCreated();
        }
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onTaskCreated(int i, ComponentName componentName) {
        BubbleLog.d("BubbleTaskViewListener.onTaskCreated() taskId=%d bubble=%s", Integer.valueOf(i), getBubbleKey());
        ExifInterface$$ExternalSyntheticOutline1.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onTaskCreated: taskId=", ", bubble="), getBubbleKey(), TAG);
        this.mTaskId = i;
        Bubble bubble = this.mBubble;
        if (bubble != null && bubble.isNote()) {
            this.mExpandedViewManager.setNoteBubbleTaskId(this.mBubble.getKey(), this.mTaskId);
        }
        TaskViewTaskController controller = this.mTaskView.getController();
        Bubble bubble2 = this.mBubble;
        boolean z = bubble2 != null && (bubble2.isApp() || this.mBubble.isShortcut());
        Rect rect = new Rect();
        this.mTaskView.getBoundsOnScreen(rect);
        controller.getTaskOrganizer().applyTransaction(BubbleUtils.getEnterBubbleTransaction(this.mExpandedViewManager.getBubbleHelper(), controller.getTaskToken(), rect, z));
        this.mCallback.onTaskCreated();
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (BubbleFlagHelper.enableCreateAnyBubble()) {
            this.mCallback.onTaskInfoChanged(runningTaskInfo);
        }
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onTaskRemovalStarted(int i) {
        Integer numValueOf = Integer.valueOf(i);
        String bubbleKey = getBubbleKey();
        Bubble bubble = this.mBubble;
        BubbleLog.d("BubbleTaskViewListener.onTaskRemovalStarted() taskId=%d bubble=%s bubbleTaskId=%s", numValueOf, bubbleKey, bubble != null ? Integer.valueOf(bubble.getTaskId()) : "null");
        Bubble bubble2 = this.mBubble;
        if (bubble2 != null) {
            this.mExpandedViewManager.removeBubble(bubble2.getKey(), i, 3);
        }
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            TaskViewTaskController controller = taskView.getController();
            ActivityManager.RunningTaskInfo taskInfo = controller.getTaskInfo();
            if (taskInfo != null && taskInfo.isRunning && this.mExpandedViewManager.getBubbleHelper().isAppBubbleTask(taskInfo)) {
                controller.getTaskOrganizer().applyTransaction(BubbleUtils.getExitBubbleTransaction(this.mExpandedViewManager.getBubbleHelper(), taskInfo.token, this.mTaskView.getCaptionInsetsOwner(), true, false));
            }
            this.mTaskView.release();
            ((ViewGroup) this.mParentView).removeView(this.mTaskView);
            this.mTaskView = null;
        }
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onTaskVisibilityChanged(int i, boolean z) {
        this.mCallback.onContentVisibilityChanged(z);
    }

    public boolean setBubble(Bubble bubble) {
        boolean z = this.mBubble == null || didBackingContentChange(bubble);
        this.mBubble = bubble;
        if (z) {
            this.mPendingIntent = bubble.getPendingIntent();
        }
        return z;
    }
}
