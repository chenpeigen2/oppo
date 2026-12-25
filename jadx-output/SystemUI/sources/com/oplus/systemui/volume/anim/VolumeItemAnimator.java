package com.oplus.systemui.volume.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.android.systemui.R;
import com.oplus.systemui.volume.VolumeListAdapter;
import com.oplus.systemui.volume.anim.PanelHandoffController;
import com.oplus.systemui.volume.anim.PanelMediaRefreshAnimator;
import com.oplus.systemui.volume.anim.PanelTransitionSession;
import com.oplus.systemui.volume.manager.VolumeAnimStateManager;
import com.oplus.systemui.volume.utils.OplusVolumeFrameRateUtilKt;
import com.oplus.systemui.volume.utils.OplusVolumePanelTiming;
import com.oplus.systemui.volume.utils.VolumeLayoutUtil;
import com.oplus.systemui.volume.utils.VolumePropertyAnimationUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeItemAnimator extends SimpleItemAnimator {
    public static final Companion Companion = new Companion();
    public static final String TAG = "VolumeItemAnimator";
    private final VolumeListAdapter adapter;
    public float cachedPanelBiasTranslationY;
    private final PanelHandoffController panelHandoffController;
    private final PanelMediaRefreshAnimator panelMediaRefreshAnimator;
    private PanelTransitionSession panelTransitionSession;
    private TimeInterpolator sDefaultInterpolator;
    private final ArrayList<RecyclerView.ViewHolder> mPendingRemovals = new ArrayList<>();
    private final ArrayList<RecyclerView.ViewHolder> mPendingAdditions = new ArrayList<>();
    private final ArrayList<MoveInfo> mPendingMoves = new ArrayList<>();
    private final ArrayList<ChangeInfo> mPendingChanges = new ArrayList<>();
    private ArrayList<ArrayList<RecyclerView.ViewHolder>> mAdditionsList = new ArrayList<>();
    private ArrayList<ArrayList<MoveInfo>> mMovesList = new ArrayList<>();
    private ArrayList<ArrayList<ChangeInfo>> mChangesList = new ArrayList<>();
    private ArrayList<RecyclerView.ViewHolder> mAddAnimations = new ArrayList<>();
    private ArrayList<RecyclerView.ViewHolder> mMoveAnimations = new ArrayList<>();
    private ArrayList<RecyclerView.ViewHolder> mRemoveAnimations = new ArrayList<>();
    private ArrayList<RecyclerView.ViewHolder> mChangeAnimations = new ArrayList<>();
    private final HashMap<RecyclerView.ViewHolder, PanelRowItemState> mPanelItemStateMap = new HashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ChangeInfo {
        public final int fromX;
        public final int fromY;
        private RecyclerView.ViewHolder newHolder;
        private RecyclerView.ViewHolder oldHolder;
        public final int toX;
        public final int toY;

        public ChangeInfo(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
            this.oldHolder = viewHolder;
            this.newHolder = viewHolder2;
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }

        public final RecyclerView.ViewHolder component1() {
            return this.oldHolder;
        }

        public final RecyclerView.ViewHolder component2() {
            return this.newHolder;
        }

        public final ChangeInfo copy(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
            return new ChangeInfo(viewHolder, viewHolder2, i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChangeInfo)) {
                return false;
            }
            ChangeInfo changeInfo = (ChangeInfo) obj;
            return Intrinsics.areEqual(this.oldHolder, changeInfo.oldHolder) && Intrinsics.areEqual(this.newHolder, changeInfo.newHolder) && this.fromX == changeInfo.fromX && this.fromY == changeInfo.fromY && this.toX == changeInfo.toX && this.toY == changeInfo.toY;
        }

        public final int getFromX() {
            return this.fromX;
        }

        public final int getFromY() {
            return this.fromY;
        }

        public final RecyclerView.ViewHolder getNewHolder() {
            return this.newHolder;
        }

        public final RecyclerView.ViewHolder getOldHolder() {
            return this.oldHolder;
        }

        public final int getToX() {
            return this.toX;
        }

        public final int getToY() {
            return this.toY;
        }

        public final int hashCode() {
            RecyclerView.ViewHolder viewHolder = this.oldHolder;
            int iHashCode = (viewHolder == null ? 0 : viewHolder.hashCode()) * 31;
            RecyclerView.ViewHolder viewHolder2 = this.newHolder;
            return Integer.hashCode(this.toY) + MonoSpline$$ExternalSyntheticOutline0.m(this.toX, MonoSpline$$ExternalSyntheticOutline0.m(this.fromY, MonoSpline$$ExternalSyntheticOutline0.m(this.fromX, (iHashCode + (viewHolder2 != null ? viewHolder2.hashCode() : 0)) * 31, 31), 31), 31);
        }

        public final void setNewHolder(RecyclerView.ViewHolder viewHolder) {
            this.newHolder = viewHolder;
        }

        public final void setOldHolder(RecyclerView.ViewHolder viewHolder) {
            this.oldHolder = viewHolder;
        }

        @SuppressLint({"UnknownNullness"})
        public String toString() {
            RecyclerView.ViewHolder viewHolder = this.oldHolder;
            Integer numValueOf = viewHolder != null ? Integer.valueOf(viewHolder.hashCode()) : null;
            RecyclerView.ViewHolder viewHolder2 = this.newHolder;
            Integer numValueOf2 = viewHolder2 != null ? Integer.valueOf(viewHolder2.hashCode()) : null;
            StringBuilder sb = new StringBuilder("ChangeInfo{oldHolder=");
            sb.append(numValueOf);
            sb.append(", newHolder=");
            sb.append(numValueOf2);
            sb.append(", fromX=");
            RectList$$ExternalSyntheticOutline0.m(this.fromX, this.fromY, ", fromY=", ", toX=", sb);
            return TimerSpan$$ExternalSyntheticOutline0.m(this.toX, this.toY, ", toY=", "}", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HandoffHost implements PanelHandoffController.Host {
        public /* synthetic */ VolumeItemAnimator this$0;

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public void cancelAll(List<? extends RecyclerView.ViewHolder> list) {
            this.this$0.cancelAll(list);
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public void dispatchAddFinished(RecyclerView.ViewHolder viewHolder) {
            this.this$0.dispatchAnimationFinished(viewHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public void dispatchMoveFinished(RecyclerView.ViewHolder viewHolder) {
            this.this$0.dispatchAnimationFinished(viewHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public void endChangeAnimationIfNecessary(ChangeInfo changeInfo) {
            VolumeItemAnimator volumeItemAnimator = this.this$0;
            RecyclerView.ViewHolder oldHolder = changeInfo.getOldHolder();
            if (oldHolder != null) {
                volumeItemAnimator.endChangeAnimationIfNecessary(changeInfo, oldHolder);
            }
            RecyclerView.ViewHolder newHolder = changeInfo.getNewHolder();
            if (newHolder != null) {
                volumeItemAnimator.endChangeAnimationIfNecessary(changeInfo, newHolder);
            }
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public VolumeListAdapter getAdapter() {
            return this.this$0.getAdapter();
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public ArrayList<RecyclerView.ViewHolder> getAddAnimations() {
            return this.this$0.getMAddAnimations();
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public ArrayList<ArrayList<RecyclerView.ViewHolder>> getAdditionsList() {
            return this.this$0.getMAdditionsList();
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public ArrayList<RecyclerView.ViewHolder> getChangeAnimations() {
            return this.this$0.getMChangeAnimations();
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public ArrayList<ArrayList<ChangeInfo>> getChangesList() {
            return this.this$0.getMChangesList();
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public ArrayList<RecyclerView.ViewHolder> getMoveAnimations() {
            return this.this$0.getMMoveAnimations();
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public ArrayList<ArrayList<MoveInfo>> getMovesList() {
            return this.this$0.getMMovesList();
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public List<RecyclerView.ViewHolder> getPendingAdditions() {
            return this.this$0.mPendingAdditions;
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public List<ChangeInfo> getPendingChanges() {
            return this.this$0.mPendingChanges;
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public List<MoveInfo> getPendingMoves() {
            return this.this$0.mPendingMoves;
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public boolean isPanelExpandStarted(RecyclerView.ViewHolder viewHolder) {
            PanelRowItemState panelRowItemStatePanelStateOrNull = this.this$0.panelStateOrNull(viewHolder);
            return panelRowItemStatePanelStateOrNull != null && panelRowItemStatePanelStateOrNull.getExpandStarted();
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public PanelRowItemState panelState(RecyclerView.ViewHolder viewHolder) {
            return this.this$0.panelState(viewHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public PanelRowItemState panelStateOrNull(RecyclerView.ViewHolder viewHolder) {
            return this.this$0.panelStateOrNull(viewHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public void recordPanelEntranceTranslation(RecyclerView.ViewHolder viewHolder) {
            this.this$0.panelState(viewHolder).setStartTranslationX(Float.valueOf(viewHolder.itemView.getTranslationX()));
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public void recordPanelExpandStagger(RecyclerView.ViewHolder viewHolder, int i, PanelEntranceType panelEntranceType) {
            PanelRowItemState panelRowItemStatePanelState = this.this$0.panelState(viewHolder);
            panelRowItemStatePanelState.setExpandShowIndex(Integer.valueOf(i));
            panelRowItemStatePanelState.setEntranceType(panelEntranceType);
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public void recordPanelStartTranslation(RecyclerView.ViewHolder viewHolder) {
            VolumeItemAnimator volumeItemAnimator = this.this$0;
            float fResolvePanelStartTranslationX = VolumeItemAnimator.resolvePanelStartTranslationX(viewHolder);
            viewHolder.itemView.setTranslationX(fResolvePanelStartTranslationX);
            volumeItemAnimator.panelState(viewHolder).setStartTranslationX(Float.valueOf(fResolvePanelStartTranslationX));
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public int resolvePanelExpandShowIndex(RecyclerView.ViewHolder viewHolder, int i) {
            int i2 = i - 1;
            int iCoerceIn = RangesKt___RangesKt.coerceIn(VolumeItemAnimator.resolveHolderStaggerPosition(viewHolder), 0, i2);
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isOplusVolumeKeyInRight()) {
                return iCoerceIn;
            }
            int i3 = i2 - iCoerceIn;
            if (i3 < 0) {
                return 0;
            }
            return i3;
        }

        @Override // com.oplus.systemui.volume.anim.PanelHandoffController.Host
        public float resolvePanelStartTranslationX(RecyclerView.ViewHolder viewHolder) {
            return VolumeItemAnimator.resolvePanelStartTranslationX(viewHolder);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class MediaRefreshHost implements PanelMediaRefreshAnimator.Host {
        public /* synthetic */ VolumeItemAnimator this$0;

        @Override // com.oplus.systemui.volume.anim.PanelMediaRefreshAnimator.Host
        public void beginAdd(RecyclerView.ViewHolder viewHolder) {
            this.this$0.getMAddAnimations().add(viewHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelMediaRefreshAnimator.Host
        public void beginMove(RecyclerView.ViewHolder viewHolder) {
            this.this$0.getMMoveAnimations().add(viewHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelMediaRefreshAnimator.Host
        public void dispatchRemoveFinished(RecyclerView.ViewHolder viewHolder) {
            this.this$0.dispatchAnimationFinished(viewHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelMediaRefreshAnimator.Host
        public void finishAdd(RecyclerView.ViewHolder viewHolder) {
            VolumeItemAnimator volumeItemAnimator = this.this$0;
            volumeItemAnimator.getMAddAnimations().remove(viewHolder);
            volumeItemAnimator.dispatchAnimationFinished(viewHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelMediaRefreshAnimator.Host
        public void finishChange(ChangeInfo changeInfo, boolean z) {
            RecyclerView.ViewHolder newHolder;
            if (z) {
                newHolder = changeInfo.getOldHolder();
            } else {
                newHolder = changeInfo.getNewHolder();
                if (newHolder == null) {
                    return;
                }
            }
            this.this$0.dispatchAnimationFinished(newHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelMediaRefreshAnimator.Host
        public void finishMove(RecyclerView.ViewHolder viewHolder) {
            VolumeItemAnimator volumeItemAnimator = this.this$0;
            volumeItemAnimator.getMMoveAnimations().remove(viewHolder);
            volumeItemAnimator.dispatchAnimationFinished(viewHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelMediaRefreshAnimator.Host
        public void finishPendingMove(RecyclerView.ViewHolder viewHolder) {
            this.this$0.dispatchAnimationFinished(viewHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelMediaRefreshAnimator.Host
        public float getEndX(RecyclerView.ViewHolder viewHolder) {
            return this.this$0.getEndX(viewHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelMediaRefreshAnimator.Host
        public float getTargetTranslationY(RecyclerView.ViewHolder viewHolder) {
            return this.this$0.getTranslationY(viewHolder);
        }

        @Override // com.oplus.systemui.volume.anim.PanelMediaRefreshAnimator.Host
        public void setFrameRateElevate(RecyclerView.ViewHolder viewHolder, boolean z) {
            VolumeItemAnimator.access$setFrameRateElevateAndSetNavigationBar(this.this$0, viewHolder, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class MoveInfo {
        public int fromX;
        public int fromY;
        private RecyclerView.ViewHolder holder;
        public int toX;
        public int toY;

        public MoveInfo(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            this.holder = viewHolder;
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }

        public final RecyclerView.ViewHolder component1() {
            return this.holder;
        }

        public final MoveInfo copy$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            return new MoveInfo(viewHolder, i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MoveInfo)) {
                return false;
            }
            MoveInfo moveInfo = (MoveInfo) obj;
            return Intrinsics.areEqual(this.holder, moveInfo.holder) && this.fromX == moveInfo.fromX && this.fromY == moveInfo.fromY && this.toX == moveInfo.toX && this.toY == moveInfo.toY;
        }

        public final int getFromX() {
            return this.fromX;
        }

        public final int getFromY() {
            return this.fromY;
        }

        public final RecyclerView.ViewHolder getHolder() {
            return this.holder;
        }

        public final int getToX() {
            return this.toX;
        }

        public final int getToY() {
            return this.toY;
        }

        public final int hashCode() {
            return Integer.hashCode(this.toY) + MonoSpline$$ExternalSyntheticOutline0.m(this.toX, MonoSpline$$ExternalSyntheticOutline0.m(this.fromY, MonoSpline$$ExternalSyntheticOutline0.m(this.fromX, this.holder.hashCode() * 31, 31), 31), 31);
        }

        public final void setFromX(int i) {
            this.fromX = i;
        }

        public final void setFromY(int i) {
            this.fromY = i;
        }

        public final void setHolder(RecyclerView.ViewHolder viewHolder) {
            this.holder = viewHolder;
        }

        public final void setToX(int i) {
            this.toX = i;
        }

        public final void setToY(int i) {
            this.toY = i;
        }

        public String toString() {
            RecyclerView.ViewHolder viewHolder = this.holder;
            int i = this.fromX;
            int i2 = this.fromY;
            int i3 = this.toX;
            int i4 = this.toY;
            StringBuilder sb = new StringBuilder("MoveInfo(holder=");
            sb.append(viewHolder);
            sb.append(", fromX=");
            sb.append(i);
            sb.append(", fromY=");
            RectList$$ExternalSyntheticOutline0.m(i2, i3, ", toX=", ", toY=", sb);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(i4, ")", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PanelTransitionSession.Phase.values().length];
            try {
                PanelTransitionSession.Phase phase = PanelTransitionSession.Phase.IDLE;
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                PanelTransitionSession.Phase phase2 = PanelTransitionSession.Phase.IDLE;
                iArr[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PanelEntranceType.values().length];
            try {
                PanelEntranceType panelEntranceType = PanelEntranceType.ADD;
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                PanelEntranceType panelEntranceType2 = PanelEntranceType.ADD;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public VolumeItemAnimator(VolumeListAdapter volumeListAdapter) {
        this.adapter = volumeListAdapter;
        HandoffHost handoffHost = new HandoffHost();
        handoffHost.this$0 = this;
        VarHandle.storeStoreFence();
        VolumeItemAnimator$$ExternalSyntheticLambda0 volumeItemAnimator$$ExternalSyntheticLambda0 = new VolumeItemAnimator$$ExternalSyntheticLambda0();
        volumeItemAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.panelHandoffController = new PanelHandoffController(handoffHost, volumeItemAnimator$$ExternalSyntheticLambda0);
        MediaRefreshHost mediaRefreshHost = new MediaRefreshHost();
        mediaRefreshHost.this$0 = this;
        VarHandle.storeStoreFence();
        this.panelMediaRefreshAnimator = new PanelMediaRefreshAnimator(mediaRefreshHost);
        this.cachedPanelBiasTranslationY = Float.NaN;
    }

    public static final void access$animateChangeImpl(VolumeItemAnimator volumeItemAnimator, ChangeInfo changeInfo) {
        VolumeItemAnimator volumeItemAnimator2;
        ChangeInfo changeInfo2;
        RecyclerView.ViewHolder oldHolder = changeInfo.getOldHolder();
        View view = oldHolder != null ? oldHolder.itemView : null;
        RecyclerView.ViewHolder newHolder = changeInfo.getNewHolder();
        View view2 = newHolder != null ? newHolder.itemView : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(volumeItemAnimator.getChangeDuration());
            volumeItemAnimator.mChangeAnimations.add(changeInfo.getOldHolder());
            duration.translationX(changeInfo.getToX() - changeInfo.getFromX());
            duration.translationY(changeInfo.getToY() - changeInfo.getFromY());
            volumeItemAnimator2 = volumeItemAnimator;
            changeInfo2 = changeInfo;
            duration.alpha(0.0f).setListener(new VolumeItemAnimator$animateChangeImpl$1(volumeItemAnimator2, changeInfo2, duration, view, 0)).start();
        } else {
            volumeItemAnimator2 = volumeItemAnimator;
            changeInfo2 = changeInfo;
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            volumeItemAnimator2.mChangeAnimations.add(changeInfo2.getNewHolder());
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(volumeItemAnimator2.getChangeDuration()).alpha(1.0f).setListener(new VolumeItemAnimator$animateChangeImpl$1(volumeItemAnimator2, changeInfo2, viewPropertyAnimatorAnimate, view2, 1)).start();
        }
    }

    public static final void access$clearAllHandoffPoses(VolumeItemAnimator volumeItemAnimator) {
        Iterator<PanelRowItemState> it = volumeItemAnimator.mPanelItemStateMap.values().iterator();
        while (it.hasNext()) {
            it.next().setHandoffPose(null);
        }
    }

    public static final void access$setFrameRateElevateAndSetNavigationBar(VolumeItemAnimator volumeItemAnimator, RecyclerView.ViewHolder viewHolder, boolean z) {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isOplusVolumeKeyInRight() || viewHolder.getAbsoluteAdapterPosition() == 0) {
            if (FeatureOption.isOplusVolumeKeyInRight() || viewHolder.getAbsoluteAdapterPosition() == volumeItemAnimator.adapter.getItemCount() - 1) {
                if (z) {
                    OplusVolumeFrameRateUtilKt.startFrameRateElevate(viewHolder.itemView, 20502);
                } else {
                    OplusVolumeFrameRateUtilKt.endFrameRateElevate(viewHolder.itemView, 20502);
                }
                VolumeAnimStateManager.INSTANCE.getClass();
                VolumeAnimStateManager.updateVolumeAnimPlay(z);
            }
        }
    }

    public static float getPaddingX(RecyclerView.ViewHolder viewHolder) {
        if (VolumeLayoutUtil.isLandscape(viewHolder.itemView.getContext())) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isTablet()) {
                return viewHolder.itemView.getContext().getResources().getDimension(R.dimen.volume_dialog_recycleview_padding_left_land);
            }
        }
        return viewHolder.itemView.getContext().getResources().getDimension(R.dimen.volume_dialog_recycleview_padding_left);
    }

    public static int resolveHolderStaggerPosition(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder.getAbsoluteAdapterPosition() != -1) {
            return viewHolder.getAbsoluteAdapterPosition();
        }
        if (viewHolder.getLayoutPosition() != -1) {
            return viewHolder.getLayoutPosition();
        }
        if (viewHolder.getOldPosition() != -1) {
            return viewHolder.getOldPosition();
        }
        return 0;
    }

    public static float resolvePanelStartTranslationX(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        float x = view.getX() - view.getTranslationX();
        FeatureOption.INSTANCE.getClass();
        int volumePanelWidth = FeatureOption.isOplusVolumeKeyInRight() ? (VolumeLayoutUtil.getVolumePanelWidth(viewHolder) - viewHolder.itemView.getWidth()) - VolumeLayoutUtil.dp2Px(11.0f, viewHolder.itemView.getContext()) : VolumeLayoutUtil.dp2Px(11.0f, viewHolder.itemView.getContext());
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "VolumeItemAnimator-->".concat(MutableVectorKt$$ExternalSyntheticOutline0.m("getStartX startX:", volumePanelWidth, viewHolder.getAbsoluteAdapterPosition(), " position: ", " ")));
        }
        return volumePanelWidth - x;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    @SuppressLint({"UnknownNullness"})
    public boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        resetAnimation$3(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        if (this.adapter.getCurrentDataSource() == 1) {
            viewHolder.itemView.setTranslationY(0.0f);
        }
        this.mPendingAdditions.add(viewHolder);
        return true;
    }

    public final void animateAddImpl(final RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        int i3;
        final View view = viewHolder.itemView;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.mAddAnimations.add(viewHolder);
        final boolean z = false;
        if (this.adapter.getCurrentDataSource() == 1) {
            i2 = 0;
            z = true;
        } else {
            i2 = 0;
        }
        if (z) {
            float fResolvePanelStartTranslationX = resolvePanelStartTranslationX(viewHolder);
            viewHolder.itemView.setTranslationX(fResolvePanelStartTranslationX);
            panelState(viewHolder).setStartTranslationX(Float.valueOf(fResolvePanelStartTranslationX));
        }
        int iResolvePanelExpandTotalCount = resolvePanelExpandTotalCount(i) - 1;
        int iCoerceIn = RangesKt___RangesKt.coerceIn(resolveHolderStaggerPosition(viewHolder), i2, iResolvePanelExpandTotalCount);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isOplusVolumeKeyInRight()) {
            i3 = iCoerceIn;
        } else {
            i3 = iResolvePanelExpandTotalCount - iCoerceIn;
            if (i3 < 0) {
                i3 = i2;
            }
        }
        if (z) {
            PanelEntranceType panelEntranceType = PanelEntranceType.ADD;
            PanelRowItemState panelRowItemStatePanelState = panelState(viewHolder);
            panelRowItemStatePanelState.setExpandShowIndex(Integer.valueOf(i3));
            panelRowItemStatePanelState.setEntranceType(panelEntranceType);
            long j = i3 * 33;
            viewPropertyAnimatorAnimate.translationX(getEndX(viewHolder)).translationY(getTranslationY(viewHolder)).setDuration(OplusVolumePanelTiming.resolveExpandItemDurationMs(this.adapter.getContext(), i3)).setStartDelay(j >= 0 ? j : 0L).setInterpolator(VolumePropertyAnimationUtil.INSTANCE.getVOLUME_ITEM_EXPAND_INTERPOLATOR());
        } else {
            viewPropertyAnimatorAnimate.setDuration(0L);
        }
        viewPropertyAnimatorAnimate.alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.volume.anim.VolumeItemAnimator.animateAddImpl.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                if (z) {
                    return;
                }
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                VolumeItemAnimator.access$setFrameRateElevateAndSetNavigationBar(this, viewHolder, false);
                viewPropertyAnimatorAnimate.setListener(null);
                this.dispatchAnimationFinished(viewHolder);
                this.getMAddAnimations().remove(viewHolder);
                this.dispatchFinishedWhenDone();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                if (z) {
                    this.panelState(viewHolder).setExpandStarted(true);
                }
                VolumeItemAnimator.access$setFrameRateElevateAndSetNavigationBar(this, viewHolder, true);
            }
        }).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    @SuppressLint({"UnknownNullness"})
    public boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        resetAnimation$3(viewHolder);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        if (viewHolder2 != null) {
            resetAnimation$3(viewHolder2);
            viewHolder2.itemView.setTranslationX(-i5);
            viewHolder2.itemView.setTranslationY(-i6);
            viewHolder2.itemView.setAlpha(0.0f);
        }
        this.mPendingChanges.add(new ChangeInfo(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    @SuppressLint({"UnknownNullness"})
    public boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        View view = viewHolder.itemView;
        if (this.adapter.getCurrentDataSource() != 1) {
            i += (int) viewHolder.itemView.getTranslationX();
            i2 += (int) viewHolder.itemView.getTranslationY();
        }
        int i5 = i;
        int i6 = i2;
        resetAnimation$3(viewHolder);
        int i7 = i3 - i5;
        int i8 = i4 - i6;
        if (i7 == 0 && i8 == 0 && this.adapter.getCurrentDataSource() != 1) {
            dispatchAnimationFinished(viewHolder);
            return false;
        }
        if (i7 != 0) {
            view.setTranslationX(-i7);
        }
        if (i8 != 0) {
            view.setTranslationY(-i8);
        }
        this.mPendingMoves.add(new MoveInfo(viewHolder, i5, i6, i3, i4));
        return true;
    }

    public final void animateMoveImpl(final RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4, int i5) {
        final View view = viewHolder.itemView;
        final int i6 = i3 - i;
        final int i7 = i4 - i2;
        int i8 = 0;
        final boolean z = this.adapter.getCurrentDataSource() == 1;
        if (i6 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i7 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.mMoveAnimations.add(viewHolder);
        if (z) {
            panelState(viewHolder).setStartTranslationX(Float.valueOf(viewHolder.itemView.getTranslationX()));
        }
        int iResolvePanelExpandTotalCount = resolvePanelExpandTotalCount(i5) - 1;
        int iCoerceIn = RangesKt___RangesKt.coerceIn(resolveHolderStaggerPosition(viewHolder), 0, iResolvePanelExpandTotalCount);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isOplusVolumeKeyInRight()) {
            i8 = iCoerceIn;
        } else {
            int i9 = iResolvePanelExpandTotalCount - iCoerceIn;
            if (i9 >= 0) {
                i8 = i9;
            }
        }
        if (z) {
            PanelEntranceType panelEntranceType = PanelEntranceType.MOVE;
            PanelRowItemState panelRowItemStatePanelState = panelState(viewHolder);
            panelRowItemStatePanelState.setExpandShowIndex(Integer.valueOf(i8));
            panelRowItemStatePanelState.setEntranceType(panelEntranceType);
            ViewPropertyAnimator duration = viewPropertyAnimatorAnimate.translationX(getEndX(viewHolder)).translationY(getTranslationY(viewHolder)).setDuration(OplusVolumePanelTiming.resolveExpandItemDurationMs(this.adapter.getContext(), i8));
            long j = i8 * 33;
            if (j < 0) {
                j = 0;
            }
            duration.setStartDelay(j).setInterpolator(VolumePropertyAnimationUtil.INSTANCE.getVOLUME_ITEM_EXPAND_INTERPOLATOR());
        } else {
            viewPropertyAnimatorAnimate.setDuration(getMoveDuration());
        }
        viewPropertyAnimatorAnimate.setListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.volume.anim.VolumeItemAnimator.animateMoveImpl.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                if (z) {
                    return;
                }
                if (i6 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i7 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                VolumeItemAnimator.access$setFrameRateElevateAndSetNavigationBar(this, viewHolder, false);
                viewPropertyAnimatorAnimate.setListener(null);
                this.dispatchAnimationFinished(viewHolder);
                this.getMMoveAnimations().remove(viewHolder);
                this.dispatchFinishedWhenDone();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                if (z) {
                    this.panelState(viewHolder).setExpandStarted(true);
                }
                VolumeItemAnimator.access$setFrameRateElevateAndSetNavigationBar(this, viewHolder, true);
            }
        }).start();
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    @SuppressLint({"UnknownNullness"})
    public boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder.getAbsoluteAdapterPosition() == -1 && this.adapter.getCurrentDataSource() == 0) {
            viewHolder.itemView.setAlpha(0.0f);
        }
        if (this.adapter.getCurrentDataSource() == 1) {
            PanelRowItemState panelRowItemStatePanelState = panelState(viewHolder);
            panelRowItemStatePanelState.setRemoveStaggerPosition(Integer.valueOf(resolveHolderStaggerPosition(viewHolder)));
            panelRowItemStatePanelState.setRemoveStartTranslationY(Float.valueOf(viewHolder.itemView.getTranslationY()));
        }
        resetAnimation$3(viewHolder);
        this.mPendingRemovals.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder, List<? extends Object> list) {
        return (list.isEmpty() && this.mSupportsChangeAnimations && !viewHolder.isInvalid()) ? false : true;
    }

    public final void cancelAll(List<? extends RecyclerView.ViewHolder> list) {
        View view;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            RecyclerView.ViewHolder viewHolder = list.get(size);
            if (viewHolder != null && (view = viewHolder.itemView) != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final void dispatchFinishedWhenDone() {
        if (isRunning()) {
            return;
        }
        if (!this.panelHandoffController.shouldDeferResetInterruptCollapse(!this.mPendingRemovals.isEmpty(), !this.mRemoveAnimations.isEmpty())) {
            this.panelHandoffController.resetInterruptState();
        }
        dispatchAnimationsFinished();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    @SuppressLint({"UnknownNullness"})
    public void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        int size = this.mPendingMoves.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (this.mPendingMoves.get(size).getHolder() == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchAnimationFinished(viewHolder);
                    this.mPendingMoves.remove(size);
                }
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        endChangeAnimation$3(viewHolder, this.mPendingChanges);
        if (this.mPendingRemovals.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchAnimationFinished(viewHolder);
        }
        if (this.mPendingAdditions.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchAnimationFinished(viewHolder);
        }
        int size2 = this.mChangesList.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i2 = size2 - 1;
                ArrayList<ChangeInfo> arrayList = this.mChangesList.get(size2);
                endChangeAnimation$3(viewHolder, arrayList);
                if (arrayList.isEmpty()) {
                    this.mChangesList.remove(size2);
                }
                if (i2 < 0) {
                    break;
                } else {
                    size2 = i2;
                }
            }
        }
        int size3 = this.mMovesList.size() - 1;
        if (size3 >= 0) {
            while (true) {
                int i3 = size3 - 1;
                ArrayList<MoveInfo> arrayList2 = this.mMovesList.get(size3);
                int size4 = arrayList2.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i4 = size4 - 1;
                        if (arrayList2.get(size4).getHolder() == viewHolder) {
                            view.setTranslationY(0.0f);
                            view.setTranslationX(0.0f);
                            dispatchAnimationFinished(viewHolder);
                            arrayList2.remove(size4);
                            if (arrayList2.isEmpty()) {
                                this.mMovesList.remove(size3);
                            }
                        } else if (i4 < 0) {
                            break;
                        } else {
                            size4 = i4;
                        }
                    }
                }
                if (i3 < 0) {
                    break;
                } else {
                    size3 = i3;
                }
            }
        }
        int size5 = this.mAdditionsList.size() - 1;
        if (size5 >= 0) {
            while (true) {
                int i5 = size5 - 1;
                ArrayList<RecyclerView.ViewHolder> arrayList3 = this.mAdditionsList.get(size5);
                if (arrayList3.remove(viewHolder)) {
                    view.setAlpha(1.0f);
                    dispatchAnimationFinished(viewHolder);
                    if (arrayList3.isEmpty()) {
                        this.mAdditionsList.remove(size5);
                    }
                }
                if (i5 < 0) {
                    break;
                } else {
                    size5 = i5;
                }
            }
        }
        dispatchFinishedWhenDone();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        VolumeListAdapter volumeListAdapter = this.adapter;
        volumeListAdapter.isMediaRefreshLayout = false;
        volumeListAdapter.pendingMediaRefresh = false;
        volumeListAdapter.pendingMediaRefreshToken++;
        this.panelHandoffController.clearPendingPanelExpand(false, false);
        int size = this.mPendingRemovals.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                dispatchAnimationFinished(this.mPendingRemovals.get(size));
                this.mPendingRemovals.remove(size);
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        if (isRunning()) {
            this.panelHandoffController.clearPendingPanelExpand(false, true);
            cancelAll(this.mRemoveAnimations);
            cancelAll(this.mMoveAnimations);
            cancelAll(this.mAddAnimations);
            cancelAll(this.mChangeAnimations);
            for (PanelRowItemState panelRowItemState : this.mPanelItemStateMap.values()) {
                panelRowItemState.setRemoveStaggerPosition(null);
                panelRowItemState.setRemoveStartTranslationY(null);
            }
            this.mPanelItemStateMap.clear();
            this.panelHandoffController.resetInterruptState();
            dispatchAnimationsFinished();
        }
    }

    public final void endChangeAnimation$3(RecyclerView.ViewHolder viewHolder, List list) {
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            ChangeInfo changeInfo = (ChangeInfo) list.get(size);
            if (endChangeAnimationIfNecessary(changeInfo, viewHolder) && changeInfo.getOldHolder() == null && changeInfo.getNewHolder() == null) {
                list.remove(changeInfo);
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final boolean endChangeAnimationIfNecessary(ChangeInfo changeInfo, RecyclerView.ViewHolder viewHolder) {
        if (changeInfo.getNewHolder() == viewHolder) {
            changeInfo.setNewHolder(null);
        } else {
            if (changeInfo.getOldHolder() != viewHolder) {
                return false;
            }
            changeInfo.setOldHolder(null);
        }
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        dispatchAnimationFinished(viewHolder);
        return true;
    }

    public final VolumeListAdapter getAdapter() {
        return this.adapter;
    }

    public final float getEndX(RecyclerView.ViewHolder viewHolder) {
        float fDp2Px;
        int iResolveHolderStaggerPosition = resolveHolderStaggerPosition(viewHolder);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isOplusVolumeKeyInRight()) {
            fDp2Px = (((this.adapter.getItemCount() * viewHolder.itemView.getWidth()) * 0.5f) + (getPaddingX(viewHolder) + VolumeLayoutUtil.dp2Px((iResolveHolderStaggerPosition * 20.0f) + (((1.0f - this.adapter.getItemCount()) * 20.0f) * 0.5f), viewHolder.itemView.getContext()))) - (VolumeLayoutUtil.getVolumePanelWidth(viewHolder) * 0.5f);
        } else {
            fDp2Px = VolumeLayoutUtil.dp2Px(iResolveHolderStaggerPosition * 20.0f, viewHolder.itemView.getContext()) + ((((VolumeLayoutUtil.getVolumePanelWidth(viewHolder) * 0.5f) - getPaddingX(viewHolder)) + VolumeLayoutUtil.dp2Px(((1.0f - this.adapter.getItemCount()) * 20.0f) * 0.5f, viewHolder.itemView.getContext())) - ((this.adapter.getItemCount() * viewHolder.itemView.getWidth()) * 0.5f));
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "VolumeItemAnimator-->".concat("getEndX endX:" + fDp2Px + " position: " + iResolveHolderStaggerPosition + " "));
        }
        return fDp2Px;
    }

    public final ArrayList<RecyclerView.ViewHolder> getMAddAnimations() {
        return this.mAddAnimations;
    }

    public final ArrayList<ArrayList<RecyclerView.ViewHolder>> getMAdditionsList() {
        return this.mAdditionsList;
    }

    public final ArrayList<RecyclerView.ViewHolder> getMChangeAnimations() {
        return this.mChangeAnimations;
    }

    public final ArrayList<ArrayList<ChangeInfo>> getMChangesList() {
        return this.mChangesList;
    }

    public final ArrayList<RecyclerView.ViewHolder> getMMoveAnimations() {
        return this.mMoveAnimations;
    }

    public final ArrayList<ArrayList<MoveInfo>> getMMovesList() {
        return this.mMovesList;
    }

    public final ArrayList<RecyclerView.ViewHolder> getMRemoveAnimations() {
        return this.mRemoveAnimations;
    }

    public final PanelTransitionSession getPanelTransitionSession() {
        return this.panelTransitionSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float getTranslationY(androidx.recyclerview.widget.RecyclerView.ViewHolder r8) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.anim.VolumeItemAnimator.getTranslationY(androidx.recyclerview.widget.RecyclerView$ViewHolder):float");
    }

    public final void handoffExpandForCollapse(RecyclerView recyclerView) {
        this.panelHandoffController.handoffExpandForCollapse(recyclerView);
        PanelTransitionSession panelTransitionSession = this.panelTransitionSession;
        if (panelTransitionSession != null) {
            panelTransitionSession.markCollapsing();
        }
    }

    public final boolean hasPanelCollapseContext(RecyclerView.ViewHolder viewHolder) {
        PanelRowItemState panelRowItemStatePanelStateOrNull = panelStateOrNull(viewHolder);
        return (panelRowItemStatePanelStateOrNull != null ? panelRowItemStatePanelStateOrNull.getEntranceType() : null) != null || isNonNormalPanelCollapse();
    }

    public final boolean hasPanelExpandStarted() {
        Iterator<PanelRowItemState> it = this.mPanelItemStateMap.values().iterator();
        while (it.hasNext()) {
            if (it.next().getExpandStarted()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isNonNormalPanelCollapse() {
        PanelTransitionSession panelTransitionSession = this.panelTransitionSession;
        return panelTransitionSession != null && (panelTransitionSession.isNormalPanelCollapseMode() ^ true);
    }

    public final boolean isPanelCollapsePhaseActive() {
        PanelTransitionSession panelTransitionSession = this.panelTransitionSession;
        PanelTransitionSession.Phase phase = panelTransitionSession != null ? panelTransitionSession.getPhase() : null;
        int i = phase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[phase.ordinal()];
        return i == 1 || i == 2;
    }

    public final boolean isPanelExpandRunning() {
        if (!isPanelCollapsePhaseActive() && this.adapter.getCurrentDataSource() == 1) {
            return (this.mPendingAdditions.isEmpty() && this.mPendingMoves.isEmpty() && this.mAddAnimations.isEmpty() && this.mMoveAnimations.isEmpty() && this.mAdditionsList.isEmpty() && this.mMovesList.isEmpty()) ? false : true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        return (this.mPendingAdditions.isEmpty() && this.mPendingChanges.isEmpty() && this.mPendingMoves.isEmpty() && this.mPendingRemovals.isEmpty() && this.mMoveAnimations.isEmpty() && this.mRemoveAnimations.isEmpty() && this.mAddAnimations.isEmpty() && this.mChangeAnimations.isEmpty() && this.mMovesList.isEmpty() && this.mAdditionsList.isEmpty() && this.mChangesList.isEmpty()) ? false : true;
    }

    public final float panelBiasTranslationYFromCache() {
        if (Float.isNaN(this.cachedPanelBiasTranslationY)) {
            return 0.0f;
        }
        return this.cachedPanelBiasTranslationY;
    }

    public final PanelRowItemState panelState(RecyclerView.ViewHolder viewHolder) {
        HashMap<RecyclerView.ViewHolder, PanelRowItemState> map = this.mPanelItemStateMap;
        PanelRowItemState panelRowItemState = map.get(viewHolder);
        if (panelRowItemState == null) {
            PanelRowItemState panelRowItemState2 = new PanelRowItemState(null, null, null, false, null, null, null);
            map.put(viewHolder, panelRowItemState2);
            panelRowItemState = panelRowItemState2;
        }
        return panelRowItemState;
    }

    public final PanelRowItemState panelStateOrNull(RecyclerView.ViewHolder viewHolder) {
        return this.mPanelItemStateMap.get(viewHolder);
    }

    public final void resetAnimation$3(RecyclerView.ViewHolder viewHolder) {
        if (this.sDefaultInterpolator == null) {
            this.sDefaultInterpolator = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(this.sDefaultInterpolator);
        endAnimation(viewHolder);
    }

    public final long resolvePanelCollapseDurationMs(int i, boolean z) {
        PanelTransitionSession panelTransitionSession = this.panelTransitionSession;
        if (panelTransitionSession == null || !panelTransitionSession.getUseLowLevelPanelHideTiming()) {
            Context context = this.adapter.getContext();
            PanelTransitionSession panelTransitionSession2 = this.panelTransitionSession;
            return OplusVolumePanelTiming.resolvePanelCollapseItemDurationMs(context, i, z, panelTransitionSession2 != null ? panelTransitionSession2.getInterruptDurationRatio() : 1.0f);
        }
        PanelTransitionSession panelTransitionSession3 = this.panelTransitionSession;
        float interruptDurationRatio = panelTransitionSession3 != null ? panelTransitionSession3.getInterruptDurationRatio() : 1.0f;
        long jMax = Math.max(100L, ((650 - (i * 100)) * 2) / 3);
        if (!z) {
            if (jMax < 0) {
                return 0L;
            }
            return jMax;
        }
        long j = (long) (jMax * interruptDurationRatio);
        if (j < 200) {
            j = 200;
        }
        if (j < 0) {
            return 0L;
        }
        return j;
    }

    public final int resolvePanelCollapseShowIndex(RecyclerView.ViewHolder viewHolder, int i) {
        Integer removeStaggerPosition;
        Integer expandShowIndex;
        PanelRowItemState panelRowItemStatePanelStateOrNull = panelStateOrNull(viewHolder);
        if (panelRowItemStatePanelStateOrNull != null && (expandShowIndex = panelRowItemStatePanelStateOrNull.getExpandShowIndex()) != null) {
            return expandShowIndex.intValue();
        }
        PanelRowItemState panelRowItemStatePanelStateOrNull2 = panelStateOrNull(viewHolder);
        int iCoerceIn = (panelRowItemStatePanelStateOrNull2 == null || (removeStaggerPosition = panelRowItemStatePanelStateOrNull2.getRemoveStaggerPosition()) == null) ? RangesKt___RangesKt.coerceIn(Math.max(0, viewHolder.getOldPosition()), 0, i - 1) : RangesKt___RangesKt.coerceIn(removeStaggerPosition.intValue(), 0, i - 1);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isOplusVolumeKeyInRight()) {
            return iCoerceIn;
        }
        int i2 = (i - 1) - iCoerceIn;
        if (i2 < 0) {
            return 0;
        }
        return i2;
    }

    public final int resolvePanelExpandTotalCount(int i) {
        int iMax = Math.max(this.adapter.getItemCount(), i);
        if (iMax < 1) {
            return 1;
        }
        return iMax;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x027d A[SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void runPendingAnimations() {
        /*
            Method dump skipped, instructions count: 1471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.anim.VolumeItemAnimator.runPendingAnimations():void");
    }

    public final void setMAddAnimations(ArrayList<RecyclerView.ViewHolder> arrayList) {
        this.mAddAnimations = arrayList;
    }

    public final void setMAdditionsList(ArrayList<ArrayList<RecyclerView.ViewHolder>> arrayList) {
        this.mAdditionsList = arrayList;
    }

    public final void setMChangeAnimations(ArrayList<RecyclerView.ViewHolder> arrayList) {
        this.mChangeAnimations = arrayList;
    }

    public final void setMChangesList(ArrayList<ArrayList<ChangeInfo>> arrayList) {
        this.mChangesList = arrayList;
    }

    public final void setMMoveAnimations(ArrayList<RecyclerView.ViewHolder> arrayList) {
        this.mMoveAnimations = arrayList;
    }

    public final void setMMovesList(ArrayList<ArrayList<MoveInfo>> arrayList) {
        this.mMovesList = arrayList;
    }

    public final void setMRemoveAnimations(ArrayList<RecyclerView.ViewHolder> arrayList) {
        this.mRemoveAnimations = arrayList;
    }

    public final void setPanelTransitionSession(PanelTransitionSession panelTransitionSession) {
        this.panelTransitionSession = panelTransitionSession;
    }

    public final boolean shouldDeferMediaRefreshForPanelExpand() {
        if (isPanelCollapsePhaseActive() || this.adapter.getCurrentDataSource() != 1) {
            return false;
        }
        PanelTransitionSession panelTransitionSession = this.panelTransitionSession;
        return (panelTransitionSession != null ? panelTransitionSession.getPhase() : null) == PanelTransitionSession.Phase.EXPANDING && isPanelExpandRunning();
    }
}
