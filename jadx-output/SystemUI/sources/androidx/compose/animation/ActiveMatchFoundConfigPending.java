package androidx.compose.animation;

import androidx.compose.animation.SharedTransitionStateMachine;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Rect;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ActiveMatchFoundConfigPending extends SharedTransitionStateMachine.State {
    private final MutableState currentBounds$delegate;
    private BoundsProvider targetBoundsProviderBeforeConfig;
    private final TargetData targetData;

    public ActiveMatchFoundConfigPending(BoundsProvider boundsProvider, TargetData targetData, Rect rect) {
        this.targetBoundsProviderBeforeConfig = boundsProvider;
        this.targetData = targetData;
        this.currentBounds$delegate = SnapshotStateKt.mutableStateOf(rect, SnapshotStateKt.structuralEqualityPolicy());
    }

    private void setCurrentBounds(Rect rect) {
        this.currentBounds$delegate.setValue(rect);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0058 A[PHI: r1
  0x0058: PHI (r1v1 androidx.compose.ui.geometry.Rect) = (r1v0 androidx.compose.ui.geometry.Rect), (r1v3 androidx.compose.ui.geometry.Rect) binds: [B:6:0x0017, B:22:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    /* renamed from: configureActiveMatch-38uP1EE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.animation.SharedTransitionStateMachine.State mo32configureActiveMatch38uP1EE(androidx.compose.animation.SharedElement r11, androidx.compose.animation.BoundsProvider r12, long r13, long r15, long r17) {
        /*
            r10 = this;
            androidx.compose.animation.TargetData r0 = r10.getTargetData()
            if (r0 != 0) goto L13
            androidx.compose.animation.TargetData r1 = new androidx.compose.animation.TargetData
            long r4 = androidx.compose.ui.geometry.Offset.m2834minusMKHz9U(r15, r17)
            r2 = r13
            r6 = r17
            r1.<init>(r2, r4, r6)
            r0 = r1
        L13:
            androidx.compose.ui.geometry.Rect r1 = r10.getCurrentBounds()
            if (r1 != 0) goto L58
            androidx.compose.animation.BoundsProvider r10 = r10.targetBoundsProviderBeforeConfig
            if (r10 != 0) goto L4c
            java.util.List r10 = r11.getAllEntries()
            r1 = r10
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r4 = 0
        L29:
            r5 = 0
            if (r4 >= r1) goto L41
            java.lang.Object r6 = r10.get(r4)
            r7 = r6
            androidx.compose.animation.SharedElementEntry r7 = (androidx.compose.animation.SharedElementEntry) r7
            java.util.List r8 = r11.getEnabledEntries()
            boolean r7 = r8.contains(r7)
            if (r7 == 0) goto L3e
            goto L42
        L3e:
            int r4 = r4 + 1
            goto L29
        L41:
            r6 = r5
        L42:
            androidx.compose.animation.SharedElementEntry r6 = (androidx.compose.animation.SharedElementEntry) r6
            if (r6 == 0) goto L4b
            androidx.compose.animation.BoundsProvider r10 = r6.getBoundsProvider()
            goto L4c
        L4b:
            r10 = r5
        L4c:
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.animation.SharedTransitionStateMachineKt.access$obtainBoundsFromLastTarget(r11, r10)
            if (r1 != 0) goto L58
            r5 = r15
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.geometry.RectKt.m2861Recttz77jQw(r5, r13)
            goto L59
        L58:
            r5 = r15
        L59:
            r9 = 1
            r3 = r13
            r7 = r17
            r2 = r0
            androidx.compose.animation.SharedTransitionStateMachineKt.m72access$updateTargetDataBGTQxF0(r2, r3, r5, r7, r9)
            androidx.compose.animation.ActiveMatchConfigured r10 = new androidx.compose.animation.ActiveMatchConfigured
            r10.<init>(r2, r12, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.ActiveMatchFoundConfigPending.mo32configureActiveMatch38uP1EE(androidx.compose.animation.SharedElement, androidx.compose.animation.BoundsProvider, long, long, long):androidx.compose.animation.SharedTransitionStateMachine$State");
    }

    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    public boolean getActiveMatchFound() {
        return true;
    }

    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    public Rect getCurrentBounds() {
        return (Rect) this.currentBounds$delegate.getValue();
    }

    public final BoundsProvider getTargetBoundsProviderBeforeConfig() {
        return this.targetBoundsProviderBeforeConfig;
    }

    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    public TargetData getTargetData() {
        return this.targetData;
    }

    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    public Rect initializeCurrentBounds(SharedElement sharedElement) {
        SharedElementEntry sharedElementEntry;
        Rect currentBounds = getCurrentBounds();
        if (currentBounds != null) {
            return currentBounds;
        }
        if (getCurrentBounds() == null) {
            BoundsProvider boundsProvider = this.targetBoundsProviderBeforeConfig;
            if (boundsProvider == null) {
                List<SharedElementEntry> allEntries = sharedElement.getAllEntries();
                int size = allEntries.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        sharedElementEntry = null;
                        break;
                    }
                    sharedElementEntry = allEntries.get(i);
                    if (sharedElement.getEnabledEntries().contains(sharedElementEntry)) {
                        break;
                    }
                    i++;
                }
                SharedElementEntry sharedElementEntry2 = sharedElementEntry;
                boundsProvider = sharedElementEntry2 != null ? sharedElementEntry2.getBoundsProvider() : null;
            }
            Rect rectAccess$obtainBoundsFromLastTarget = SharedTransitionStateMachineKt.access$obtainBoundsFromLastTarget(sharedElement, boundsProvider);
            if (rectAccess$obtainBoundsFromLastTarget != null) {
                setCurrentBounds(rectAccess$obtainBoundsFromLastTarget);
            }
        }
        return getCurrentBounds();
    }

    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    public SharedTransitionStateMachine.State onMatchFound(BoundsProvider boundsProvider) {
        if (this.targetBoundsProviderBeforeConfig == null) {
            this.targetBoundsProviderBeforeConfig = boundsProvider;
        }
        return this;
    }

    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    public SharedTransitionStateMachine.State onVisibleContentRemovedDuringTransition() {
        return NoMatchFound.INSTANCE;
    }

    public final void setTargetBoundsProviderBeforeConfig(BoundsProvider boundsProvider) {
        this.targetBoundsProviderBeforeConfig = boundsProvider;
    }

    @Override // androidx.compose.animation.SharedTransitionStateMachine.State
    public void updateBounds(Rect rect) {
        setCurrentBounds(rect);
    }
}
