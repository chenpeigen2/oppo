package com.oplus.systemui.volume.anim;

import android.util.Log;
import android.view.View;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.volume.anim.VolumeItemAnimator;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PanelMediaRefreshAnimator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PanelMediaRefreshAnimator";
    private final Host host;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Host {
        void beginAdd(RecyclerView.ViewHolder viewHolder);

        void beginMove(RecyclerView.ViewHolder viewHolder);

        void dispatchRemoveFinished(RecyclerView.ViewHolder viewHolder);

        void finishAdd(RecyclerView.ViewHolder viewHolder);

        void finishChange(VolumeItemAnimator.ChangeInfo changeInfo, boolean z);

        void finishMove(RecyclerView.ViewHolder viewHolder);

        void finishPendingMove(RecyclerView.ViewHolder viewHolder);

        float getEndX(RecyclerView.ViewHolder viewHolder);

        float getTargetTranslationY(RecyclerView.ViewHolder viewHolder);

        void setFrameRateElevate(RecyclerView.ViewHolder viewHolder, boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class PendingBatch {
        private final List<RecyclerView.ViewHolder> additions;
        private final List<VolumeItemAnimator.ChangeInfo> changes;
        private final Set<RecyclerView.ViewHolder> moveHolders;
        private final RecyclerView recyclerView;
        private final List<RecyclerView.ViewHolder> removals;

        /* JADX WARN: Multi-variable type inference failed */
        public PendingBatch(RecyclerView recyclerView, List<? extends RecyclerView.ViewHolder> list, Set<? extends RecyclerView.ViewHolder> set, List<? extends RecyclerView.ViewHolder> list2, List<VolumeItemAnimator.ChangeInfo> list3) {
            this.recyclerView = recyclerView;
            this.removals = list;
            this.moveHolders = set;
            this.additions = list2;
            this.changes = list3;
        }

        public final RecyclerView component1() {
            return this.recyclerView;
        }

        public final List<RecyclerView.ViewHolder> component2() {
            return this.removals;
        }

        public final Set<RecyclerView.ViewHolder> component3() {
            return this.moveHolders;
        }

        public final List<RecyclerView.ViewHolder> component4() {
            return this.additions;
        }

        public final List<VolumeItemAnimator.ChangeInfo> component5() {
            return this.changes;
        }

        public final PendingBatch copy(RecyclerView recyclerView, List<? extends RecyclerView.ViewHolder> list, Set<? extends RecyclerView.ViewHolder> set, List<? extends RecyclerView.ViewHolder> list2, List<VolumeItemAnimator.ChangeInfo> list3) {
            return new PendingBatch(recyclerView, list, set, list2, list3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PendingBatch)) {
                return false;
            }
            PendingBatch pendingBatch = (PendingBatch) obj;
            return Intrinsics.areEqual(this.recyclerView, pendingBatch.recyclerView) && Intrinsics.areEqual(this.removals, pendingBatch.removals) && Intrinsics.areEqual(this.moveHolders, pendingBatch.moveHolders) && Intrinsics.areEqual(this.additions, pendingBatch.additions) && Intrinsics.areEqual(this.changes, pendingBatch.changes);
        }

        public final List<RecyclerView.ViewHolder> getAdditions() {
            return this.additions;
        }

        public final List<VolumeItemAnimator.ChangeInfo> getChanges() {
            return this.changes;
        }

        public final Set<RecyclerView.ViewHolder> getMoveHolders() {
            return this.moveHolders;
        }

        public final RecyclerView getRecyclerView() {
            return this.recyclerView;
        }

        public final List<RecyclerView.ViewHolder> getRemovals() {
            return this.removals;
        }

        public final int hashCode() {
            return this.changes.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.moveHolders.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.recyclerView.hashCode() * 31, 31, this.removals)) * 31, 31, this.additions);
        }

        public String toString() {
            RecyclerView recyclerView = this.recyclerView;
            List<RecyclerView.ViewHolder> list = this.removals;
            Set<RecyclerView.ViewHolder> set = this.moveHolders;
            List<RecyclerView.ViewHolder> list2 = this.additions;
            List<VolumeItemAnimator.ChangeInfo> list3 = this.changes;
            StringBuilder sb = new StringBuilder("PendingBatch(recyclerView=");
            sb.append(recyclerView);
            sb.append(", removals=");
            sb.append(list);
            sb.append(", moveHolders=");
            sb.append(set);
            sb.append(", additions=");
            sb.append(list2);
            sb.append(", changes=");
            return CarZone$$ExternalSyntheticOutline0.m(sb, list3, ")");
        }
    }

    public PanelMediaRefreshAnimator(Host host) {
        this.host = host;
    }

    public static final void access$playBatch$finishOnce(Ref$BooleanRef ref$BooleanRef, View view, PanelMediaRefreshAnimator panelMediaRefreshAnimator, RecyclerView.ViewHolder viewHolder, Ref$IntRef ref$IntRef, PendingBatch pendingBatch) {
        if (ref$BooleanRef.element) {
            return;
        }
        ref$BooleanRef.element = true;
        view.animate().setListener(null);
        ((VolumeItemAnimator.MediaRefreshHost) panelMediaRefreshAnimator.host).setFrameRateElevate(viewHolder, false);
        ((VolumeItemAnimator.MediaRefreshHost) panelMediaRefreshAnimator.host).finishMove(viewHolder);
        int i = ref$IntRef.element - 1;
        ref$IntRef.element = i;
        if (i == 0) {
            panelMediaRefreshAnimator.completeBatch(pendingBatch);
        }
    }

    public static final void access$playBatch$finishOnce$3(Ref$BooleanRef ref$BooleanRef, View view, PanelMediaRefreshAnimator panelMediaRefreshAnimator, RecyclerView.ViewHolder viewHolder, Ref$IntRef ref$IntRef, PendingBatch pendingBatch) {
        if (ref$BooleanRef.element) {
            return;
        }
        ref$BooleanRef.element = true;
        view.animate().setListener(null);
        if (view.getAlpha() < 1.0f) {
            view.setAlpha(1.0f);
        }
        ((VolumeItemAnimator.MediaRefreshHost) panelMediaRefreshAnimator.host).setFrameRateElevate(viewHolder, false);
        ((VolumeItemAnimator.MediaRefreshHost) panelMediaRefreshAnimator.host).finishAdd(viewHolder);
        int i = ref$IntRef.element - 1;
        ref$IntRef.element = i;
        if (i == 0) {
            panelMediaRefreshAnimator.completeBatch(pendingBatch);
        }
    }

    public final void completeBatch(PendingBatch pendingBatch) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("completeBatch additions=", pendingBatch.getAdditions().size(), pendingBatch.getMoveHolders().size(), " moves=", "PanelMediaRefreshAnimator-->"));
        }
        VolumeItemAnimator volumeItemAnimator = ((VolumeItemAnimator.MediaRefreshHost) this.host).this$0;
        volumeItemAnimator.getAdapter().setMediaRefreshLayout(false);
        volumeItemAnimator.dispatchFinishedWhenDone();
        if (volumeItemAnimator.getAdapter().getPendingMediaRefresh()) {
            RecyclerView hostRecyclerView$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic = volumeItemAnimator.getAdapter().getHostRecyclerView$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic();
            VolumeItemAnimator$MediaRefreshHost$onBatchFinished$1 volumeItemAnimator$MediaRefreshHost$onBatchFinished$1 = new VolumeItemAnimator$MediaRefreshHost$onBatchFinished$1();
            volumeItemAnimator$MediaRefreshHost$onBatchFinished$1.this$0 = volumeItemAnimator;
            VarHandle.storeStoreFence();
            hostRecyclerView$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic.post(volumeItemAnimator$MediaRefreshHost$onBatchFinished$1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0126  */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void consumePendingAndPlay(androidx.recyclerview.widget.RecyclerView r19, java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.ViewHolder> r20, java.util.ArrayList<com.oplus.systemui.volume.anim.VolumeItemAnimator.MoveInfo> r21, java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.ViewHolder> r22, java.util.ArrayList<com.oplus.systemui.volume.anim.VolumeItemAnimator.ChangeInfo> r23) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.anim.PanelMediaRefreshAnimator.consumePendingAndPlay(androidx.recyclerview.widget.RecyclerView, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }
}
