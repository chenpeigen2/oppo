package androidx.core.animation;

import android.annotation.SuppressLint;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.SimpleArrayMap;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.core.animation.AnimationHandler;
import androidx.core.animation.Animator;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.channel.client.data.Action;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AnimatorSet extends Animator implements AnimationHandler.AnimationFrameCallback {
    public static final AnonymousClass3 EVENT_COMPARATOR = new AnonymousClass3();
    public boolean mChildrenInitialized;
    public ValueAnimator mDelayAnim;
    public long mDuration;
    public long mFirstFrame;
    public Interpolator mInterpolator;
    public int mLastEventId;
    public long mLastFrameTime;
    public AnimatorListenerAdapter mNoOpListener;
    public long mPauseTime;
    public boolean mReversing;
    public Node mRootNode;
    public SeekState mSeekState;
    public boolean mSelfPulse;
    public long mTotalDuration;
    public ArrayList mPlayingSet = new ArrayList();
    public SimpleArrayMap mNodeMap = new SimpleArrayMap(0);
    public ArrayList mEvents = new ArrayList();
    public ArrayList mNodes = new ArrayList();
    public boolean mDependencyDirty = false;
    public boolean mStarted = false;
    public long mStartDelay = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.core.animation.AnimatorSet$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ AnimatorSet this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    AnimatorSet animatorSet = this.this$0;
                    if (animatorSet.mNodeMap.get(animator) == null) {
                        throw new AndroidRuntimeException("Error: animation ended is not in the node map");
                    }
                    ((Node) animatorSet.mNodeMap.get(animator)).mEnded = true;
                    return;
                default:
                    AnimatorSet animatorSet2 = this.this$0;
                    if (animatorSet2.mNodeMap.get(animator) == null) {
                        throw new AndroidRuntimeException("Error: animation ended is not in the node map");
                    }
                    ((Node) animatorSet2.mNodeMap.get(animator)).mEnded = true;
                    return;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.core.animation.AnimatorSet$3, reason: invalid class name */
    public final class AnonymousClass3 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            AnimationEvent animationEvent = (AnimationEvent) obj;
            AnimationEvent animationEvent2 = (AnimationEvent) obj2;
            long time = animationEvent.getTime();
            long time2 = animationEvent2.getTime();
            if (time == time2) {
                int i = animationEvent2.mEvent;
                int i2 = animationEvent.mEvent;
                return i + i2 == 1 ? i2 - i : i - i2;
            }
            if (time2 == -1) {
                return -1;
            }
            return (time != -1 && time - time2 <= 0) ? -1 : 1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationEvent {
        public final int mEvent;
        public final Node mNode;

        public AnimationEvent(Node node, int i) {
            this.mNode = node;
            this.mEvent = i;
        }

        public long getTime() {
            Node node = this.mNode;
            int i = this.mEvent;
            if (i == 0) {
                return node.mStartTime;
            }
            if (i != 1) {
                return node.mEndTime;
            }
            long j = node.mStartTime;
            if (j == -1) {
                return -1L;
            }
            return node.mAnimation.getStartDelay() + j;
        }

        public final String toString() {
            int i = this.mEvent;
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(i == 0 ? Action.LIFE_CIRCLE_VALUE_START : i == 1 ? "delay ended" : "end", " ");
            sbM16m.append(this.mNode.mAnimation.toString());
            return sbM16m.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Builder {
        public Node mCurrentNode;
        public /* synthetic */ AnimatorSet this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Node implements Cloneable {
        public Animator mAnimation;
        public ArrayList mParents;
        public ArrayList mSiblings;
        public ArrayList mChildNodes = null;
        public boolean mEnded = false;
        public Node mLatestParent = null;
        public boolean mParentsAdded = false;
        public long mStartTime = 0;
        public long mEndTime = 0;
        public long mTotalDuration = 0;

        public Node(Animator animator) {
            this.mAnimation = animator;
        }

        public final void addParent(Node node) {
            if (this.mParents == null) {
                this.mParents = new ArrayList();
            }
            if (this.mParents.contains(node)) {
                return;
            }
            this.mParents.add(node);
            if (node.mChildNodes == null) {
                node.mChildNodes = new ArrayList();
            }
            if (node.mChildNodes.contains(this)) {
                return;
            }
            node.mChildNodes.add(this);
            addParent(node);
        }

        public final void addSibling(Node node) {
            if (this.mSiblings == null) {
                this.mSiblings = new ArrayList();
            }
            if (this.mSiblings.contains(node)) {
                return;
            }
            this.mSiblings.add(node);
            node.addSibling(this);
        }

        /* renamed from: clone, reason: merged with bridge method [inline-methods] */
        public final Node m4624clone() {
            try {
                Node node = (Node) super.clone();
                node.mAnimation = this.mAnimation.m4623clone();
                if (this.mChildNodes != null) {
                    node.mChildNodes = new ArrayList(this.mChildNodes);
                }
                if (this.mSiblings != null) {
                    node.mSiblings = new ArrayList(this.mSiblings);
                }
                if (this.mParents != null) {
                    node.mParents = new ArrayList(this.mParents);
                }
                node.mEnded = false;
                return node;
            } catch (CloneNotSupportedException unused) {
                throw new AssertionError();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class SeekState {
        public long mPlayTime = -1;
        public boolean mSeekingInReverse = false;

        public SeekState() {
        }

        public long getPlayTime() {
            return this.mPlayTime;
        }

        public long getPlayTimeNormalized() {
            AnimatorSet animatorSet = AnimatorSet.this;
            return animatorSet.mReversing ? (animatorSet.getTotalDuration() - animatorSet.mStartDelay) - this.mPlayTime : this.mPlayTime;
        }

        public final boolean isActive() {
            return this.mPlayTime != -1;
        }

        public final void setPlayTime(long j, boolean z) {
            AnimatorSet animatorSet = AnimatorSet.this;
            if (animatorSet.getTotalDuration() != -1) {
                this.mPlayTime = Math.max(0L, Math.min(j, animatorSet.getTotalDuration() - animatorSet.mStartDelay));
            } else {
                this.mPlayTime = Math.max(0L, j);
            }
            this.mSeekingInReverse = z;
        }

        public final void updateSeekDirection(boolean z) {
            AnimatorSet animatorSet = AnimatorSet.this;
            if (z && animatorSet.getTotalDuration() == -1) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Error: Cannot reverse infinite animator set");
            } else {
                if (this.mPlayTime < 0 || z == this.mSeekingInReverse) {
                    return;
                }
                this.mPlayTime = (animatorSet.getTotalDuration() - animatorSet.mStartDelay) - this.mPlayTime;
                this.mSeekingInReverse = z;
            }
        }
    }

    public AnimatorSet() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(0L);
        this.mDelayAnim = duration;
        Node node = new Node(duration);
        this.mRootNode = node;
        this.mDuration = -1L;
        this.mInterpolator = null;
        this.mTotalDuration = 0L;
        this.mLastFrameTime = -1L;
        this.mFirstFrame = -1L;
        this.mLastEventId = -1;
        this.mReversing = false;
        this.mSelfPulse = true;
        this.mSeekState = new SeekState();
        this.mChildrenInitialized = false;
        this.mPauseTime = -1L;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNoOpListener = anonymousClass1;
        this.mNodeMap.put(duration, node);
        this.mNodes.add(this.mRootNode);
    }

    public static void findSiblings(Node node, ArrayList arrayList) {
        if (arrayList.contains(node)) {
            return;
        }
        arrayList.add(node);
        if (node.mSiblings == null) {
            return;
        }
        for (int i = 0; i < node.mSiblings.size(); i++) {
            findSiblings((Node) node.mSiblings.get(i), arrayList);
        }
    }

    public static boolean isEmptySet(AnimatorSet animatorSet) {
        if (animatorSet.getStartDelay() <= 0) {
            for (int i = 0; i < animatorSet.getChildAnimations().size(); i++) {
                Animator animator = animatorSet.getChildAnimations().get(i);
                if ((animator instanceof AnimatorSet) && isEmptySet((AnimatorSet) animator)) {
                }
            }
            return true;
        }
        return false;
    }

    public static void pulseFrame(Node node, long j) {
        if (node.mEnded) {
            return;
        }
        float durationScale = ValueAnimator.getDurationScale();
        if (durationScale == 0.0f) {
            durationScale = 1.0f;
        }
        node.mEnded = node.mAnimation.pulseAnimationFrame((long) (j * durationScale));
    }

    @Override // androidx.core.animation.Animator
    public final void animateBasedOnPlayTime(long j, long j2, boolean z) {
        long j3;
        boolean z2;
        long jMin = j;
        if (jMin < 0 || j2 < 0) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Error: Play time should never be negative.");
            return;
        }
        long j4 = -1;
        if (!z) {
            j3 = j2;
            z2 = z;
        } else {
            if (getTotalDuration() == -1) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Cannot reverse AnimatorSet with infinite duration");
                return;
            }
            long totalDuration = getTotalDuration() - this.mStartDelay;
            jMin = totalDuration - Math.min(jMin, totalDuration);
            z2 = false;
            j3 = totalDuration - j2;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < this.mEvents.size()) {
            AnimationEvent animationEvent = (AnimationEvent) this.mEvents.get(i);
            long time = animationEvent.getTime();
            Node node = animationEvent.mNode;
            long j5 = j4;
            int i2 = animationEvent.mEvent;
            if (time > jMin || animationEvent.getTime() == j5) {
                break;
            }
            if (i2 == 1) {
                long j6 = node.mEndTime;
                if (j6 == j5 || j6 > jMin) {
                    arrayList.add(node);
                }
            }
            if (i2 == 2) {
                node.mAnimation.skipToEndValue(false);
            }
            i++;
            j4 = j5;
        }
        for (int i3 = 0; i3 < this.mEvents.size(); i3++) {
            AnimationEvent animationEvent2 = (AnimationEvent) this.mEvents.get(i3);
            if (animationEvent2.getTime() > jMin && animationEvent2.mEvent == 1) {
                animationEvent2.mNode.mAnimation.skipToEndValue(true);
            }
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            Node node2 = (Node) arrayList.get(i4);
            long playTimeForNode = getPlayTimeForNode(jMin, node2, z2);
            if (!z2) {
                playTimeForNode -= node2.mAnimation.getStartDelay();
            }
            node2.mAnimation.animateBasedOnPlayTime(playTimeForNode, j3, z2);
        }
    }

    @Override // androidx.core.animation.Animator
    public final void cancel() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (this.mStarted) {
            ArrayList arrayList = this.mListeners;
            if (arrayList != null) {
                ArrayList arrayList2 = (ArrayList) arrayList.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((Animator.AnimatorListener) arrayList2.get(i)).onAnimationCancel(this);
                }
            }
            ArrayList arrayList3 = new ArrayList(this.mPlayingSet);
            int size2 = arrayList3.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((Node) arrayList3.get(i2)).mAnimation.cancel();
            }
            this.mPlayingSet.clear();
            endAnimation();
        }
    }

    @Override // androidx.core.animation.Animator
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final AnimatorSet m4623clone() {
        AnimatorSet animatorSet = (AnimatorSet) super.m4623clone();
        int size = this.mNodes.size();
        animatorSet.mStarted = false;
        animatorSet.mLastFrameTime = -1L;
        animatorSet.mFirstFrame = -1L;
        animatorSet.mLastEventId = -1;
        animatorSet.mPauseTime = -1L;
        animatorSet.mSeekState = new SeekState();
        animatorSet.mSelfPulse = true;
        animatorSet.mPlayingSet = new ArrayList();
        animatorSet.mNodeMap = new SimpleArrayMap(0);
        animatorSet.mNodes = new ArrayList(size);
        animatorSet.mEvents = new ArrayList();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = animatorSet;
        VarHandle.storeStoreFence();
        animatorSet.mNoOpListener = anonymousClass1;
        animatorSet.mReversing = false;
        animatorSet.mDependencyDirty = true;
        HashMap map = new HashMap(size);
        for (int i = 0; i < size; i++) {
            Node node = (Node) this.mNodes.get(i);
            Node nodeM4624clone = node.m4624clone();
            nodeM4624clone.mAnimation.removeListener(this.mNoOpListener);
            map.put(node, nodeM4624clone);
            animatorSet.mNodes.add(nodeM4624clone);
            animatorSet.mNodeMap.put(nodeM4624clone.mAnimation, nodeM4624clone);
        }
        Node node2 = (Node) map.get(this.mRootNode);
        animatorSet.mRootNode = node2;
        animatorSet.mDelayAnim = (ValueAnimator) node2.mAnimation;
        for (int i2 = 0; i2 < size; i2++) {
            Node node3 = (Node) this.mNodes.get(i2);
            Node node4 = (Node) map.get(node3);
            Node node5 = node3.mLatestParent;
            node4.mLatestParent = node5 == null ? null : (Node) map.get(node5);
            ArrayList arrayList = node3.mChildNodes;
            int size2 = arrayList == null ? 0 : arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                node4.mChildNodes.set(i3, (Node) map.get(node3.mChildNodes.get(i3)));
            }
            ArrayList arrayList2 = node3.mSiblings;
            int size3 = arrayList2 == null ? 0 : arrayList2.size();
            for (int i4 = 0; i4 < size3; i4++) {
                node4.mSiblings.set(i4, (Node) map.get(node3.mSiblings.get(i4)));
            }
            ArrayList arrayList3 = node3.mParents;
            int size4 = arrayList3 == null ? 0 : arrayList3.size();
            for (int i5 = 0; i5 < size4; i5++) {
                node4.mParents.set(i5, (Node) map.get(node3.mParents.get(i5)));
            }
        }
        return animatorSet;
    }

    public final void createDependencyGraph() {
        boolean z;
        if (!this.mDependencyDirty) {
            for (int i = 0; i < this.mNodes.size(); i++) {
                if (((Node) this.mNodes.get(i)).mTotalDuration == ((Node) this.mNodes.get(i)).mAnimation.getTotalDuration()) {
                }
            }
            return;
        }
        this.mDependencyDirty = false;
        int size = this.mNodes.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((Node) this.mNodes.get(i2)).mParentsAdded = false;
        }
        for (int i3 = 0; i3 < size; i3++) {
            Node node = (Node) this.mNodes.get(i3);
            if (!node.mParentsAdded) {
                node.mParentsAdded = true;
                ArrayList arrayList = node.mSiblings;
                if (arrayList != null) {
                    findSiblings(node, arrayList);
                    node.mSiblings.remove(node);
                    int size2 = node.mSiblings.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        ArrayList arrayList2 = ((Node) node.mSiblings.get(i4)).mParents;
                        if (arrayList2 != null) {
                            int size3 = arrayList2.size();
                            for (int i5 = 0; i5 < size3; i5++) {
                                node.addParent((Node) arrayList2.get(i5));
                            }
                        }
                    }
                    for (int i6 = 0; i6 < size2; i6++) {
                        Node node2 = (Node) node.mSiblings.get(i6);
                        ArrayList arrayList3 = node.mParents;
                        node2.getClass();
                        if (arrayList3 != null) {
                            int size4 = arrayList3.size();
                            for (int i7 = 0; i7 < size4; i7++) {
                                node2.addParent((Node) arrayList3.get(i7));
                            }
                        }
                        node2.mParentsAdded = true;
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            Node node3 = (Node) this.mNodes.get(i8);
            Node node4 = this.mRootNode;
            if (node3 != node4 && node3.mParents == null) {
                node3.addParent(node4);
            }
        }
        ArrayList arrayList4 = new ArrayList(this.mNodes.size());
        Node node5 = this.mRootNode;
        node5.mStartTime = 0L;
        node5.mEndTime = this.mDelayAnim.getDuration();
        updatePlayTime(this.mRootNode, arrayList4);
        this.mEvents.clear();
        for (int i9 = 1; i9 < this.mNodes.size(); i9++) {
            Node node6 = (Node) this.mNodes.get(i9);
            this.mEvents.add(new AnimationEvent(node6, 0));
            this.mEvents.add(new AnimationEvent(node6, 1));
            this.mEvents.add(new AnimationEvent(node6, 2));
        }
        Collections.sort(this.mEvents, EVENT_COMPARATOR);
        int size5 = this.mEvents.size();
        int i10 = 0;
        while (true) {
            ArrayList arrayList5 = this.mEvents;
            if (i10 >= size5) {
                if (!arrayList5.isEmpty() && ((AnimationEvent) this.mEvents.get(0)).mEvent != 0) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Sorting went bad, the start event should always be at index 0");
                    return;
                }
                this.mEvents.add(0, new AnimationEvent(this.mRootNode, 0));
                this.mEvents.add(1, new AnimationEvent(this.mRootNode, 1));
                this.mEvents.add(2, new AnimationEvent(this.mRootNode, 2));
                if (((AnimationEvent) OpaqueKey$$ExternalSyntheticOutline0.m(this.mEvents, 1)).mEvent == 0 || ((AnimationEvent) OpaqueKey$$ExternalSyntheticOutline0.m(this.mEvents, 1)).mEvent == 1) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Something went wrong, the last event is not an end event");
                    return;
                } else {
                    this.mTotalDuration = ((AnimationEvent) OpaqueKey$$ExternalSyntheticOutline0.m(this.mEvents, 1)).getTime();
                    return;
                }
            }
            AnimationEvent animationEvent = (AnimationEvent) arrayList5.get(i10);
            int i11 = animationEvent.mEvent;
            Node node7 = animationEvent.mNode;
            if (i11 == 2) {
                long j = node7.mStartTime;
                long j2 = node7.mEndTime;
                if (j == j2) {
                    z = true;
                } else if (j2 == node7.mAnimation.getStartDelay() + j) {
                    z = false;
                }
                int i12 = i10 + 1;
                int i13 = size5;
                int i14 = i13;
                for (int i15 = i12; i15 < size5 && (i13 >= size5 || i14 >= size5); i15++) {
                    if (((AnimationEvent) this.mEvents.get(i15)).mNode == node7) {
                        if (((AnimationEvent) this.mEvents.get(i15)).mEvent == 0) {
                            i13 = i15;
                        } else if (((AnimationEvent) this.mEvents.get(i15)).mEvent == 1) {
                            i14 = i15;
                        }
                    }
                }
                if (z && i13 == this.mEvents.size()) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Something went wrong, no start isfound after stop for an animation that has the same start and endtime.");
                    return;
                }
                if (i14 == this.mEvents.size()) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Something went wrong, no startdelay end is found after stop for an animation");
                    return;
                }
                if (z) {
                    this.mEvents.add(i10, (AnimationEvent) this.mEvents.remove(i13));
                    i10 = i12;
                }
                this.mEvents.add(i10, (AnimationEvent) this.mEvents.remove(i14));
                i10 += 2;
            }
            i10++;
        }
    }

    @Override // androidx.core.animation.AnimationHandler.AnimationFrameCallback
    public final boolean doAnimationFrame(long j) {
        ArrayList arrayList;
        float durationScale = ValueAnimator.getDurationScale();
        if (durationScale == 0.0f) {
            end();
            return true;
        }
        if (this.mFirstFrame < 0) {
            this.mFirstFrame = j;
        }
        long j2 = this.mPauseTime;
        if (j2 > 0) {
            this.mFirstFrame = (j - j2) + this.mFirstFrame;
            this.mPauseTime = -1L;
        }
        if (this.mSeekState.isActive()) {
            this.mSeekState.updateSeekDirection(this.mReversing);
            boolean z = this.mReversing;
            SeekState seekState = this.mSeekState;
            if (z) {
                this.mFirstFrame = j - ((long) (seekState.getPlayTime() * durationScale));
            } else {
                this.mFirstFrame = j - ((long) ((seekState.getPlayTime() + this.mStartDelay) * durationScale));
            }
            skipToEndValue(!this.mReversing);
            this.mPlayingSet.clear();
            for (int size = this.mNodes.size() - 1; size >= 0; size--) {
                ((Node) this.mNodes.get(size)).mEnded = false;
            }
            this.mLastEventId = -1;
            SeekState seekState2 = this.mSeekState;
            seekState2.mPlayTime = -1L;
            seekState2.mSeekingInReverse = false;
        }
        if (this.mReversing || j >= this.mFirstFrame + ((long) (this.mStartDelay * durationScale))) {
            long j3 = (long) ((j - this.mFirstFrame) / durationScale);
            this.mLastFrameTime = j;
            int iFindLatestEventIdForTime = findLatestEventIdForTime(j3);
            handleAnimationEvents(this.mLastEventId, iFindLatestEventIdForTime, j3);
            this.mLastEventId = iFindLatestEventIdForTime;
            int i = 0;
            while (true) {
                int size2 = this.mPlayingSet.size();
                arrayList = this.mPlayingSet;
                if (i >= size2) {
                    break;
                }
                Node node = (Node) arrayList.get(i);
                if (!node.mEnded) {
                    pulseFrame(node, getPlayTimeForNode(j3, node, this.mReversing));
                }
                i++;
            }
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                if (((Node) this.mPlayingSet.get(size3)).mEnded) {
                    this.mPlayingSet.remove(size3);
                }
            }
            boolean z2 = this.mReversing;
            ArrayList arrayList2 = this.mPlayingSet;
            boolean z3 = !z2 ? !(arrayList2.isEmpty() && this.mLastEventId == this.mEvents.size() - 1) : !(arrayList2.size() == 1 && this.mPlayingSet.get(0) == this.mRootNode) && (!this.mPlayingSet.isEmpty() || this.mLastEventId >= 3);
            if (this.mUpdateListeners != null) {
                for (int i2 = 0; i2 < this.mUpdateListeners.size(); i2++) {
                    ((Animator.AnimatorUpdateListener) this.mUpdateListeners.get(i2)).onAnimationUpdate(this);
                }
            }
            if (z3) {
                endAnimation();
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.animation.Animator
    public final void end() {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        if (this.mStarted) {
            if (this.mReversing) {
                int size = this.mLastEventId;
                if (size == -1) {
                    size = this.mEvents.size();
                }
                this.mLastEventId = size;
                while (true) {
                    int i = this.mLastEventId;
                    if (i <= 0) {
                        break;
                    }
                    int i2 = i - 1;
                    this.mLastEventId = i2;
                    AnimationEvent animationEvent = (AnimationEvent) this.mEvents.get(i2);
                    Animator animator = animationEvent.mNode.mAnimation;
                    if (!((Node) this.mNodeMap.get(animator)).mEnded) {
                        int i3 = animationEvent.mEvent;
                        if (i3 == 2) {
                            animator.reverse();
                        } else if (i3 == 1 && animator.isStarted()) {
                            animator.end();
                        }
                    }
                }
            } else {
                while (this.mLastEventId < this.mEvents.size() - 1) {
                    int i4 = this.mLastEventId + 1;
                    this.mLastEventId = i4;
                    AnimationEvent animationEvent2 = (AnimationEvent) this.mEvents.get(i4);
                    Animator animator2 = animationEvent2.mNode.mAnimation;
                    if (!((Node) this.mNodeMap.get(animator2)).mEnded) {
                        int i5 = animationEvent2.mEvent;
                        if (i5 == 0) {
                            animator2.start();
                        } else if (i5 == 2 && animator2.isStarted()) {
                            animator2.end();
                        }
                    }
                }
            }
            this.mPlayingSet.clear();
        }
        endAnimation();
    }

    public final void endAnimation() {
        this.mStarted = false;
        this.mLastFrameTime = -1L;
        this.mFirstFrame = -1L;
        this.mLastEventId = -1;
        this.mPauseTime = -1L;
        SeekState seekState = this.mSeekState;
        seekState.mPlayTime = -1L;
        seekState.mSeekingInReverse = false;
        this.mPlayingSet.clear();
        if (this.mSelfPulse) {
            AnimationHandler animationHandler = AnimationHandler.getInstance();
            int iIndexOf = animationHandler.mAnimationCallbacks.indexOf(this);
            if (iIndexOf >= 0) {
                animationHandler.mAnimationCallbacks.set(iIndexOf, null);
                animationHandler.mListDirty = true;
            }
        }
        ArrayList arrayList = this.mListeners;
        if (arrayList != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                ((Animator.AnimatorListener) arrayList2.get(i)).onAnimationEnd(this, this.mReversing);
            }
        }
        for (int i2 = 1; i2 < this.mNodes.size(); i2++) {
            ((Node) this.mNodes.get(i2)).mAnimation.removeListener(this.mNoOpListener);
        }
        this.mSelfPulse = true;
        this.mReversing = false;
    }

    public final int findLatestEventIdForTime(long j) {
        int size = this.mEvents.size();
        int i = this.mLastEventId;
        if (!this.mReversing) {
            for (int i2 = i + 1; i2 < size; i2++) {
                AnimationEvent animationEvent = (AnimationEvent) this.mEvents.get(i2);
                if (animationEvent.getTime() != -1 && animationEvent.getTime() <= j) {
                    i = i2;
                }
            }
            return i;
        }
        long totalDuration = getTotalDuration() - j;
        int i3 = this.mLastEventId;
        if (i3 != -1) {
            size = i3;
        }
        this.mLastEventId = size;
        for (int i4 = size - 1; i4 >= 0; i4--) {
            if (((AnimationEvent) this.mEvents.get(i4)).getTime() >= totalDuration) {
                i = i4;
            }
        }
        return i;
    }

    @SuppressLint({"ConcreteCollection"})
    public ArrayList<Animator> getChildAnimations() {
        ArrayList<Animator> arrayList = new ArrayList<>();
        int size = this.mNodes.size();
        for (int i = 0; i < size; i++) {
            Node node = (Node) this.mNodes.get(i);
            if (node != this.mRootNode) {
                arrayList.add(node.mAnimation);
            }
        }
        return arrayList;
    }

    public long getCurrentPlayTime() {
        if (this.mSeekState.isActive()) {
            return this.mSeekState.getPlayTime();
        }
        if (this.mLastFrameTime == -1) {
            return 0L;
        }
        float durationScale = ValueAnimator.getDurationScale();
        if (durationScale == 0.0f) {
            durationScale = 1.0f;
        }
        boolean z = this.mReversing;
        long j = this.mLastFrameTime;
        long j2 = this.mFirstFrame;
        return z ? (long) ((j - j2) / durationScale) : (long) (((j - j2) - this.mStartDelay) / durationScale);
    }

    @Override // androidx.core.animation.Animator
    public long getDuration() {
        return this.mDuration;
    }

    @Override // androidx.core.animation.Animator
    public Interpolator getInterpolator() {
        return this.mInterpolator;
    }

    public final Node getNodeForAnimation(Animator animator) {
        Node node = (Node) this.mNodeMap.get(animator);
        if (node == null) {
            node = new Node(animator);
            this.mNodeMap.put(animator, node);
            this.mNodes.add(node);
            if (animator instanceof AnimatorSet) {
                ((AnimatorSet) animator).mSelfPulse = false;
            }
        }
        return node;
    }

    public final long getPlayTimeForNode(long j, Node node, boolean z) {
        if (!z) {
            return j - node.mStartTime;
        }
        return node.mEndTime - (getTotalDuration() - j);
    }

    @Override // androidx.core.animation.Animator
    public long getStartDelay() {
        return this.mStartDelay;
    }

    @Override // androidx.core.animation.Animator
    public long getTotalDuration() {
        updateAnimatorsDuration();
        createDependencyGraph();
        return this.mTotalDuration;
    }

    public final void handleAnimationEvents(int i, int i2, long j) {
        if (!this.mReversing) {
            for (int i3 = i + 1; i3 <= i2; i3++) {
                AnimationEvent animationEvent = (AnimationEvent) this.mEvents.get(i3);
                Node node = animationEvent.mNode;
                int i4 = animationEvent.mEvent;
                if (i4 == 0) {
                    this.mPlayingSet.add(node);
                    if (node.mAnimation.isStarted()) {
                        node.mAnimation.cancel();
                    }
                    node.mEnded = false;
                    node.mAnimation.startWithoutPulsing(false);
                    pulseFrame(node, 0L);
                } else if (i4 == 2 && !node.mEnded) {
                    pulseFrame(node, getPlayTimeForNode(j, node, this.mReversing));
                }
            }
            return;
        }
        if (i == -1) {
            i = this.mEvents.size();
        }
        for (int i5 = i - 1; i5 >= i2; i5--) {
            AnimationEvent animationEvent2 = (AnimationEvent) this.mEvents.get(i5);
            Node node2 = animationEvent2.mNode;
            int i6 = animationEvent2.mEvent;
            if (i6 == 2) {
                if (node2.mAnimation.isStarted()) {
                    node2.mAnimation.cancel();
                }
                node2.mEnded = false;
                this.mPlayingSet.add(animationEvent2.mNode);
                node2.mAnimation.startWithoutPulsing(true);
                pulseFrame(node2, 0L);
            } else if (i6 == 1 && !node2.mEnded) {
                pulseFrame(node2, getPlayTimeForNode(j, node2, this.mReversing));
            }
        }
    }

    public final void initAnimation() {
        if (this.mInterpolator != null) {
            for (int i = 0; i < this.mNodes.size(); i++) {
                ((Node) this.mNodes.get(i)).mAnimation.setInterpolator(this.mInterpolator);
            }
        }
        updateAnimatorsDuration();
        createDependencyGraph();
    }

    @Override // androidx.core.animation.Animator
    public final boolean isInitialized() {
        boolean z = true;
        if (this.mChildrenInitialized) {
            return true;
        }
        int i = 0;
        while (true) {
            if (i >= this.mNodes.size()) {
                break;
            }
            if (!((Node) this.mNodes.get(i)).mAnimation.isInitialized()) {
                z = false;
                break;
            }
            i++;
        }
        this.mChildrenInitialized = z;
        return z;
    }

    @Override // androidx.core.animation.Animator
    public final boolean isStarted() {
        return this.mStarted;
    }

    public final void playTogether(Collection collection) {
        if (((ArrayList) collection).size() > 0) {
            Iterator it = collection.iterator();
            Builder builder = null;
            while (it.hasNext()) {
                Animator animator = (Animator) it.next();
                if (builder == null) {
                    builder = new Builder();
                    builder.this$0 = this;
                    this.mDependencyDirty = true;
                    builder.mCurrentNode = getNodeForAnimation(animator);
                    VarHandle.storeStoreFence();
                } else {
                    builder.mCurrentNode.addSibling(builder.this$0.getNodeForAnimation(animator));
                }
            }
        }
    }

    @Override // androidx.core.animation.Animator
    public final boolean pulseAnimationFrame(long j) {
        return doAnimationFrame(j);
    }

    @Override // androidx.core.animation.Animator
    public final void reverse() {
        start(true, true);
    }

    public void setCurrentPlayTime(long j) {
        if (this.mReversing && getTotalDuration() == -1) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Error: Cannot seek in reverse in an infinite AnimatorSet");
            return;
        }
        if ((getTotalDuration() != -1 && j > getTotalDuration() - this.mStartDelay) || j < 0) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Error: Play time should always be in between0 and duration.");
            return;
        }
        initAnimation();
        if (this.mStarted) {
            this.mSeekState.setPlayTime(j, this.mReversing);
            return;
        }
        if (this.mReversing) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Error: Something went wrong. mReversing should not be set when AnimatorSet is not started.");
            return;
        }
        if (!this.mSeekState.isActive()) {
            findLatestEventIdForTime(0L);
            if (!isInitialized()) {
                this.mChildrenInitialized = true;
                skipToEndValue(false);
            }
            this.mSeekState.setPlayTime(0L, this.mReversing);
        }
        animateBasedOnPlayTime(j, 0L, this.mReversing);
        this.mSeekState.setPlayTime(j, this.mReversing);
        if (this.mUpdateListeners != null) {
            for (int i = 0; i < this.mUpdateListeners.size(); i++) {
                ((Animator.AnimatorUpdateListener) this.mUpdateListeners.get(i)).onAnimationUpdate(this);
            }
        }
    }

    @Override // androidx.core.animation.Animator
    public AnimatorSet setDuration(long j) {
        if (j < 0) {
            Path$$ExternalSyntheticBUOutline0.m("duration must be a value of zero or greater");
            return null;
        }
        this.mDependencyDirty = true;
        this.mDuration = j;
        return this;
    }

    @Override // androidx.core.animation.Animator
    public void setInterpolator(Interpolator interpolator) {
        this.mInterpolator = interpolator;
    }

    @Override // androidx.core.animation.Animator
    public void setStartDelay(long j) {
        if (j < 0) {
            Log.w("AnimatorSet", "Start delay should always be non-negative");
            j = 0;
        }
        long j2 = j - this.mStartDelay;
        if (j2 == 0) {
            return;
        }
        this.mStartDelay = j;
        if (this.mDependencyDirty) {
            return;
        }
        int size = this.mNodes.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Node node = (Node) this.mNodes.get(i);
            if (node == this.mRootNode) {
                node.mEndTime = this.mStartDelay;
            } else {
                long j3 = node.mStartTime;
                node.mStartTime = j3 == -1 ? -1L : j3 + j2;
                long j4 = node.mEndTime;
                node.mEndTime = j4 != -1 ? j4 + j2 : -1L;
            }
            i++;
        }
        long j5 = this.mTotalDuration;
        if (j5 != -1) {
            this.mTotalDuration = j5 + j2;
        }
    }

    @Override // androidx.core.animation.Animator
    public void setTarget(Object obj) {
        int size = this.mNodes.size();
        for (int i = 1; i < size; i++) {
            Animator animator = ((Node) this.mNodes.get(i)).mAnimation;
            if (animator instanceof AnimatorSet) {
                animator.setTarget(obj);
            } else if (animator instanceof ObjectAnimator) {
                animator.setTarget(obj);
            }
        }
    }

    @Override // androidx.core.animation.Animator
    public final void skipToEndValue(boolean z) {
        if (this.mSelfPulse && !isInitialized()) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Children must be initialized.");
            return;
        }
        initAnimation();
        if (z) {
            for (int size = this.mEvents.size() - 1; size >= 0; size--) {
                if (((AnimationEvent) this.mEvents.get(size)).mEvent == 1) {
                    ((AnimationEvent) this.mEvents.get(size)).mNode.mAnimation.skipToEndValue(true);
                }
            }
            return;
        }
        for (int i = 0; i < this.mEvents.size(); i++) {
            if (((AnimationEvent) this.mEvents.get(i)).mEvent == 2) {
                ((AnimationEvent) this.mEvents.get(i)).mNode.mAnimation.skipToEndValue(false);
            }
        }
    }

    public final void start(boolean z, boolean z2) {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        this.mStarted = true;
        this.mSelfPulse = z2;
        this.mPauseTime = -1L;
        int size = this.mNodes.size();
        for (int i = 0; i < size; i++) {
            ((Node) this.mNodes.get(i)).mEnded = false;
        }
        initAnimation();
        if (z && getTotalDuration() == -1) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Cannot reverse infinite AnimatorSet");
            return;
        }
        this.mReversing = z;
        boolean zIsEmptySet = isEmptySet(this);
        if (!zIsEmptySet) {
            for (int i2 = 1; i2 < this.mNodes.size(); i2++) {
                ((Node) this.mNodes.get(i2)).mAnimation.addListener(this.mNoOpListener);
            }
            long playTime = 0;
            if (this.mSeekState.getPlayTimeNormalized() == 0 && this.mReversing) {
                SeekState seekState = this.mSeekState;
                seekState.mPlayTime = -1L;
                seekState.mSeekingInReverse = false;
            }
            boolean zIsInitialized = isInitialized();
            boolean z3 = this.mReversing;
            if (zIsInitialized) {
                skipToEndValue(!z3);
            } else if (z3) {
                if (!isInitialized()) {
                    this.mChildrenInitialized = true;
                    skipToEndValue(false);
                }
                skipToEndValue(!this.mReversing);
            } else {
                for (int size2 = this.mEvents.size() - 1; size2 >= 0; size2--) {
                    if (((AnimationEvent) this.mEvents.get(size2)).mEvent == 1) {
                        Animator animator = ((AnimationEvent) this.mEvents.get(size2)).mNode.mAnimation;
                        if (animator.isInitialized()) {
                            animator.skipToEndValue(true);
                        }
                    }
                }
            }
            if (this.mReversing || this.mStartDelay == 0 || this.mSeekState.isActive()) {
                if (this.mSeekState.isActive()) {
                    this.mSeekState.updateSeekDirection(this.mReversing);
                    playTime = this.mSeekState.getPlayTime();
                }
                int iFindLatestEventIdForTime = findLatestEventIdForTime(playTime);
                handleAnimationEvents(-1, iFindLatestEventIdForTime, playTime);
                for (int size3 = this.mPlayingSet.size() - 1; size3 >= 0; size3--) {
                    if (((Node) this.mPlayingSet.get(size3)).mEnded) {
                        this.mPlayingSet.remove(size3);
                    }
                }
                this.mLastEventId = iFindLatestEventIdForTime;
            }
            if (this.mSelfPulse) {
                Animator.addAnimationCallback(this);
            }
        }
        ArrayList arrayList = this.mListeners;
        if (arrayList != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size4 = arrayList2.size();
            for (int i3 = 0; i3 < size4; i3++) {
                ((Animator.AnimatorListener) arrayList2.get(i3)).onAnimationStart(this, z);
            }
        }
        if (zIsEmptySet) {
            end();
        }
    }

    @Override // androidx.core.animation.Animator
    public final void startWithoutPulsing(boolean z) {
        start(z, false);
    }

    public final String toString() {
        String string = "AnimatorSet@" + Integer.toHexString(hashCode()) + "{";
        int size = this.mNodes.size();
        for (int i = 0; i < size; i++) {
            Node node = (Node) this.mNodes.get(i);
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(string, "\n    ");
            sbM16m.append(node.mAnimation.toString());
            string = sbM16m.toString();
        }
        return string.concat("\n}");
    }

    public final void updateAnimatorsDuration() {
        if (this.mDuration >= 0) {
            int size = this.mNodes.size();
            for (int i = 0; i < size; i++) {
                ((Node) this.mNodes.get(i)).mAnimation.setDuration(this.mDuration);
            }
        }
        this.mDelayAnim.setDuration(this.mStartDelay);
    }

    public final void updatePlayTime(Node node, ArrayList arrayList) {
        int i = 0;
        if (node.mChildNodes == null) {
            if (node == this.mRootNode) {
                while (i < this.mNodes.size()) {
                    Node node2 = (Node) this.mNodes.get(i);
                    if (node2 != this.mRootNode) {
                        node2.mStartTime = -1L;
                        node2.mEndTime = -1L;
                    }
                    i++;
                }
                return;
            }
            return;
        }
        arrayList.add(node);
        int size = node.mChildNodes.size();
        while (i < size) {
            Node node3 = (Node) node.mChildNodes.get(i);
            node3.mTotalDuration = node3.mAnimation.getTotalDuration();
            int iIndexOf = arrayList.indexOf(node3);
            if (iIndexOf >= 0) {
                while (iIndexOf < arrayList.size()) {
                    ((Node) arrayList.get(iIndexOf)).mLatestParent = null;
                    ((Node) arrayList.get(iIndexOf)).mStartTime = -1L;
                    ((Node) arrayList.get(iIndexOf)).mEndTime = -1L;
                    iIndexOf++;
                }
                node3.mStartTime = -1L;
                node3.mEndTime = -1L;
                node3.mLatestParent = null;
                Log.w("AnimatorSet", "Cycle found in AnimatorSet: " + this);
            } else {
                long j = node3.mStartTime;
                if (j != -1) {
                    long j2 = node.mEndTime;
                    if (j2 == -1) {
                        node3.mLatestParent = node;
                        node3.mStartTime = -1L;
                        node3.mEndTime = -1L;
                    } else {
                        if (j2 >= j) {
                            node3.mLatestParent = node;
                            node3.mStartTime = j2;
                        }
                        long j3 = node3.mTotalDuration;
                        node3.mEndTime = j3 == -1 ? -1L : node3.mStartTime + j3;
                    }
                }
                updatePlayTime(node3, arrayList);
            }
            i++;
        }
        arrayList.remove(node);
    }

    public final void playTogether(Animator... animatorArr) {
        Animator animator = animatorArr[0];
        this.mDependencyDirty = true;
        Node nodeForAnimation = getNodeForAnimation(animator);
        for (int i = 1; i < animatorArr.length; i++) {
            nodeForAnimation.addSibling(getNodeForAnimation(animatorArr[i]));
        }
    }

    @Override // androidx.core.animation.Animator
    public final void start() {
        start(false, true);
    }
}
