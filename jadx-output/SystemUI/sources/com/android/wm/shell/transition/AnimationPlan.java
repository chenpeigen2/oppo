package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.util.ArrayMap;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerToken;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class AnimationPlan {
    static final String TAG = "TransitionMixpatcher";
    private final Predicate<WindowContainerToken> mAlreadyAnimatingContainers;
    private final ShellExecutor mMainExecutor;
    TransitionInfo mUnplannedInfo = null;
    final ArrayMap<ITransitionAnimation, TransitionInfo> mAnims = new ArrayMap<>();
    final ArrayMap<ITransitionAnimation, ArrayList<WindowContainerToken>> mToDetach = new ArrayMap<>();
    final ArrayMap<WindowContainerToken, WindowAnimationState> mTransferStates = new ArrayMap<>();
    final ArrayList<WindowContainerToken> mPendingDetachments = new ArrayList<>();
    private Runnable mOnAsyncAllDetached = null;
    final ArrayList<WindowContainerToken> mPlannedSoFar = new ArrayList<>();

    public AnimationPlan(@NonNull ShellExecutor shellExecutor, @NonNull Predicate<WindowContainerToken> predicate) {
        this.mMainExecutor = shellExecutor;
        this.mAlreadyAnimatingContainers = predicate;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005e, code lost:
    
        if (r3 == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
    
        r9.getChanges().add(r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        r0 = r0 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void copyChange(@android.annotation.NonNull android.window.WindowContainerToken r7, @android.annotation.NonNull android.window.TransitionInfo r8, @android.annotation.NonNull android.window.TransitionInfo r9) {
        /*
            r0 = 0
            r1 = r0
        L2:
            java.util.List r2 = r8.getChanges()
            int r2 = r2.size()
            if (r0 >= r2) goto L6b
            java.util.List r2 = r8.getChanges()
            java.lang.Object r2 = r2.get(r0)
            android.window.TransitionInfo$Change r2 = (android.window.TransitionInfo.Change) r2
            android.window.WindowContainerToken r3 = r2.getContainer()
            boolean r3 = r3.equals(r7)
            r4 = r1
        L1f:
            java.util.List r5 = r9.getChanges()
            int r5 = r5.size()
            if (r4 >= r5) goto L5e
            java.util.List r5 = r9.getChanges()
            java.lang.Object r5 = r5.get(r4)
            android.window.TransitionInfo$Change r5 = (android.window.TransitionInfo.Change) r5
            android.window.WindowContainerToken r5 = r5.getContainer()
            android.window.WindowContainerToken r6 = r2.getContainer()
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L5b
            if (r3 == 0) goto L57
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Trying to copy a change which already exists in destination: "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "TransitionMixpatcher"
            android.util.Slog.wtf(r8, r7)
            return
        L57:
            int r4 = r4 + 1
            r1 = r4
            goto L5e
        L5b:
            int r4 = r4 + 1
            goto L1f
        L5e:
            if (r3 == 0) goto L68
            java.util.List r7 = r9.getChanges()
            r7.add(r1, r2)
            return
        L68:
            int r0 = r0 + 1
            goto L2
        L6b:
            java.lang.String r7 = "container change doesn't exist in source"
            okio.Path$$ExternalSyntheticBUOutline0.m(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.AnimationPlan.copyChange(android.window.WindowContainerToken, android.window.TransitionInfo, android.window.TransitionInfo):void");
    }

    @NonNull
    public static TransitionInfo copyInfoWithoutChanges(@NonNull TransitionInfo transitionInfo) {
        TransitionInfo transitionInfo2 = new TransitionInfo(transitionInfo.getType(), 0);
        transitionInfo2.setTrack(transitionInfo.getTrack());
        transitionInfo2.setDebugId(transitionInfo.getDebugId());
        transitionInfo2.setFlags(transitionInfo.getFlags());
        for (int i = 0; i < transitionInfo.getRootCount(); i++) {
            transitionInfo2.addRoot(transitionInfo.getRoot(i));
        }
        return transitionInfo2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$detachAsync$1(ArrayList arrayList, List list, Throwable th) {
        detachPending(arrayList, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ TransitionInfo lambda$setAnimation$0(ITransitionAnimation iTransitionAnimation) {
        return copyInfoWithoutChanges(this.mUnplannedInfo);
    }

    public boolean detach(@NonNull WindowContainerToken windowContainerToken, @NonNull WindowAnimationState windowAnimationState) {
        if (isDetached(windowContainerToken)) {
            return false;
        }
        this.mTransferStates.put(windowContainerToken, windowAnimationState);
        return true;
    }

    @Deprecated
    public boolean detachAsync(@NonNull WindowContainerToken windowContainerToken, @NonNull DetachResult detachResult) {
        if (isDetached(windowContainerToken)) {
            return false;
        }
        this.mPendingDetachments.add(windowContainerToken);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(windowContainerToken);
        AnimationPlan$$ExternalSyntheticLambda1 animationPlan$$ExternalSyntheticLambda1 = new AnimationPlan$$ExternalSyntheticLambda1();
        animationPlan$$ExternalSyntheticLambda1.f$0 = this;
        animationPlan$$ExternalSyntheticLambda1.f$1 = arrayList;
        VarHandle.storeStoreFence();
        detachResult.whenCompleteAsync(animationPlan$$ExternalSyntheticLambda1, this.mMainExecutor);
        return true;
    }

    public void detachPending(@NonNull List<WindowContainerToken> list, @NonNull List<WindowAnimationState> list2) {
        if (list.size() != list2.size()) {
            throw new IllegalArgumentException("Detached " + list.size() + " containers but only got " + list2.size() + " states back.");
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -243814110898670290L, 4L, String.valueOf(list), Long.valueOf(this.mPendingDetachments.size()));
        }
        for (int i = 0; i < list2.size(); i++) {
            WindowContainerToken windowContainerToken = list.get(i);
            this.mTransferStates.put(windowContainerToken, list2.get(i));
            if (!this.mPendingDetachments.remove(windowContainerToken)) {
                Gson$$ExternalSyntheticBUOutline0.m$1(windowContainerToken, "Possible double-detach of ");
                return;
            }
        }
        if (this.mOnAsyncAllDetached == null || !this.mPendingDetachments.isEmpty()) {
            return;
        }
        Runnable runnable = this.mOnAsyncAllDetached;
        this.mOnAsyncAllDetached = null;
        runnable.run();
    }

    public boolean hasPendingTransfer() {
        return (this.mToDetach.isEmpty() && this.mPendingDetachments.isEmpty()) ? false : true;
    }

    public boolean isDetached(@NonNull WindowContainerToken windowContainerToken) {
        return this.mTransferStates.containsKey(windowContainerToken) || this.mPendingDetachments.contains(windowContainerToken) || this.mAlreadyAnimatingContainers.test(windowContainerToken);
    }

    public void setAnimation(@NonNull WindowContainerToken windowContainerToken, @NonNull ITransitionAnimation iTransitionAnimation) {
        for (int i = 0; i < this.mAnims.size(); i++) {
            if (this.mAnims.valueAt(i).getChange(windowContainerToken) != null) {
                Path$$ExternalSyntheticBUOutline0.m("Only one animation allowed per container.");
                return;
            }
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_MIXPATCHER_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_MIXPATCHER, -3881704512410668592L, 0L, String.valueOf(windowContainerToken), String.valueOf(iTransitionAnimation.getDebugName()));
        }
        this.mPlannedSoFar.add(windowContainerToken);
        TransitionInfo transitionInfo = this.mUnplannedInfo;
        ArrayMap<ITransitionAnimation, TransitionInfo> arrayMap = this.mAnims;
        AnimationPlan$$ExternalSyntheticLambda0 animationPlan$$ExternalSyntheticLambda0 = new AnimationPlan$$ExternalSyntheticLambda0();
        animationPlan$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        copyChange(windowContainerToken, transitionInfo, arrayMap.computeIfAbsent(iTransitionAnimation, animationPlan$$ExternalSyntheticLambda0));
    }

    public void whenAllDetached(@NonNull Runnable runnable) {
        if (this.mOnAsyncAllDetached == null) {
            this.mOnAsyncAllDetached = runnable;
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Double-registering allDetached callback.");
        }
    }
}
