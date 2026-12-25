package com.android.wm.shell.bubbles;

import android.annotation.NonNull;
import android.app.PendingIntent;
import android.app.TaskInfo;
import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.UserHandle;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.bubbles.appinfo.BubbleAppInfoProvider;
import com.android.wm.shell.bubbles.logging.BubbleLogger;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.BubbleBarUpdate;
import com.android.wm.shell.shared.bubbles.RemovedBubble;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.taskview.TaskViewTaskController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class BubbleData {
    private static final Comparator<Bubble> BUBBLES_BY_SORT_KEY_DESCENDING = Comparator.comparing(new BubbleData$$ExternalSyntheticLambda5()).reversed();
    private static final String TAG = "Bubbles";
    private BubbleAppInfoProvider mAppInfoProvider;
    private final Executor mBgExecutor;
    private Bubbles.BubbleMetadataFlagListener mBubbleMetadataFlagListener;
    private final List<Bubble> mBubbles;
    private Bubbles.PendingIntentCanceledListener mCancelledListener;
    private final Context mContext;
    private int mCurrentUserId;
    private final BubbleEducationController mEducationController;
    private boolean mExpanded;
    private Listener mListener;
    private BubbleLogger mLogger;
    private final Executor mMainExecutor;
    private int mMaxBubbles;
    private int mMaxOverflowBubbles;
    private boolean mNeedsTrimming;
    private final BubbleOverflow mOverflow;
    private final List<Bubble> mOverflowBubbles;
    private final HashMap<String, Bubble> mPendingBubbles;
    private final BubblePositioner mPositioner;
    private BubbleViewProvider mSelectedBubble;
    private boolean mShowingOverflow;
    private Update mStateChange;
    private final ArrayMap<LocusId, Bubble> mSuppressedBubbles = new ArrayMap<>();
    private final ArraySet<LocusId> mVisibleLocusIds = new ArraySet<>();
    private TimeSource mTimeSource = new BubbleData$$ExternalSyntheticLambda6();
    private boolean mSensitiveNotificationProtectionActive = false;
    private HashMap<String, String> mSuppressedGroupKeys = new HashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Listener {
        void applyUpdate(Update update);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    interface TimeSource {
        long currentTimeMillis();
    }

    public BubbleData(Context context, BubbleLogger bubbleLogger, BubblePositioner bubblePositioner, BubbleEducationController bubbleEducationController, BubbleAppInfoProvider bubbleAppInfoProvider, @ShellMainThread Executor executor, @ShellBackgroundThread Executor executor2) {
        this.mContext = context;
        this.mLogger = bubbleLogger;
        this.mPositioner = bubblePositioner;
        this.mEducationController = bubbleEducationController;
        this.mMainExecutor = executor;
        this.mBgExecutor = executor2;
        this.mAppInfoProvider = bubbleAppInfoProvider;
        this.mOverflow = new BubbleOverflow(context, bubblePositioner);
        ArrayList arrayList = new ArrayList();
        this.mBubbles = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.mOverflowBubbles = arrayList2;
        this.mPendingBubbles = new HashMap<>();
        this.mStateChange = new Update(arrayList, arrayList2, 0);
        this.mMaxBubbles = bubblePositioner.getMaxBubbles();
        this.mMaxOverflowBubbles = context.getResources().getInteger(R.integer.bubbles_max_overflow);
    }

    private void dispatchPendingChanges() {
        int i = 0;
        if (this.mListener != null && this.mStateChange.anythingChanged()) {
            Update update = this.mStateChange;
            BubbleViewProvider bubbleViewProvider = this.mSelectedBubble;
            update.shouldShowEducation = (bubbleViewProvider == null || !this.mEducationController.shouldShowStackEducation(bubbleViewProvider) || this.mExpanded) ? false : true;
            this.mListener.applyUpdate(this.mStateChange);
        }
        this.mStateChange = new Update(this.mBubbles, this.mOverflowBubbles, i);
    }

    private void doAdd(Bubble bubble) {
        BubbleLog.d("BubbleData.doAdd() bubble key=%s", bubble.getKey());
        this.mBubbles.add(0, bubble);
        Update update = this.mStateChange;
        update.addedBubble = bubble;
        update.orderChanged = this.mBubbles.size() > 1;
        if (isExpanded()) {
            return;
        }
        setSelectedBubbleInternal(this.mBubbles.get(0));
    }

    private void doRemove(String str, int i) throws PendingIntent.CanceledException {
        if (this.mPendingBubbles.containsKey(str)) {
            this.mPendingBubbles.remove(str);
        }
        boolean z = i == 5 || i == 9 || i == 7 || i == 4 || i == 12 || i == 13 || i == 8 || i == 16;
        int iIndexForKey = indexForKey(str);
        if (iIndexForKey != -1) {
            Bubble bubble = this.mBubbles.get(iIndexForKey);
            BubbleLog.d("BubbleData.doRemove() bubble key=%s reason=%s", bubble.getKey(), Bubbles.dismissReasonToString(i));
            bubble.stopInflation();
            doOverflow(i, bubble);
            if (this.mBubbles.size() == 1) {
                setExpandedInternal(false);
                this.mSelectedBubble = null;
            }
            if (iIndexForKey < this.mBubbles.size() - 1) {
                this.mStateChange.orderChanged = true;
            }
            this.mBubbles.remove(iIndexForKey);
            this.mStateChange.bubbleRemoved(bubble, i);
            if (!isExpanded()) {
                this.mStateChange.orderChanged |= repackAll();
            }
            if (Objects.equals(this.mSelectedBubble, bubble)) {
                setNewSelectedIndex(iIndexForKey);
            }
            maybeSendDeleteIntent(i, bubble);
            if (this.mPositioner.isShowingInBubbleBar()) {
                logBubbleBarBubbleRemoved(bubble, i);
                return;
            }
            return;
        }
        if (hasOverflowBubbleWithKey(str) && z) {
            Bubble overflowBubbleWithKey = getOverflowBubbleWithKey(str);
            BubbleLog.d("BubbleData.doRemove() cancel overflow bubble=%s reason=%s", str, Bubbles.dismissReasonToString(i));
            if (overflowBubbleWithKey != null) {
                overflowBubbleWithKey.stopInflation();
            }
            if (!this.mPositioner.isShowingInBubbleBar()) {
                this.mLogger.logStackOverflowRemove(overflowBubbleWithKey, i);
            }
            this.mOverflowBubbles.remove(overflowBubbleWithKey);
            this.mStateChange.bubbleRemoved(overflowBubbleWithKey, i);
            Update update = this.mStateChange;
            update.removedOverflowBubble = overflowBubbleWithKey;
            update.showOverflowChanged = this.mOverflowBubbles.isEmpty();
        }
        if (hasSuppressedBubbleWithKey(str) && z) {
            Bubble suppressedBubbleWithKey = getSuppressedBubbleWithKey(str);
            BubbleLog.d("BubbleData.doRemove() cancel suppressed bubble=%s reason=%s", str, Bubbles.dismissReasonToString(i));
            if (suppressedBubbleWithKey != null) {
                this.mSuppressedBubbles.remove(suppressedBubbleWithKey.getLocusId());
                suppressedBubbleWithKey.stopInflation();
                this.mStateChange.bubbleRemoved(suppressedBubbleWithKey, i);
            }
        }
    }

    private void doSuppress(Bubble bubble) {
        BubbleLog.d("BubbleData.doSuppress() bubble key=%s", bubble.getKey());
        this.mStateChange.suppressedBubble = bubble;
        bubble.setSuppressBubble(true);
        int iIndexOf = this.mBubbles.indexOf(bubble);
        this.mStateChange.orderChanged = this.mBubbles.size() - 1 != iIndexOf;
        this.mBubbles.remove(iIndexOf);
        if (Objects.equals(this.mSelectedBubble, bubble)) {
            if (this.mBubbles.isEmpty()) {
                this.mSelectedBubble = null;
            } else {
                setNewSelectedIndex(0);
            }
        }
    }

    private void doUnsuppress(Bubble bubble) {
        BubbleLog.d("BubbleData.doUnsuppress() bubble key=%s", bubble.getKey());
        bubble.setSuppressBubble(false);
        this.mStateChange.unsuppressedBubble = bubble;
        this.mBubbles.add(bubble);
        if (this.mBubbles.size() > 1) {
            repackAll();
            this.mStateChange.orderChanged = true;
        }
        if (this.mBubbles.get(0) == bubble) {
            setNewSelectedIndex(0);
        }
    }

    private void doUpdate(Bubble bubble, boolean z) {
        BubbleLog.d("BubbleData.doUpdate() bubble key=%s", bubble.getKey());
        this.mStateChange.updatedBubble = bubble;
        if (isExpanded() || !z) {
            return;
        }
        int iIndexOf = this.mBubbles.indexOf(bubble);
        this.mBubbles.remove(bubble);
        this.mBubbles.add(0, bubble);
        this.mStateChange.orderChanged = iIndexOf != 0;
        setSelectedBubbleInternal(this.mBubbles.get(0));
    }

    private List<Bubble> filterAllBubbles(Predicate<Bubble> predicate) {
        ArrayList arrayList = new ArrayList();
        for (Bubble bubble : this.mPendingBubbles.values()) {
            if (predicate.test(bubble)) {
                arrayList.add(bubble);
            }
        }
        for (Bubble bubble2 : this.mSuppressedBubbles.values()) {
            if (predicate.test(bubble2)) {
                arrayList.add(bubble2);
            }
        }
        for (Bubble bubble3 : this.mBubbles) {
            if (predicate.test(bubble3)) {
                arrayList.add(bubble3);
            }
        }
        for (Bubble bubble4 : this.mOverflowBubbles) {
            if (predicate.test(bubble4)) {
                arrayList.add(bubble4);
            }
        }
        return arrayList;
    }

    private Bubble findAndRemoveBubbleFromOverflow(String str) {
        Bubble bubbleInStackWithKey = getBubbleInStackWithKey(str);
        if (bubbleInStackWithKey != null) {
            return bubbleInStackWithKey;
        }
        Bubble overflowBubbleWithKey = getOverflowBubbleWithKey(str);
        if (overflowBubbleWithKey != null) {
            this.mOverflowBubbles.remove(overflowBubbleWithKey);
            this.mOverflowBubbles.remove(overflowBubbleWithKey);
            if (this.mOverflowBubbles.isEmpty()) {
                this.mStateChange.showOverflowChanged = true;
                return overflowBubbleWithKey;
            }
        } else if (this.mPendingBubbles.containsKey(str)) {
            return this.mPendingBubbles.get(str);
        }
        return overflowBubbleWithKey;
    }

    private Bubble getBubbleInStackWithLocusId(LocusId locusId) {
        if (locusId == null) {
            return null;
        }
        List<Bubble> list = this.mBubbles;
        BubbleData$$ExternalSyntheticLambda1 bubbleData$$ExternalSyntheticLambda1 = new BubbleData$$ExternalSyntheticLambda1(3);
        bubbleData$$ExternalSyntheticLambda1.f$0 = locusId;
        VarHandle.storeStoreFence();
        return getBubbleWithPredicate(list, (Predicate<Bubble>) bubbleData$$ExternalSyntheticLambda1);
    }

    private static Bubble getBubbleWithPredicate(@NonNull List<Bubble> list, @NonNull Predicate<Bubble> predicate) {
        for (int i = 0; i < list.size(); i++) {
            Bubble bubble = list.get(i);
            if (predicate.test(bubble)) {
                return bubble;
            }
        }
        return null;
    }

    private int indexForKey(String str) {
        for (int i = 0; i < this.mBubbles.size(); i++) {
            if (this.mBubbles.get(i).getKey().equals(str)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getBubbleInStackWithKey$12(String str, Bubble bubble) {
        return bubble.getKey().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getBubbleInStackWithLocusId$13(LocusId locusId, Bubble bubble) {
        return locusId.equals(bubble.getLocusId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getBubbleInStackWithTaskId$11(int i, Bubble bubble) {
        return bubble.getTaskId() == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getBubbleInStackWithView$14(View view, Bubble bubble) {
        return bubble.getIconView() != null && bubble.getIconView().equals(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getOverflowBubbleWithKey$15(String str, Bubble bubble) {
        return bubble.getKey().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getPendingBubbleWithKey$17(String str, Bubble bubble) {
        return bubble.getKey().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getSuppressedBubbleWithKey$16(String str, Bubble bubble) {
        return bubble.getKey().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$hasAnyBubbleWithTaskId$10(int i, Bubble bubble) {
        return bubble.getTaskId() == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$hasBubbleInStackWithTaskView$0(TaskViewTaskController taskViewTaskController, Bubble bubble) {
        return bubble.getTaskView().getController() == taskViewTaskController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$hasSuppressedBubbleWithKey$1(String str, Bubble bubble) {
        return bubble.getKey().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$removeBubblesForUser$6(int i, Bubble bubble) {
        return i == bubble.getUser().getIdentifier();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$removeBubblesWithInvalidShortcuts$2(String str, Set set, Bubble bubble) {
        boolean zEquals = str.equals(bubble.getPackageName());
        boolean zHasMetadataShortcutId = bubble.hasMetadataShortcutId();
        boolean z = false;
        if (zEquals && zHasMetadataShortcutId) {
            boolean z2 = bubble.hasMetadataShortcutId() && bubble.getShortcutInfo() != null && bubble.getShortcutInfo().isEnabled() && set.contains(bubble.getShortcutInfo().getId());
            if (zEquals && !z2) {
                z = true;
            }
            if (z) {
                BubbleLog.d("BubbleData.removeBubblesWithInvalidShortcuts() bubble=%s", bubble.getKey());
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeBubblesWithInvalidShortcuts$3(int i, Bubble bubble) {
        dismissBubbleWithKey(bubble.getKey(), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$removeBubblesWithPackageName$4(String str, Bubble bubble) {
        return bubble.getPackageName().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeBubblesWithPackageName$5(int i, Bubble bubble) {
        dismissBubbleWithKey(bubble.getKey(), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$trim$7(Bubble bubble) {
        return !bubble.equals(this.mSelectedBubble);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$trim$8(ArrayList arrayList, int i, Bubble bubble) {
        if (arrayList.size() < i) {
            arrayList.add(bubble);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$trim$9(Bubble bubble) throws PendingIntent.CanceledException {
        doRemove(bubble.getKey(), 2);
    }

    private void logBubbleBarBubbleRemoved(Bubble bubble, int i) {
        if (i == 3) {
            this.mLogger.log(bubble, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_ACTIVITY_FINISH);
            return;
        }
        if (i != 4) {
            if (i == 5) {
                this.mLogger.log(bubble, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_REMOVED_CANCELED);
                return;
            } else if (i != 7) {
                return;
            }
        }
        this.mLogger.log(bubble, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_REMOVED_BLOCKED);
    }

    private void maybeSendDeleteIntent(int i, @NonNull Bubble bubble) throws PendingIntent.CanceledException {
        PendingIntent deleteIntent;
        if (i == 1 && (deleteIntent = bubble.getDeleteIntent()) != null) {
            try {
                deleteIntent.send();
            } catch (PendingIntent.CanceledException unused) {
                Log.w("Bubbles", "Failed to send delete intent for bubble with key: " + bubble.getKey());
            }
        }
    }

    private void performActionOnBubblesMatching(List<Bubble> list, Predicate<Bubble> predicate, Consumer<Bubble> consumer) {
        ArrayList arrayList = new ArrayList();
        for (Bubble bubble : list) {
            if (predicate.test(bubble)) {
                arrayList.add(bubble);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            consumer.accept((Bubble) obj);
        }
    }

    private void reallyDoOverflow(Bubble bubble) {
        Bubble bubble2;
        Bubble bubble3;
        Bubble bubble4 = null;
        if (bubble.isApp()) {
            bubble2 = null;
            bubble3 = null;
            for (Bubble bubble5 : this.mOverflowBubbles) {
                if (bubble5.isApp() && bubble5.getPackageName().equals(bubble.getPackageName()) && bubble5.getUser().getIdentifier() == bubble.getUser().getIdentifier()) {
                    if (bubble5.isHasLauncherCategory() && !bubble.isHasLauncherCategory()) {
                        bubble3 = bubble5;
                    } else if ((bubble.isHasLauncherCategory() && !bubble5.isHasLauncherCategory()) || ((bubble.isHasLauncherCategory() && bubble5.isHasLauncherCategory()) || (!bubble.isHasLauncherCategory() && !bubble5.isHasLauncherCategory()))) {
                        bubble2 = bubble;
                        bubble4 = bubble5;
                    }
                }
            }
        } else {
            bubble2 = null;
            bubble3 = null;
        }
        if (bubble4 != null && bubble2 != null) {
            this.mOverflowBubbles.remove(bubble4);
            this.mOverflowBubbles.add(0, bubble2);
            Update update = this.mStateChange;
            update.addedOverflowBubble = bubble2;
            update.removedOverflowBubble = bubble4;
            return;
        }
        List<Bubble> list = this.mOverflowBubbles;
        if (bubble3 != null) {
            list.remove(bubble3);
            this.mOverflowBubbles.add(0, bubble3);
        } else {
            list.remove(bubble);
            this.mOverflowBubbles.add(0, bubble);
            this.mStateChange.addedOverflowBubble = bubble;
        }
    }

    private boolean repackAll() {
        int i = 0;
        if (this.mBubbles.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList(this.mBubbles.size());
        Stream<Bubble> streamSorted = this.mBubbles.stream().sorted(BUBBLES_BY_SORT_KEY_DESCENDING);
        BubbleData$$ExternalSyntheticLambda11 bubbleData$$ExternalSyntheticLambda11 = new BubbleData$$ExternalSyntheticLambda11(i);
        bubbleData$$ExternalSyntheticLambda11.f$0 = arrayList;
        VarHandle.storeStoreFence();
        streamSorted.forEachOrdered(bubbleData$$ExternalSyntheticLambda11);
        if (arrayList.equals(this.mBubbles)) {
            return false;
        }
        this.mBubbles.clear();
        this.mBubbles.addAll(arrayList);
        return true;
    }

    private void setExpandedInternal(boolean z) {
        BubbleLog.d("BubbleData.setExpandedInternal() shouldExpand=%b, mExpanded=%b", Boolean.valueOf(z), Boolean.valueOf(this.mExpanded));
        if (this.mExpanded == z) {
            return;
        }
        List<Bubble> list = this.mBubbles;
        if (z) {
            if (list.isEmpty() && !this.mShowingOverflow) {
                Log.e("Bubbles", "Attempt to expand stack when empty!");
                return;
            }
            BubbleViewProvider bubbleViewProvider = this.mSelectedBubble;
            if (bubbleViewProvider == null) {
                Log.e("Bubbles", "Attempt to expand stack without selected bubble!");
                return;
            }
            if (bubbleViewProvider.getKey().equals(this.mOverflow.getKey()) && !this.mBubbles.isEmpty()) {
                setSelectedBubbleInternal(this.mBubbles.get(0));
            }
            BubbleViewProvider bubbleViewProvider2 = this.mSelectedBubble;
            if (bubbleViewProvider2 instanceof Bubble) {
                ((Bubble) bubbleViewProvider2).markAsAccessedAt(this.mTimeSource.currentTimeMillis());
            }
            this.mStateChange.orderChanged |= repackAll();
        } else if (!list.isEmpty()) {
            this.mStateChange.orderChanged |= repackAll();
            if (this.mBubbles.indexOf(this.mSelectedBubble) > 0 && this.mBubbles.indexOf(this.mSelectedBubble) != 0) {
                this.mBubbles.remove((Bubble) this.mSelectedBubble);
                this.mBubbles.add(0, (Bubble) this.mSelectedBubble);
                this.mStateChange.orderChanged = true;
            }
        }
        if (this.mNeedsTrimming) {
            this.mNeedsTrimming = false;
            trim();
        }
        this.mExpanded = z;
        Update update = this.mStateChange;
        update.expanded = z;
        update.expandedChanged = true;
    }

    private void setNewSelectedIndex(int i) {
        if (this.mBubbles.isEmpty()) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Bubbles list empty when attempting to select index: ", "Bubbles");
        } else {
            setSelectedBubbleInternal(this.mBubbles.get(Math.min(i, this.mBubbles.size() - 1)));
        }
    }

    private void setSelectedBubbleInternal(BubbleViewProvider bubbleViewProvider) {
        BubbleLog.d("BubbleData.setSelectedBubbleInternal() bubble key=%s", bubbleViewProvider != null ? bubbleViewProvider.getKey() : "null");
        if (Objects.equals(bubbleViewProvider, this.mSelectedBubble)) {
            return;
        }
        boolean z = bubbleViewProvider != null && BubbleOverflow.KEY.equals(bubbleViewProvider.getKey());
        if (bubbleViewProvider != null && !this.mBubbles.contains(bubbleViewProvider) && !this.mOverflowBubbles.contains(bubbleViewProvider) && !z) {
            Log.e("Bubbles", "Cannot select bubble which doesn't exist! (" + bubbleViewProvider + ") bubbles=" + this.mBubbles);
            return;
        }
        if (this.mExpanded && bubbleViewProvider != null && !z) {
            ((Bubble) bubbleViewProvider).markAsAccessedAt(this.mTimeSource.currentTimeMillis());
        }
        this.mSelectedBubble = bubbleViewProvider;
        if (z) {
            this.mShowingOverflow = true;
        }
        Update update = this.mStateChange;
        update.selectedBubble = bubbleViewProvider;
        update.selectionChanged = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long sortKey(Bubble bubble) {
        return bubble.getLastActivity();
    }

    private void trim() {
        this.mMaxBubbles = this.mPositioner.getMaxBubbles();
        if (this.mBubbles.size() > this.mMaxBubbles) {
            int size = this.mBubbles.size() - this.mMaxBubbles;
            ArrayList arrayList = new ArrayList();
            Stream<Bubble> streamSorted = this.mBubbles.stream().sorted(Comparator.comparingLong(new BubbleData$$ExternalSyntheticLambda14()));
            int i = 1;
            BubbleData$$ExternalSyntheticLambda1 bubbleData$$ExternalSyntheticLambda1 = new BubbleData$$ExternalSyntheticLambda1(i);
            bubbleData$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            Stream<Bubble> streamFilter = streamSorted.filter(bubbleData$$ExternalSyntheticLambda1);
            BubbleData$$ExternalSyntheticLambda4 bubbleData$$ExternalSyntheticLambda4 = new BubbleData$$ExternalSyntheticLambda4(2);
            bubbleData$$ExternalSyntheticLambda4.f$0 = arrayList;
            bubbleData$$ExternalSyntheticLambda4.f$1 = size;
            VarHandle.storeStoreFence();
            streamFilter.forEachOrdered(bubbleData$$ExternalSyntheticLambda4);
            BubbleData$$ExternalSyntheticLambda11 bubbleData$$ExternalSyntheticLambda11 = new BubbleData$$ExternalSyntheticLambda11(i);
            bubbleData$$ExternalSyntheticLambda11.f$0 = this;
            VarHandle.storeStoreFence();
            arrayList.forEach(bubbleData$$ExternalSyntheticLambda11);
        }
    }

    public void addOverflowBubbleFromDisk(Bubble bubble) {
        doOverflow(15, bubble);
        dispatchPendingChanges();
    }

    public void addSummaryToSuppress(String str, String str2) {
        if (str2.equals(this.mSuppressedGroupKeys.get(str))) {
            return;
        }
        BubbleLog.d("BubbleData.addSummaryToSuppress() groupKey=%s", str);
        this.mSuppressedGroupKeys.put(str, str2);
        Update update = this.mStateChange;
        update.suppressedSummaryChanged = true;
        update.suppressedSummaryGroup = str;
        dispatchPendingChanges();
    }

    public void clearOverflow() {
        while (!this.mOverflowBubbles.isEmpty()) {
            doRemove(this.mOverflowBubbles.get(0).getKey(), 8);
        }
        dispatchPendingChanges();
    }

    public void collapseNoUpdate() {
        BubbleLog.d("BubbleData.collapseNoUpdate()");
        this.mExpanded = false;
    }

    public void dismissAll(int i) {
        BubbleLog.d("BubbleData.dismissAll() reason=%s", Bubbles.dismissReasonToString(i));
        if (this.mBubbles.isEmpty() && this.mSuppressedBubbles.isEmpty()) {
            return;
        }
        setExpandedInternal(false);
        setSelectedBubbleInternal(null);
        while (!this.mBubbles.isEmpty()) {
            doRemove(this.mBubbles.get(0).getKey(), i);
        }
        while (!this.mSuppressedBubbles.isEmpty()) {
            doRemove(this.mSuppressedBubbles.removeAt(0).getKey(), i);
        }
        dispatchPendingChanges();
    }

    public void dismissBubbleWithKey(String str, int i, long j) {
        Bubble bubbleInStackWithKey;
        boolean z = i != 18 || (bubbleInStackWithKey = getBubbleInStackWithKey(str)) == null || bubbleInStackWithKey.getLastActivity() <= j;
        BubbleLog.d("BubbleData.dismissBubbleWithKey() key=%s shouldRemove=%b", str, Boolean.valueOf(z));
        if (z) {
            doRemove(str, i);
            dispatchPendingChanges();
        }
    }

    public void doOverflow(int i, Bubble bubble) {
        boolean z = i == 2 || i == 1 || i == 18 || i == 15;
        if (bubble.getPendingIntentCanceled() || !z) {
            return;
        }
        BubbleLog.d("BubbleData.doOverflow() overflowBubble=%s reason=%s", bubble.getKey(), Bubbles.dismissReasonToString(i));
        this.mLogger.logOverflowAdd(bubble, this.mPositioner.isShowingInBubbleBar(), i);
        if (this.mOverflowBubbles.isEmpty()) {
            this.mStateChange.showOverflowChanged = true;
        }
        reallyDoOverflow(bubble);
        bubble.stopInflation();
        if (this.mOverflowBubbles.size() == this.mMaxOverflowBubbles + 1) {
            Bubble bubble2 = (Bubble) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, this.mOverflowBubbles);
            BubbleLog.d("BubbleData.doOverflow() overflow full, remove=%s", bubble2.getKey());
            this.mStateChange.bubbleRemoved(bubble2, 11);
            if (!this.mPositioner.isShowingInBubbleBar()) {
                this.mLogger.log(bubble, BubbleLogger.Event.BUBBLE_OVERFLOW_REMOVE_MAX_REACHED);
            }
            this.mOverflowBubbles.remove(bubble2);
            this.mStateChange.removedOverflowBubble = bubble2;
        }
    }

    public void dump(PrintWriter printWriter) {
        printWriter.println("BubbleData state:");
        printWriter.print("  selected: ");
        printWriter.println(getSelectedBubbleKey());
        printWriter.print("  expanded: ");
        printWriter.println(this.mExpanded);
        printWriter.print("Stack bubble count: ");
        printWriter.println(this.mBubbles.size());
        Iterator<Bubble> it = this.mBubbles.iterator();
        while (it.hasNext()) {
            it.next().dump(printWriter);
        }
        printWriter.print("Overflow bubble count: ");
        printWriter.println(this.mOverflowBubbles.size());
        Iterator<Bubble> it2 = this.mOverflowBubbles.iterator();
        while (it2.hasNext()) {
            it2.next().dump(printWriter);
        }
        printWriter.print("SummaryKeys: ");
        printWriter.println(this.mSuppressedGroupKeys.size());
        Iterator<String> it3 = this.mSuppressedGroupKeys.keySet().iterator();
        while (it3.hasNext()) {
            ActionReceiver$$ExternalSyntheticOutline1.m("     suppressing: ", it3.next(), printWriter);
        }
    }

    public void expandAndSelectBubbleFromLauncher(BubbleViewProvider bubbleViewProvider) {
        BubbleLog.d("BubbleData.expandAndSelectBubbleFromLauncher() bubble key=%s", bubbleViewProvider != null ? bubbleViewProvider.getKey() : "null");
        this.mExpanded = true;
        boolean z = bubbleViewProvider != null && BubbleOverflow.KEY.equals(bubbleViewProvider.getKey());
        if (bubbleViewProvider == null || this.mBubbles.contains(bubbleViewProvider) || this.mOverflowBubbles.contains(bubbleViewProvider) || z) {
            if (bubbleViewProvider != null && !z) {
                ((Bubble) bubbleViewProvider).markAsAccessedAt(this.mTimeSource.currentTimeMillis());
            }
            this.mSelectedBubble = bubbleViewProvider;
            return;
        }
        Log.e("Bubbles", "Cannot select bubble which doesn't exist! (" + bubbleViewProvider + ") bubbles=" + this.mBubbles);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public Bubble getAnyBubbleWithKey(String str) {
        Bubble bubbleInStackWithKey = getBubbleInStackWithKey(str);
        if (bubbleInStackWithKey == null) {
            bubbleInStackWithKey = getOverflowBubbleWithKey(str);
        }
        return bubbleInStackWithKey == null ? getSuppressedBubbleWithKey(str) : bubbleInStackWithKey;
    }

    public Bubble getBubbleInStackWithKey(String str) {
        List<Bubble> list = this.mBubbles;
        BubbleData$$ExternalSyntheticLambda0 bubbleData$$ExternalSyntheticLambda0 = new BubbleData$$ExternalSyntheticLambda0(1);
        bubbleData$$ExternalSyntheticLambda0.f$0 = str;
        VarHandle.storeStoreFence();
        return getBubbleWithPredicate(list, (Predicate<Bubble>) bubbleData$$ExternalSyntheticLambda0);
    }

    public Bubble getBubbleInStackWithTaskId(int i) {
        List<Bubble> list = this.mBubbles;
        BubbleData$$ExternalSyntheticLambda2 bubbleData$$ExternalSyntheticLambda2 = new BubbleData$$ExternalSyntheticLambda2(1);
        bubbleData$$ExternalSyntheticLambda2.f$0 = i;
        VarHandle.storeStoreFence();
        return getBubbleWithPredicate(list, (Predicate<Bubble>) bubbleData$$ExternalSyntheticLambda2);
    }

    public Bubble getBubbleInStackWithView(View view) {
        List<Bubble> list = this.mBubbles;
        BubbleData$$ExternalSyntheticLambda1 bubbleData$$ExternalSyntheticLambda1 = new BubbleData$$ExternalSyntheticLambda1(2);
        bubbleData$$ExternalSyntheticLambda1.f$0 = view;
        VarHandle.storeStoreFence();
        return getBubbleWithPredicate(list, (Predicate<Bubble>) bubbleData$$ExternalSyntheticLambda1);
    }

    public List<Bubble> getBubbles() {
        return Collections.unmodifiableList(this.mBubbles);
    }

    public BubbleBarUpdate getInitialStateForBubbleBar() {
        BubbleBarUpdate initialState = this.mStateChange.getInitialState();
        initialState.bubbleBarLocation = this.mPositioner.getBubbleBarLocation();
        boolean z = this.mExpanded;
        initialState.expanded = z;
        initialState.expandedChanged = z;
        initialState.selectedBubbleKey = getSelectedBubbleKey();
        return initialState;
    }

    public Bubble getOrCreateBubble(BubbleEntry bubbleEntry, Bubble bubble) {
        String key = bubble != null ? bubble.getKey() : bubbleEntry.getKey();
        Bubble bubbleInStackWithKey = getBubbleInStackWithKey(key);
        if (bubbleInStackWithKey != null || (bubbleInStackWithKey = findAndRemoveBubbleFromOverflow(key)) != null) {
            bubble = bubbleInStackWithKey;
        } else if (bubbleEntry != null) {
            bubble = new Bubble(bubbleEntry, this.mBubbleMetadataFlagListener, this.mCancelledListener, this.mMainExecutor);
        }
        if (bubbleEntry != null) {
            bubble.setEntry(bubbleEntry);
        }
        BubbleLog.d("BubbleData.getOrCreateBubble() key=%s", key);
        this.mPendingBubbles.put(key, bubble);
        return bubble;
    }

    public BubbleOverflow getOverflow() {
        return this.mOverflow;
    }

    public Bubble getOverflowBubbleWithKey(String str) {
        List<Bubble> list = this.mOverflowBubbles;
        BubbleData$$ExternalSyntheticLambda0 bubbleData$$ExternalSyntheticLambda0 = new BubbleData$$ExternalSyntheticLambda0(5);
        bubbleData$$ExternalSyntheticLambda0.f$0 = str;
        VarHandle.storeStoreFence();
        return getBubbleWithPredicate(list, (Predicate<Bubble>) bubbleData$$ExternalSyntheticLambda0);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public List<Bubble> getOverflowBubbles() {
        return Collections.unmodifiableList(this.mOverflowBubbles);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public Bubble getPendingBubbleWithKey(String str) {
        Collection<Bubble> collectionValues = this.mPendingBubbles.values();
        BubbleData$$ExternalSyntheticLambda0 bubbleData$$ExternalSyntheticLambda0 = new BubbleData$$ExternalSyntheticLambda0(2);
        bubbleData$$ExternalSyntheticLambda0.f$0 = str;
        VarHandle.storeStoreFence();
        return getBubbleWithPredicate(collectionValues, bubbleData$$ExternalSyntheticLambda0);
    }

    public BubbleViewProvider getSelectedBubble() {
        return this.mSelectedBubble;
    }

    public String getSelectedBubbleKey() {
        BubbleViewProvider bubbleViewProvider = this.mSelectedBubble;
        if (bubbleViewProvider != null) {
            return bubbleViewProvider.getKey();
        }
        return null;
    }

    public String getSummaryKey(String str) {
        return this.mSuppressedGroupKeys.get(str);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public Bubble getSuppressedBubbleWithKey(String str) {
        Collection<Bubble> collectionValues = this.mSuppressedBubbles.values();
        BubbleData$$ExternalSyntheticLambda0 bubbleData$$ExternalSyntheticLambda0 = new BubbleData$$ExternalSyntheticLambda0(0);
        bubbleData$$ExternalSyntheticLambda0.f$0 = str;
        VarHandle.storeStoreFence();
        return getBubbleWithPredicate(collectionValues, bubbleData$$ExternalSyntheticLambda0);
    }

    public boolean hasAnyBubbleWithKey(String str) {
        return hasBubbleInStackWithKey(str) || hasOverflowBubbleWithKey(str) || hasSuppressedBubbleWithKey(str);
    }

    public boolean hasAnyBubbleWithTaskId(int i) {
        BubbleData$$ExternalSyntheticLambda2 bubbleData$$ExternalSyntheticLambda2 = new BubbleData$$ExternalSyntheticLambda2(0);
        bubbleData$$ExternalSyntheticLambda2.f$0 = i;
        VarHandle.storeStoreFence();
        return (getBubbleWithPredicate(this.mBubbles, (Predicate<Bubble>) bubbleData$$ExternalSyntheticLambda2) == null && getBubbleWithPredicate(this.mOverflowBubbles, (Predicate<Bubble>) bubbleData$$ExternalSyntheticLambda2) == null && getBubbleWithPredicate(this.mSuppressedBubbles.values(), bubbleData$$ExternalSyntheticLambda2) == null) ? false : true;
    }

    public boolean hasBubbleInStackWithKey(String str) {
        return getBubbleInStackWithKey(str) != null;
    }

    public boolean hasBubbleInStackWithTaskView(@NonNull TaskViewTaskController taskViewTaskController) {
        List<Bubble> list = this.mBubbles;
        BubbleData$$ExternalSyntheticLambda1 bubbleData$$ExternalSyntheticLambda1 = new BubbleData$$ExternalSyntheticLambda1(0);
        bubbleData$$ExternalSyntheticLambda1.f$0 = taskViewTaskController;
        VarHandle.storeStoreFence();
        return getBubbleWithPredicate(list, (Predicate<Bubble>) bubbleData$$ExternalSyntheticLambda1) != null;
    }

    public boolean hasBubbles() {
        return !this.mBubbles.isEmpty();
    }

    public boolean hasOverflowBubbleWithKey(String str) {
        return getOverflowBubbleWithKey(str) != null;
    }

    public boolean hasOverflowBubbles() {
        return !this.mOverflowBubbles.isEmpty();
    }

    public boolean hasSuppressedBubbleWithKey(String str) {
        Stream<Bubble> stream = this.mSuppressedBubbles.values().stream();
        BubbleData$$ExternalSyntheticLambda0 bubbleData$$ExternalSyntheticLambda0 = new BubbleData$$ExternalSyntheticLambda0(4);
        bubbleData$$ExternalSyntheticLambda0.f$0 = str;
        VarHandle.storeStoreFence();
        return stream.anyMatch(bubbleData$$ExternalSyntheticLambda0);
    }

    public boolean isExpanded() {
        return this.mExpanded;
    }

    public boolean isShowingOverflow() {
        return this.mShowingOverflow && isExpanded();
    }

    @VisibleForTesting
    public boolean isSummarySuppressed(String str) {
        return this.mSuppressedGroupKeys.containsKey(str);
    }

    public boolean isSuppressedWithLocusId(LocusId locusId) {
        return this.mSuppressedBubbles.get(locusId) != null;
    }

    public void jumpcutBubbleSwitch(Bubble bubble, Bubble bubble2) {
        this.mStateChange.setJumpcutBubbleSwitchClosingBubble(bubble2);
        notificationEntryUpdated(bubble, true, false);
    }

    public void logBubbleEvent(BubbleViewProvider bubbleViewProvider, int i, String str, int i2, int i3, float f, float f2) {
        if (bubbleViewProvider == null) {
            this.mLogger.logStackUiChanged(str, i, i2, f, f2);
        } else if (!bubbleViewProvider.getKey().equals(BubbleOverflow.KEY)) {
            this.mLogger.logBubbleUiChanged((Bubble) bubbleViewProvider, str, i, i2, f, f2, i3);
        } else if (i == 3) {
            this.mLogger.logShowOverflow(str, this.mCurrentUserId);
        }
    }

    public void notificationEntryUpdated(Bubble bubble, boolean z, boolean z2, BubbleBarLocation bubbleBarLocation) {
        this.mPendingBubbles.remove(bubble.getKey());
        Bubble bubbleInStackWithKey = getBubbleInStackWithKey(bubble.getKey());
        boolean z3 = z | (!bubble.isTextChanged() || this.mSensitiveNotificationProtectionActive);
        BubbleLog.d("BubbleData.notificationEntryUpdated() notifEntryUpdated=%s prevBubble=%b suppressFlyout=%b showInShade=%b autoExpand=%b", bubble.getKey(), Boolean.valueOf(bubbleInStackWithKey != null), Boolean.valueOf(z3), Boolean.valueOf(z2), Boolean.valueOf(bubble.shouldAutoExpand()));
        if (bubbleInStackWithKey == null) {
            bubble.setSuppressFlyout(z3);
            bubble.markUpdatedAt(this.mTimeSource.currentTimeMillis());
            doAdd(bubble);
            trim();
        } else {
            bubble.setSuppressFlyout(z3);
            doUpdate(bubble, !z3);
        }
        if (bubble.shouldAutoExpand()) {
            bubble.setShouldAutoExpand(false);
            setSelectedBubbleInternal(bubble);
            if (!this.mExpanded) {
                setExpandedInternal(true);
            }
        }
        boolean z4 = this.mExpanded && this.mSelectedBubble == bubble;
        bubble.setSuppressNotification((!z4 && z2 && bubble.showInShade()) ? false : true);
        bubble.setShowDot(!z4);
        LocusId locusId = bubble.getLocusId();
        if (locusId != null) {
            boolean zContainsKey = this.mSuppressedBubbles.containsKey(locusId);
            if (zContainsKey && (!bubble.isSuppressed() || !bubble.isSuppressable())) {
                this.mSuppressedBubbles.remove(locusId);
                doUnsuppress(bubble);
            } else if (!zContainsKey && (bubble.isSuppressed() || (bubble.isSuppressable() && this.mVisibleLocusIds.contains(locusId)))) {
                this.mSuppressedBubbles.put(locusId, bubble);
                doSuppress(bubble);
            }
        }
        this.mStateChange.mBubbleBarLocation = bubbleBarLocation;
        dispatchPendingChanges();
    }

    public void onLocusVisibilityChanged(int i, LocusId locusId, boolean z) {
        if (locusId == null) {
            return;
        }
        Bubble bubbleInStackWithLocusId = getBubbleInStackWithLocusId(locusId);
        if (!z || (bubbleInStackWithLocusId != null && bubbleInStackWithLocusId.getTaskId() == i)) {
            this.mVisibleLocusIds.remove(locusId);
        } else {
            this.mVisibleLocusIds.add(locusId);
        }
        if (bubbleInStackWithLocusId == null && (bubbleInStackWithLocusId = this.mSuppressedBubbles.get(locusId)) == null) {
            return;
        }
        boolean z2 = this.mSuppressedBubbles.get(locusId) != null;
        if (z && !z2 && bubbleInStackWithLocusId.isSuppressable() && i != bubbleInStackWithLocusId.getTaskId()) {
            BubbleLog.d("BubbleData.onLocusVisibilityChanged() locusId=%s visible=%b taskId=%d suppressingBubble=%s", locusId.getId(), Boolean.valueOf(z), Integer.valueOf(i), bubbleInStackWithLocusId);
            this.mSuppressedBubbles.put(locusId, bubbleInStackWithLocusId);
            doSuppress(bubbleInStackWithLocusId);
            dispatchPendingChanges();
            return;
        }
        if (z) {
            return;
        }
        Bubble bubbleRemove = this.mSuppressedBubbles.remove(locusId);
        if (bubbleRemove != null) {
            BubbleLog.d("BubbleData.onLocusVisibilityChanged() locusId=%s visible=%b taskId=%d unsuppressingBubble=%s", locusId.getId(), Boolean.valueOf(z), Integer.valueOf(i), bubbleRemove);
            doUnsuppress(bubbleRemove);
        }
        dispatchPendingChanges();
    }

    public void onMaxBubblesChanged() {
        this.mMaxBubbles = this.mPositioner.getMaxBubbles();
        if (this.mExpanded) {
            this.mNeedsTrimming = true;
        } else {
            trim();
            dispatchPendingChanges();
        }
    }

    public void removeBubblesForUser(int i) {
        BubbleLog.d("BubbleData.removeBubblesForUser() userId=%d", Integer.valueOf(i));
        BubbleData$$ExternalSyntheticLambda2 bubbleData$$ExternalSyntheticLambda2 = new BubbleData$$ExternalSyntheticLambda2(2);
        bubbleData$$ExternalSyntheticLambda2.f$0 = i;
        VarHandle.storeStoreFence();
        List<Bubble> listFilterAllBubbles = filterAllBubbles(bubbleData$$ExternalSyntheticLambda2);
        Iterator<Bubble> it = listFilterAllBubbles.iterator();
        while (it.hasNext()) {
            doRemove(it.next().getKey(), 16);
        }
        if (listFilterAllBubbles.isEmpty()) {
            return;
        }
        dispatchPendingChanges();
    }

    public void removeBubblesWithInvalidShortcuts(String str, List<ShortcutInfo> list, int i) {
        HashSet hashSet = new HashSet();
        Iterator<ShortcutInfo> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getId());
        }
        BubbleData$$ExternalSyntheticLambda19 bubbleData$$ExternalSyntheticLambda19 = new BubbleData$$ExternalSyntheticLambda19();
        bubbleData$$ExternalSyntheticLambda19.f$0 = str;
        bubbleData$$ExternalSyntheticLambda19.f$1 = hashSet;
        VarHandle.storeStoreFence();
        BubbleData$$ExternalSyntheticLambda4 bubbleData$$ExternalSyntheticLambda4 = new BubbleData$$ExternalSyntheticLambda4(1);
        bubbleData$$ExternalSyntheticLambda4.f$0 = this;
        bubbleData$$ExternalSyntheticLambda4.f$1 = i;
        VarHandle.storeStoreFence();
        performActionOnBubblesMatching(getBubbles(), bubbleData$$ExternalSyntheticLambda19, bubbleData$$ExternalSyntheticLambda4);
        performActionOnBubblesMatching(getOverflowBubbles(), bubbleData$$ExternalSyntheticLambda19, bubbleData$$ExternalSyntheticLambda4);
    }

    public void removeBubblesWithPackageName(String str, int i) {
        BubbleLog.d("BubbleData.removeBubblesWithPackageName() package=%s", str);
        BubbleData$$ExternalSyntheticLambda0 bubbleData$$ExternalSyntheticLambda0 = new BubbleData$$ExternalSyntheticLambda0(3);
        bubbleData$$ExternalSyntheticLambda0.f$0 = str;
        VarHandle.storeStoreFence();
        BubbleData$$ExternalSyntheticLambda4 bubbleData$$ExternalSyntheticLambda4 = new BubbleData$$ExternalSyntheticLambda4(0);
        bubbleData$$ExternalSyntheticLambda4.f$0 = this;
        bubbleData$$ExternalSyntheticLambda4.f$1 = i;
        VarHandle.storeStoreFence();
        performActionOnBubblesMatching(getBubbles(), bubbleData$$ExternalSyntheticLambda0, bubbleData$$ExternalSyntheticLambda4);
        performActionOnBubblesMatching(getOverflowBubbles(), bubbleData$$ExternalSyntheticLambda0, bubbleData$$ExternalSyntheticLambda4);
    }

    public void removeSuppressedSummary(String str) {
        BubbleLog.d("BubbleData.removeSuppressedSummary() groupKey=%s", str);
        this.mSuppressedGroupKeys.remove(str);
        Update update = this.mStateChange;
        update.suppressedSummaryChanged = true;
        update.suppressedSummaryGroup = str;
        dispatchPendingChanges();
    }

    public void setCurrentUserId(int i) {
        this.mCurrentUserId = i;
    }

    public void setExpanded(boolean z) {
        setExpandedInternal(z);
        dispatchPendingChanges();
    }

    public void setListener(Listener listener) {
        this.mListener = listener;
    }

    @VisibleForTesting
    public void setMaxOverflowBubbles(int i) {
        this.mMaxOverflowBubbles = i;
    }

    public void setPendingIntentCancelledListener(Bubbles.PendingIntentCanceledListener pendingIntentCanceledListener) {
        this.mCancelledListener = pendingIntentCanceledListener;
    }

    public void setSelectedBubble(BubbleViewProvider bubbleViewProvider) {
        setSelectedBubbleInternal(bubbleViewProvider);
        dispatchPendingChanges();
    }

    public void setSelectedBubbleAndExpandStack(BubbleViewProvider bubbleViewProvider, BubbleBarLocation bubbleBarLocation) {
        setSelectedBubbleInternal(bubbleViewProvider);
        setExpandedInternal(true);
        this.mStateChange.mBubbleBarLocation = bubbleBarLocation;
        dispatchPendingChanges();
    }

    public void setSensitiveNotificationProtectionActive(boolean z) {
        this.mSensitiveNotificationProtectionActive = z;
    }

    public void setShowingOverflow(boolean z) {
        this.mShowingOverflow = z;
    }

    public void setSuppressionChangedListener(Bubbles.BubbleMetadataFlagListener bubbleMetadataFlagListener) {
        this.mBubbleMetadataFlagListener = bubbleMetadataFlagListener;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public void setTimeSource(TimeSource timeSource) {
        this.mTimeSource = timeSource;
    }

    public void setSelectedBubbleAndExpandStack(BubbleViewProvider bubbleViewProvider) {
        setSelectedBubbleAndExpandStack(bubbleViewProvider, null);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Update {
        Bubble addedBubble;
        Bubble addedOverflowBubble;
        final List<Bubble> bubbles;
        boolean expanded;
        boolean expandedChanged;
        Bubble jumpcutBubbleSwitchClosingBubble;
        BubbleBarLocation mBubbleBarLocation;
        boolean orderChanged;
        final List<Bubble> overflowBubbles;
        final List<Pair<Bubble, Integer>> removedBubbles;
        Bubble removedOverflowBubble;
        BubbleViewProvider selectedBubble;
        boolean selectionChanged;
        boolean shouldShowEducation;
        boolean showOverflowChanged;
        Bubble suppressedBubble;
        boolean suppressedSummaryChanged;
        String suppressedSummaryGroup;
        Bubble unsuppressedBubble;
        Bubble updatedBubble;

        private Update(List<Bubble> list, List<Bubble> list2) {
            this.removedBubbles = new ArrayList();
            this.bubbles = Collections.unmodifiableList(list);
            this.overflowBubbles = Collections.unmodifiableList(list2);
        }

        public boolean anythingChanged() {
            return (!this.expandedChanged && !this.selectionChanged && this.addedBubble == null && this.updatedBubble == null && this.removedBubbles.isEmpty() && this.jumpcutBubbleSwitchClosingBubble == null && this.addedOverflowBubble == null && this.removedOverflowBubble == null && !this.orderChanged && this.suppressedBubble == null && this.unsuppressedBubble == null && !this.suppressedSummaryChanged && this.suppressedSummaryGroup == null && this.mBubbleBarLocation == null && !this.showOverflowChanged) ? false : true;
        }

        public void bubbleRemoved(Bubble bubble, int i) {
            this.removedBubbles.add(new Pair<>(bubble, Integer.valueOf(i)));
        }

        public BubbleBarUpdate getInitialState() {
            BubbleBarUpdate bubbleBarUpdateCreateInitialState = BubbleBarUpdate.createInitialState();
            bubbleBarUpdateCreateInitialState.shouldShowEducation = this.shouldShowEducation;
            bubbleBarUpdateCreateInitialState.showOverflow = !this.overflowBubbles.isEmpty();
            for (int i = 0; i < this.bubbles.size(); i++) {
                bubbleBarUpdateCreateInitialState.currentBubbleList.add(this.bubbles.get(i).asBubbleBarBubble());
            }
            return bubbleBarUpdateCreateInitialState;
        }

        public void setJumpcutBubbleSwitchClosingBubble(Bubble bubble) {
            this.jumpcutBubbleSwitchClosingBubble = bubble;
        }

        public BubbleBarUpdate toBubbleBarUpdate() {
            BubbleBarUpdate bubbleBarUpdate = new BubbleBarUpdate();
            bubbleBarUpdate.expandedChanged = this.expandedChanged;
            bubbleBarUpdate.expanded = this.expanded;
            bubbleBarUpdate.shouldShowEducation = this.shouldShowEducation;
            if (this.selectionChanged) {
                BubbleViewProvider bubbleViewProvider = this.selectedBubble;
                bubbleBarUpdate.selectedBubbleKey = bubbleViewProvider != null ? bubbleViewProvider.getKey() : null;
            }
            Bubble bubble = this.addedBubble;
            bubbleBarUpdate.addedBubble = bubble != null ? bubble.asBubbleBarBubble() : null;
            Bubble bubble2 = this.updatedBubble;
            bubbleBarUpdate.updatedBubble = bubble2 != null ? bubble2.asBubbleBarBubble() : null;
            Bubble bubble3 = this.suppressedBubble;
            bubbleBarUpdate.suppressedBubbleKey = bubble3 != null ? bubble3.getKey() : null;
            Bubble bubble4 = this.unsuppressedBubble;
            bubbleBarUpdate.unsupressedBubbleKey = bubble4 != null ? bubble4.getKey() : null;
            boolean z = false;
            for (int i = 0; i < this.removedBubbles.size(); i++) {
                Pair<Bubble, Integer> pair = this.removedBubbles.get(i);
                if (((Integer) pair.second).intValue() != 18) {
                    bubbleBarUpdate.removedBubbles.add(new RemovedBubble(((Bubble) pair.first).getKey(), ((Integer) pair.second).intValue()));
                }
            }
            if (this.jumpcutBubbleSwitchClosingBubble != null) {
                bubbleBarUpdate.removedBubbles.add(new RemovedBubble(this.jumpcutBubbleSwitchClosingBubble.getKey(), 19));
            }
            if (this.orderChanged) {
                for (int i2 = 0; i2 < this.bubbles.size(); i2++) {
                    bubbleBarUpdate.bubbleKeysInOrder.add(this.bubbles.get(i2).getKey());
                }
            }
            bubbleBarUpdate.showOverflowChanged = this.showOverflowChanged;
            bubbleBarUpdate.showOverflow = !this.overflowBubbles.isEmpty();
            bubbleBarUpdate.bubbleBarLocation = this.mBubbleBarLocation;
            Bubble bubble5 = this.addedBubble;
            if (bubble5 != null && bubble5.isJumpcutBubbleSwitching()) {
                z = true;
            }
            bubbleBarUpdate.suppressAnimation = z;
            return bubbleBarUpdate;
        }

        public /* synthetic */ Update(List list, List list2, int i) {
            this(list, list2);
        }
    }

    private static Bubble getBubbleWithPredicate(@NonNull Collection<Bubble> collection, @NonNull Predicate<Bubble> predicate) {
        for (Bubble bubble : collection) {
            if (predicate.test(bubble)) {
                return bubble;
            }
        }
        return null;
    }

    public void dismissBubbleWithKey(String str, int i) {
        dismissBubbleWithKey(str, i, this.mTimeSource.currentTimeMillis());
    }

    public Bubble getOrCreateBubble(ShortcutInfo shortcutInfo) {
        Bubble bubbleFindAndRemoveBubbleFromOverflow = findAndRemoveBubbleFromOverflow(Bubble.getBubbleKeyForShortcut(shortcutInfo));
        return bubbleFindAndRemoveBubbleFromOverflow == null ? Bubble.createShortcutBubble(shortcutInfo) : bubbleFindAndRemoveBubbleFromOverflow;
    }

    public Bubble getOrCreateBubble(Intent intent, UserHandle userHandle) {
        Bubble bubbleFindAndRemoveBubbleFromOverflow = findAndRemoveBubbleFromOverflow(Bubble.getAppBubbleKeyForApp(intent.getPackage(), userHandle));
        if (bubbleFindAndRemoveBubbleFromOverflow != null) {
            return bubbleFindAndRemoveBubbleFromOverflow;
        }
        return Bubble.createAppBubble(intent, userHandle, this.mAppInfoProvider.getActivityInfoIcon(BubbleController.getPackageManagerForUser(this.mContext, userHandle.getIdentifier()), intent));
    }

    public Bubble getOrCreateBubble(PendingIntent pendingIntent, UserHandle userHandle) {
        Bubble bubbleFindAndRemoveBubbleFromOverflow = findAndRemoveBubbleFromOverflow(Bubble.getAppBubbleKeyForApp(pendingIntent.getCreatorPackage(), userHandle));
        return bubbleFindAndRemoveBubbleFromOverflow == null ? Bubble.createAppBubble(pendingIntent, userHandle) : bubbleFindAndRemoveBubbleFromOverflow;
    }

    public Bubble getOrCreateBubble(TaskInfo taskInfo) {
        UserHandle userHandleOf = UserHandle.of(taskInfo.userId);
        Bubble bubbleFindAndRemoveBubbleFromOverflow = findAndRemoveBubbleFromOverflow(Bubble.getAppBubbleKeyForTask(taskInfo));
        if (bubbleFindAndRemoveBubbleFromOverflow != null) {
            return bubbleFindAndRemoveBubbleFromOverflow;
        }
        return Bubble.createTaskBubble(taskInfo, userHandleOf, this.mAppInfoProvider.getActivityInfoIcon(BubbleController.getPackageManagerForUser(this.mContext, userHandleOf.getIdentifier()), taskInfo.baseIntent));
    }

    public void notificationEntryUpdated(Bubble bubble, boolean z, boolean z2) {
        notificationEntryUpdated(bubble, z, z2, null);
    }
}
