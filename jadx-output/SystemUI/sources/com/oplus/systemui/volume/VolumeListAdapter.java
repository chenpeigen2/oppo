package com.oplus.systemui.volume;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.volume.VolumeListAdapter;
import com.oplus.systemui.volume.anim.VolumeItemAnimator;
import com.oplus.systemui.volume.utils.VolumeAnimUtil;
import com.oplus.systemui.volume.utils.VolumeLayoutUtil;
import com.oplus.systemui.volume.view.OplusVolumeRow;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VolumeListAdapter extends ListAdapter {
    public static final Companion Companion = new Companion();
    private static final List<Integer> STREAM_PRI_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{10, 3, 11, 2, 5, 4, 0, 6, 1});
    public static final String TAG = "VolumeListAdapter";
    public static final String TAG_ANIM = "OplusVolume-Anim";
    private Context context;
    public int currentDataSource;
    public boolean isMediaRefreshLayout;
    public boolean isSystemPanel;
    private ArrayList<OplusVolumeRow> panelShowList;
    public boolean pendingMediaRefresh;
    public int pendingMediaRefreshToken;
    private final RecyclerView recyclerView;
    private ArrayList<OplusVolumeRow> sideShowList;
    public int textColor;
    public boolean touchExplorationEnabled;
    private VolumeItemAnimator volumeItemAnimator;
    private ArrayList<OplusVolumeRow> volumeRowList;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VolumeRowDiffCallback extends DiffUtil.ItemCallback {
        public static final Companion Companion = new Companion();
        private static VolumeListAdapter adapter;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final void attach(VolumeListAdapter volumeListAdapter) {
                VolumeRowDiffCallback.adapter = volumeListAdapter;
            }
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(OplusVolumeRow oplusVolumeRow, OplusVolumeRow oplusVolumeRow2) {
            VolumeListAdapter volumeListAdapter = adapter;
            if (volumeListAdapter == null) {
                return false;
            }
            Companion companion = VolumeListAdapter.Companion;
            if (oplusVolumeRow != oplusVolumeRow2 || oplusVolumeRow.getView() == null) {
                return false;
            }
            int volumeListBindDataSource = oplusVolumeRow.getVolumeListBindDataSource();
            int i = volumeListAdapter.currentDataSource;
            if (volumeListBindDataSource != i) {
                return false;
            }
            if (i == 1 && oplusVolumeRow.getVolumeListBoundTextColor() != volumeListAdapter.textColor) {
                return false;
            }
            View view = oplusVolumeRow.getView();
            Integer numValueOf = view != null ? Integer.valueOf(view.getVisibility()) : null;
            View view2 = oplusVolumeRow2.getView();
            return Intrinsics.areEqual(numValueOf, view2 != null ? Integer.valueOf(view2.getVisibility()) : null) && oplusVolumeRow.isMultiMediaVolume == oplusVolumeRow2.isMultiMediaVolume && Intrinsics.areEqual(oplusVolumeRow.getMediaPackageName(), oplusVolumeRow2.getMediaPackageName()) && Intrinsics.areEqual(VolumeListAdapter.sliderAccessibilityLabel(oplusVolumeRow).toString(), VolumeListAdapter.sliderAccessibilityLabel(oplusVolumeRow2).toString());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(OplusVolumeRow oplusVolumeRow, OplusVolumeRow oplusVolumeRow2) {
            return oplusVolumeRow.getStream() == oplusVolumeRow2.getStream();
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x0098  */
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object getChangePayload(com.oplus.systemui.volume.view.OplusVolumeRow r6, com.oplus.systemui.volume.view.OplusVolumeRow r7) {
            /*
                r5 = this;
                r5 = 101(0x65, float:1.42E-43)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                com.oplus.systemui.volume.VolumeListAdapter r0 = com.oplus.systemui.volume.VolumeListAdapter.VolumeRowDiffCallback.adapter
                if (r0 == 0) goto L9d
                com.oplus.systemui.volume.VolumeListAdapter$Companion r1 = com.oplus.systemui.volume.VolumeListAdapter.Companion
                int r1 = r6.getVolumeListBindDataSource()
                int r2 = r0.currentDataSource
                r3 = 1
                r4 = 0
                if (r1 == r2) goto L20
                if (r2 != r3) goto L99
                r6 = 102(0x66, float:1.43E-43)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
                goto L99
            L20:
                if (r6 == r7) goto L24
                goto L98
            L24:
                android.view.View r1 = r6.getView()
                if (r1 != 0) goto L2c
                goto L98
            L2c:
                int r1 = r6.getVolumeListBindDataSource()
                int r2 = r0.currentDataSource
                if (r1 == r2) goto L35
                goto L98
            L35:
                if (r2 != r3) goto L40
                int r1 = r6.getVolumeListBoundTextColor()
                int r0 = r0.textColor
                if (r1 == r0) goto L40
                goto L98
            L40:
                android.view.View r0 = r6.getView()
                if (r0 == 0) goto L4f
                int r0 = r0.getVisibility()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                goto L50
            L4f:
                r0 = r4
            L50:
                android.view.View r1 = r7.getView()
                if (r1 == 0) goto L5e
                int r1 = r1.getVisibility()
                java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            L5e:
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
                if (r0 != 0) goto L65
                goto L98
            L65:
                boolean r0 = r6.isMultiMediaVolume
                boolean r1 = r7.isMultiMediaVolume
                if (r0 == r1) goto L6c
                goto L98
            L6c:
                java.lang.String r0 = r6.getMediaPackageName()
                java.lang.String r1 = r7.getMediaPackageName()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 != 0) goto L7b
                goto L98
            L7b:
                java.lang.CharSequence r6 = com.oplus.systemui.volume.VolumeListAdapter.sliderAccessibilityLabel(r6)
                java.lang.String r6 = r6.toString()
                java.lang.CharSequence r7 = com.oplus.systemui.volume.VolumeListAdapter.sliderAccessibilityLabel(r7)
                java.lang.String r7 = r7.toString()
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
                if (r6 != 0) goto L98
                r6 = 100
                java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
                goto L99
            L98:
                r4 = r5
            L99:
                if (r4 != 0) goto L9c
                goto L9d
            L9c:
                return r4
            L9d:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.VolumeListAdapter.VolumeRowDiffCallback.getChangePayload(com.oplus.systemui.volume.view.OplusVolumeRow, com.oplus.systemui.volume.view.OplusVolumeRow):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VolumeViewHolder extends RecyclerView.ViewHolder {
        private final VolumeSpringAnimation mVolumeSpringAnimation;
        private final View v;

        public VolumeViewHolder(VolumeListAdapter volumeListAdapter, View view) {
            super(view);
            this.v = view;
            VolumeSpringAnimation volumeSpringAnimation = new VolumeSpringAnimation();
            volumeSpringAnimation.mIsDirectionUp = false;
            volumeSpringAnimation.mIsAnimEnabled = false;
            this.mVolumeSpringAnimation = volumeSpringAnimation;
        }

        public final View getV() {
            return this.v;
        }

        public final void resetAnim() {
            this.mVolumeSpringAnimation.mProxyRow = null;
        }

        public final void setAnimEnableState(boolean z) {
            this.mVolumeSpringAnimation.setAnimEnableState(z);
        }

        public final void startAnim(OplusVolumeRow oplusVolumeRow) {
            VolumeSpringAnimation volumeSpringAnimation = this.mVolumeSpringAnimation;
            if (volumeSpringAnimation.mIsAnimEnabled) {
                volumeSpringAnimation.mProxyRow = oplusVolumeRow;
                if (oplusVolumeRow != null) {
                    volumeSpringAnimation.mIsDirectionUp = oplusVolumeRow.getSs().level == oplusVolumeRow.getSs().levelMax;
                    if (LogUtil.getNormalDebug()) {
                        ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_VOLUME, "OplusVolume-Anim", new StringBuilder("startAnim : mIsDirectionUp:"), volumeSpringAnimation.mIsDirectionUp);
                    }
                    volumeSpringAnimation.mProxyRow.getSlider().stopPhysicsMove();
                    boolean z = volumeSpringAnimation.mIsDirectionUp;
                    OplusVolumeRow oplusVolumeRow2 = volumeSpringAnimation.mProxyRow;
                    if (z) {
                        oplusVolumeRow2.getSlider().startCustomDeformation(2.0f, VolumeAnimUtil.VOLUME_DEFORMATION_MOVE_INTERPOLATOR);
                    } else {
                        oplusVolumeRow2.getSlider().startCustomDeformation(-1.0f, VolumeAnimUtil.VOLUME_DEFORMATION_MOVE_INTERPOLATOR);
                    }
                }
            }
        }

        public final void startBackAim() {
            VolumeSpringAnimation volumeSpringAnimation = this.mVolumeSpringAnimation;
            if (volumeSpringAnimation.mProxyRow != null) {
                if (LogUtil.getNormalDebug()) {
                    ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_VOLUME, "OplusVolume-Anim", new StringBuilder("startBackAim : mIsDirectionUp:"), volumeSpringAnimation.mIsDirectionUp);
                }
                boolean z = volumeSpringAnimation.mIsDirectionUp;
                OplusVolumeRow oplusVolumeRow = volumeSpringAnimation.mProxyRow;
                if (z) {
                    oplusVolumeRow.getSlider().startCustomDeformation(1.0f, VolumeAnimUtil.VOLUME_DEFORMATION_BACK_INTERPOLATOR);
                } else {
                    oplusVolumeRow.getSlider().startCustomDeformation(0.0f, VolumeAnimUtil.VOLUME_DEFORMATION_BACK_INTERPOLATOR);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.VolumeListAdapter$clearPanel$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Object $onComplete;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ VolumeListAdapter this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.volume.VolumeListAdapter$clearPanel$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class RunnableC10051 implements Runnable {
            public /* synthetic */ Function0 $onComplete;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ RunnableC10051(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        Function0 function0 = this.$onComplete;
                        if (function0 != null) {
                            function0.invoke();
                            break;
                        }
                        break;
                    case 1:
                        Function0 function02 = this.$onComplete;
                        if (function02 != null) {
                            function02.invoke();
                            break;
                        }
                        break;
                    case 2:
                        this.$onComplete.invoke();
                        break;
                    default:
                        Function0 function03 = this.$onComplete;
                        if (function03 != null) {
                            function03.invoke();
                            break;
                        }
                        break;
                }
            }
        }

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    VolumeListAdapter volumeListAdapter = this.this$0;
                    Function0 function0 = (Function0) this.$onComplete;
                    RunnableC10051 runnableC10051 = new RunnableC10051(0);
                    runnableC10051.$onComplete = function0;
                    VarHandle.storeStoreFence();
                    volumeListAdapter.submitList(null, runnableC10051);
                    break;
                case 1:
                    VolumeListAdapter volumeListAdapter2 = this.this$0;
                    Function0 function02 = (Function0) this.$onComplete;
                    Companion companion = VolumeListAdapter.Companion;
                    volumeListAdapter2.dispatchSideEnterCommit(function02);
                    break;
                case 2:
                    VolumeListAdapter volumeListAdapter3 = this.this$0;
                    Companion companion2 = VolumeListAdapter.Companion;
                    volumeListAdapter3.resumeItemAnimatorAfterSideEnterBind();
                    this.this$0.dispatchSideEnterCommit((Function0) this.$onComplete);
                    break;
                default:
                    VolumeListAdapter volumeListAdapter4 = this.this$0;
                    volumeListAdapter4.mDiffer.submitList((List) this.$onComplete, null);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.VolumeListAdapter$requestPanelMediaRefresh$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC22951 implements Runnable {
        public /* synthetic */ int $token;
        public /* synthetic */ VolumeListAdapter this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.getPendingMediaRefresh()) {
                VolumeListAdapter volumeListAdapter = this.this$0;
                if (volumeListAdapter.pendingMediaRefreshToken == this.$token && volumeListAdapter.pendingMediaRefresh) {
                    volumeListAdapter.pendingMediaRefresh = false;
                    volumeListAdapter.switchToDataSourcePanel(true);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.VolumeListAdapter$switchToColdPanelExpand$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC22961 implements Runnable {
        public /* synthetic */ Function0 $onCommit;
        public /* synthetic */ ArrayList $tmpList;
        public /* synthetic */ VolumeListAdapter this$0;

        @Override // java.lang.Runnable
        public final void run() {
            VolumeListAdapter volumeListAdapter = this.this$0;
            ArrayList arrayList = this.$tmpList;
            Function0 function0 = this.$onCommit;
            VolumeListAdapter$switchToColdPanelExpand$1$$ExternalSyntheticLambda0 volumeListAdapter$switchToColdPanelExpand$1$$ExternalSyntheticLambda0 = new VolumeListAdapter$switchToColdPanelExpand$1$$ExternalSyntheticLambda0();
            volumeListAdapter$switchToColdPanelExpand$1$$ExternalSyntheticLambda0.f$0 = volumeListAdapter;
            volumeListAdapter$switchToColdPanelExpand$1$$ExternalSyntheticLambda0.f$1 = arrayList;
            volumeListAdapter$switchToColdPanelExpand$1$$ExternalSyntheticLambda0.f$2 = function0;
            VarHandle.storeStoreFence();
            if (volumeListAdapter.getCurrentList().isEmpty()) {
                volumeListAdapter$switchToColdPanelExpand$1$$ExternalSyntheticLambda0.invoke();
                return;
            }
            VolumeListAdapter volumeListAdapter2 = this.this$0;
            VolumeListAdapter$switchToDataSourceSide$1 volumeListAdapter$switchToDataSourceSide$1 = new VolumeListAdapter$switchToDataSourceSide$1(1);
            volumeListAdapter$switchToDataSourceSide$1.this$0 = volumeListAdapter$switchToColdPanelExpand$1$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            volumeListAdapter2.submitList(null, volumeListAdapter$switchToDataSourceSide$1);
        }
    }

    public VolumeListAdapter(RecyclerView recyclerView) {
        super(new VolumeRowDiffCallback());
        this.recyclerView = recyclerView;
        this.context = recyclerView.getContext();
        this.volumeRowList = new ArrayList<>();
        this.panelShowList = new ArrayList<>();
        this.sideShowList = new ArrayList<>();
        this.isSystemPanel = true;
        this.textColor = this.context.getColor(R.color.oplus_volume_plane_text_color);
        VolumeRowDiffCallback.Companion.attach(this);
    }

    public static void attachRowViewIfNeeded(View view, FrameLayout frameLayout) {
        if (view == null || frameLayout == null || frameLayout.getChildCount() != 1 || frameLayout.getChildAt(0) != view) {
            ViewParent parent = view != null ? view.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            if (view == null || frameLayout == null) {
                return;
            }
            frameLayout.addView(view);
        }
    }

    public static void bindSideAccessibility(VolumeViewHolder volumeViewHolder) {
        View viewFindViewById = volumeViewHolder.itemView.findViewById(R.id.row_slider);
        if (viewFindViewById != null) {
            viewFindViewById.setAccessibilityDelegate(null);
        }
        TextView textView = (TextView) volumeViewHolder.itemView.findViewById(R.id.volume_text);
        if (textView != null) {
            textView.setVisibility(4);
            textView.setAccessibilityDelegate(null);
        }
    }

    public static CharSequence sliderAccessibilityLabel(OplusVolumeRow oplusVolumeRow) {
        String str;
        CharSequence text = null;
        if (oplusVolumeRow.isMultiMediaVolume) {
            VolumeDialogController.StreamState ss = oplusVolumeRow.getSs();
            if (ss == null || (str = ss.remoteLabel) == null) {
                TextView nameText = oplusVolumeRow.getNameText();
                if (nameText != null) {
                    text = nameText.getText();
                }
            } else {
                text = str;
            }
        } else {
            TextView nameText2 = oplusVolumeRow.getNameText();
            if (nameText2 != null) {
                text = nameText2.getText();
            }
        }
        return text == null ? "" : text;
    }

    public final void addItem(OplusVolumeRow oplusVolumeRow, Integer num) {
        int stream = oplusVolumeRow.getStream();
        TextView nameText = oplusVolumeRow.getNameText();
        CharSequence text = nameText != null ? nameText.getText() : null;
        View view = oplusVolumeRow.getView();
        LogUtil.i$default(LogUtil.TAG_VOLUME, TAG, "addItem: " + stream + " index: " + num + ((Object) text) + (view != null && view.getVisibility() == 0), null, 8);
        int size = (num == null || !new IntRange(0, this.volumeRowList.size(), 1).contains(num.intValue())) ? this.volumeRowList.size() : num.intValue();
        int iIndexOf = this.volumeRowList.indexOf(oplusVolumeRow);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("addItem ", size, iIndexOf, ", ", "VolumeListAdapter-->"));
        }
        if (iIndexOf < 0 || size == iIndexOf) {
            ArrayList<OplusVolumeRow> arrayList = this.volumeRowList;
            if (iIndexOf < 0) {
                arrayList.add(size, oplusVolumeRow);
                return;
            } else {
                arrayList.set(iIndexOf, oplusVolumeRow);
                return;
            }
        }
        ArrayList<OplusVolumeRow> arrayList2 = this.volumeRowList;
        if (size > iIndexOf) {
            arrayList2.add(size, oplusVolumeRow);
            this.volumeRowList.remove(iIndexOf);
        } else {
            arrayList2.add(size, oplusVolumeRow);
            this.volumeRowList.remove(iIndexOf + 1);
        }
    }

    public final void attachVolumeItemAnimator(VolumeItemAnimator volumeItemAnimator) {
        this.volumeItemAnimator = volumeItemAnimator;
        if (this.recyclerView.getItemAnimator() != volumeItemAnimator) {
            this.recyclerView.setItemAnimator(volumeItemAnimator);
        }
    }

    public final void bindPanelAccessibility(VolumeViewHolder volumeViewHolder, OplusVolumeRow oplusVolumeRow) {
        View viewFindViewById = volumeViewHolder.itemView.findViewById(R.id.row_slider);
        if (viewFindViewById != null) {
            viewFindViewById.setContentDescription(sliderAccessibilityLabel(oplusVolumeRow));
            if (this.touchExplorationEnabled) {
                viewFindViewById.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.oplus.systemui.volume.VolumeListAdapter$touchExploration$1
                    @Override // android.view.View.AccessibilityDelegate
                    public final AccessibilityNodeProvider getAccessibilityNodeProvider(final View view) {
                        final VolumeListAdapter volumeListAdapter = this.this$0;
                        return new AccessibilityNodeProvider() { // from class: com.oplus.systemui.volume.VolumeListAdapter$touchExploration$1$getAccessibilityNodeProvider$1
                            @Override // android.view.accessibility.AccessibilityNodeProvider
                            public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
                                View view2 = view;
                                VolumeListAdapter.Companion companion = VolumeListAdapter.Companion;
                                if (i != -1 && i != -1) {
                                    return null;
                                }
                                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                                view2.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
                                accessibilityNodeInfoObtain.setBoundsInScreen(VolumeLayoutUtil.computePanelAccessibilityBoundsInScreen(view2));
                                return accessibilityNodeInfoObtain;
                            }

                            @Override // android.view.accessibility.AccessibilityNodeProvider
                            public final boolean performAction(int i, int i2, Bundle bundle) {
                                if (i == -1 || i == -1) {
                                    return view.performAccessibilityAction(i2, bundle);
                                }
                                return false;
                            }
                        };
                    }
                });
            } else {
                viewFindViewById.setAccessibilityDelegate(null);
            }
        }
        TextView textView = (TextView) volumeViewHolder.itemView.findViewById(R.id.volume_text);
        textView.setVisibility(0);
        TextView nameText = oplusVolumeRow.getNameText();
        textView.setText(nameText != null ? nameText.getText() : null);
        textView.setSelected(true);
        textView.setTextColor(this.textColor);
        if (this.touchExplorationEnabled) {
            textView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.oplus.systemui.volume.VolumeListAdapter$touchExploration$1
                @Override // android.view.View.AccessibilityDelegate
                public final AccessibilityNodeProvider getAccessibilityNodeProvider(final View view) {
                    final VolumeListAdapter volumeListAdapter = this.this$0;
                    return new AccessibilityNodeProvider() { // from class: com.oplus.systemui.volume.VolumeListAdapter$touchExploration$1$getAccessibilityNodeProvider$1
                        @Override // android.view.accessibility.AccessibilityNodeProvider
                        public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
                            View view2 = view;
                            VolumeListAdapter.Companion companion = VolumeListAdapter.Companion;
                            if (i != -1 && i != -1) {
                                return null;
                            }
                            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                            view2.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
                            accessibilityNodeInfoObtain.setBoundsInScreen(VolumeLayoutUtil.computePanelAccessibilityBoundsInScreen(view2));
                            return accessibilityNodeInfoObtain;
                        }

                        @Override // android.view.accessibility.AccessibilityNodeProvider
                        public final boolean performAction(int i, int i2, Bundle bundle) {
                            if (i == -1 || i == -1) {
                                return view.performAccessibilityAction(i2, bundle);
                            }
                            return false;
                        }
                    };
                }
            });
        } else {
            textView.setAccessibilityDelegate(null);
        }
    }

    public final void clearPanel(Function0 function0) {
        ensureVolumeItemAnimator("clearPanel");
        resetAnim();
        this.isMediaRefreshLayout = false;
        this.pendingMediaRefresh = false;
        this.pendingMediaRefreshToken++;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$onComplete = function0;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
    }

    public final void dispatchSideEnterCommit(Function0 function0) {
        boolean zIsAttachedToWindow = this.recyclerView.isAttachedToWindow();
        RecyclerView recyclerView = this.recyclerView;
        if (zIsAttachedToWindow) {
            AnonymousClass1.RunnableC10051 runnableC10051 = new AnonymousClass1.RunnableC10051(2);
            runnableC10051.$onComplete = function0;
            VarHandle.storeStoreFence();
            recyclerView.postOnAnimation(runnableC10051);
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        anonymousClass1.$onComplete = function0;
        VarHandle.storeStoreFence();
        recyclerView.post(anonymousClass1);
    }

    public final void ensureVolumeItemAnimator(String str) {
        VolumeItemAnimator volumeItemAnimator = this.volumeItemAnimator;
        if (volumeItemAnimator == null || this.recyclerView.getItemAnimator() == volumeItemAnimator) {
            return;
        }
        RecyclerView.ItemAnimator itemAnimator = this.recyclerView.getItemAnimator();
        LogUtil.w$default(LogUtil.TAG_VOLUME, TAG, CursorUtil$$ExternalSyntheticOutline0.m("ensureVolumeItemAnimator restore reason=", str, " was=", itemAnimator != null ? itemAnimator.getClass().getSimpleName() : null), null, 8);
        this.recyclerView.setItemAnimator(volumeItemAnimator);
    }

    public final void filterPanelList() {
        ArrayList arrayList = new ArrayList();
        ArrayList<OplusVolumeRow> arrayList2 = this.volumeRowList;
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            OplusVolumeRow oplusVolumeRow = arrayList2.get(i);
            i++;
            OplusVolumeRow oplusVolumeRow2 = oplusVolumeRow;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                TextView nameText = oplusVolumeRow2.getNameText();
                CharSequence text = nameText != null ? nameText.getText() : null;
                Log.d("SystemUi--Volume", "VolumeListAdapter-->".concat("onRecycleVisibleChange row.nameText " + ((Object) text) + " volumeRow = " + oplusVolumeRow2.isShowInPanel));
            }
            boolean z = this.isSystemPanel;
            if (z && !oplusVolumeRow2.isMultiMediaVolume && oplusVolumeRow2.isShowInPanel) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                    TextView nameText2 = oplusVolumeRow2.getNameText();
                    CharSequence text2 = nameText2 != null ? nameText2.getText() : null;
                    Log.d("SystemUi--Volume", "VolumeListAdapter-->".concat("filterPanelList tmpList row.nameText " + ((Object) text2) + " volumeRow = " + oplusVolumeRow2.getStream()));
                }
                arrayList.add(oplusVolumeRow2);
            } else if (!z && (oplusVolumeRow2.isMultiMediaVolume || 3 == oplusVolumeRow2.getStream())) {
                View view = oplusVolumeRow2.getView();
                if (view != null && view.getVisibility() == 0) {
                    if (!arrayList.isEmpty()) {
                        int size2 = arrayList.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            if (Intrinsics.areEqual(((OplusVolumeRow) obj).getMediaPackageName(), oplusVolumeRow2.getMediaPackageName())) {
                                break;
                            }
                        }
                    }
                    arrayList.add(oplusVolumeRow2);
                }
            }
        }
        int i3 = 1;
        if (this.isSystemPanel) {
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new VolumeListAdapter$filterSideList$$inlined$sortBy$1(i3));
            }
        } else if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new VolumeListAdapter$filterSideList$$inlined$sortBy$1(2));
        }
        boolean z2 = (this.panelShowList.size() == arrayList.size() && this.panelShowList.containsAll(arrayList)) ? false : true;
        if (!z2) {
            ArrayList<OplusVolumeRow> arrayList3 = this.panelShowList;
            int size3 = arrayList3.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size3) {
                OplusVolumeRow oplusVolumeRow3 = arrayList3.get(i5);
                i5++;
                int i6 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                z2 = z2 || !Intrinsics.areEqual(arrayList.get(i4), oplusVolumeRow3);
                i4 = i6;
            }
        }
        this.panelShowList.clear();
        int size4 = arrayList.size();
        ArrayList<OplusVolumeRow> arrayList4 = this.panelShowList;
        if (size4 > 4) {
            arrayList4.addAll(arrayList.subList(0, 4));
        } else {
            arrayList4.addAll(arrayList);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", MobileInputLogger$$ExternalSyntheticOutline0.m("onRecycleVisibleChange panelShowList count = ", this.panelShowList.size(), ", ", "VolumeListAdapter-->", z2));
        }
    }

    public final boolean filterSideList() {
        ArrayList arrayList = new ArrayList();
        Iterator<OplusVolumeRow> it = this.volumeRowList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            OplusVolumeRow next = it.next();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                StringBuilder sb = new StringBuilder("VolumeListAdapter-->");
                TextView nameText = next.getNameText();
                CharSequence text = nameText != null ? nameText.getText() : null;
                sb.append("filterSideList row.nameText " + ((Object) text) + " volumeRow = " + next.isShowInSide);
                Log.d("SystemUi--Volume", sb.toString());
            }
            if (!next.isMultiMediaVolume && next.isShowInSide) {
                arrayList.add(next);
            }
        }
        int i = 0;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new VolumeListAdapter$filterSideList$$inlined$sortBy$1(i));
        }
        boolean z = (this.sideShowList.size() == arrayList.size() && this.sideShowList.containsAll(arrayList)) ? false : true;
        if (!z) {
            ArrayList<OplusVolumeRow> arrayList2 = this.sideShowList;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                OplusVolumeRow oplusVolumeRow = arrayList2.get(i3);
                i3++;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                z = z || !Intrinsics.areEqual(arrayList.get(i2), oplusVolumeRow);
                i2 = i4;
            }
        }
        this.sideShowList.clear();
        this.sideShowList.addAll(arrayList);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", MobileInputLogger$$ExternalSyntheticOutline0.m("onRecycleVisibleChange sideShowList count = ", this.sideShowList.size(), ", ", "VolumeListAdapter-->", z));
        }
        return z;
    }

    public final void flushPendingSideList(Function0 function0) {
        resumeItemAnimatorAfterSideEnterBind();
        prepareSideDataSource();
        filterSideList();
        List arrayList = new ArrayList(this.sideShowList);
        if (isSameSideStreamList(arrayList)) {
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            AnonymousClass1.RunnableC10051 runnableC10051 = new AnonymousClass1.RunnableC10051(1);
            runnableC10051.$onComplete = function0;
            VarHandle.storeStoreFence();
            submitList(arrayList, runnableC10051);
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getCurrentDataSource() {
        return this.currentDataSource;
    }

    public final RecyclerView getHostRecyclerView$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic() {
        return this.recyclerView;
    }

    public final ArrayList<OplusVolumeRow> getPanelShowList() {
        return this.panelShowList;
    }

    public final boolean getPendingMediaRefresh() {
        return this.pendingMediaRefresh;
    }

    public final ArrayList<OplusVolumeRow> getSideShowList() {
        return this.sideShowList;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final boolean getTouchExplorationEnabled() {
        return this.touchExplorationEnabled;
    }

    public final ArrayList<OplusVolumeRow> getVolumeRowList() {
        return this.volumeRowList;
    }

    public final int indexOf(OplusVolumeRow oplusVolumeRow) {
        return this.volumeRowList.indexOf(oplusVolumeRow);
    }

    public final boolean isSameSideStreamList(List list) {
        if (getCurrentList().size() != ((ArrayList) list).size()) {
            return false;
        }
        List<Object> currentList = getCurrentList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentList, 10));
        Iterator<T> it = currentList.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((OplusVolumeRow) it.next()).getStream()));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((OplusVolumeRow) it2.next()).getStream()));
        }
        return arrayList.equals(arrayList2);
    }

    public final void isTouchExplorationEnabled() {
        Object systemService = this.context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        boolean z = false;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            z = true;
        }
        this.touchExplorationEnabled = z;
    }

    public final boolean needsSideStructuralSubmit() {
        filterSideList();
        return !isSameSideStreamList(new ArrayList(this.sideShowList));
    }

    public void onBindViewHolder(VolumeViewHolder volumeViewHolder, int i, List<Object> list) {
        if (list.contains(102)) {
            onBindViewHolder(volumeViewHolder, i);
            return;
        }
        if (list.isEmpty()) {
            onBindViewHolder(volumeViewHolder, i);
            return;
        }
        volumeViewHolder.itemView.setAlpha(1.0f);
        for (Object obj : list) {
            if (Intrinsics.areEqual(obj, (Object) 100)) {
                OplusVolumeRow oplusVolumeRow = (OplusVolumeRow) getItem(i);
                TextView textView = (TextView) volumeViewHolder.itemView.findViewById(R.id.volume_text);
                if (textView != null) {
                    TextView nameText = oplusVolumeRow.getNameText();
                    textView.setText(nameText != null ? nameText.getText() : null);
                    textView.setSelected(true);
                }
                View viewFindViewById = volumeViewHolder.itemView.findViewById(R.id.row_slider);
                if (viewFindViewById != null) {
                    oplusVolumeRow.getClass();
                    viewFindViewById.setContentDescription(sliderAccessibilityLabel(oplusVolumeRow));
                }
            } else if (Intrinsics.areEqual(obj, (Object) 101)) {
                OplusVolumeRow oplusVolumeRow2 = (OplusVolumeRow) getItem(i);
                FrameLayout frameLayout = (FrameLayout) volumeViewHolder.itemView.findViewById(R.id.volume_container);
                View view = oplusVolumeRow2.getView();
                attachRowViewIfNeeded(view, frameLayout);
                int i2 = this.currentDataSource;
                if (i2 == 1) {
                    VolumeLayoutUtil.resetSideVolumeProgressRevealLayout(view, frameLayout);
                    bindPanelAccessibility(volumeViewHolder, oplusVolumeRow2);
                } else if (i2 == 0) {
                    VolumeLayoutUtil.prepareSideVolumeProgressOverflow(view, frameLayout);
                    bindSideAccessibility(volumeViewHolder);
                }
                oplusVolumeRow2.setVolumeListBindDataSource(this.currentDataSource);
                if (this.currentDataSource == 1) {
                    oplusVolumeRow2.setVolumeListBoundTextColor(this.textColor);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public VolumeViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.item_volume, viewGroup, false);
        viewInflate.getClass();
        return new VolumeViewHolder(this, viewInflate);
    }

    public final void prepareSideDataSource() {
        resetAnim();
        this.isMediaRefreshLayout = false;
        this.pendingMediaRefresh = false;
        this.pendingMediaRefreshToken++;
        RecyclerView.ItemAnimator itemAnimator = this.recyclerView.getItemAnimator();
        VolumeItemAnimator volumeItemAnimator = itemAnimator instanceof VolumeItemAnimator ? (VolumeItemAnimator) itemAnimator : null;
        if (volumeItemAnimator != null) {
            volumeItemAnimator.cachedPanelBiasTranslationY = Float.NaN;
        }
        this.currentDataSource = 0;
    }

    public final void removeItem(OplusVolumeRow oplusVolumeRow) {
        TextView nameText = oplusVolumeRow.getNameText();
        CharSequence text = nameText != null ? nameText.getText() : null;
        View view = oplusVolumeRow.getView();
        boolean z = false;
        if (view != null && view.getVisibility() == 0) {
            z = true;
        }
        LogUtil.i$default(LogUtil.TAG_VOLUME, TAG, "removeItem " + ((Object) text) + z, null, 8);
        this.volumeRowList.remove(oplusVolumeRow);
    }

    public final void requestPanelMediaRefresh() {
        RecyclerView.ItemAnimator itemAnimator = this.recyclerView.getItemAnimator();
        VolumeItemAnimator volumeItemAnimator = itemAnimator instanceof VolumeItemAnimator ? (VolumeItemAnimator) itemAnimator : null;
        if (volumeItemAnimator == null || !volumeItemAnimator.shouldDeferMediaRefreshForPanelExpand()) {
            this.pendingMediaRefresh = false;
            this.pendingMediaRefreshToken++;
            switchToDataSourcePanel(true);
            return;
        }
        this.pendingMediaRefresh = true;
        int i = this.pendingMediaRefreshToken + 1;
        this.pendingMediaRefreshToken = i;
        RecyclerView recyclerView = this.recyclerView;
        RunnableC22951 runnableC22951 = new RunnableC22951();
        runnableC22951.this$0 = this;
        runnableC22951.$token = i;
        VarHandle.storeStoreFence();
        recyclerView.postDelayed(runnableC22951, 1000L);
    }

    public final void resetAnim() {
        Iterator<Object> it = getCurrentList().iterator();
        while (it.hasNext()) {
            OplusVolumeRow oplusVolumeRow = (OplusVolumeRow) it.next();
            LogUtil.i$default(LogUtil.TAG_VOLUME, "OplusVolume-Anim", ListPopupWindow$$ExternalSyntheticOutline0.m(oplusVolumeRow.getStream(), "resetAnim volumeRow.stream: "), null, 8);
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.recyclerView.findViewHolderForAdapterPosition(getCurrentList().indexOf(oplusVolumeRow));
            VolumeViewHolder volumeViewHolder = viewHolderFindViewHolderForAdapterPosition instanceof VolumeViewHolder ? (VolumeViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
            if (volumeViewHolder != null) {
                volumeViewHolder.resetAnim();
            }
        }
    }

    public final void resumeItemAnimatorAfterSideEnterBind() {
        if (this.recyclerView.getItemAnimator() != null) {
            return;
        }
        RecyclerView recyclerView = this.recyclerView;
        VolumeItemAnimator volumeItemAnimator = this.volumeItemAnimator;
        if (volumeItemAnimator != null) {
            recyclerView.setItemAnimator(volumeItemAnimator);
        }
    }

    public final void setAnimEnableState(boolean z) {
        Iterator<Object> it = getCurrentList().iterator();
        while (it.hasNext()) {
            OplusVolumeRow oplusVolumeRow = (OplusVolumeRow) it.next();
            LogUtil.i$default(LogUtil.TAG_VOLUME, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("setAnimEnableState enable: ", z, " volumeRow.stream: ", oplusVolumeRow.getStream()), null, 8);
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.recyclerView.findViewHolderForAdapterPosition(getCurrentList().indexOf(oplusVolumeRow));
            VolumeViewHolder volumeViewHolder = viewHolderFindViewHolderForAdapterPosition instanceof VolumeViewHolder ? (VolumeViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
            if (volumeViewHolder != null) {
                volumeViewHolder.setAnimEnableState(z);
            }
        }
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setCurrentDataSource(int i) {
        this.currentDataSource = i;
    }

    public final void setMediaRefreshLayout(boolean z) {
        this.isMediaRefreshLayout = z;
    }

    public final void setPanelShowList(ArrayList<OplusVolumeRow> arrayList) {
        this.panelShowList = arrayList;
    }

    public final void setPanelType(boolean z) {
        this.isSystemPanel = z;
    }

    public final void setPendingMediaRefresh(boolean z) {
        this.pendingMediaRefresh = z;
    }

    public final void setSideShowList(ArrayList<OplusVolumeRow> arrayList) {
        this.sideShowList = arrayList;
    }

    public final void setSystemPanel(boolean z) {
        this.isSystemPanel = z;
    }

    public final void setTextColor(int i) {
        this.textColor = i;
    }

    public final void setTouchExplorationEnabled(boolean z) {
        this.touchExplorationEnabled = z;
    }

    public final void setVolumeRowList(ArrayList<OplusVolumeRow> arrayList) {
        this.volumeRowList = arrayList;
    }

    public final void startAnimAndBackAnim(int i) {
        VolumeViewHolder volumeViewHolder;
        Iterator<Object> it = getCurrentList().iterator();
        while (it.hasNext()) {
            OplusVolumeRow oplusVolumeRow = (OplusVolumeRow) it.next();
            if (oplusVolumeRow.getStream() != i) {
                TextView nameText = oplusVolumeRow.getNameText();
                LogUtil.i$default(LogUtil.TAG_VOLUME, "OplusVolume-Anim", "startAnimAndBackAnim BackAnim volumeRow.name: " + ((Object) (nameText != null ? nameText.getText() : null)), null, 8);
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.recyclerView.findViewHolderForAdapterPosition(getCurrentList().indexOf(oplusVolumeRow));
                volumeViewHolder = viewHolderFindViewHolderForAdapterPosition instanceof VolumeViewHolder ? (VolumeViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
                if (volumeViewHolder != null) {
                    volumeViewHolder.startBackAim();
                }
            } else {
                TextView nameText2 = oplusVolumeRow.getNameText();
                LogUtil.i$default(LogUtil.TAG_VOLUME, "OplusVolume-Anim", "startAnimAndBackAnim startAnim volumeRow.name: " + ((Object) (nameText2 != null ? nameText2.getText() : null)), null, 8);
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = this.recyclerView.findViewHolderForAdapterPosition(getCurrentList().indexOf(oplusVolumeRow));
                volumeViewHolder = viewHolderFindViewHolderForAdapterPosition2 instanceof VolumeViewHolder ? (VolumeViewHolder) viewHolderFindViewHolderForAdapterPosition2 : null;
                if (volumeViewHolder != null) {
                    volumeViewHolder.startAnim(oplusVolumeRow);
                }
            }
        }
    }

    public final void startBackAim() {
        Iterator<Object> it = getCurrentList().iterator();
        while (it.hasNext()) {
            OplusVolumeRow oplusVolumeRow = (OplusVolumeRow) it.next();
            TextView nameText = oplusVolumeRow.getNameText();
            LogUtil.i$default(LogUtil.TAG_VOLUME, "OplusVolume-Anim", "startBackAim volumeRow.name: " + ((Object) (nameText != null ? nameText.getText() : null)), null, 8);
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.recyclerView.findViewHolderForAdapterPosition(getCurrentList().indexOf(oplusVolumeRow));
            VolumeViewHolder volumeViewHolder = viewHolderFindViewHolderForAdapterPosition instanceof VolumeViewHolder ? (VolumeViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
            if (volumeViewHolder != null) {
                volumeViewHolder.startBackAim();
            }
        }
    }

    public final void submitSideListForEnter(Function0 function0) {
        prepareSideDataSource();
        filterSideList();
        List arrayList = new ArrayList(this.sideShowList);
        if (isSameSideStreamList(arrayList)) {
            ensureVolumeItemAnimator("sideEnterSameList");
            dispatchSideEnterCommit(function0);
            return;
        }
        if (this.recyclerView.getItemAnimator() != null) {
            this.recyclerView.setItemAnimator(null);
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        anonymousClass1.$onComplete = function0;
        VarHandle.storeStoreFence();
        submitList(arrayList, anonymousClass1);
    }

    public final void switchToColdPanelExpand(Function0 function0) {
        this.pendingMediaRefresh = false;
        this.pendingMediaRefreshToken++;
        resetAnim();
        this.currentDataSource = 1;
        isTouchExplorationEnabled();
        filterPanelList();
        ArrayList arrayList = new ArrayList(this.panelShowList);
        RunnableC22961 runnableC22961 = new RunnableC22961();
        runnableC22961.this$0 = this;
        runnableC22961.$tmpList = arrayList;
        runnableC22961.$onCommit = function0;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(runnableC22961);
    }

    public final void switchToDataSourcePanel(boolean z) {
        ensureVolumeItemAnimator(z ? "panelMediaRefresh" : "panelExpand");
        this.isMediaRefreshLayout = z;
        if (!z) {
            this.pendingMediaRefresh = false;
            this.pendingMediaRefreshToken++;
            resetAnim();
            this.currentDataSource = 1;
        }
        isTouchExplorationEnabled();
        filterPanelList();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.panelShowList);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(3);
        anonymousClass1.this$0 = this;
        anonymousClass1.$onComplete = arrayList;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
    }

    public final void updateShowingRow(OplusVolumeRow oplusVolumeRow, int i) {
        int iIndexOf = this.panelShowList.indexOf(oplusVolumeRow);
        if (iIndexOf >= 0) {
            notifyItemChanged(iIndexOf, Integer.valueOf(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((VolumeViewHolder) viewHolder, i, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VolumeViewHolder volumeViewHolder, int i) {
        View view = volumeViewHolder.itemView;
        view.setAlpha(1.0f);
        if (!this.isMediaRefreshLayout || this.currentDataSource != 1) {
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
        OplusVolumeRow oplusVolumeRow = (OplusVolumeRow) getItem(i);
        FrameLayout frameLayout = (FrameLayout) volumeViewHolder.itemView.findViewById(R.id.volume_container);
        View view2 = oplusVolumeRow.getView();
        attachRowViewIfNeeded(view2, frameLayout);
        int i2 = this.currentDataSource;
        if (1 == i2) {
            VolumeLayoutUtil.resetSideVolumeProgressRevealLayout(view2, frameLayout);
            bindPanelAccessibility(volumeViewHolder, oplusVolumeRow);
        } else if (i2 == 0) {
            VolumeLayoutUtil.prepareSideVolumeProgressOverflow(view2, frameLayout);
            bindSideAccessibility(volumeViewHolder);
        }
        oplusVolumeRow.setVolumeListBindDataSource(this.currentDataSource);
        if (this.currentDataSource == 1) {
            oplusVolumeRow.setVolumeListBoundTextColor(this.textColor);
        }
    }
}
