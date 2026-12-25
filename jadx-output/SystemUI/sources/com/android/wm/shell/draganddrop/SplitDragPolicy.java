package com.android.wm.shell.draganddrop;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ClipDescription;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.util.Property;
import android.util.Slog;
import android.view.View;
import android.window.WindowContainerToken;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.draganddrop.anim.HoverAnimProps;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.draganddrop.DragAndDropConstants;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SplitDragPolicy implements DropTarget {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "SplitDragPolicy";
    private final Context mContext;
    private Target mCurrentHoverTarget;
    private int mCurrentSnapPosition;
    private final RectF mDisallowHitRegion;
    private final DragZoneAnimator mDragZoneAnimator;
    private DragAndDropPolicyExt mExtImpl;
    private final Starter mFullscreenStarter;
    private final Map<Integer, List<List<HoverAnimProps>>> mHoverAnimProps;
    private InstanceId mLoggerSessionId;
    private DragSession mSession;
    private final SplitScreenController mSplitScreen;
    private final Starter mSplitscreenStarter;
    private ArrayList<Target> mTargets;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DefaultStarter implements Starter {
        private final Context mContext;

        public DefaultStarter(Context context) {
            this.mContext = context;
        }

        @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
        public void enterSplitScreen(int i, boolean z) {
            throw new UnsupportedOperationException("enterSplitScreen not implemented by starter");
        }

        @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
        public void exitSplitScreen(int i, int i2) {
            throw new UnsupportedOperationException("exitSplitScreen not implemented by starter");
        }

        @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
        public void startIntent(PendingIntent pendingIntent, int i, Intent intent, int i2, Bundle bundle, WindowContainerToken windowContainerToken, @SplitScreenConstants.SplitIndex int i3) throws PendingIntent.CanceledException {
            if (windowContainerToken != null && ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -9147733928334905053L, 0L, null);
            }
            try {
                pendingIntent.send(this.mContext, 0, intent, null, null, null, bundle);
            } catch (PendingIntent.CanceledException e) {
                Slog.e(SplitDragPolicy.TAG, "Failed to launch activity", e);
            }
        }

        @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
        public void startShortcut(String str, String str2, int i, Bundle bundle, UserHandle userHandle) {
            try {
                ((LauncherApps) this.mContext.getSystemService(LauncherApps.class)).startShortcut(str, str2, null, bundle, userHandle);
            } catch (ActivityNotFoundException e) {
                Slog.e(SplitDragPolicy.TAG, "Failed to launch shortcut", e);
            }
        }

        @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
        public void startTask(int i, int i2, Bundle bundle, WindowContainerToken windowContainerToken) {
            if (windowContainerToken != null && ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -9147733928334905053L, 0L, null);
            }
            try {
                ActivityTaskManager.getService().startActivityFromRecents(i, bundle);
            } catch (RemoteException e) {
                Slog.e(SplitDragPolicy.TAG, "Failed to launch task", e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Starter {
        void enterSplitScreen(int i, boolean z);

        void exitSplitScreen(int i, int i2);

        void startIntent(PendingIntent pendingIntent, int i, Intent intent, @SplitScreenConstants.SplitPosition int i2, Bundle bundle, WindowContainerToken windowContainerToken, @SplitScreenConstants.SplitIndex int i3);

        void startShortcut(String str, String str2, @SplitScreenConstants.SplitPosition int i, Bundle bundle, UserHandle userHandle);

        void startTask(int i, @SplitScreenConstants.SplitPosition int i2, Bundle bundle, WindowContainerToken windowContainerToken);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class Target {
        static final int TYPE_FULLSCREEN = 0;
        static final int TYPE_SPLIT_BOTTOM = 4;
        public static final int TYPE_SPLIT_LEFT = 1;
        static final int TYPE_SPLIT_RIGHT = 3;
        static final int TYPE_SPLIT_TOP = 2;
        final Rect drawRegion;
        final Rect hitRegion;

        @SplitScreenConstants.SplitIndex
        int index;

        @Type
        final int type;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @Retention(RetentionPolicy.RUNTIME)
        public @interface Type {
        }

        public Target(@Type int i, Rect rect, Rect rect2, @SplitScreenConstants.SplitIndex int i2) {
            this.type = i;
            this.hitRegion = rect;
            this.drawRegion = rect2;
            this.index = i2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Target {type=");
            sb.append(this.type);
            sb.append(" hit=");
            sb.append(this.hitRegion);
            sb.append(" draw=");
            sb.append(this.drawRegion);
            sb.append(" index=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.index, "}", sb);
        }
    }

    public SplitDragPolicy(Context context, SplitScreenController splitScreenController, Starter starter, DragZoneAnimator dragZoneAnimator) {
        this.mTargets = new ArrayList<>();
        this.mDisallowHitRegion = new RectF();
        this.mHoverAnimProps = new HashMap();
        this.mCurrentSnapPosition = -1;
        this.mContext = context;
        this.mSplitScreen = splitScreenController;
        this.mFullscreenStarter = starter;
        this.mSplitscreenStarter = splitScreenController;
        this.mDragZoneAnimator = dragZoneAnimator;
        this.mExtImpl = new DragAndDropPolicyExt(splitScreenController, context);
    }

    private void launchApp(DragSession dragSession, Starter starter, @SplitScreenConstants.SplitPosition int i, WindowContainerToken windowContainerToken, @SplitScreenConstants.SplitIndex int i2) {
        int i3;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            i3 = i2;
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -5327264486262687867L, 5L, Long.valueOf(i), Long.valueOf(i3));
        } else {
            i3 = i2;
        }
        ClipDescription clipDescription = dragSession.getClipDescription();
        boolean zHasMimeType = clipDescription.hasMimeType("application/vnd.android.task");
        boolean zHasMimeType2 = clipDescription.hasMimeType("application/vnd.android.shortcut");
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setDisallowEnterPictureInPictureWhileLaunching(true);
        activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
        Bundle bundle = activityOptionsMakeBasic.toBundle();
        if (dragSession.appData.hasExtra("android.intent.extra.ACTIVITY_OPTIONS")) {
            bundle.putAll(dragSession.appData.getBundleExtra("android.intent.extra.ACTIVITY_OPTIONS"));
        }
        UserHandle userHandle = (UserHandle) dragSession.appData.getParcelableExtra("android.intent.extra.USER");
        if (zHasMimeType) {
            starter.startTask(dragSession.appData.getIntExtra("android.intent.extra.TASK_ID", -1), i, bundle, windowContainerToken);
            return;
        }
        if (zHasMimeType2) {
            if (windowContainerToken != null && ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 1109347913185901988L, 0L, null);
            }
            starter.startShortcut(dragSession.appData.getStringExtra("android.intent.extra.PACKAGE_NAME"), dragSession.appData.getStringExtra("android.intent.extra.shortcut.ID"), i, bundle, userHandle);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) dragSession.appData.getParcelableExtra("android.intent.extra.PENDING_INTENT");
        if (Build.IS_DEBUGGABLE && !userHandle.equals(pendingIntent.getCreatorUserHandle())) {
            Log.e(TAG, "Expected app intent's EXTRA_USER to match pending intent user");
        }
        starter.startIntent(pendingIntent, userHandle.getIdentifier(), null, i, bundle, windowContainerToken, i3);
    }

    private void launchIntent(DragSession dragSession, Starter starter, @SplitScreenConstants.SplitPosition int i, WindowContainerToken windowContainerToken, @SplitScreenConstants.SplitIndex int i2) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -4103711109691327801L, 1L, Long.valueOf(i));
        }
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setDisallowEnterPictureInPictureWhileLaunching(true);
        activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(2);
        activityOptionsMakeBasic.setPendingIntentLaunchFlags(402653184);
        Bundle bundle = activityOptionsMakeBasic.toBundle();
        PendingIntent pendingIntent = dragSession.launchableIntent;
        starter.startIntent(pendingIntent, pendingIntent.getCreatorUserHandle().getIdentifier(), null, i, bundle, windowContainerToken, i2);
    }

    private void reset() {
        this.mCurrentHoverTarget = null;
        this.mCurrentSnapPosition = -1;
    }

    public DragAndDropPolicyExt getExtImpl() {
        return this.mExtImpl;
    }

    @Override // com.android.wm.shell.draganddrop.DropTarget
    public int getNumTargets() {
        return this.mTargets.size();
    }

    @Override // com.android.wm.shell.draganddrop.DropTarget
    public Target getTargetAtLocation(int i, int i2) {
        if (this.mDisallowHitRegion.contains(i, i2)) {
            return null;
        }
        for (int size = this.mTargets.size() - 1; size >= 0; size--) {
            Target target = this.mTargets.get(size);
            if (target.hitRegion.contains(i, i2)) {
                return target;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    @Override // com.android.wm.shell.draganddrop.DropTarget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.ArrayList<com.android.wm.shell.draganddrop.SplitDragPolicy.Target> getTargets(android.graphics.Insets r12) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.draganddrop.SplitDragPolicy.getTargets(android.graphics.Insets):java.util.ArrayList");
    }

    @Override // com.android.wm.shell.draganddrop.DropTarget
    public void onDropped(Target target, WindowContainerToken windowContainerToken) {
        int i;
        SplitScreenController splitScreenController;
        if (target == null || !this.mTargets.contains(target)) {
            return;
        }
        int i2 = target.type;
        int i3 = (i2 == 2 || i2 == 1) ? 1 : 0;
        if (i2 == 0 || (splitScreenController = this.mSplitScreen) == null) {
            i = -1;
        } else {
            i = i3 ^ 1;
            splitScreenController.onDroppedToSplit(i, this.mLoggerSessionId);
        }
        int i4 = i;
        Starter starter = target.type == 0 ? this.mFullscreenStarter : this.mSplitscreenStarter;
        DragSession dragSession = this.mSession;
        Intent intent = dragSession.appData;
        int i5 = target.index;
        if (intent != null) {
            launchApp(dragSession, starter, i4, windowContainerToken, i5);
        } else {
            launchIntent(dragSession, starter, i4, windowContainerToken, i5);
        }
    }

    @Override // com.android.wm.shell.draganddrop.DropTarget
    public void onHoveringOver(Target target) {
        SplitScreenController splitScreenController = this.mSplitScreen;
        if (splitScreenController != null) {
            splitScreenController.isLeftRightSplit();
        }
        SplitScreenController splitScreenController2 = this.mSplitScreen;
        if (splitScreenController2 == null || !splitScreenController2.isSplitScreenVisible()) {
            return;
        }
        this.mCurrentHoverTarget = target;
        if (target == null) {
            this.mDragZoneAnimator.animateDragTargets(List.of(new BiConsumer<Target, View>(this) { // from class: com.android.wm.shell.draganddrop.SplitDragPolicy.1
                @Override // java.util.function.BiConsumer
                public void accept(Target target2, View view) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, target2.drawRegion.left);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, target2.drawRegion.top);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.play(objectAnimatorOfFloat);
                    animatorSet.play(objectAnimatorOfFloat2);
                    animatorSet.play(objectAnimatorOfFloat3);
                    animatorSet.play(objectAnimatorOfFloat4);
                    animatorSet.start();
                }
            }));
            return;
        }
        this.mCurrentSnapPosition = 1;
        ArrayList arrayList = new ArrayList();
        final List<HoverAnimProps> list = this.mHoverAnimProps.get(1).get(target.index);
        arrayList.add(new BiConsumer<Target, View>(this) { // from class: com.android.wm.shell.draganddrop.SplitDragPolicy.2
            @Override // java.util.function.BiConsumer
            public void accept(Target target2, View view) {
                if (list.isEmpty()) {
                    return;
                }
                int size = list.size();
                int i = target2.index;
                if (size < i + 1) {
                    return;
                }
                HoverAnimProps hoverAnimProps = (HoverAnimProps) list.get(i);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, hoverAnimProps.getTransX());
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, hoverAnimProps.getTransY());
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, hoverAnimProps.getScaleX());
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, hoverAnimProps.getScaleY());
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfFloat);
                animatorSet.play(objectAnimatorOfFloat2);
                animatorSet.play(objectAnimatorOfFloat3);
                animatorSet.play(objectAnimatorOfFloat4);
                animatorSet.start();
            }
        });
        this.mDragZoneAnimator.animateDragTargets(arrayList);
    }

    @Override // com.android.wm.shell.draganddrop.DropTarget
    public void start(DragSession dragSession, InstanceId instanceId) {
        this.mLoggerSessionId = instanceId;
        this.mSession = dragSession;
        Intent intent = dragSession.appData;
        RectF rectF = intent != null ? (RectF) intent.getExtra(DragAndDropConstants.EXTRA_DISALLOW_HIT_REGION) : null;
        RectF rectF2 = this.mDisallowHitRegion;
        if (rectF == null) {
            rectF2.setEmpty();
        } else {
            rectF2.set(rectF);
        }
    }

    public SplitDragPolicy(Context context, SplitScreenController splitScreenController, DragZoneAnimator dragZoneAnimator) {
        this(context, splitScreenController, new DefaultStarter(context), dragZoneAnimator);
    }
}
